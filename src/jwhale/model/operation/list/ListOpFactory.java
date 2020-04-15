package jwhale.model.operation.list;

public interface ListOpFactory {

    ListOp<ContainerList> containerList();

    ListOp<NetworkList> networkList();

    ListOp<ImageList> imageList();

    ListOp<VolumeList> volumeList();
}
