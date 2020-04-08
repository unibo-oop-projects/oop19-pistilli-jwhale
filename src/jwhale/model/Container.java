package jwhale.model;
/**
 * It represents container entity.
 * 
 */
public class Container {
    private String id;
    private String name;
    private String image;
    private String imageId;
    private long creationTime;
    private String state;
    private String status;

    public Container(final String id, final String name, final String image,
            final String imageId, final long creationTime, final String state, 
            final String status) {
        super();
        this.id = id;
        this.name = name;
        this.image = image;
        this.imageId = imageId;
        this.creationTime = creationTime;
        this.state = state;
        this.status = status;
    }

    public final String getId() {
        return id;
    }
    public final void setId(final String id) {
        this.id = id;
    }
    public final String getName() {
        return name;
    }
    public final void setName(final String name) {
        this.name = name;
    }
    public final String getImage() {
        return image;
    }
    public final void setImage(final String image) {
        this.image = image;
    }
    public final String getImageId() {
        return imageId;
    }
    public final void setImageId(final String imageId) {
        this.imageId = imageId;
    }
    public final long getCreationTime() {
        return creationTime;
    }
    public final void setCreationTime(final long creationTime) {
        this.creationTime = creationTime;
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
