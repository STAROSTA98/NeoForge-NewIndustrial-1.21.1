package dev.newindustrial.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NoiseBasedChunkGenerator.class)
@SuppressWarnings({"unused", "deprecation"})
abstract class NoiseGeneratorMixin {
    @Redirect(method = "createNoiseChunk", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Holder;value()Ljava/lang/Object;"))
    private Object newindustrial$removeVanillaVeins(Holder<NoiseGeneratorSettings> holder) {
        NoiseGeneratorSettings settings = holder.value();
        if (!holder.is(NoiseGeneratorSettings.OVERWORLD) && !holder.is(NoiseGeneratorSettings.LARGE_BIOMES)
                && !holder.is(NoiseGeneratorSettings.AMPLIFIED)) {
            return settings;
        }
        return new NoiseGeneratorSettings(settings.noiseSettings(), settings.defaultBlock(), settings.defaultFluid(),
                settings.noiseRouter(), settings.surfaceRule(), settings.spawnTarget(), settings.seaLevel(),
                settings.disableMobGeneration(), settings.aquifersEnabled(), false, settings.useLegacyRandomSource());
    }
}
