package dev.newindustrial;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

final class ModOres {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NewIndustrial.MOD_ID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NewIndustrial.MOD_ID);

    static final DeferredBlock<Block> HEMATITE_ORE = ore("hematite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_HEMATITE_ORE =
            ore("deepslate_hematite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> CHALCOPYRITE_ORE = ore("chalcopyrite_ore", Blocks.COPPER_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_CHALCOPYRITE_ORE =
            ore("deepslate_chalcopyrite_ore", Blocks.DEEPSLATE_COPPER_ORE);
    private static final DeferredBlock<Block> CASSITERITE_ORE = ore("cassiterite_ore", Blocks.GRANITE);

    private static final DeferredItem<Item> RAW_HEMATITE = raw("raw_hematite");
    private static final DeferredItem<Item> RAW_CHALCOPYRITE = raw("raw_chalcopyrite");
    private static final DeferredItem<Item> RAW_CASSITERITE = raw("raw_cassiterite");
    private static final DeferredBlock<Block> GALENA_ORE = ore("galena_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_GALENA = raw("raw_galena");
    private static final DeferredBlock<Block> DEEPSLATE_GALENA_ORE =
            ore("deepslate_galena_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> SPHALERITE_ORE = ore("sphalerite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_SPHALERITE = raw("raw_sphalerite");
    private static final DeferredBlock<Block> DEEPSLATE_SPHALERITE_ORE =
            ore("deepslate_sphalerite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> BAUXITE_ORE = ore("bauxite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_BAUXITE = raw("raw_bauxite");
    private static final DeferredBlock<Block> ACANTHITE_ORE = ore("acanthite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_ACANTHITE = raw("raw_acanthite");
    private static final DeferredBlock<Block> DEEPSLATE_ACANTHITE_ORE =
            ore("deepslate_acanthite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> NATIVE_GOLD_ORE = ore("native_gold_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_NATIVE_GOLD = raw("raw_native_gold");
    private static final DeferredBlock<Block> PENTLANDITE_ORE = ore("pentlandite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_PENTLANDITE = raw("raw_pentlandite");
    private static final DeferredBlock<Block> DEEPSLATE_PENTLANDITE_ORE =
            ore("deepslate_pentlandite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> ILMENITE_ORE = ore("ilmenite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_ILMENITE = raw("raw_ilmenite");
    private static final DeferredBlock<Block> DEEPSLATE_ILMENITE_ORE =
            ore("deepslate_ilmenite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> WOLFRAMITE_ORE = ore("wolframite_ore", Blocks.GRANITE);
    private static final DeferredItem<Item> RAW_WOLFRAMITE = raw("raw_wolframite");
    private static final DeferredBlock<Block> CHROMITE_ORE = ore("chromite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_CHROMITE = raw("raw_chromite");
    private static final DeferredBlock<Block> DEEPSLATE_CHROMITE_ORE =
            ore("deepslate_chromite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredBlock<Block> COBALTITE_ORE = ore("cobaltite_ore", Blocks.IRON_ORE);
    private static final DeferredItem<Item> RAW_COBALTITE = raw("raw_cobaltite");
    private static final DeferredBlock<Block> PYROLUSITE_ORE = ore("pyrolusite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_PYROLUSITE_ORE = ore("deepslate_pyrolusite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_PYROLUSITE = raw("raw_pyrolusite");
    private static final DeferredBlock<Block> MOLYBDENITE_ORE = ore("molybdenite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_MOLYBDENITE_ORE = ore("deepslate_molybdenite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_MOLYBDENITE = raw("raw_molybdenite");
    private static final DeferredBlock<Block> VANADINITE_ORE = ore("vanadinite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_VANADINITE_ORE = ore("deepslate_vanadinite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_VANADINITE = raw("raw_vanadinite");
    private static final DeferredBlock<Block> STIBNITE_ORE = ore("stibnite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_STIBNITE_ORE = ore("deepslate_stibnite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_STIBNITE = raw("raw_stibnite");
    private static final DeferredBlock<Block> CINNABAR_ORE = ore("cinnabar_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_CINNABAR_ORE = ore("deepslate_cinnabar_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_CINNABAR = raw("raw_cinnabar");
    private static final DeferredBlock<Block> SPODUMENE_ORE = ore("spodumene_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_SPODUMENE_ORE = ore("deepslate_spodumene_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_SPODUMENE = raw("raw_spodumene");
    private static final DeferredBlock<Block> URANINITE_ORE = ore("uraninite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_URANINITE_ORE = ore("deepslate_uraninite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_URANINITE = raw("raw_uraninite");
    private static final DeferredBlock<Block> MONAZITE_ORE = ore("monazite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_MONAZITE_ORE = ore("deepslate_monazite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_MONAZITE = raw("raw_monazite");
    private static final DeferredBlock<Block> COAL_ORE = ore("coal_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_COAL_ORE = ore("deepslate_coal_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_COAL = raw("raw_coal");
    private static final DeferredBlock<Block> QUARTZ_ORE = ore("quartz_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_QUARTZ_ORE = ore("deepslate_quartz_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_QUARTZ = raw("raw_quartz");
    static final DeferredBlock<Block> ULTRAMAFIC_ROCK = ore("ultramafic_rock", Blocks.STONE);
    static final DeferredBlock<Block> PEGMATITE = ore("pegmatite", Blocks.STONE);
    static final DeferredBlock<Block> METAMORPHIC_ROCK = ore("metamorphic_rock", Blocks.STONE);
    static final DeferredBlock<Block> SEDIMENTARY_ROCK = ore("sedimentary_rock", Blocks.STONE);
    static final DeferredBlock<Block> KIMBERLITE = ore("kimberlite", Blocks.STONE);
    private static final DeferredBlock<Block> SULFUR_ORE = ore("sulfur_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_SULFUR_ORE = ore("deepslate_sulfur_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_SULFUR = raw("raw_sulfur");
    private static final DeferredBlock<Block> NITER_ORE = ore("niter_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_NITER_ORE = ore("deepslate_niter_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_NITER = raw("raw_niter");
    private static final DeferredBlock<Block> APATITE_ORE = ore("apatite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_APATITE_ORE = ore("deepslate_apatite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_APATITE = raw("raw_apatite");
    private static final DeferredBlock<Block> GYPSUM_ORE = ore("gypsum_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_GYPSUM_ORE = ore("deepslate_gypsum_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_GYPSUM = raw("raw_gypsum");
    private static final DeferredBlock<Block> ORTHOCLASE_ORE = ore("orthoclase_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_ORTHOCLASE_ORE = ore("deepslate_orthoclase_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_ORTHOCLASE = raw("raw_orthoclase");
    private static final DeferredBlock<Block> FLUORITE_ORE = ore("fluorite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_FLUORITE_ORE = ore("deepslate_fluorite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_FLUORITE = raw("raw_fluorite");
    private static final DeferredBlock<Block> BARITE_ORE = ore("barite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_BARITE_ORE = ore("deepslate_barite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_BARITE = raw("raw_barite");
    private static final DeferredBlock<Block> GRAPHITE_ORE = ore("graphite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_GRAPHITE_ORE = ore("deepslate_graphite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_GRAPHITE = raw("raw_graphite");
    private static final DeferredBlock<Block> DIAMOND_ORE = ore("diamond_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_DIAMOND_ORE = ore("deepslate_diamond_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_DIAMOND = raw("raw_diamond");
    private static final DeferredBlock<Block> HALITE_ORE = ore("halite_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_HALITE_ORE = ore("deepslate_halite_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_HALITE = raw("raw_halite");
    private static final DeferredBlock<Block> CORUNDUM_ORE = ore("corundum_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_CORUNDUM_ORE = ore("deepslate_corundum_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_CORUNDUM = raw("raw_corundum");
    private static final DeferredBlock<Block> BERYL_ORE = ore("beryl_ore", Blocks.IRON_ORE);
    private static final DeferredBlock<Block> DEEPSLATE_BERYL_ORE = ore("deepslate_beryl_ore", Blocks.DEEPSLATE_IRON_ORE);
    private static final DeferredItem<Item> RAW_BERYL = raw("raw_beryl");
    private static final DeferredBlock<Block> DEEPSLATE_COBALTITE_ORE =
            ore("deepslate_cobaltite_ore", Blocks.DEEPSLATE_IRON_ORE);

    private ModOres() {
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }

    static void addCreativeItems(CreativeModeTab.Output output) {
        output.accept(HEMATITE_ORE.get());
        output.accept(DEEPSLATE_HEMATITE_ORE.get());
        output.accept(CHALCOPYRITE_ORE.get());
        output.accept(DEEPSLATE_CHALCOPYRITE_ORE.get());
        output.accept(CASSITERITE_ORE.get());
        output.accept(RAW_HEMATITE.get());
        output.accept(RAW_CHALCOPYRITE.get());
        output.accept(RAW_CASSITERITE.get());
        output.accept(GALENA_ORE.get());
        output.accept(RAW_GALENA.get());
        output.accept(DEEPSLATE_GALENA_ORE.get());
        output.accept(SPHALERITE_ORE.get());
        output.accept(RAW_SPHALERITE.get());
        output.accept(DEEPSLATE_SPHALERITE_ORE.get());
        output.accept(BAUXITE_ORE.get());
        output.accept(RAW_BAUXITE.get());
        output.accept(ACANTHITE_ORE.get());
        output.accept(RAW_ACANTHITE.get());
        output.accept(DEEPSLATE_ACANTHITE_ORE.get());
        output.accept(NATIVE_GOLD_ORE.get());
        output.accept(RAW_NATIVE_GOLD.get());
        output.accept(PENTLANDITE_ORE.get());
        output.accept(RAW_PENTLANDITE.get());
        output.accept(DEEPSLATE_PENTLANDITE_ORE.get());
        output.accept(ILMENITE_ORE.get());
        output.accept(RAW_ILMENITE.get());
        output.accept(DEEPSLATE_ILMENITE_ORE.get());
        output.accept(WOLFRAMITE_ORE.get());
        output.accept(RAW_WOLFRAMITE.get());
        output.accept(CHROMITE_ORE.get());
        output.accept(RAW_CHROMITE.get());
        output.accept(DEEPSLATE_CHROMITE_ORE.get());
        output.accept(COBALTITE_ORE.get());
        output.accept(RAW_COBALTITE.get());
        output.accept(PYROLUSITE_ORE.get());
        output.accept(DEEPSLATE_PYROLUSITE_ORE.get());
        output.accept(RAW_PYROLUSITE.get());
        output.accept(MOLYBDENITE_ORE.get());
        output.accept(DEEPSLATE_MOLYBDENITE_ORE.get());
        output.accept(RAW_MOLYBDENITE.get());
        output.accept(VANADINITE_ORE.get());
        output.accept(DEEPSLATE_VANADINITE_ORE.get());
        output.accept(RAW_VANADINITE.get());
        output.accept(STIBNITE_ORE.get());
        output.accept(DEEPSLATE_STIBNITE_ORE.get());
        output.accept(RAW_STIBNITE.get());
        output.accept(CINNABAR_ORE.get());
        output.accept(DEEPSLATE_CINNABAR_ORE.get());
        output.accept(RAW_CINNABAR.get());
        output.accept(SPODUMENE_ORE.get());
        output.accept(DEEPSLATE_SPODUMENE_ORE.get());
        output.accept(RAW_SPODUMENE.get());
        output.accept(URANINITE_ORE.get());
        output.accept(DEEPSLATE_URANINITE_ORE.get());
        output.accept(RAW_URANINITE.get());
        output.accept(MONAZITE_ORE.get());
        output.accept(DEEPSLATE_MONAZITE_ORE.get());
        output.accept(RAW_MONAZITE.get());
        output.accept(COAL_ORE.get());
        output.accept(DEEPSLATE_COAL_ORE.get());
        output.accept(RAW_COAL.get());
        output.accept(QUARTZ_ORE.get());
        output.accept(DEEPSLATE_QUARTZ_ORE.get());
        output.accept(RAW_QUARTZ.get());
        output.accept(ULTRAMAFIC_ROCK.get());
        output.accept(PEGMATITE.get());
        output.accept(METAMORPHIC_ROCK.get());
        output.accept(SEDIMENTARY_ROCK.get());
        output.accept(KIMBERLITE.get());
        output.accept(SULFUR_ORE.get());
        output.accept(DEEPSLATE_SULFUR_ORE.get());
        output.accept(RAW_SULFUR.get());
        output.accept(NITER_ORE.get());
        output.accept(DEEPSLATE_NITER_ORE.get());
        output.accept(RAW_NITER.get());
        output.accept(APATITE_ORE.get());
        output.accept(DEEPSLATE_APATITE_ORE.get());
        output.accept(RAW_APATITE.get());
        output.accept(GYPSUM_ORE.get());
        output.accept(DEEPSLATE_GYPSUM_ORE.get());
        output.accept(RAW_GYPSUM.get());
        output.accept(ORTHOCLASE_ORE.get());
        output.accept(DEEPSLATE_ORTHOCLASE_ORE.get());
        output.accept(RAW_ORTHOCLASE.get());
        output.accept(FLUORITE_ORE.get());
        output.accept(DEEPSLATE_FLUORITE_ORE.get());
        output.accept(RAW_FLUORITE.get());
        output.accept(BARITE_ORE.get());
        output.accept(DEEPSLATE_BARITE_ORE.get());
        output.accept(RAW_BARITE.get());
        output.accept(GRAPHITE_ORE.get());
        output.accept(DEEPSLATE_GRAPHITE_ORE.get());
        output.accept(RAW_GRAPHITE.get());
        output.accept(DIAMOND_ORE.get());
        output.accept(DEEPSLATE_DIAMOND_ORE.get());
        output.accept(RAW_DIAMOND.get());
        output.accept(HALITE_ORE.get());
        output.accept(DEEPSLATE_HALITE_ORE.get());
        output.accept(RAW_HALITE.get());
        output.accept(CORUNDUM_ORE.get());
        output.accept(DEEPSLATE_CORUNDUM_ORE.get());
        output.accept(RAW_CORUNDUM.get());
        output.accept(BERYL_ORE.get());
        output.accept(DEEPSLATE_BERYL_ORE.get());
        output.accept(RAW_BERYL.get());
        output.accept(DEEPSLATE_COBALTITE_ORE.get());
    }

    private static DeferredBlock<Block> ore(String name, Block host) {
        var block = BLOCKS.registerSimpleBlock(name, BlockBehaviour.Properties.ofFullCopy(host)
                .requiresCorrectToolForDrops());
        ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    private static DeferredItem<Item> raw(String name) {
        return ITEMS.registerSimpleItem(name, new Item.Properties());
    }
}
