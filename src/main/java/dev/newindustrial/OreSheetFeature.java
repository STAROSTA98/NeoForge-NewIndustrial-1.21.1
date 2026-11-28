package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class OreSheetFeature extends Feature<OreConfiguration> {
    OreSheetFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        int radius = Math.max(1, context.config().size);
        int minorRadius = Math.max(1, radius / 2);
        boolean longAlongX = context.random().nextBoolean();
        var position = new BlockPos.MutableBlockPos();
        boolean placed = false;

        for (int along = -radius; along <= radius; along++) {
            for (int across = -minorRadius; across <= minorRadius; across++) {
                double distance = Math.pow((double) along / radius, 2)
                        + Math.pow((double) across / minorRadius, 2);
                if (distance > 1.0 || (distance > 0.5 && context.random().nextFloat() < 0.35F)) {
                    continue;
                }

                int x = longAlongX ? along : across;
                int z = longAlongX ? across : along;
                position.setWithOffset(context.origin(), x, 0, z);
                if (!context.level().ensureCanWrite(position)) {
                    continue;
                }

                var existing = context.level().getBlockState(position);
                for (var target : context.config().targetStates) {
                    if (target.target.test(existing, context.random())) {
                        placed |= context.level().setBlock(position, target.state, Block.UPDATE_CLIENTS);
                        break;
                    }
                }
            }
        }
        return placed;
    }
}
