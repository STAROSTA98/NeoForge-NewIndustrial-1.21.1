package dev.newindustrial;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = NewIndustrial.MOD_ID, value = Dist.CLIENT)
final class ClientExtensions {
    @SubscribeEvent
    static void screens(net.neoforged.neoforge.client.event.RegisterMenuScreensEvent event) {
        event.register(MachineMenu.TYPE.get(), MachineScreen::new);
    }
    @SubscribeEvent
    static void register(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            @javax.annotation.Nonnull
            public ResourceLocation getStillTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_still");
            }

            @Override
            @javax.annotation.Nonnull
            public ResourceLocation getFlowingTexture() {
                return ResourceLocation.withDefaultNamespace("block/water_flow");
            }

            @Override
            public int getTintColor() {
                return 0xFF282016;
            }
        }, ModOil.TYPE);
    }
}
