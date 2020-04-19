package jwhale.model.entity;

import jwhale.model.ItemType;

public interface ItemFactory {

    Item specificItemCreate(String itemName, String feature, ItemType type);

    Item defaultItemCreate(String itemName, ItemType type);
}
