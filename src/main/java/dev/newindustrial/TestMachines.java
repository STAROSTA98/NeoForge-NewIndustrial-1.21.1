package dev.newindustrial;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.*;

@javax.annotation.ParametersAreNonnullByDefault
@net.minecraft.MethodsReturnNonnullByDefault
final class TestMachines {
    static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NewIndustrial.MOD_ID);
    static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NewIndustrial.MOD_ID);
    static final DeferredRegister<BlockEntityType<?>> ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, NewIndustrial.MOD_ID);
    static final DeferredBlock<Machine> WASHER = machine("early_washer");
    static final DeferredBlock<Machine> CUTTER = machine("early_stonecutter");
    static final DeferredBlock<Machine> PRESS = machine("sand_mold_press");
    static final DeferredBlock<Machine> SMELTER = machine("early_smelter");
    static final DeferredBlock<Machine> CRUSHER = machine("early_crusher");
    static final DeferredBlock<Machine> BELLOWS = machine("early_bellows");
    static final DeferredItem<Item> CONCENTRATE = ITEMS.registerSimpleItem("washed_hematite");
    static final DeferredItem<Item> CRUSHED = ITEMS.registerSimpleItem("crushed_hematite");
    static final DeferredItem<Item> ANDESITE = ITEMS.registerSimpleItem("crushed_andesite");
    static final DeferredItem<Item> TEMPLATE = ITEMS.registerSimpleItem("ingot_template");
    static final DeferredItem<Item> MOLD = ITEMS.registerSimpleItem("sand_ingot_mold");
    static final DeferredItem<Item> FIRED = ITEMS.registerSimpleItem("fired_sand_ingot_mold");
    static final DeferredItem<Item> SLAG = ITEMS.registerSimpleItem("slag");
    static final DeferredItem<Item> WOODEN_BUCKET = ITEMS.register("wooden_bucket", () -> new WoodenBucket(false));
    static final DeferredItem<Item> WATER_WOODEN_BUCKET = ITEMS.register("wooden_water_bucket", () -> new WoodenBucket(true));
    @SuppressWarnings("DataFlowIssue") // Minecraft's builder accepts null when no data fixer is registered.
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<Data>> DATA = ENTITIES.register("test_machine",
            () -> BlockEntityType.Builder.of(Data::new, WASHER.get(), CUTTER.get(), PRESS.get(), SMELTER.get(), CRUSHER.get(), BELLOWS.get()).build(null));

    static DeferredBlock<Machine> machine(String name) {
        var block = BLOCKS.register(name, Machine::new);
        ITEMS.registerSimpleBlockItem(block);
        return block;
    }
    static void register(IEventBus bus) { BLOCKS.register(bus); ITEMS.register(bus); ENTITIES.register(bus); }
    static void creative(net.minecraft.world.item.CreativeModeTab.Output out) {
        ITEMS.getEntries().forEach(item -> out.accept(item.get()));
    }
    static Item rawIron() { return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(NewIndustrial.MOD_ID, "raw_hematite")); }

    static class Machine extends com.simibubi.create.content.kinetics.base.KineticBlock implements com.simibubi.create.foundation.block.IBE<Data> {
        Machine() { super(BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLESTONE)); }
        @Override public Class<Data> getBlockEntityClass() { return Data.class; }
        @Override public BlockEntityType<? extends Data> getBlockEntityType() { return DATA.get(); }
        @Override public net.minecraft.core.Direction.Axis getRotationAxis(BlockState state) { return net.minecraft.core.Direction.Axis.X; }
        @Override public boolean hasShaftTowards(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState state, net.minecraft.core.Direction face) { return face.getAxis() == net.minecraft.core.Direction.Axis.X; }
        @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new Data(pos, state); }
        @Override @javax.annotation.Nullable public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
            return com.simibubi.create.foundation.block.IBE.super.getTicker(level, state, type);
        }
        @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.MODEL; }
        @Override protected ItemInteractionResult useItemOn(ItemStack held, BlockState state, Level level, BlockPos pos,
                Player player, InteractionHand hand, BlockHitResult hit) {
            open(level, pos, player);
            return ItemInteractionResult.SUCCESS;
        }
        @Override protected net.minecraft.world.InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            open(level, pos, player);
            return net.minecraft.world.InteractionResult.SUCCESS;
        }
        private void open(Level level, BlockPos pos, Player player) {
            if (player instanceof net.minecraft.server.level.ServerPlayer server && level.getBlockEntity(pos) instanceof Data data)
                server.openMenu(new net.minecraft.world.SimpleMenuProvider((id, inv, p) -> new MachineMenu(id, inv, data), getName()), pos);
        }
        @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
            if (!state.is(next.getBlock()) && !level.isClientSide && level.getBlockEntity(pos) instanceof Data contents) {
                for (int i = 0; i < 5; i++) popResource(level, pos, contents.inventory.getStackInSlot(i));
            }
            if (!state.is(next.getBlock()) && !level.isClientSide && level.getBlockEntity(pos) instanceof Data data && data.template) {
                popResource(level, pos, new ItemStack(TEMPLATE.get()));
            }
            super.onRemove(state, level, pos, next, moving);
        }
    }
    static class WoodenBucket extends Item {
        private final boolean filled;
        WoodenBucket(boolean filled) { super(new Item.Properties().stacksTo(1)); this.filled = filled; }
        @Override public net.minecraft.world.InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack stack = player.getItemInHand(hand);
            var hit = getPlayerPOVHitResult(level, player, filled ? net.minecraft.world.level.ClipContext.Fluid.NONE : net.minecraft.world.level.ClipContext.Fluid.SOURCE_ONLY);
            if (hit.getType() != net.minecraft.world.phys.HitResult.Type.BLOCK) return net.minecraft.world.InteractionResultHolder.pass(stack);
            BlockPos pos = hit.getBlockPos();
            BlockPos target = filled ? pos.relative(hit.getDirection()) : pos;
            if (!level.mayInteract(player, pos) || !player.mayUseItemAt(target, hit.getDirection(), stack)) return net.minecraft.world.InteractionResultHolder.fail(stack);
            if (filled ? !level.getBlockState(target).canBeReplaced() : !level.getFluidState(target).is(net.minecraft.tags.FluidTags.WATER) || !level.getFluidState(target).isSource() || !(level.getBlockState(target).getBlock() instanceof LiquidBlock)) return net.minecraft.world.InteractionResultHolder.pass(stack);
            if (!level.isClientSide) {
                level.setBlock(target, filled ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState(), 11);
                if (!player.getAbilities().instabuild) return net.minecraft.world.InteractionResultHolder.success(new ItemStack(filled ? WOODEN_BUCKET.get() : WATER_WOODEN_BUCKET.get()));
            }
            return net.minecraft.world.InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
    }
    static class Data extends com.simibubi.create.content.kinetics.base.KineticBlockEntity {
        int water, metal, fuel, temperature, burnSeconds, ticks;
        boolean template, alloy;
        final net.neoforged.neoforge.items.ItemStackHandler inventory = new net.neoforged.neoforge.items.ItemStackHandler(5) {
            @Override protected void onContentsChanged(int slot) { setChanged(); }
        };
        Data(BlockPos pos, BlockState state) { super(DATA.get(), pos, state); }
        @Override public float calculateStressApplied() { return 0; }
        @Override public void tick() {
            super.tick();
            if (level != null && !level.isClientSide) MachineMenu.process(this);
            if (level != null && !level.isClientSide && getBlockState().is(SMELTER.get())) tick(level, worldPosition, this);
        }
        static void tick(Level level, BlockPos pos, Data data) {
            if (++data.ticks < 20) return;
            data.ticks = 0;
            boolean blowing = false;
            for (var direction : net.minecraft.core.Direction.values()) {
                BlockPos neighbor = pos.relative(direction);
                if (level.getBlockState(neighbor).is(BELLOWS.get()) && level.getBlockEntity(neighbor) instanceof Data bellows && bellows.getSpeed() != 0) {
                    blowing = true;
                    break;
                }
            }
            if (data.burnSeconds == 0 && data.fuel > 0 && blowing) { data.fuel--; data.burnSeconds = 30; }
            if (data.burnSeconds > 0) {
                data.burnSeconds--;
                data.temperature = blowing ? Math.min(160, data.temperature + 5) : Math.max(0, data.temperature - 2);
            } else {
                data.temperature = Math.max(0, data.temperature - 2);
            }
            data.setChanged();
        }
        @Override protected void write(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
            super.write(tag, registries, clientPacket);
            tag.put("Inventory", inventory.serializeNBT(registries));
            tag.putInt("Water", water); tag.putInt("Metal", metal); tag.putInt("Fuel", fuel);
            tag.putBoolean("Template", template); tag.putBoolean("Alloy", alloy);
            tag.putInt("Temperature", temperature); tag.putInt("BurnSeconds", burnSeconds);
        }
        @Override protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
            super.read(tag, registries, clientPacket);
            if (tag.contains("Inventory")) inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
            water = Math.clamp(tag.getInt("Water"), 0, 4000); metal = Math.clamp(tag.getInt("Metal"), 0, 2000);
            fuel = Math.clamp(tag.getInt("Fuel"), 0, 64); template = tag.getBoolean("Template"); alloy = tag.getBoolean("Alloy");
            if (template && inventory.getStackInSlot(1).isEmpty()) { inventory.setStackInSlot(1, new ItemStack(TEMPLATE.get())); template = false; }
            temperature = Math.clamp(tag.getInt("Temperature"), 0, 160); burnSeconds = Math.clamp(tag.getInt("BurnSeconds"), 0, 30);
        }
    }
}
