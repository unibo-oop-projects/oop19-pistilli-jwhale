package jwhale.commons;

public enum ItemType {
    /**
     * Network type.
     */
    NETWORK("Network"),
    /**
     * Volume type.
     */
    VOLUME("Volume"),
    /**
     * Image type.
     */
    IMAGE("Image");
    private String name;

    ItemType(final String name) {
        this.name = name;
    }
    /**
     * Getter for section name.
     * @return section name as String
     */
    public String toString() {
        return this.name;
    }

}
