package net.lightglow.encumbered;

import net.minecraft.item.Item;
import net.minecraft.registry.tag.TagKey;

public interface ItemEncumberedInventoryGetter {

    default boolean encumbered$containsEncumbered(TagKey<Item> tag){
        return false;
    }
}
