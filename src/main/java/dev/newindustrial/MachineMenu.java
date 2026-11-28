package dev.newindustrial;

import net.minecraft.world.inventory.*;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.*;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.items.SlotItemHandler;

@SuppressWarnings("resource") // The player owns the level; menus must not close it.
@javax.annotation.ParametersAreNonnullByDefault
@net.minecraft.MethodsReturnNonnullByDefault
final class MachineMenu extends AbstractContainerMenu {
    static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, NewIndustrial.MOD_ID);
    static final DeferredHolder<MenuType<?>, MenuType<MachineMenu>> TYPE = MENUS.register("machine", () -> IMenuTypeExtension.create(
            (id, inv, buf) -> new MachineMenu(id, inv, (TestMachines.Data) inv.player.level().getBlockEntity(buf.readBlockPos()))));
    final TestMachines.Data machine;
    final ContainerData status;
    MachineMenu(int id, Inventory player, TestMachines.Data machine) {
        super(TYPE.get(), id);
        this.machine = machine;
        status = new ContainerData() {
            public int get(int i) { return switch (i) { case 0 -> machine.water; case 1 -> machine.metal; case 2 -> machine.temperature; case 3 -> machine.fuel; case 4 -> (int) machine.getSpeed(); case 5 -> machine.burnSeconds; default -> machine.alloy ? 1 : 0; }; }
            public void set(int i, int value) { }
            public int getCount() { return 7; }
        };
        // Client values are populated by the server's menu data packets.
        if (player.player.level().isClientSide) statusClient = new SimpleContainerData(7);
        for (int i = 0; i < 3; i++) addSlot(new SlotItemHandler(machine.inventory, i, 26, 26 + i * 24));
        for (int i = 3; i < 5; i++) addSlot(new SlotItemHandler(machine.inventory, i, 134, 38 + (i - 3) * 26) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });
        for (int row = 0; row < 3; row++) for (int col = 0; col < 9; col++) addSlot(new Slot(player, col + row * 9 + 9, 8 + col * 18, 146 + row * 18));
        for (int col = 0; col < 9; col++) addSlot(new Slot(player, col, 8 + col * 18, 204));
        addDataSlots(statusClient != null ? statusClient : status);
    }
    ContainerData statusClient;
    int value(int i) { return (statusClient != null ? statusClient : status).get(i); }
    @Override public boolean stillValid(Player player) { return !machine.isRemoved() && player.distanceToSqr(machine.getBlockPos().getCenter()) <= 64; }
    @Override public ItemStack quickMoveStack(Player player, int index) {
        var slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        var stack = slot.getItem(); var original = stack.copy();
        if (index < 5 ? !moveItemStackTo(stack, 5, slots.size(), true) : !moveItemStackTo(stack, 0, 3, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
    static boolean output(TestMachines.Data d, Item item, int count, int slot) {
        var result = new ItemStack(item, count);
        if (!d.inventory.insertItem(slot, result, true).isEmpty()) return false;
        d.inventory.insertItem(slot, result, false); return true;
    }
    static void process(TestMachines.Data d) {
        var in = d.inventory.getStackInSlot(0); var aux = d.inventory.getStackInSlot(1); var form = d.inventory.getStackInSlot(2);
        Block block = d.getBlockState().getBlock(); boolean running = d.getSpeed() != 0;
        if (block == TestMachines.WASHER.get()) {
            if ((aux.is(Items.WATER_BUCKET) || aux.is(TestMachines.WATER_WOODEN_BUCKET.get())) && d.water <= 3000
                    && output(d, aux.is(Items.WATER_BUCKET) ? Items.BUCKET : TestMachines.WOODEN_BUCKET.get(), 1, 4)) { aux.shrink(1); d.water += 1000; }
            if (running && d.water >= 10 && (in.is(TestMachines.rawIron()) || in.is(TestMachines.CRUSHED.get()))
                    && output(d, TestMachines.CONCENTRATE.get(), in.is(TestMachines.CRUSHED.get()) ? 2 : 1, 3)) { in.shrink(1); d.water -= 10; }
        } else if (block == TestMachines.CUTTER.get() && running && in.is(Items.STONE)) {
            if (output(d, TestMachines.TEMPLATE.get(), 1, 3)) in.shrink(1);
        } else if (block == TestMachines.PRESS.get() && in.is(Items.SAND) && aux.is(TestMachines.TEMPLATE.get())) {
            if (output(d, TestMachines.MOLD.get(), 1, 3)) in.shrink(1);
        } else if (block == TestMachines.CRUSHER.get() && running) {
            if (in.is(Items.ANDESITE) && output(d, TestMachines.ANDESITE.get(), 1, 3)) in.shrink(1);
            else if (in.is(TestMachines.rawIron()) && output(d, TestMachines.CRUSHED.get(), 1, 3)) in.shrink(1);
        } else if (block == TestMachines.SMELTER.get()) {
            if ((aux.is(Items.COAL) || aux.is(Items.CHARCOAL)) && d.fuel < 64) { aux.shrink(1); d.fuel++; }
            if (d.temperature >= 100) {
                if (in.is(TestMachines.CONCENTRATE.get()) && !d.alloy && d.metal <= 1910) { in.shrink(1); d.metal += 90; }
                else if (in.is(TestMachines.ANDESITE.get()) && d.metal == 180 && !d.alloy && output(d, TestMachines.SLAG.get(), 1, 4)) { in.shrink(1); d.alloy = true; }
                if (form.is(TestMachines.FIRED.get()) && d.metal >= 90) {
                    Item result = d.alloy ? net.minecraft.core.registries.BuiltInRegistries.ITEM.get(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("create", "andesite_alloy")) : Items.IRON_INGOT;
                    if (result != Items.AIR && output(d, result, 1, 3)) { d.metal -= 90; if (d.metal == 0) d.alloy = false; }
                }
            }
        }
        d.setChanged();
    }
}
