package jwhale.model.operations.object;

public interface ObjectOpFactory {

    ObjectOp containerPlayback(String containerName);

    ObjectOp containerRemove(String containerName);

    ObjectOp containerRename(String containerName, String newName);

    ObjectOp imageDelete(String imageName);

    ObjectOp networkRemove(String networkName);

    ObjectOp volumeRemove(String newtorkName);

}
