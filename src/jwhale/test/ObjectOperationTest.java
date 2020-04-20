package jwhale.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import jwhale.model.engine.Method;
import jwhale.model.engine.Operation;
import jwhale.model.engine.operations.object.ContainerPlayback;
import jwhale.model.engine.operations.object.ContainerRemove;
import jwhale.model.engine.operations.object.Playback;

public class ObjectOperationTest {

    @Test
    public void playbackContainerTest() {
        final Operation samplePlayBack = new ContainerPlayback()
                .target("test")
                .setOperation(Playback.RESTART)
                .configOperation();
        assertThrows(IllegalStateException.class, () -> new ContainerPlayback().configOperation());
        assertEquals(Method.POST, samplePlayBack.getMethod());
        assertNotEquals(Optional.empty(), samplePlayBack.getLastParam());
        assertEquals(Optional.empty(), samplePlayBack.getQueryParams());
    }

    @Test
    public void removeContainerTest() {
        final Operation sampleRemove = new ContainerRemove()
                .target("test")
                .configOperation();
        assertThrows(IllegalStateException.class, () -> new ContainerRemove().configOperation());
        assertNotEquals(Optional.empty(), sampleRemove.getLastParam());
        assertEquals(Optional.empty(), sampleRemove.getQueryParams());
        assertEquals(Method.DELETE, sampleRemove.getMethod());
    }

}
