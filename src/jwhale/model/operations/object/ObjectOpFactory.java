package jwhale.model.operations.object;

public interface ObjectOpFactory {

    ObjectOp<ContainerStart> containerStart(String containerName);

    ObjectOp<ContainerRemove> containerRemove(String containerName);

    ObjectOp<ContainerStop> containerStop(String containerName);

    ObjectOp<ContainerRestart> containerRestart(String containerName);

    ObjectOp<ContainerRename> containerRename(String containerName, String newName);

    ObjectOp<ImageDelete> imageDelete(String imageName);

    ObjectOp<NetworkRemove> networkRemove(String networkName);

    ObjectOp<VolumeRemove> volumeRemove(String newtorkName);

}
