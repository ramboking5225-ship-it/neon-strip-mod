package com.example.neonstrip;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.Map;

@Mod(NeonStripMod.MODID)
public class NeonStripMod {
    public static final String MODID = "neonstripv2";

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    private static final String[] COLORS = {
            "white", "orange", "magenta", "light_blue",
            "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue",
            "brown", "green", "red", "black"
    };

    public static final Map<String, RegistryObject<Block>> NEON_BLOCKS = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> NEON_ITEMS = new LinkedHashMap<>();

    public static final RegistryObject<CreativeModeTab> NEON_TAB = CREATIVE_MODE_TABS.register("neon_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + MODID + ".neon_tab"))
                    .icon(() -> NEON_ITEMS.get("cyan").get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        for (String color : COLORS) {
                            output.accept(NEON_ITEMS.get(color).get());
                        }
                    })
                    .build()
    );

    static {
        for (String color : COLORS) {
            String blockName = color + "_neon_strip";
            RegistryObject<Block> block = BLOCKS.register(blockName, () ->
                    new Block(BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_LIGHT_BLUE)
                            .strength(0.5f, 0.5f)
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
    }

    public NeonStripMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
    }
}
