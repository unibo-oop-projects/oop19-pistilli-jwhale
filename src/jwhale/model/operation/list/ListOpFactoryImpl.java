package jwhale.model.operation.list;

public class ListOpFactoryImpl implements ListOpFactory {

    @Override
    public final ListOp<ContainerList> containerList() {
        return new ContainerList().setupExecutable();
    }

    @Override
    public final ListOp<NetworkList> networkList() {
        return new NetworkList().setupExecutable();
    }

    @Override
    public final ListOp<ImageList> imageList() {
        return new ImageList().setupExecutable();
    }

    @Override
    public final ListOp<VolumeList> volumeList() {
        return new VolumeList().setupExecutable();
    }

}
