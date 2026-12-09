package com.buschmais.jqassistant.plugin.java.test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.buschmais.jqassistant.core.scanner.api.Scanner;
import com.buschmais.jqassistant.core.scanner.api.ScannerContext;
import com.buschmais.jqassistant.core.scanner.api.Scope;
import com.buschmais.jqassistant.core.shared.annotation.ToBeRemovedInVersion;
import com.buschmais.jqassistant.core.test.plugin.AbstractPluginIT;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.scanner.ContainerFileResolver;
import com.buschmais.jqassistant.plugin.common.api.scanner.FileResolver;
import com.buschmais.jqassistant.plugin.common.api.scanner.filesystem.FileResource;
import com.buschmais.jqassistant.plugin.common.api.scanner.filesystem.LocalFileResource;
import com.buschmais.jqassistant.plugin.common.api.scanner.resolver.ArtifactFileResolver;
import com.buschmais.jqassistant.plugin.java.api.model.JavaArtifactFileDescriptor;
import com.buschmais.jqassistant.plugin.java.api.scanner.ArtifactScopedTypeResolver;
import com.buschmais.jqassistant.plugin.java.api.scanner.TypeResolver;

import static com.buschmais.jqassistant.plugin.java.api.scanner.JavaScope.CLASSPATH;
import static java.util.Collections.singletonList;

public abstract class AbstractJavaPluginIT extends AbstractPluginIT {

    protected static final String ARTIFACT_ID = "artifact";

    /**
     * Resolves the {@link JavaArtifactFileDescriptor} identified by an artifactId.
     *
     * @param artifactId
     *     The artifact id.
     * @return The resolved {@link JavaArtifactFileDescriptor}.
     */
    @Deprecated
    @ToBeRemovedInVersion(major = 3, minor = 0)
    protected JavaArtifactFileDescriptor getArtifactDescriptor(String artifactId) {
        return resolveArtifact(artifactId);
    }

    /**
     * Resolves the {@link JavaArtifactFileDescriptor} identified by an artifactId.
     * <p>
     * This method can be used to resolve artifacts and build up dependencies before scanning classes/resources to these artifacts.
     *
     * @param artifactId
     *     The artifact id.
     * @return The resolved {@link JavaArtifactFileDescriptor}.
     */
    protected JavaArtifactFileDescriptor resolveArtifact(String artifactId) {
        ArtifactDescriptor artifact = store.find(ArtifactDescriptor.class, artifactId);
        if (artifact != null) {
            return (JavaArtifactFileDescriptor) artifact;
        }
        JavaArtifactFileDescriptor artifactFileDescriptor = store.create(JavaArtifactFileDescriptor.class);
        String path = artifactId + ".jar";
        artifactFileDescriptor.setPath(path);
        artifactFileDescriptor.setFileName("/" + path);
        artifactFileDescriptor.setFullQualifiedName(artifactId);
        return artifactFileDescriptor;
    }

    /**
     * Scans the given classes and adds them to the default artifact.
     *
     * @param classes
     *     The classes.
     */
    protected void scanClasses(Class<?>... classes) {
        this.scanClasses(ARTIFACT_ID, classes);
    }

    /**
     * Scans the given inner classes and adds them to the default artifact.
     *
     * @param outerClass
     *     The outer classes.
     * @param innerClassName
     *     The outer classes.
     */
    protected void scanInnerClass(Class<?> outerClass, String innerClassName) throws ClassNotFoundException {
        Class<?> innerClass = getInnerClass(outerClass, innerClassName);
        this.scanClasses(innerClass);
    }

    /**
     * Loads an inner class.
     *
     * @param outerClass
     *     The out class.
     * @param innerClassName
     *     The name of the inner class.
     * @return The inner class.
     * @throws ClassNotFoundException
     *     If the class cannot be loaded.
     * @deprecated use {@link #scanInnerClass(Class, String)}
     */
    @ToBeRemovedInVersion(major = 3, minor = 0)
    @Deprecated
    protected Class<?> getInnerClass(Class<?> outerClass, String innerClassName) throws ClassNotFoundException {
        String className = outerClass.getName() + "$" + innerClassName;
        return outerClass.getClassLoader()
            .loadClass(className);
    }

    /**
     * Scans the given classes and adds them to the artifact with the given id.
     *
     * @param artifactId
     *     The id of the artifact.
     * @param classes
     *     The classes to scan.
     */
    protected void scanClasses(String artifactId, final Class<?>... classes) {
        execute(artifactId, (artifact, scanner) -> {
            List<FileDescriptor> result = new ArrayList<>();
            for (Class<?> item : classes) {
                result.add(scanner.scan(item, item.getName(), CLASSPATH));
            }
            return result;
        });
    }

    @Deprecated
    @ToBeRemovedInVersion(major = 3, minor = 0)
    protected void scanClassPathResource(Scope scope, String resource) {
        final File directory = getClassesDirectory(this.getClass());
        execute(ARTIFACT_ID, (artifact, scanner) -> {
            File file = new File(directory, resource);
            return singletonList(scanner.scan(new LocalFileResource(file), resource, scope));
        });
    }

