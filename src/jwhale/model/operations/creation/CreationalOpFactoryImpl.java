package jwhale.model.operations.creation;

import java.io.IOException;

public class CreationalOpFactoryImpl implements CreationalOpFactory {

    @Override
    public final ContainerCreate containerCreate(final String imageName) {
        final ContainerCreate out = new ContainerCreate();
        out.setupExecutable(imageName);
        return out;
    }

    @Override
    public final NetworkCreate networkCreate(final String networkName) {
        final NetworkCreate out = new NetworkCreate();
        out.setupExecutable(networkName);
        return out;
    }

    @Override
    public final VolumeCreate volumeCreate(final String volumeName) {
        final VolumeCreate out = new VolumeCreate();
        out.setupExecutable(volumeName);
        return out;
    }

    @Override
    public final ImagePull imagePull(final String imageName) {
        final ImagePull out = new ImagePull();
        out.setupExecutable(imageName);
        return out;
    }

    @Override
    public final ImageBuild imageBuild(final String imageTag, final String archivePath) throws IOException {
        final ImageBuild out = new ImageBuild();
        out.setupExecutable(imageTag);
        out.getArchive(archivePath);
        return out;
    }

}
