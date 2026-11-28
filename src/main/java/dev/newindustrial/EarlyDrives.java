package dev.newindustrial;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.registries.*;

@javax.annotation.ParametersAreNonnullByDefault
@net.minecraft.MethodsReturnNonnullByDefault
final class EarlyDrives {
    static final DeferredBlock<Drive> CRANK = TestMachines.BLOCKS.register("early_crank", Drive::new);
    static final DeferredBlock<Drive> WHEEL = TestMachines.BLOCKS.register("early_water_wheel", Drive::new);
    @SuppressWarnings("DataFlowIssue") // No data fixer is registered for this block entity.
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DriveData>> TYPE = TestMachines.ENTITIES.register("early_drive",
            () -> BlockEntityType.Builder.of(DriveData::new, CRANK.get(), WHEEL.get()).build(null));
    static void register() {
        TestMachines.ITEMS.registerSimpleBlockItem(CRANK);
        TestMachines.ITEMS.registerSimpleBlockItem(WHEEL);
    }
    static class Drive extends com.simibubi.create.content.kinetics.base.KineticBlock implements com.simibubi.create.foundation.block.IBE<DriveData> {
        Drive() { super(net.minecraft.world.level.block.state.BlockBehaviour.Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.OAK_PLANKS)); }
        @Override public Class<DriveData> getBlockEntityClass() { return DriveData.class; }
        @Override public BlockEntityType<? extends DriveData> getBlockEntityType() { return TYPE.get(); }
        @Override public net.minecraft.core.Direction.Axis getRotationAxis(BlockState state) { return net.minecraft.core.Direction.Axis.X; }
        @Override public boolean hasShaftTowards(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState state, net.minecraft.core.Direction face) { return face.getAxis() == net.minecraft.core.Direction.Axis.X; }
        @Override protected ItemInteractionResult useItemOn(ItemStack held, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
            activate(state, level, pos, player);
            return ItemInteractionResult.SUCCESS;
        }
        @Override protected net.minecraft.world.InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
            activate(state, level, pos, player);
            return net.minecraft.world.InteractionResult.SUCCESS;
        }
        private void activate(BlockState state, Level level, BlockPos pos, Player player) {
            if (!level.isClientSide && state.is(CRANK.get()) && level.getBlockEntity(pos) instanceof DriveData data) {
                data.manualTicks = 100;
                data.updateGeneratedRotation();
                data.sendData();
                player.displayClientMessage(net.minecraft.network.chat.Component.literal("Рукоять: 16 RPM на 5 секунд"), true);
            }
        }
    }
    static class DriveData extends com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity {
        int manualTicks;
        DriveData(BlockPos pos, BlockState state) { super(TYPE.get(), pos, state); }
        @Override public float calculateStressApplied() { return 0; }
        @Override protected void write(net.minecraft.nbt.CompoundTag tag, net.minecraft.core.HolderLookup.Provider registries, boolean clientPacket) {
            super.write(tag, registries, clientPacket);
            if (clientPacket) tag.putInt("ManualTicks", manualTicks);
        }
        @Override protected void read(net.minecraft.nbt.CompoundTag tag, net.minecraft.core.HolderLookup.Provider registries, boolean clientPacket) {
            super.read(tag, registries, clientPacket);
            if (clientPacket) manualTicks = tag.getInt("ManualTicks");
        }
        @Override public float calculateAddedStressCapacity() { return 4096; }
        @Override public float getGeneratedSpeed() {
            if (getBlockState().is(CRANK.get())) return manualTicks > 0 ? 16 : 0;
            if (level == null) return 0;
            for (var direction : net.minecraft.core.Direction.values()) {
                if (direction.getAxis() == net.minecraft.core.Direction.Axis.X) continue;
                var fluid = level.getFluidState(worldPosition.relative(direction));
                if (fluid.is(net.minecraft.tags.FluidTags.WATER) && !fluid.isSource()) return 8;
            }
            return 0;
        }
        @Override public void tick() {
            super.tick();
            if (level == null || level.isClientSide) return;
            if (manualTicks > 0 && --manualTicks == 0) { updateGeneratedRotation(); sendData(); }
            if (getBlockState().is(WHEEL.get()) && level.getGameTime() % 20 == 0) updateGeneratedRotation();
        }
    }
}
