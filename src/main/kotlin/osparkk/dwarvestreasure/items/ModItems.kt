package osparkk.dwarvestreasure.items

import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import osparkk.dwarvestreasure.DwarvesTreasure

class ModItems {
    companion object {
        fun register(item: Item, id: String) : Item {
            val itemId = ResourceLocation.fromNamespaceAndPath(DwarvesTreasure.MOD_ID, id)
            val registeredItem = Registry.register(BuiltInRegistries.ITEM, itemId, item)

            return registeredItem
        }
    }
}