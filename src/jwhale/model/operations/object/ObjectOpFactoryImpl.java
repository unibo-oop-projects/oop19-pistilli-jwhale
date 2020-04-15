package jwhale.model.operations.object;

public class ObjectOpFactoryImpl implements ObjectOpFactory {

    @Override
    public final ContainerStart containerPlayback(final String containerName) {
        final ContainerStart out = new ContainerStart();
        out.setupExecutable(containerName);
        return out;
    }

    @Override
    public final ContainerRemove containerRemove(final String containerName) {
        final ContainerRemove out = new ContainerRemove();
        out.setupExecutable(containerName);
        return out;
    }

    @Override
    public final ContainerRename containerRename(final String containerName,
            final String newName) {
        final ContainerRename out = new ContainerRename();
        out.setupExecutable(containerName);
        out.setNewName(newName);
        return out;
    }

    @Override
    public final ImageDelete imageDelete(final String imageName) {
        final ImageDelete out = new ImageDelete();
        out.setupExecutable(imageName);
        return out;
    }

    @Override
    public final NetworkRemove networkRemove(final String networkName) {
        final NetworkRemove out = new NetworkRemove();
        out.setupExecutable(networkName);
        return out;
    }

    @Override
    public final VolumeRemove volumeRemove(final String volumeName) {
        final VolumeRemove out = new VolumeRemove();
        out.setupExecutable(volumeName);
        return out;
    }

}
