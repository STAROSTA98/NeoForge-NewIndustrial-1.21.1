package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class NearLavaOreFeature extends Feature<OreConfiguration> {
    private static final int LAVA_SEARCH_RADIUS = 6;

    NearLavaOreFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        BlockPos origin = context.origin();
        for (BlockPos position : BlockPos.betweenClosed(
                origin.offset(-LAVA_SEARCH_RADIUS, -LAVA_SEARCH_RADIUS, -LAVA_SEARCH_RADIUS),
                origin.offset(LAVA_SEARCH_RADIUS, LAVA_SEARCH_RADIUS, LAVA_SEARCH_RADIUS))) {
            if (!context.level().ensureCanWrite(position)) {
                continue;
            }
            if (context.level().getFluidState(position).is(FluidTags.LAVA)) {
                return Feature.ORE.place(context.config(), context.level(), context.chunkGenerator(),
                        context.random(), origin);
            }
        }
        return false;
    }
}
