package com.buschmais.jqassistant.plugin.maven.impl.scanner;

import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import com.buschmais.jqassistant.core.scanner.api.Scanner;
import com.buschmais.jqassistant.core.scanner.api.ScannerContext;
import com.buschmais.jqassistant.core.scanner.api.configuration.Scan;
import com.buschmais.jqassistant.core.store.api.Store;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.DependsOnDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.DirectoryDescriptor;
import com.buschmais.jqassistant.plugin.common.api.scanner.FileResolver;
import com.buschmais.jqassistant.plugin.java.api.scanner.JavaSourceFileResolver;
import com.buschmais.jqassistant.plugin.maven.api.artifact.ArtifactFilter;
import com.buschmais.jqassistant.plugin.maven.api.artifact.ArtifactResolver;
import com.buschmais.jqassistant.plugin.maven.api.artifact.MavenRepositoryArtifactResolver;
import com.buschmais.jqassistant.plugin.maven.api.model.*;
import com.buschmais.jqassistant.plugin.maven.api.scanner.MavenScope;
import com.buschmais.jqassistant.plugin.maven.impl.scanner.dependency.DependencyScanner;

import org.apache.maven.artifact.Artifact;
import org.apache.maven.artifact.DefaultArtifact;
import org.apache.maven.artifact.repository.ArtifactRepository;
import org.apache.maven.artifact.versioning.VersionRange;
import org.apache.maven.execution.MavenSession;
import org.apache.maven.model.Model;
import org.apache.maven.project.MavenProject;
import org.apache.maven.project.ProjectBuildingRequest;
import org.apache.maven.shared.dependency.graph.DependencyGraphBuilder;
import org.apache.maven.shared.dependency.graph.DependencyGraphBuilderException;
import org.apache.maven.shared.dependency.graph.DependencyNode;
import org.eclipse.aether.RepositorySystemSession;
import org.eclipse.aether.repository.LocalRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.buschmais.jqassistant.core.scanner.api.DefaultScope.NONE;
import static com.buschmais.jqassistant.plugin.java.api.scanner.JavaScope.CLASSPATH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.IsCollectionContaining.hasItem;
import static org.hamcrest.core.IsCollectionContaining.hasItems;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MavenProjectScannerPluginTest {

    private final LocalRepository localRepo = new LocalRepository("target/test/.m2");

    private final File projectDirectory = new File("target/test/project");
    private final File mainSourceDirectory = new File("target/test/project/src/main/java");
    private final File testSourceDirectory = new File("target/test/project/src/test/java");
    private final File mainClassesDirectory = new File("target/test/project/target/classes");
    private final File testClassesDirectory = new File("target/test/project/target/test-classes");

    @Mock
    private Store store;

    @Mock
    private MavenSession mavenSession;

    @Mock
    private ArtifactRepository localRepository;

    @Mock
    private FileResolver fileResolver;

    @Mock
    private ArtifactResolver artifactResolver;

    @Mock
    private DependencyScanner dependencyScanner;

    @Mock
    private RepositorySystemSession repositorySystemSession;

    @Mock
    private Scan scanConfiguration;

    @Mock
    private ScannerContext scannerContext;

    @Mock
    private DependencyGraphBuilder dependencyGraphBuilder;

    @Captor
    private ArgumentCaptor<Model> effectiveModelCaptor;

    @Captor
    private ArgumentCaptor<ArtifactFilter> artifactFilterCaptor;

    @BeforeEach
    void setUp() {
        projectDirectory.mkdirs();
        mainSourceDirectory.mkdirs();
        mainClassesDirectory.mkdirs();
        testSourceDirectory.mkdirs();
        testClassesDirectory.mkdirs();
        doReturn(projectDirectory).when(scannerContext)
            .getProjectDirectory();
    }

    @Test
    void scan() throws DependencyGraphBuilderException {
        scanAndVerify(new HashMap<>(), false);
    }

    @Test
    void scanDependencies() throws DependencyGraphBuilderException {
        Map<String, Object> properties = new HashMap<>();
        properties.put("maven.dependencies.scan", "true");
        properties.put("maven.dependencies.includes", "included");
        properties.put("maven.dependencies.excludes", "excluded");

        scanAndVerify(properties, true);

        ArtifactFilter artifactFilter = artifactFilterCaptor.getValue();
        assertThat(artifactFilter.getIncludes(), hasItems("included"));
        assertThat(artifactFilter.getExcludes(), hasItems("excluded"));
    }

    private void scanAndVerify(Map<String, Object> properties, boolean expectedDependenciesScan) throws DependencyGraphBuilderException {
        MavenProjectScannerPlugin scannerPlugin = new MavenProjectScannerPlugin(dependencyScanner);
        doReturn(fileResolver).when(scannerContext)
            .peek(FileResolver.class);

        // Mock parent project
        MavenProject parentProject = mock(MavenProject.class);
        when(parentProject.getGroupId()).thenReturn("group");
        when(parentProject.getArtifactId()).thenReturn("parent-artifact");
        when(parentProject.getVersion()).thenReturn("1.0.0");
        when(parentProject.getPackaging()).thenReturn("jar");
        when(parentProject.getPackaging()).thenReturn("pom");

        // Mock project
        MavenProject project = mock(MavenProject.class);
        doReturn(projectDirectory).when(project)
            .getBasedir();
        File pomXml = new File("pom.xml");
        when(project.getFile()).thenReturn(pomXml);
        when(project.getName()).thenReturn("project");
        File artifactFile = mock(File.class);
        lenient().doReturn("/artifact")
            .when(artifactFile)
            .getAbsolutePath();
        Artifact artifact = new DefaultArtifact("group", "artifact", VersionRange.createFromVersion("1.0.0"), null, "jar", "main", null);
        artifact.setFile(artifactFile);
        when(project.getGroupId()).thenReturn("group");
        when(project.getArtifactId()).thenReturn("artifact");
        when(project.getVersion()).thenReturn("1.0.0");
        when(project.getArtifact()).thenReturn(artifact);
        when(project.getPackaging()).thenReturn("jar");
        when(project.getParent()).thenReturn(parentProject);
        doReturn(List.of(mainSourceDirectory.getAbsolutePath())).when(project)
            .getCompileSourceRoots();
        doReturn(List.of(testSourceDirectory.getAbsolutePath())).when(project)
            .getTestCompileSourceRoots();
        properties.put(MavenProject.class.getName(), project);

        org.apache.maven.api.model.Build build = org.apache.maven.api.model.Build.newBuilder()
            .outputDirectory(mainClassesDirectory.getAbsolutePath())
            .testOutputDirectory(testClassesDirectory.getAbsolutePath())
            .build();
        when(project.getBuild()).thenReturn(new org.apache.maven.model.Build(build));
        MavenProjectDirectoryDescriptor projectDescriptor = mock(MavenProjectDirectoryDescriptor.class);
        List<ArtifactDescriptor> createsArtifacts = new LinkedList<>();
        when(projectDescriptor.getCreatesArtifacts()).thenReturn(createsArtifacts);
        String relativeProjectDirectory = "/";
        doReturn(projectDescriptor).when(fileResolver)
            .match(relativeProjectDirectory, MavenProjectDirectoryDescriptor.class, scannerContext);

        Scanner scanner = mock(Scanner.class);
        doReturn(scanConfiguration).when(scanner)
            .getConfiguration();

        // pom.xml
        MavenPomXmlDescriptor pomXmlDescriptor = mock(MavenPomXmlDescriptor.class);
        when(scanner.scan(pomXml, null, MavenScope.PROJECT)).thenReturn(pomXmlDescriptor);

        // Effective model
        MavenPomDescriptor modelDescriptor = mock(MavenPomDescriptor.class);
        doReturn(modelDescriptor).when(store)
            .create(MavenPomDescriptor.class);
        Model effectiveModel = mock(Model.class);
        when(project.getModel()).thenReturn(effectiveModel);
        doReturn(modelDescriptor).when(scanner)
            .scan(any(Model.class), eq(null), eq(MavenScope.PROJECT));
        doReturn(modelDescriptor).when(store)
            .addDescriptorType(modelDescriptor, EffectiveDescriptor.class, MavenPomDescriptor.class);

        // Store and cache
        when(scannerContext.getStore()).thenReturn(store);
        when(scanner.getContext()).thenReturn(scannerContext);

        // ArtifactResolver
        doReturn(artifactResolver).when(scannerContext)
            .peek(ArtifactResolver.class);

        // main sources and classes
        MavenMainArtifactDescriptor mainArtifactDescriptor = stubArtifactScan(mainSourceDirectory, mainClassesDirectory, "jar",
            MavenMainArtifactDescriptor.class, scanner);
        // test source and classes
        MavenTestArtifactDescriptor testArtifactDescriptor = stubArtifactScan(testSourceDirectory, testClassesDirectory, "test-jar",
            MavenTestArtifactDescriptor.class, scanner);

        doReturn(dependencyGraphBuilder).when(scannerContext)
            .peek(DependencyGraphBuilder.class);
        DependencyNode dependencyNode = mock(DependencyNode.class);
        doReturn(dependencyNode).when(dependencyGraphBuilder)
            .buildDependencyGraph(any(ProjectBuildingRequest.class), eq(null));

        // dependency artifacts

        DependsOnDescriptor testDependsOnMainDescriptor = mock(DependsOnDescriptor.class);
        doReturn(testDependsOnMainDescriptor).when(store)
            .create(testArtifactDescriptor, DependsOnDescriptor.class, mainArtifactDescriptor);

        MavenProjectDescriptor parentProjectDescriptor = mock(MavenProjectDescriptor.class);
        doReturn(parentProjectDescriptor).when(store)
            .create(MavenProjectDescriptor.class);

        ProjectBuildingRequest projectBuildingRequest = mock(ProjectBuildingRequest.class);
        doReturn(repositorySystemSession).when(projectBuildingRequest)
            .getRepositorySession();
        doReturn(projectBuildingRequest).when(mavenSession)
            .getProjectBuildingRequest();
        doReturn(localRepo).when(repositorySystemSession)
            .getLocalRepository();
        doReturn(localRepository).when(mavenSession)
            .getLocalRepository();
        doReturn(ProjectBuildingRequest.RepositoryMerging.POM_DOMINANT).when(projectBuildingRequest)
            .getRepositoryMerging();

        doReturn(mavenSession).when(scannerContext)
            .peek(MavenSession.class);

        // scan
        scannerPlugin.configure(scannerContext, properties);
        scannerPlugin.scan(project, null, null, scanner);

        // verify
        verify(scannerContext).push(eq(ArtifactResolver.class), any(MavenRepositoryArtifactResolver.class));
        verify(scannerContext).pop(ArtifactResolver.class);

        verify(scanner, times(2)).scan(any(File.class), eq(null), eq(CLASSPATH));
        verify(fileResolver).match(relativeProjectDirectory, MavenProjectDirectoryDescriptor.class, scannerContext);
        verify(projectDescriptor).setFullQualifiedName("group:artifact:1.0.0");
        verify(projectDescriptor).setName("project");
        verify(projectDescriptor).setGroupId("group");
        verify(projectDescriptor).setArtifactId("artifact");
        verify(projectDescriptor).setVersion("1.0.0");
        verify(projectDescriptor).setPackaging("jar");
        // Parent
        verify(store).find(MavenProjectDescriptor.class, "group:parent-artifact:1.0.0");
        verify(store).create(MavenProjectDescriptor.class);
        verify(parentProjectDescriptor).setFullQualifiedName("group:parent-artifact:1.0.0");
        verify(projectDescriptor).setParent(parentProjectDescriptor);
        // Model
        verify(scanner).scan(pomXml, null, MavenScope.PROJECT);
        verify(projectDescriptor).setModel(pomXmlDescriptor);
        // Effective model
        verify(store).create(MavenPomDescriptor.class);
        verify(scannerContext).push(MavenPomDescriptor.class, modelDescriptor);
        verify(scanner, atLeastOnce()).scan(effectiveModelCaptor.capture(), eq(null), eq(MavenScope.PROJECT));
        assertThat(effectiveModelCaptor.getValue()).isEqualTo(effectiveModel);
        verify(scannerContext).pop(MavenPomDescriptor.class);
        verify(store).addDescriptorType(modelDescriptor, EffectiveDescriptor.class, MavenPomDescriptor.class);
        verify(projectDescriptor).setEffectiveModel(modelDescriptor);

        verify(dependencyGraphBuilder).buildDependencyGraph(any(ProjectBuildingRequest.class), eq(null));
        verify(dependencyScanner).evaluate(eq(dependencyNode), eq(mainArtifactDescriptor), eq(testArtifactDescriptor), eq(expectedDependenciesScan),
            artifactFilterCaptor.capture(), eq(localRepository), eq(scanner));

        verify(store).create(testArtifactDescriptor, DependsOnDescriptor.class, mainArtifactDescriptor);

        verify(scannerContext, times(2)).push(eq(JavaSourceFileResolver.class), any(MavenJavaSourceFileResolver.class));
        verifyArtifactScan(mainSourceDirectory, mainClassesDirectory, "jar", MavenMainArtifactDescriptor.class, scanner);
        verifyArtifactScan(testSourceDirectory, testClassesDirectory, "test-jar", MavenTestArtifactDescriptor.class, scanner);
        verify(scannerContext, times(2)).pop(JavaSourceFileResolver.class);

        verify(artifactResolver).resolve(argThat(coordinates -> "test-jar".equals(coordinates.getType())), eq(scannerContext));
        verify(store).addDescriptorType(any(MavenArtifactDescriptor.class), eq(MavenTestArtifactDescriptor.class));
        verify(scanner).scan(testSourceDirectory.getAbsoluteFile(), null, NONE);
        verify(scanner).scan(testClassesDirectory.getAbsoluteFile(), null, CLASSPATH);

        assertThat(createsArtifacts.size(), equalTo(2));
        assertThat(createsArtifacts, hasItem(mainArtifactDescriptor));
        assertThat(createsArtifacts, hasItem(testArtifactDescriptor));
    }

    private <D extends MavenArtifactFileDescriptor> D stubArtifactScan(File sourceDirectory, File classesDirectory, String type,
        Class<D> mavenArtifactFileDescriptorType, Scanner scanner) {
        DirectoryDescriptor sourceDirectoryDescriptor = mock(DirectoryDescriptor.class);
        doReturn(sourceDirectoryDescriptor).when(scanner)
            .scan(eq(sourceDirectory.getAbsoluteFile()), eq(null), eq(NONE));
        MavenArtifactDescriptor mavenArtifactDescriptor = mock(MavenArtifactDescriptor.class);
        doReturn(mavenArtifactDescriptor).when(artifactResolver)
            .resolve(argThat(coordinates -> type.equals(coordinates.getType())), eq(scannerContext));
        D mavenArtifactFileDescriptor = mock(mavenArtifactFileDescriptorType);
        doReturn(mavenArtifactFileDescriptor).when(store)
            .addDescriptorType(mavenArtifactDescriptor, mavenArtifactFileDescriptorType);
        doReturn(mavenArtifactFileDescriptor).when(scanner)
            .scan(eq(classesDirectory.getAbsoluteFile()), eq(null), eq(CLASSPATH));
        return mavenArtifactFileDescriptor;
    }

    private <D extends MavenArtifactFileDescriptor> void verifyArtifactScan(File expectedSourceDirectory, File expectedClassDirectory, String expectedType,
        Class<D> expectedMavenArtifactFileDescriptorType, Scanner scanner) {
        verify(artifactResolver).resolve(argThat(
            coordinates -> "group".equals(coordinates.getGroup()) && "artifact".equals(coordinates.getName()) && expectedType.equals(coordinates.getType())
                && "1.0.0".equals(coordinates.getVersion())), eq(scannerContext));
        verify(store).addDescriptorType(any(MavenArtifactDescriptor.class), eq(expectedMavenArtifactFileDescriptorType));
        verify(scanner).scan(expectedSourceDirectory.getAbsoluteFile(), null, NONE);
        verify(scanner).scan(expectedClassDirectory.getAbsoluteFile(), null, CLASSPATH);
    }

}
