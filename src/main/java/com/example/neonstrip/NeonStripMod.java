package com.example.neonstrip;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Mod(NeonStripMod.MOD_ID)
public class NeonStripMod {
    public static final String MOD_ID = "neonstrip";

    public static final List<String> COLORS = List.of(
        "white", "orange", "magenta", "light_blue",
        "yellow", "lime", "pink", "gray",
        "light_gray", "cyan", "purple", "blue",
        "brown", "green", "red", "black"
    );

    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, MOD_ID);

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final Map<String, RegistryObject<Block>> NEON_BLOCKS = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> NEON_ITEMS = new LinkedHashMap<>();

    public NeonStripMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        for (String color : COLORS) {
            String blockName = color + "_neon_strip";
            RegistryObject<Block> block = BLOCKS.register(blockName, () ->
                new Block(BlockBehaviour.Properties.of()
                    .strength(0.5f)
                    .sound(SoundType.GLASS)
                    .lightLevel(state -> 15)
                    .noOcclusion())
            );
            RegistryObject<Item> item = ITEMS.register(blockName, () ->
                new BlockItem(block.get(), new Item.Properties())
            );
            NEON_BLOCKS.put(color, block);
            NEON_ITEMS.put(color, item);
        }

        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS ||
            event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            for (RegistryObject<Item> item : NEON_ITEMS.values()) {
                event.accept(item.get());
            }
        }
    }
}
