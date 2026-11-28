package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.tags.BlockTags;

final class GoldQuartzVeinFeature extends Feature<OreConfiguration> {
    GoldQuartzVeinFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        var quartz = new OreConfiguration(java.util.List.of(
                OreConfiguration.target(new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES),
                        Blocks.QUARTZ_BLOCK.defaultBlockState()),
                OreConfiguration.target(new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES),
                        Blocks.QUARTZ_BLOCK.defaultBlockState())), 16);
        var existingQuartz = new java.util.HashSet<net.minecraft.core.BlockPos>();
        for (var pos : net.minecraft.core.BlockPos.betweenClosed(context.origin().offset(-8, -8, -8),
                context.origin().offset(8, 8, 8))) {
            if (context.level().ensureCanWrite(pos) && context.level().getBlockState(pos).is(Blocks.QUARTZ_BLOCK)) {
                existingQuartz.add(pos.immutable());
            }
        }
        boolean placed = Feature.ORE.place(quartz, context.level(), context.chunkGenerator(),
                context.random(), context.origin());
        if (!placed) return false;
        var candidates = new java.util.ArrayList<net.minecraft.core.BlockPos>();
        for (var pos : net.minecraft.core.BlockPos.betweenClosed(context.origin().offset(-8, -8, -8),
                context.origin().offset(8, 8, 8))) {
            if (context.level().ensureCanWrite(pos) && !existingQuartz.contains(pos)
                    && context.level().getBlockState(pos).is(Blocks.QUARTZ_BLOCK)) {
                candidates.add(pos.immutable());
            }
        }
        int count = Math.min(context.config().size, candidates.size());
        for (int i = 0; i < count; i++) {
            var pos = candidates.remove(context.random().nextInt(candidates.size()));
            context.level().setBlock(pos, context.config().targetStates.getFirst().state, 2);
        }
        return true;
    }
}
