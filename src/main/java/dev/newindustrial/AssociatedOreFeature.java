package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class AssociatedOreFeature extends Feature<OreConfiguration> {
    AssociatedOreFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        boolean placed = Feature.ORE.place(context.config(), context.level(), context.chunkGenerator(),
                context.random(), context.origin());
        if (!placed || context.config().targetStates.isEmpty()) {
            return placed;
        }
        String primary = BuiltInRegistries.BLOCK.getKey(context.config().targetStates.getFirst().state.getBlock()).getPath();
        String secondary = switch (primary) {
            case "galena_ore" -> context.random().nextBoolean() ? "acanthite_ore" : "barite_ore";
            case "chalcopyrite_ore" -> "cobaltite_ore";
            default -> "";
        };
        if (secondary.isEmpty() || context.random().nextFloat() >= 0.3F) {
            return placed;
        }
        var candidates = new java.util.ArrayList<BlockPos>();
        for (var position : BlockPos.betweenClosed(context.origin().offset(-10, -7, -10),
                context.origin().offset(10, 7, 10))) {
            if (!context.level().ensureCanWrite(position)) {
                continue;
            }
            int y = position.getY();
            if ((secondary.equals("cobaltite_ore") && (y < -48 || y > 0))
                    || (!secondary.equals("cobaltite_ore") && (y < -16 || y > 48))) {
                continue;
            }
            var state = context.level().getBlockState(position);
            if (context.config().targetStates.stream().noneMatch(target -> state.is(target.state.getBlock()))) {
                continue;
            }
            for (var direction : net.minecraft.core.Direction.values()) {
                var neighbor = position.relative(direction);
                if (context.level().ensureCanWrite(neighbor) && neighbor.getY() >= (secondary.equals("cobaltite_ore") ? -48 : -16)
                        && neighbor.getY() <= (secondary.equals("cobaltite_ore") ? 0 : 48)) {
                    candidates.add(neighbor.immutable());
                }
            }
        }
        while (!candidates.isEmpty()) {
            var position = candidates.remove(context.random().nextInt(candidates.size()));
            var existing = context.level().getBlockState(position);
            for (int i = 0; i < context.config().targetStates.size(); i++) {
                var target = context.config().targetStates.get(i);
                if (target.target.test(existing, context.random())) {
                    String id = i == 0 ? secondary : "deepslate_" + secondary;
                    Block ore = BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(NewIndustrial.MOD_ID, id));
                    context.level().setBlock(position, ore.defaultBlockState(), Block.UPDATE_CLIENTS);
                    return true;
                }
            }
        }
        return placed;
    }
}
