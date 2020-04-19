package jwhale.model;

import java.net.http.HttpResponse;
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
import jwhale.model.entity.Volume;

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
        } else {
            v.setStatusCode(DEF_CREATION);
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
        final Item item = factory.defaultItemCreate(itemName, t);
        if (item instanceof Network) {
            v.setStatusCode(ALT_CREATION);
            connector.sendRequest(new NetworkCreate().create(item.getName())
                    .configOperation()
                    .buildCall());
        } else {
            v.setStatusCode(DEF_CREATION);
            connector.sendRequest(new ImagePull().create(item.getName())
                    .configOperation()
                    .buildCall());
        }
        itemCreateSupport(connector.getResponse(), set, item);
    }

    public final void createOperation(final String itemName, final String feature, final ItemType t, final Set<Item> set) 
            throws ConnectionException, DaemonResponseException {
        final Item item = factory.specificItemCreate(itemName, feature, t);
        if (item instanceof Network) {
            v.setStatusCode(ALT_CREATION);
            connector.sendRequest(new NetworkCreate().create(item.getName())
                    .setDriver(item.getFeature())
                    .configOperation()
                    .buildCall());
            System.out.println(connector.getResponse().body());
        } else if (item instanceof Volume) {
            v.setStatusCode(ALT_CREATION);
            connector.sendRequest(new VolumeCreate().create(item.getName())
                    .configOperation()
                    .buildCall());
        } else {
            v.setStatusCode(DEF_CREATION);
            connector.sendRequest(new ImagePull().create(item.getName())
                    .setVersion(item.getFeature())
                    .configOperation()
                    .buildCall());
        }
        itemCreateSupport(connector.getResponse(), set, item);
    }

    public final void setDefMountPoint(final String def) {
        this.defMountPoint = def;
    }

    public final String getMountPointPath(final String name) {
        return defMountPoint.replace("/data/", "/" + name + "/");
    }

    private void itemCreateSupport(final HttpResponse<String> res, final Set<Item> set, final Item item) 
            throws ConnectionException, DaemonResponseException {
        if (v.validate(res)) {
            set.add(item);
        } else {
            throw new DaemonResponseException(String.valueOf(res.statusCode()));
        }
    }

}
