package dev.newindustrial;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

final class HostDepositFeature extends Feature<OreConfiguration> {
    HostDepositFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        var targets = context.config().targetStates;
        if (targets.isEmpty()) {
            return false;
        }
        var ore = targets.getFirst().state;
        String oreName = BuiltInRegistries.BLOCK.getKey(ore.getBlock()).getPath();
        Block host = switch (oreName) {
            case "pentlandite_ore", "chromite_ore" -> ModOres.ULTRAMAFIC_ROCK.get();
            case "spodumene_ore", "monazite_ore", "beryl_ore" -> ModOres.PEGMATITE.get();
            case "corundum_ore", "graphite_ore" -> ModOres.METAMORPHIC_ROCK.get();
            default -> ModOres.SEDIMENTARY_ROCK.get();
        };
        int radius = Math.max(2, Math.min(5, context.config().size / 2));
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        boolean placed = false;
        for (int y = -2; y <= 2; y++) {
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    double distance = (double) (x * x + z * z) / (radius * radius) + y * y / 9.0;
                    if (distance > 1 || (distance > 0.65 && context.random().nextFloat() < 0.4F)) {
                        continue;
                    }
                    pos.setWithOffset(context.origin(), x, y, z);
                    if (!context.level().ensureCanWrite(pos)) {
                        continue;
                    }
                    var existing = context.level().getBlockState(pos);
                    net.minecraft.world.level.block.state.BlockState matchedOre = null;
                    for (var target : targets) {
                        if (target.target.test(existing, context.random())) {
                            matchedOre = target.state;
                            break;
                        }
                    }
                    if (matchedOre == null) {
                        continue;
                    }
                    var result = context.random().nextFloat() < 0.16F ? matchedOre : host.defaultBlockState();
                    if (oreName.equals("pentlandite_ore") && pos.getY() >= -48 && pos.getY() <= 0
                            && context.random().nextFloat() < 0.025F) {
                        result = BuiltInRegistries.BLOCK.get(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath(
                                NewIndustrial.MOD_ID, matchedOre.getBlock() == ore.getBlock() ? "cobaltite_ore" : "deepslate_cobaltite_ore")).defaultBlockState();
                    }
                    placed |= context.level().setBlock(pos, result, Block.UPDATE_CLIENTS);
                }
            }
        }
        return placed;
    }
}
