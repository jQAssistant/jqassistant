import com.sun.net.httpserver.HttpServer

import java.security.MessageDigest
import java.util.jar.JarEntry
import java.util.jar.JarOutputStream

/*
 * Starts a Maven repository on localhost which requires basic authentication and provides a jQAssistant plugin that is not
 * available from any other repository.
 *
 * Expects the variables "username" and "password" (plain text) in the binding of the calling pre-build script. The URL is passed to
 * the build as user property "encrypted-password.repository.url", the server is stopped by verify-repository.groovy.
 */
def artifactPath = 'com/buschmais/jqassistant/it/authenticated-plugin/1.0.0'
def artifactFile = "${artifactPath}/authenticated-plugin-1.0.0"

// The local repository is re-used between builds, enforce a download
new File(localRepositoryPath, artifactPath).deleteDir()

def pluginDirectory = new File(sharedDirectory, 'plugin')
def jar = new ByteArrayOutputStream()
new JarOutputStream(jar).withCloseable { stream ->
    pluginDirectory.eachFileRecurse(groovy.io.FileType.FILES) { file ->
        stream.putNextEntry(new JarEntry(pluginDirectory.toPath().relativize(file.toPath()).toString().replace('\\', '/')))
        stream.write(file.bytes)
        stream.closeEntry()
    }
}
def pom = '''<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.buschmais.jqassistant.it</groupId>
    <artifactId>authenticated-plugin</artifactId>
    <version>1.0.0</version>
</project>
'''

def files = [("/${artifactFile}.pom".toString()): pom.getBytes('UTF-8'), ("/${artifactFile}.jar".toString()): jar.toByteArray()]
files.putAll(files.collectEntries { path, content ->
    [("${path}.sha1".toString()): MessageDigest.getInstance('SHA-1').digest(content).encodeHex().toString().getBytes('UTF-8')]
})

def authorization = 'Basic ' + "${username}:${password}".getBytes('UTF-8').encodeBase64()
def downloads = Collections.synchronizedSet(new TreeSet<String>())

// The HTTP server of Java 11 closes the connection after responses without a body but does not announce it, clients re-using the connection would fail
def sendEmptyResponse = { exchange, status ->
    exchange.responseHeaders.add('Connection', 'close')
    exchange.sendResponseHeaders(status, -1)
}

def server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0)
server.createContext('/') { exchange ->
    def path = exchange.requestURI.path
    def content = files[path]
    if (exchange.requestHeaders.getFirst('Authorization') != authorization) {
        exchange.responseHeaders.add('WWW-Authenticate', 'Basic realm="jQAssistant IT"')
        sendEmptyResponse(exchange, 401)
    } else if (content == null) {
        sendEmptyResponse(exchange, 404)
    } else if (exchange.requestMethod == 'HEAD') {
        sendEmptyResponse(exchange, 200)
    } else {
        exchange.sendResponseHeaders(200, content.length)
        exchange.responseBody.write(content)
        downloads.add(path)
    }
    exchange.close()
}
server.start()

context.put('repositoryServer', server)
context.put('repositoryDownloads', downloads)
context.get('userProperties').put('encrypted-password.repository.url', "http://localhost:${server.address.port}/".toString())
