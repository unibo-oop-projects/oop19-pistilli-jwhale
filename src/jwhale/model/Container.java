package jwhale.model;
/**
 * It represents container entity.
 * 
 */
public class Container {
    private final String id;
    private final String name;
    private final long creationTime;
    private String state;
    private String status;

    public Container(final String id, final String name, final long creationTime, final String state, 
            final String status) {
        this.id = id;
        this.name = name;
        this.creationTime = creationTime;
        this.state = state;
        this.status = status;
    }

    public final String getId() {
        return id;
    }
    public final String getName() {
        return name;
    }
    public final long getCreationTime() {
        return creationTime;
    }
    public final String getState() {
        return state;
    }
    public final void setState(final String state) {
        this.state = state;
    }
    public final String getStatus() {
        return status;
    }
    public final void setStatus(final String status) {
        this.status = status;
    }

}
