package dev.newindustrial;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(NewIndustrial.MOD_ID)
public final class NewIndustrial {
    public static final String MOD_ID = "newindustrial";

    private static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, MOD_ID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);

    public NewIndustrial(IEventBus modEventBus) {
        ModOres.register(modEventBus);
        ModOil.register(modEventBus);
        MachineMenu.MENUS.register(modEventBus);
        EarlyDrives.register();
        TestMachines.register(modEventBus);
        FEATURES.register("ore_sheet", () -> new OreSheetFeature(OreConfiguration.CODEC));
        FEATURES.register("gold_quartz_vein", () -> new GoldQuartzVeinFeature(OreConfiguration.CODEC));
        FEATURES.register("near_lava_ore", () -> new NearLavaOreFeature(OreConfiguration.CODEC));
        FEATURES.register("diamond_pipe", () -> new DiamondPipeFeature(OreConfiguration.CODEC));
        FEATURES.register("host_deposit", () -> new HostDepositFeature(OreConfiguration.CODEC));
        FEATURES.register("associated_ore", () -> new AssociatedOreFeature(OreConfiguration.CODEC));
        FEATURES.register("oil_lens", () -> new OilLensFeature(OreConfiguration.CODEC));
        FEATURES.register(modEventBus);
        CREATIVE_TABS.register("main", () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.newindustrial"))
                .icon(() -> new ItemStack(ModOres.HEMATITE_ORE.get()))
                .displayItems((parameters, output) -> {
                    ModOres.addCreativeItems(output);
                    output.accept(ModOil.BUCKET.get());
                    TestMachines.creative(output);
                })
                .build());
        CREATIVE_TABS.register(modEventBus);
    }
}
