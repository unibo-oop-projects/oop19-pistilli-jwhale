package jwhale.model.operations.object;

public class ObjectOpFactoryImpl implements ObjectOpFactory {

    @Override
    public final ObjectOp<ContainerStart> containerStart(final String containerName) {
        return new ContainerStart().setupExecutable(containerName);
    }

    @Override
    public final ObjectOp<ContainerRemove> containerRemove(final String containerName) {
        return new ContainerRemove().setupExecutable(containerName);
    }

    @Override
    public final ObjectOp<ContainerStop> containerStop(final String containerName) {
        return new ContainerStop().setupExecutable(containerName);
    }

    @Override
    public final ObjectOp<ContainerRename> containerRename(final String containerName,
            final String newName) {
        return new ContainerRename().setupExecutable(containerName).setNewName(newName);
    }

    @Override
    public final ObjectOp<ContainerRestart> containerRestart(final String containerName) {
        return new ContainerRestart().setupExecutable(containerName);
    }

    @Override
    public final ObjectOp<ImageDelete> imageDelete(final String imageName) {
        return new ImageDelete().setupExecutable(imageName);
    }

    @Override
    public final ObjectOp<NetworkRemove> networkRemove(final String networkName) {
        return new NetworkRemove().setupExecutable(networkName);
    }

    @Override
    public final ObjectOp<VolumeRemove> volumeRemove(final String volumeName) {
        return new VolumeRemove().setupExecutable(volumeName);
    }

}
