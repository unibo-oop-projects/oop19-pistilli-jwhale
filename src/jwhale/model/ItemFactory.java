package jwhale.model;

public interface ItemFactory {

    Item specificItemCreate(String itemName, String feature, ItemType type);

    Item defaultItemCreate(String itemName, ItemType type);
}
