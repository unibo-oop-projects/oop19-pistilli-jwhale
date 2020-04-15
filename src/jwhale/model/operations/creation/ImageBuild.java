package jwhale.model.operations.creation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import jwhale.model.engine.Call;
import jwhale.model.engine.EndPoint;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
/**
 * Configurator for image build operation.
 *
 */
public final class ImageBuild implements CreationalOp<ImageBuild> {
    private final Operation op = new Operation(Method.POST, EndPoint.BUILD);
    private static final String EMPTY = "";
    private static final String TAG = "t";
    private boolean setup;
    public ImageBuild getArchive(final String archivePath) throws IOException {
        op.setBodyRequest(Files.readString(Paths.get(archivePath)));
        setup = true;
        return this;
    }
    @Override
    public ImageBuild setupExecutable(final String mandatoryParam) {
        op.setLastParam(EMPTY);
        op.setQueryParams(TAG, mandatoryParam);
        return this;
    }
    @Override
    public Call buildCall() {
        if (!setup) {
            throw new IllegalStateException("Missing setup state");
        }
        return op.buildCall();
    }

}
