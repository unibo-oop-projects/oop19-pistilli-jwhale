package jwhale.model.operations.list;

public class ListOpFactoryImpl implements ListOpFactory {

    @Override
    public final ContainerList containerList() {
        final ContainerList cList = new ContainerList();
        cList.setupExecutable();
        return cList;
    }

    @Override
    public final NetworkList networkList() {
        final NetworkList nList = new NetworkList();
        nList.setupExecutable();
        return nList;
    }

    @Override
    public final ImageList imageList() {
        final ImageList iList = new ImageList();
        iList.setupExecutable();
        return iList;
    }

    @Override
    public final VolumeList volumeList() {
        final VolumeList vList = new VolumeList();
        vList.setupExecutable();
        return vList;
    }

}
