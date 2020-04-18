package jwhale.model;

import java.util.Set;

import jwhale.model.connector.ConnectionException;
import jwhale.model.connector.Connector;
import jwhale.model.connector.DaemonResponseException;
import jwhale.model.engine.operations.creation.ImagePull;
import jwhale.model.engine.operations.creation.NetworkCreate;
import jwhale.model.engine.operations.creation.VolumeCreate;
import jwhale.model.entity.Image;
import jwhale.model.entity.Item;
import jwhale.model.entity.ItemFactory;
import jwhale.model.entity.ItemFactoryImpl;
import jwhale.model.entity.Network;

public class ItemHandler {

    private static final int OP_CODE = 204;
    private static final int DEF_CREATION = 200;
    private static final int ALT_CREATION = 201;
    private final Connector connector;
    private final ResponseValidator v = new ResponseValidator();
    private final ItemFactory factory = new ItemFactoryImpl();
    private String defMountPoint;

    public ItemHandler(final Connector connector) {
        this.connector = connector;
    }

    public final void removeOperation(final Item name, final Set<Item> set) throws ConnectionException, 
    DaemonResponseException {
        if (!set.stream().anyMatch(e -> e instanceof Image)) {
            v.setStatusCode(OP_CODE);
        }
        connector.sendRequest(name.remove().buildCall());
        if (v.validate(connector.getResponse())) {
            set.remove(name);
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    public final void createOperation(final String itemName, final ItemType t, final Set<Item> set) 
            throws ConnectionException, DaemonResponseException {
        final Item item = t.toString().equals("Network") ? factory.defaultNetworkCreate(itemName) 
                        : (t.toString().equals("Image") ? factory.latestImageCreate(itemName) 
                                : factory.volumeCreate(itemName, getMountPoint(itemName)));
        if (item instanceof Network) {
            netCreateSupport(set, item);
        } else if (item instanceof Image) {
            imagePullSupport(set, item);
        } else {
            volumeCreateSupport(set, item);
        }
    }

    public final void setDefMountPoint(final String def) {
        this.defMountPoint = def;
    }

    private String getMountPoint(final String name) {
        return defMountPoint.replace("/data/", "/" + name + "/");
    }

    private void netCreateSupport(final Set<Item> set, final Item item) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(ALT_CREATION);
        connector.sendRequest(new NetworkCreate().create(item.getName()).configOperation().buildCall());
        if (v.validate(connector.getResponse())) {
            set.add(factory.defaultNetworkCreate(item.getName()));
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    private void imagePullSupport(final Set<Item> set, final Item item) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(DEF_CREATION);
        connector.sendRequest(new ImagePull().create(item.getName()).configOperation().buildCall());
        if (v.validate(connector.getResponse())) {
            set.add(factory.volumeCreate(item.getName(), defMountPoint));
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }

    private void volumeCreateSupport(final Set<Item> set, final Item item) throws ConnectionException, 
    DaemonResponseException {
        v.setStatusCode(ALT_CREATION);
        connector.sendRequest(new VolumeCreate().create(item.getName()).configOperation().buildCall());
        if (v.validate(connector.getResponse())) {
            set.add(factory.latestImageCreate(item.getName()));
        } else {
            throw new DaemonResponseException(String.valueOf(connector.getResponse().statusCode()));
        }
    }
}
