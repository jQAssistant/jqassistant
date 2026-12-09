package com.buschmais.jqassistant.plugin.common.api.scanner.resolver;

import java.io.File;

import com.buschmais.jqassistant.core.scanner.api.ScannerContext;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.ArtifactFileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.model.FileDescriptor;
import com.buschmais.jqassistant.plugin.common.api.scanner.AbstractFileResolver;
import com.buschmais.jqassistant.plugin.common.api.scanner.FileResolver;

import static com.buschmais.jqassistant.plugin.common.impl.scanner.PathNormalizer.normalizeFileName;
import static com.buschmais.jqassistant.plugin.common.impl.scanner.PathNormalizer.normalizePath;

/**
 * A {@link FileResolver} that matches a {@link File} (e.g. classes directory) to an already resolved {@link ArtifactDescriptor}.
 */
public class ArtifactFileResolver extends AbstractFileResolver {

    private final File artifactFile;

    private final ArtifactDescriptor artifactDescriptor;

    /**
     * Constructor.
     *
     * @param path
     *     The local path representing the artifact file.
     * @param artifactFile
     *     The {@link File}.
     * @param artifactDescriptor
     *     The {@link ArtifactFileDescriptor} representing the {@link File}.
     */
    public ArtifactFileResolver(String path, File artifactFile, ArtifactDescriptor artifactDescriptor) {
        // the cache key is scoped to the artifact, otherwise different artifacts with the same file name would be resolved to the first matched one
        super(path, ArtifactFileResolver.class.getName() + "/" + artifactDescriptor.getId());
        this.artifactFile = artifactFile;
        this.artifactDescriptor = artifactDescriptor;
    }

    @Override
    public <D extends FileDescriptor> D require(String requiredFileName, String containedFileName, Class<D> type, ScannerContext context) {
        throw new IllegalStateException("Cannot require " + requiredFileName);
    }

    @Override
    public <D extends FileDescriptor> D match(String containedFileName, Class<D> type, ScannerContext context) {
        String normalizedFileName = normalizeFileName(artifactFile, context);
        if (!containedFileName.equals(normalizedFileName)) {
            throw new IllegalArgumentException("Cannot match file name " + containedFileName + " to required Maven project artifact " + artifactDescriptor);
        }
        ArtifactFileDescriptor artifactFileDescriptor = context.getStore()
            .addDescriptorType(artifactDescriptor, ArtifactFileDescriptor.class);
        artifactFileDescriptor.setPath(normalizePath(artifactFile, context));
        artifactFileDescriptor.setFileName(normalizedFileName);
        return getOrCreateAs(containedFileName, type, fileName -> artifactFileDescriptor, true, context);
    }
}
