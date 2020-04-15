package jwhale.model.operations.creation;

import java.io.IOException;

public interface CreationalOpFactory {

    CreationalOp<ContainerCreate> containerCreate(String containerName);

    CreationalOp<NetworkCreate> networkCreate(String networkName);

    CreationalOp<VolumeCreate> volumeCreate(String volumeName);

    CreationalOp<ImagePull> imagePull(String imageName);

    CreationalOp<ImageBuild> imageBuild(String imageTag, String archivePath) throws IOException;

}