    /**
     * Scans the given classpath resource and adds it to the default artifact.
     *
     * @param resource
     *     The classpath resource to scan.
     */
    protected void scanClassPathResource(String resource) {
        scanClassPathResource(resource, resource);
    }

    /**
     * Scans the given classpath resource and adds it to the default artifact using the given file name.
     *
     * @param resource
     *     The classpath resource to scan.
     * @param asFileName
     *     The file name to use.
     */
    protected void scanClassPathResource(String resource, String asFileName) {
        scanClassPathResource(ARTIFACT_ID, resource, asFileName);
    }

    /**
     * Scans the given classpath resource and adds it to the artifact with the given id and file name.
     *
     * @param artifactId
     *     The id of the artifact.
     * @param resource
     *     The classpath resource to scan.
     * @param asFileName
     *     The file name to use.
     */
    protected void scanClassPathResource(String artifactId, String resource, String asFileName) {
        final File directory = getClassesDirectory(this.getClass());
        File file = new File(directory, resource);
        scanClassPathResource(artifactId, new LocalFileResource(file), asFileName);
    }

    /**
     * Scans the {@link FileResource} as a classpath resource and adds it to the artifact with the given id and file name.
     *
     * @param artifactId
     *     The id of the artifact.
     * @param fileResource
     *     The {@link FileResource} to scan as classpath resource.
     * @param asFileName
     *     The file name to use.
     */
    protected void scanClassPathResource(String artifactId, FileResource fileResource, String asFileName) {
        execute(artifactId, (artifact, scanner) -> singletonList(scanner.scan(fileResource, asFileName, CLASSPATH)));
    }

    /**
     * Scans a directory as classpath directory using it as the default artifact.
     *
     * @param directory
     *     The directory.
     */
    protected void scanClassPathDirectory(File directory) {
        scanClassPathDirectory(ARTIFACT_ID, directory);
    }

    /**
     * Scans a directory as classpath directory using it as artifact with the given id.
     *
     * @param artifactId
     *     The artifact to use.
     * @param directory
     *     The directory.
     */
    protected void scanClassPathDirectory(String artifactId, final File directory) {
        scanClassPathDirectory(artifactId, directory, getScanner());
    }

    /**
     * Scans a directory as classpath directory using it as artifact with the given id and the given {@link Scanner}.
     * <p>
     * This method can be used if the scanner needs to be configured, e.g. with specific scanner properties.
     *
     * @param artifactId
     *     The artifact to use.
     * @param directory
     *     The directory.
     * @param scanner
     *     The {@link Scanner}.
     */
    protected void scanClassPathDirectory(String artifactId, final File directory, Scanner scanner) {
        store.beginTransaction();
        JavaArtifactFileDescriptor artifactDescriptor = getArtifactDescriptor(artifactId);
        FileResolver fileResolver = new ArtifactFileResolver("", directory, artifactDescriptor);
        execute(artifactDescriptor, (artifact, s) -> {
            s.getContext()
                .push(FileResolver.class, fileResolver);
            try {
                return singletonList(s.scan(directory, null, CLASSPATH));
            } finally {
                s.getContext()
                    .pop(FileResolver.class);
            }
        }, scanner);
        store.commitTransaction();
    }

    /**
     * Executes the given scan operation.
     * <p>
     * The artifactId is resolved to a {@link JavaArtifactFileDescriptor} and the {@link FileDescriptor}s created by the {@link ScanClassPathOperation} are added to it.
     *
     * @param artifactId
     *     The artifact id of the artifact to push on the context.
     * @param operation
     *     The operation.
     * @deprecated Visibility will be reduced to private.
     */
    @Deprecated
    @ToBeRemovedInVersion(major = 3, minor = 0)
    protected void execute(String artifactId, ScanClassPathOperation operation) {
        Scanner scanner = getScanner();
        ScannerContext context = scanner.getContext();
        store.beginTransaction();
        JavaArtifactFileDescriptor artifact = getArtifactDescriptor(artifactId);
        ContainerFileResolver containerFileResolver = new ContainerFileResolver("", scanner.getContext(), artifact);
        context.push(FileResolver.class, containerFileResolver);

        execute(artifact, operation, scanner);

        context.pop(FileResolver.class);
        containerFileResolver.flush();
        store.commitTransaction();
    }

    /*
     * @deprecated Visibility will be reduced to private.
     */
    @Deprecated
    @ToBeRemovedInVersion(major = 3, minor = 0)
    protected void execute(JavaArtifactFileDescriptor artifact, ScanClassPathOperation operation, Scanner scanner) {
        ScannerContext context = scanner.getContext();
        context.push(TypeResolver.class, new ArtifactScopedTypeResolver(artifact));
        operation.scan(artifact, scanner);
        context.pop(TypeResolver.class);

    }

    /**
     * Operation to execute for scanning a classpath.
     *
     * @deprecated Visibility will be reduced to private.
     */
    @Deprecated
    @ToBeRemovedInVersion(major = 3, minor = 0)
    protected interface ScanClassPathOperation {

        /**
         * Perform the scan.
         *
         * @param artifact
         *     The artifact.
         * @param scanner
         *     The scanner.
         */
        List<FileDescriptor> scan(JavaArtifactFileDescriptor artifact, Scanner scanner);
    }
}
