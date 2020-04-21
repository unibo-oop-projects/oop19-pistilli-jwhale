package jwhale.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import jwhale.model.engine.Method;
import jwhale.model.engine.operations.creation.ContainerCreate;
import jwhale.model.engine.operations.creation.CreationalOp;
import jwhale.model.engine.operations.creation.ImagePull;
import jwhale.model.engine.operations.creation.NetworkCreate;
import jwhale.model.engine.operations.creation.VolumeCreate;

public class CreationalOperationTest {

    @Test
    public void createContainerTest() {
        final CreationalOp<ContainerCreate> container = new ContainerCreate();
        assertThrows(IllegalStateException.class, () -> container.configOperation());
        assertEquals(Method.POST, container.create("imageName").configOperation().getMethod());
        assertNotEquals(Optional.empty(), 
                container.create("imageName").setNetwork("rete").configOperation().getRequestBody());
        assertEquals(Optional.empty(), container.configOperation().getQueryParams());
        assertEquals(1, 
                container.create("imageName").setName("contName").configOperation().getQueryParams().get().size());
    }

    @Test
    public void createNetworkTest() {
        final CreationalOp<NetworkCreate> network = new NetworkCreate();
        assertThrows(IllegalStateException.class, () -> network.configOperation());
        assertEquals(Method.POST, network.create("networkName").configOperation().getMethod());
        assertNotEquals(Optional.empty(), 
                network.create("networkName").setDriver("bridge").configOperation().getRequestBody());
        assertEquals(Optional.empty(), network.configOperation().getQueryParams());
        assertEquals(Optional.empty(), network.create("netorkName").configOperation().getQueryParams());
    }

    @Test
    public void createVolumeTest() {
        final CreationalOp<VolumeCreate> volume = new VolumeCreate();
        assertThrows(IllegalStateException.class, () -> volume.configOperation());
        assertEquals(Method.POST, volume.create("volumeName").configOperation().getMethod());
        assertNotEquals(Optional.empty(), volume.create("volumeName").configOperation().getRequestBody());
        assertEquals(Optional.empty(), volume.configOperation().getQueryParams());
        assertEquals(Optional.empty(), volume.create("volumeName").configOperation().getQueryParams());
    }

    @Test
    public void imagePullTest() {
        final CreationalOp<ImagePull> pull = new ImagePull();
        assertThrows(IllegalStateException.class, () -> pull.configOperation());
        assertEquals(Method.POST, pull.create("imageName").configOperation().getMethod());
        assertEquals(Optional.empty(), pull.create("imageName").setVersion("3.10").configOperation().getRequestBody());
        assertNotEquals(Optional.empty(), pull.configOperation().getQueryParams());
        assertEquals(2, pull.create("netorkName").configOperation().getQueryParams().get().size());
    }



}
