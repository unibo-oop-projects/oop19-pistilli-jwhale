package jwhale.model.operations.creation;

import java.io.IOException;

public class CreationalOpFactoryImpl implements CreationalOpFactory {

    @Override
    public final ContainerCreate containerCreate(final String imageName) {
        return new ContainerCreate().setupExecutable(imageName);
    }

    @Override
    public final NetworkCreate networkCreate(final String networkName) {
        return new NetworkCreate().setupExecutable(networkName);
    }

    @Override
    public final VolumeCreate volumeCreate(final String volumeName) {
        return new VolumeCreate().setupExecutable(volumeName);
    }

    @Override
    public final ImagePull imagePull(final String imageName) {
        return new ImagePull().setupExecutable(imageName);
    }

    @Override
    public final ImageBuild imageBuild(final String imageTag, final String archivePath) throws IOException {
        return new ImageBuild().setupExecutable(imageTag).getArchive(archivePath);
    }

}
