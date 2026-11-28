package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class OilLensFeature extends Feature<OreConfiguration> {
    OilLensFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@javax.annotation.Nonnull FeaturePlaceContext<OreConfiguration> context) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean placed = false;
        for (int y = -1; y <= 1; y++) {
            int radius = y == 0 ? 4 : 2;
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + z * z > radius * radius) {
                        continue;
                    }
                    pos.setWithOffset(context.origin(), x, y, z);
                    if (!context.level().ensureCanWrite(pos)) {
                        continue;
                    }
                    var existing = context.level().getBlockState(pos);
                    for (var target : context.config().targetStates) {
                        if (target.target.test(existing, context.random())) {
                            placed |= context.level().setBlock(pos, target.state, Block.UPDATE_CLIENTS);
                            break;
                        }
                    }
                }
            }
        }
        return placed;
    }
}
