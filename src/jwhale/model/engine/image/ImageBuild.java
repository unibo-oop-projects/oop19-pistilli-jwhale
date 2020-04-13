package jwhale.model.engine.image;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import jwhale.model.engine.Configurator;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
/**
 * Configurator for image build operation.
 *
 */
public final class ImageBuild extends Configurator {
    private static final String EMPTY = "";
    private static final String TAG = "t";
    /**
     * Set mandatory parameters for image build operation.
     * @param archivePath Path of TAR archive containing Dockerfile 
     * and eventually other files.
     * @param imageName Name to tag image.
     * @throws IOException Thrown if archive can't be loaded.
     */
    public ImageBuild(final String archivePath, final String imageName) throws IOException {
        super(Method.POST, EndPoint.BUILD);
        getOperation().setLastParam(EMPTY);
        getOperation().setQueryParams(TAG, imageName);
        getOperation().setBodyRequest(getArchive(archivePath));
    }
    private String getArchive(final String archivePath) throws IOException {
        return Files.readString(Paths.get(archivePath));
    }

}
