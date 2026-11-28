package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class DiamondPipeFeature extends Feature<OreConfiguration> {
    private static final int HALF_HEIGHT = 7;

    DiamondPipeFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(@javax.annotation.Nonnull FeaturePlaceContext<OreConfiguration> context) {
        BlockPos.MutableBlockPos position = new BlockPos.MutableBlockPos();
        boolean placed = false;
        for (int y = -HALF_HEIGHT; y <= HALF_HEIGHT; y++) {
            int radius = 1 + (y + HALF_HEIGHT) / 5;
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x * x + z * z > radius * radius) {
                        continue;
                    }
                    position.setWithOffset(context.origin(), x, y, z);
                    if (!context.level().ensureCanWrite(position)) {
                        continue;
                    }
                    var existing = context.level().getBlockState(position);
                    for (var target : context.config().targetStates) {
                        if (target.target.test(existing, context.random())) {
                            var result = context.random().nextFloat() < 0.12F
                                    ? target.state : ModOres.KIMBERLITE.get().defaultBlockState();
                            placed |= context.level().setBlock(position, result, Block.UPDATE_CLIENTS);
                            break;
                        }
                    }
                }
            }
        }
        return placed;
    }
}
