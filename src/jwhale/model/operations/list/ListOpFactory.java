package jwhale.model.operations.list;

public interface ListOpFactory {

    ListOp containerList();

    ListOp networkList();

    ListOp imageList();

    ListOp volumeList();
}
