package dev.newindustrial;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

final class ModOil {
    private static final DeferredRegister<FluidType> TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, NewIndustrial.MOD_ID);
    private static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, NewIndustrial.MOD_ID);
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NewIndustrial.MOD_ID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NewIndustrial.MOD_ID);

    static final DeferredHolder<FluidType, FluidType> TYPE = TYPES.register("oil", () -> new FluidType(FluidType.Properties.create()
            .density(850).viscosity(3000)));
    static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SOURCE = FLUIDS.register("oil", () -> new BaseFlowingFluid.Source(ModOil.PROPERTIES));
    static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING = FLUIDS.register("flowing_oil", () -> new BaseFlowingFluid.Flowing(ModOil.PROPERTIES));
    static final DeferredBlock<LiquidBlock> BLOCK = BLOCKS.register("oil", () -> new LiquidBlock(SOURCE.get(),
            BlockBehaviour.Properties.ofFullCopy(Blocks.WATER)));
    static final DeferredItem<BucketItem> BUCKET = ITEMS.register("oil_bucket", () -> new BucketItem(SOURCE.get(),
            new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
    static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(TYPE, SOURCE, FLOWING)
            .block(BLOCK).bucket(BUCKET).tickRate(15);

    private ModOil() {
    }

    static void register(IEventBus bus) {
        TYPES.register(bus);
        FLUIDS.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}
