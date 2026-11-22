package com.genocraft.gibble.item;

import com.genocraft.gibble.entity.entity.ModEntities;
import com.genocraft.gibble.gibble;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModItems {
    public static final DeferredRegister.Items MOBS = DeferredRegister.createItems(gibble.MOD_ID);

    public static final DeferredItem<SpawnEggItem> GIBBLE_SPAWN_EGG =
            MOBS.register("gibble_spawn_egg", () -> new SpawnEggItem(
                    ModEntities.GIBBLE.get(), 0xFFFFF, 0x00000, new Item.Properties()));

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(gibble.MOD_ID);

    public static void register(IEventBus eventBus) {
        MOBS.register(eventBus);}
}
