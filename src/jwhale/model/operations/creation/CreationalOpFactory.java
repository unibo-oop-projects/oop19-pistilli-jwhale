package jwhale.model.operations.creation;

import java.io.IOException;

public interface CreationalOpFactory {

    CreationalOp containerCreate(String containerName);

    CreationalOp networkCreate(String networkName);

    CreationalOp volumeCreate(String volumeName);

    CreationalOp imagePull(String imageName);

    CreationalOp imageBuild(String imageTag, String archivePath) throws IOException;

}
