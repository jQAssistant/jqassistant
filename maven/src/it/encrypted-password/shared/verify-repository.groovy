/*
 * Stops the server started by authenticated-repository.groovy and verifies that the plugin has been downloaded and used.
 */
context.get('repositoryServer').stop(0)

def downloads = context.get('repositoryDownloads')
assert downloads.any { it.endsWith('/authenticated-plugin-1.0.0.jar') }: "Plugin has not been downloaded, got ${downloads}"

def reportFile = new File(basedir, 'target/jqassistant/jqassistant-report.xml')
assert reportFile.exists()
def report = new groovy.xml.XmlSlurper().parse(reportFile)
def concept = report.'**'.find { it.name() == 'concept' && it.@id == 'authenticated-plugin:Project' }
assert concept != null: 'Concept provided by the plugin not found in report'
assert concept.status == 'success'
