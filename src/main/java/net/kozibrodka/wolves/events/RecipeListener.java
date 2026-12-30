package net.kozibrodka.wolves.events;

import net.glasslauncher.mods.alwaysmoreitems.recipe.multiblock.BlockPatternEntry;
import net.glasslauncher.mods.alwaysmoreitems.registry.multiblock.MultiBlockRecipeRegistry;
import net.kozibrodka.wolves.compat.nfc.NFCRecipes;
import net.kozibrodka.wolves.recipe.*;
import net.kozibrodka.wolves.utils.BetterThanWolves;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.minecraft.block.WoolBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.event.recipe.RecipeRegisterEvent;
import net.modificationstation.stationapi.api.mod.entrypoint.Entrypoint;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;
import net.modificationstation.stationapi.api.recipe.FuelRegistry;
import net.modificationstation.stationapi.api.recipe.SmeltingRegistry;
import net.modificationstation.stationapi.api.registry.BlockRegistry;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.util.Identifier;
import net.modificationstation.stationapi.api.util.Namespace;

import java.util.ArrayList;
import java.util.List;

public class RecipeListener {
    public static final String
            ALUMINIUM = "aluminium",
            BISMUTH = "bismuth",
            BORON = "boron",
            BRASS = "brass",
            BRONZE = "bronze",
            CHROME = "chrome",
            COBALT = "cobalt",
            COPPER = "copper",
            CUPRONICKEL = "cupronickel",
            LEAD = "lead",
            MAGNET = "magnet",
            NICKEL = "nickel",
            OSMIUM = "osmium",
            PLATINUM = "platinum",
            SILICON = "silicon",
            SILVER = "silver",
            STEEL = "steel",
            TIN = "tin",
            TITANIUM = "titanium",
            TUNGSTEN = "tungsten",
            URANIUM = "uranium",
            ZINC = "zinc",
            EMERALD = "emerald",
            ONYX = "onyx",
            RUBY = "ruby",
            SAPPHIRE = "sapphire",
            DIAMOND = "diamond",
            IRON = "iron",
            GOLD = "gold",
            REDSTONE = "redstone";

    @Entrypoint.Namespace
    public static Namespace NAMESPACE;
    private static boolean addedRecipes = false;

    @EventListener
    public void registerRecipes(RecipeRegisterEvent event) {
        addAllModRecipes(event);
    }

    public static void addAllModRecipes(RecipeRegisterEvent event) {
        if (addedRecipes) {
            return;
        }
        addedRecipes = true;
        addBlockRecipes();
        addItemRecipes();
        addAlternateVanillaRecipes();
        addShapedAnvilRecipes();
        addDyeRecipes();
        addShapelessCraftingRecipes();
        addConversionRecipes();
        addShapelessAnvilRecipes();
        addCauldronRecipes();
        addMillingRecipes();
        addHopperRecipes();
        addSawingRecipes();
        addTurntableRecipes();
        if (BetterThanWolves.isAmiPresent) {
            addMultiblockRecipes();
        }
        if (BetterThanWolves.isNewFrontierCraftPresent) {
            NFCRecipes.addAllRecipes();
        }
        addCrucibleRecipes();
        addDebugRecipes();
        addFurnaceFuel();
    }

    public static void addAnvilRecipe(ItemStack output, Object[] inputs) {
        AnvilCraftingManager.getInstance().addRecipe(output, inputs);
    }

    public static void addShapelessAnvilRecipe(ItemStack output, Object[] inputs) {
        AnvilCraftingManager.getInstance().addShapelessRecipe(output, inputs);
    }

    public static void addCauldronRecipe(ItemStack output, ItemStack[] inputs) {
        CauldronCraftingManager.getInstance().addRecipe(output, inputs);
    }

    public static void addStokedCauldronRecipe(ItemStack output, ItemStack[] inputs) {
        StokedCauldronCraftingManager.getInstance().addRecipe(output, inputs);
    }

    public static void addCrucibleRecipe(ItemStack output, ItemStack[] inputs) {
        CrucibleCraftingManager.getInstance().addRecipe(output, inputs);
    }

    private static void addBlockRecipes() {
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.anvil, 1), "###", " # ", "###", '#', ItemListener.steel);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.lightBulbOff, 1), " # ", "#X#", " Y ", '#', getGlassTagKey(), 'X', Item.GLOWSTONE_DUST, 'Y', getDustTagKey(REDSTONE));
        if (!BetterThanWolves.isHarderThanWolvesPresent) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.hibachi), "XXX", "#Z#", "#Y#", '#', getStoneTagKey(), 'X', ItemListener.concentratedHellfire, 'Y', getDustTagKey(REDSTONE), 'Z',
                    Item.GLOWSTONE_DUST);
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.saw), "YYY", "XZX", "#X#", '#', getPlanksTagKey(), 'X', ItemListener.gear, 'Y', getIngotTagKey(IRON), 'Z',
                ItemListener.belt);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.platform), "#X#", " # ", "#X#", '#', getPlanksTagKey(), 'X', ItemListener.wicker);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.platform), "X#X", " X ", "X#X", '#', ItemListener.wicker, 'X', BlockListener.moulding);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.pulley), "#Y#", "XZX", "#Y#", '#', getPlanksTagKey(), 'X', ItemListener.gear, 'Y', getIngotTagKey(IRON), 'Z',
                getDustTagKey(REDSTONE));
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.pressurePlateObsidian, 1), "##", '#', getObsidianTagKey());
        if (!BetterThanWolves.isHarderThanWolvesPresent) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.blockDispenser), "###", "# #", "YXY", '#', Block.MOSSY_COBBLESTONE, 'X', getDustTagKey(REDSTONE), 'Y', getStoneTagKey());
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.cauldron), "#Y#", "#X#", "###", '#', getIngotTagKey(IRON), 'X', Item.BONE, 'Y', Item.WATER_BUCKET);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.detectorRailWood, 6), "X X", "X#X", "XRX", 'X', getIngotTagKey(IRON), 'R', getDustTagKey(REDSTONE), '#', Block.WOODEN_PRESSURE_PLATE);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.detectorRailObsidian, 6), "X X", "X#X", "XRX", 'X', getIngotTagKey(IRON), 'R', getDustTagKey(REDSTONE), '#', BlockListener.pressurePlateObsidian);
        if (!BetterThanWolves.isHarderThanWolvesPresent) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.detectorBlock), "X#X", "###", "ZYZ", '#', getCobblestoneTagKey(), 'X', new ItemStack(Item.DYE, 1, 4), 'Y', getDustTagKey(REDSTONE), 'Z',
                    getStoneTagKey());
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.handCrank), "  Y", " Y ", "#X#", '#', getCobblestoneTagKey(), 'X', ItemListener.gear, 'Y', getStickTagKey());
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.millStone), "YYY", "YYY", "YXY", 'X', ItemListener.gear, 'Y', getStoneTagKey());
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.axleBlock), "#", "X", "#", '#', getPlanksTagKey(), 'X', ItemListener.ropeItem);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.axleBlock), "#", "X", "#", '#', BlockListener.moulding, 'X', ItemListener.ropeItem);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.gearBox), "#X#", "XYX", "#X#", '#', getPlanksTagKey(), 'X', ItemListener.gear, 'Y', getDustTagKey(REDSTONE));
        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.hopper), "# #", "XYX", " Z ", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', ItemListener.gear, 'Y', Block.STONE_PRESSURE_PLATE, 'Z',
                    BlockListener.corner);
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.gearBox), "#X#", "XYX", "#X#", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', ItemListener.gear, 'Y', getDustTagKey(REDSTONE));
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.turntable), "###", "ZXZ", "ZYZ", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', getDustTagKey(REDSTONE), 'Y', ItemListener.gear, 'Z',
                    getStoneTagKey());
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.bellows), "###", "XXX", "YZY", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', ItemListener.tannedLeather, 'Y', ItemListener.gear, 'Z',
                    ItemListener.belt);
        }else{
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.hopper), "# #", "XYX", " Z ", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', ItemListener.gear, 'Y', Block.STONE_PRESSURE_PLATE, 'Z',
                    BlockListener.corner);
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.gearBox), "#X#", "XYX", "#X#", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', ItemListener.gear, 'Y', getDustTagKey(REDSTONE));
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.turntable), "###", "ZXZ", "ZYZ", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', getDustTagKey(REDSTONE), 'Y', ItemListener.gear, 'Z',
                    getStoneTagKey());
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.bellows), "###", "XXX", "YZY", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', ItemListener.tannedLeather, 'Y', ItemListener.gear, 'Z',
                    ItemListener.belt);
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.planter, 1, 1), "Y", "X", "#", '#', new ItemStack(BlockListener.planter, 1, 0), 'X', Item.WATER_BUCKET, 'Y', Block.DIRT);
        if (ConfigListener.wolvesGlass.content.machine_blocks) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.conveyor, 1), "BBB", "PGP", "PPP", 'B', ItemListener.belt, 'P', getPlanksTagKey(), 'G', BlockListener.gearBox);
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.conveyorExtender, 1), "BBB", "PGP", "PPP", 'B', ItemListener.belt, 'P', getPlanksTagKey(), 'G', ItemListener.gear);
        }
        if (ConfigListener.wolvesGlass.content.cosmetic_blocks) {
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.blockOfWicker, 1), "XX", "XX", 'X', ItemListener.wicker);
            CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.blockOfGrates, 1), "XX", "XX", 'X', ItemListener.grate);
        }
    }

    private static void addItemRecipes() {
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.bucketCement, 1), "#YX", " Z ", '#', Block.SOUL_SAND, 'X', getGravelTagKey(), 'Y', Item.WATER_BUCKET, 'Z', Item.BUCKET);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.gear, 2), " X ", "X#X", " X ", '#', getPlanksTagKey(), 'X', getStickTagKey());
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.ropeItem, 1), "##", "##", "##", '#', ItemListener.hempFibers);
        CraftingRegistry.addShapedRecipe(new ItemStack(BlockListener.anchor), " X ", "###", '#', getStoneTagKey(), 'X', getIngotTagKey(IRON));
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.waterWheelItem), "###", "# #", "###", '#', ItemListener.woodBlade);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.windMillBladeItem), "###", "###", "XXX", '#', ItemListener.hempCloth, 'X', BlockListener.moulding);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.windMillBladeItem), "###", "###", "XXX", '#', ItemListener.hempCloth, 'X', getPlanksTagKey());
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.windMillItem), " # ", "# #", " # ", '#', ItemListener.windMillBladeItem);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.hempCloth, 1), "###", "###", "###", '#', ItemListener.hempFibers);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.grate, 1), "###", "###", "###", '#', getStickTagKey());
        if (!ConfigListener.wolvesGlass.difficulty.wickerWeaving) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.wicker, 1), "###", "###", "###", '#', Item.SUGAR_CANE);
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.rollersItem, 1), "###", "###", "###", '#', BlockListener.moulding);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.strap, 8), "#", '#', ItemListener.tannedLeather);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.belt, 1), " # ", "# #", " # ", '#', ItemListener.strap);
        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.woodBlade, 1), "#  ", "#X#", "#  ", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', getSlimeBallTagKey());
        }else{
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.woodBlade, 1), "#  ", "#X#", "#  ", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', getSlimeBallTagKey());
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.haft, 1), "Y", "X", "#", '#', BlockListener.moulding, 'X', getSlimeBallTagKey(), 'Y', ItemListener.strap);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.compositeBow, 1), "X#Y", "ZX#", "X#Y", '#', BlockListener.moulding, 'X', Item.BONE, 'Y', getSlimeBallTagKey(), 'Z', Item.STRING);
        CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.broadHeadArrow, 4), "#", "X", "Y", '#', ItemListener.broadHeadArrowhead, 'X', BlockListener.moulding, 'Y', Item.FEATHER);
        if (ConfigListener.wolvesGlass.difficulty.wickerWeaving) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.wickerWeaving), "###", "###", "###", '#', Item.SUGAR_CANE);
        }
        if(ConfigListener.wolvesGlass.content.machine_blocks) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.weight, 4), "I", "C", 'I', getIngotTagKey(IRON), 'C', BlockListener.corner);
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.weight, 6), "I", "C", 'I', getIngotTagKey(STEEL), 'C', BlockListener.corner);
        }
    }

    private static void addDyeRecipes() {
        for (int i = 0; i < 15; i++) {
            CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.vase, 1, WoolBlock.getBlockMeta(i)), new ItemStack(Item.DYE, 1, i), new ItemStack(BlockListener.vase, 1, 0));
        }

        if (ConfigListener.wolvesGlass.small_tweaks.deactivateDung) {
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.WOOL, 1, 12), new ItemStack(Block.LOG), new ItemStack(Block.WOOL, 1, 0));
            CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.vase, 1, 12), new ItemStack(Block.LOG), new ItemStack(BlockListener.vase, 1, 0));
        } else {
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.WOOL, 1, 12), new ItemStack(ItemListener.dung), new ItemStack(Block.WOOL, 1, 0));
            CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.vase, 1, 12), new ItemStack(ItemListener.dung), new ItemStack(BlockListener.vase, 1, 0));
        }
    }

    private static void addAlternateVanillaRecipes() {
        CraftingRegistry.addShapedRecipe(new ItemStack(Block.STICKY_PISTON, 1), "#", "X", '#', ItemListener.glue, 'X', Block.PISTON);
        CraftingRegistry.addShapedRecipe(new ItemStack(Block.FENCE, 2), "###", '#', BlockListener.moulding);
        CraftingRegistry.addShapedRecipe(new ItemStack(Block.WOODEN_STAIRS, 1), "# ", "##", '#', BlockListener.moulding);
        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            CraftingRegistry.addShapedRecipe(new ItemStack(Item.SIGN, 1), "###", "###", " X ", '#', new ItemStack(BlockListener.panelWooden, 1), 'X', Item.STICK);
            CraftingRegistry.addShapedRecipe(new ItemStack(Item.WOODEN_DOOR, 1), "##", "##", "##", '#', new ItemStack(BlockListener.panelWooden, 1));
            CraftingRegistry.addShapedRecipe(new ItemStack(Block.TRAPDOOR, 2), "###", "###", '#', new ItemStack(BlockListener.panelWooden, 1));
        }else{
            CraftingRegistry.addShapedRecipe(new ItemStack(Item.SIGN, 1), "###", "###", " X ", '#', new ItemStack(BlockListener.omniSlab, 1, 1), 'X', getStickTagKey());
            CraftingRegistry.addShapedRecipe(new ItemStack(Item.WOODEN_DOOR, 1), "##", "##", "##", '#', new ItemStack(BlockListener.omniSlab, 1, 1));
            CraftingRegistry.addShapedRecipe(new ItemStack(Block.TRAPDOOR, 2), "###", "###", '#', new ItemStack(BlockListener.omniSlab, 1, 1));
        }
        CraftingRegistry.addShapedRecipe(new ItemStack(Item.CAKE, 1), "AAA", "BEB", "CCC", 'A', Item.SUGAR, 'B', Item.MILK_BUCKET, 'C', ItemListener.flour, 'E', Item.EGG);
        CraftingRegistry.addShapedRecipe(new ItemStack(Block.TORCH, 4), "#", "X", '#', ItemListener.netherCoal, 'X', getStickTagKey());
    }

    private static void addShapelessCraftingRecipes() {
        if (ConfigListener.wolvesGlass.difficulty.wickerWeaving) {
            CraftingRegistry.addShapelessRecipe(new ItemStack(ItemListener.wicker), new ItemStack(ItemListener.wickerSheet), new ItemStack(ItemListener.grate));
        }
    }

    private static void addConversionRecipes() {
        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.PLANKS), new ItemStack(BlockListener.panelWooden, 1), new ItemStack(BlockListener.panelWooden, 1));
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.STONE), new ItemStack(BlockListener.panelStone, 1), new ItemStack(BlockListener.panelStone, 1));
            CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.panelWooden, 1), new ItemStack(BlockListener.moulding, 1, 0), new ItemStack(BlockListener.moulding, 1, 0));
        }else{
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.PLANKS), new ItemStack(BlockListener.omniSlab, 1, 1), new ItemStack(BlockListener.omniSlab, 1, 1));
            CraftingRegistry.addShapelessRecipe(new ItemStack(Block.STONE), new ItemStack(BlockListener.omniSlab, 1, 0), new ItemStack(BlockListener.omniSlab, 1, 0));
            CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.omniSlab, 1, 1), new ItemStack(BlockListener.moulding, 1, 0), new ItemStack(BlockListener.moulding, 1, 0));
        }
        CraftingRegistry.addShapelessRecipe(new ItemStack(BlockListener.moulding, 1, 0), new ItemStack(BlockListener.corner, 1, 0), new ItemStack(BlockListener.corner, 1, 0));
        CraftingRegistry.addShapelessRecipe(new ItemStack(Item.STRING), new ItemStack(ItemListener.hempFibers), new ItemStack(ItemListener.hempFibers));
        CraftingRegistry.addShapelessRecipe(new ItemStack(ItemListener.steel, 9), new ItemStack(BlockListener.blockOfSteel));
    }

    private static void addShapedAnvilRecipes() {
        if (ConfigListener.wolvesGlass.difficulty.difficultSoulforgedSteelRecipes) {
            addAnvilRecipe(new ItemStack(ItemListener.refinedPickAxe, 1), new Object[]{
                    "#####", "  X  ", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedShovel, 1), new Object[]{
                    " ### ", " ### ", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedHoe, 1), new Object[]{
                    "###  ", "  X  ", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedBattleAxe, 1), new Object[]{
                    "#####", "# X #", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedMattock, 1), new Object[]{
                    "#####", "# X  ", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedMattock, 1), new Object[]{
                    "#####", "  X #", "  X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedAxe, 1), new Object[]{
                    "###  ", "# X  ", "# X  ", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedAxe, 1), new Object[]{
                    "  ###", "  X #", "  X #", "  X  ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedSword, 1), new Object[]{
                    "  #  ", "  #  ", "  #  ", " ### ", "  X  ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.armourPlateSteel, 1), new Object[]{
                    "#XXX#", '#', ItemListener.strap, 'X', ItemListener.steel
            });
            addAnvilRecipe(new ItemStack(ItemListener.helmetSteel, 1), new Object[]{
                    "#####", "#   #", "#XXX#", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.chestPlateSteel, 1), new Object[]{
                    "X   X", "#####", "#####", "#####", "#####", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.leggingsSteel, 1), new Object[]{
                    "#####", "X   X", "X   X", "X   X", "X   X", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.bootsSteel, 1), new Object[]{
                    " # # ", " # # ", " # # ", " # # ", "## ##", '#', ItemListener.steel
            });
        } else {
            addAnvilRecipe(new ItemStack(ItemListener.refinedPickAxe, 1), new Object[]{
                    "###", " X ", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedShovel, 1), new Object[]{
                    "#", "X", "X", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedHoe, 1), new Object[]{
                    "##", " X", " X", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedBattleAxe, 1), new Object[]{
                    "###", "#X#", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedAxe, 1), new Object[]{
                    "## ", "#X ", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedAxe, 1), new Object[]{
                    " ##", " X#", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedSword, 1), new Object[]{
                    "#", "#", "X", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedMattock, 1), new Object[]{
                    "###", " X#", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.refinedMattock, 1), new Object[]{
                    "###", "#X ", " X ", '#', ItemListener.steel, 'X', ItemListener.haft
            });
            addAnvilRecipe(new ItemStack(ItemListener.armourPlateSteel, 1), new Object[]{
                    "#X#", '#', ItemListener.strap, 'X', ItemListener.steel
            });
            addAnvilRecipe(new ItemStack(ItemListener.helmetSteel, 1), new Object[]{
                    "###", "#X#", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.chestPlateSteel, 1), new Object[]{
                    "X X", "###", "###", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.leggingsSteel, 1), new Object[]{
                    "###", "X X", "X X", '#', ItemListener.steel, 'X', ItemListener.armourPlateSteel
            });
            addAnvilRecipe(new ItemStack(ItemListener.bootsSteel, 1), new Object[]{
                    "# #", "# #", '#', ItemListener.steel
            });
        }
        if (ConfigListener.wolvesGlass.content.cosmetic_blocks) {
            addAnvilRecipe(new ItemStack(BlockListener.blockOfSteel, 1), new Object[]{
                    "###", "###", "###", '#', ItemListener.steel
            });
        }
        addAnvilRecipe(new ItemStack(Block.RAIL, 64), new Object[]{
                "#X#", "#X#", "#X#", '#', ItemListener.steel, 'X', ItemListener.haft
        });
        if(ConfigListener.wolvesGlass.content.autoanvil_blocks){
            addAnvilRecipe(new ItemStack(BlockListener.automaticAnvil, 1), new Object[]{
                    " FGF ", "GCACG", " FGF ", 'G', ItemListener.gear, 'F', BlockListener.anvilFrame, 'A', BlockListener.anvil, 'C', Block.CRAFTING_TABLE
            });
            addAnvilRecipe(new ItemStack(BlockListener.machinePowerInput, 1), new Object[]{
                    "FGF", "GBG", "FGF", 'G', ItemListener.gear, 'F', BlockListener.anvilFrame, 'B', BlockListener.gearBox
            });
            addAnvilRecipe(new ItemStack(BlockListener.inputBus, 1), new Object[]{
                    "FHF", "GCG", "FGF", 'G', ItemListener.gear, 'F', BlockListener.anvilFrame, 'C', Block.CHEST, 'H', BlockListener.hopper
            });
            addAnvilRecipe(new ItemStack(BlockListener.outputBus, 1), new Object[]{
                    "FGF", "GCG", "FHF", 'G', ItemListener.gear, 'F', BlockListener.anvilFrame, 'C', Block.CHEST, 'H', BlockListener.hopper
            });
        }
        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            if(ConfigListener.wolvesGlass.content.autoanvil_blocks) {
                addAnvilRecipe(new ItemStack(BlockListener.anvilFrame, 10), new Object[]{
                        "X###X", "#X#X#", "##X##", "#X#X#", "X###X", 'X', ItemListener.steel, '#', new ItemStack(BlockListener.panelWooden, 1)
                });
            }
            addAnvilRecipe(new ItemStack(BlockListener.panelStoneS, 6), new Object[]{
                    "#", "#", "#", '#', Block.STONE
            });
            addAnvilRecipe(new ItemStack(BlockListener.panelSandstone, 6), new Object[]{
                    "#", "#", "#", '#', Block.SANDSTONE
            });
            addAnvilRecipe(new ItemStack(BlockListener.panelCobblestone, 6), new Object[]{
                    "#", "#", "#", '#', Block.COBBLESTONE
            });
            addAnvilRecipe(new ItemStack(BlockListener.panelBricks, 6), new Object[]{
                    "#", "#", "#", '#', Block.BRICKS
            });
            addAnvilRecipe(new ItemStack(BlockListener.panelMossy, 6), new Object[]{
                    "#", "#", "#", '#', Block.MOSSY_COBBLESTONE
            });
            SmeltingRegistry.addSmeltingRecipe(new ItemStack(BlockListener.panelCobblestone, 1, 0), new ItemStack(BlockListener.panelStone, 1,0));
        }else{
            if(ConfigListener.wolvesGlass.content.autoanvil_blocks) {
                addAnvilRecipe(new ItemStack(BlockListener.anvilFrame, 10), new Object[]{
                        "X###X", "#X#X#", "##X##", "#X#X#", "X###X", 'X', ItemListener.steel, '#', new ItemStack(BlockListener.omniSlab, 1, 1)
                });
            }
        }
        if(ConfigListener.wolvesGlass.content.steelminecart) {
            addAnvilRecipe(new ItemStack(ItemListener.steelMinecart, 1), new Object[]{
                    "# #", "###", '#', ItemListener.steel
            });
        }
        if (ConfigListener.wolvesGlass.content.machine_blocks) {
            if(ConfigListener.wolvesGlass.difficulty.difficultSoulforgedSteelRecipes){
                addAnvilRecipe(new ItemStack(BlockListener.dropper, 1), new Object[]{
                        "S   S", "S   S", "GAHAG", "SRPRS", "SSISS", 'S',
                        ItemListener.steel, 'G', BlockListener.gearBox, 'A', BlockListener.axleBlock,
                        'H', BlockListener.hopper, 'R', Item.REDSTONE, 'P', Block.STONE_PRESSURE_PLATE, 'I', Item.IRON_DOOR
                });
            }else{
                addAnvilRecipe(new ItemStack(BlockListener.dropper, 1), new Object[]{
                        "SGS", "RPR", "SIS", 'S',
                        ItemListener.steel, 'G', ItemListener.gear, 'A', BlockListener.axleBlock,
                        'H', BlockListener.hopper, 'R', Item.REDSTONE, 'P', Block.STONE_PRESSURE_PLATE, 'I', Item.IRON_DOOR
                });
            }
            addAnvilRecipe(new ItemStack(ItemListener.weight, 12), new Object[]{
                    "I", "C", 'I', ItemListener.steel, 'C', BlockListener.corner
            });
        }
        addAnvilRecipe(new ItemStack(BlockListener.buddyBlock, 1), new Object[]{
                "#SX", "SYS", "XS#", '#', ItemListener.steel, 'X', new ItemStack(Item.DYE,1,4), 'Y', Block.LIT_REDSTONE_TORCH, 'S', new ItemStack(Block.SLAB, 1, 0)
        }); /// OG - 'X', mod_FCBetterThanWolves.fcPolishedLapis + harder 5x5 recipe

        addAnvilRecipe(new ItemStack(BlockListener.lens, 1), new Object[]{
                "#X#", "# #", "#Y#", '#', Item.GOLD_INGOT, 'X', Item.DIAMOND, 'Y', Block.GLASS
        });

    }

    private static void addShapelessAnvilRecipes() {
        addShapelessAnvilRecipe(new ItemStack(ItemListener.broadHeadArrowhead, 4), new Object[]{
                ItemListener.steel
        });
        if(!ConfigListener.wolvesGlass.content.verticalSlabs) {
            addShapelessAnvilRecipe(new ItemStack(BlockListener.omniSlab, 1, 0), new Object[]{
                    Block.STONE
            });
        };
    }

    private static void addCauldronRecipes() {
        addCauldronRecipe(new ItemStack(ItemListener.netherCoal, 2), new ItemStack[]{
                new ItemStack(ItemListener.hellfireDust, 4), new ItemStack(ItemListener.coalDust, 1)
        });
        addCauldronRecipe(new ItemStack(ItemListener.concentratedHellfire, 1), new ItemStack[]{
                new ItemStack(ItemListener.hellfireDust, 8)
        });
        if (ConfigListener.wolvesGlass.small_tweaks.deactivateDung) {
            addCauldronRecipe(new ItemStack(ItemListener.tannedLeather, 1), new ItemStack[]{
                    new ItemStack(Block.LOG, 1), new ItemStack(ItemListener.scouredLeather, 1)
            });
            addCauldronRecipe(new ItemStack(Block.WOOL, 8, 12), new ItemStack[]{
                    new ItemStack(Block.LOG, 1), new ItemStack(Block.WOOL, 8, 0)
            });
        } else {
            addCauldronRecipe(new ItemStack(ItemListener.tannedLeather, 1), new ItemStack[]{
                    new ItemStack(ItemListener.dung, 1), new ItemStack(ItemListener.scouredLeather, 1)
            });
            addCauldronRecipe(new ItemStack(Block.WOOL, 8, 12), new ItemStack[]{
                    new ItemStack(ItemListener.dung, 1), new ItemStack(Block.WOOL, 8, 0)
            });
        }
        addCauldronRecipe(new ItemStack(ItemListener.donut, 4), new ItemStack[]{
                new ItemStack(ItemListener.flour, 1)
        });
        for (int i = 0; i < 15; i++) {
            addCauldronRecipe(new ItemStack(Block.WOOL, 8, WoolBlock.getBlockMeta(i)), new ItemStack[]{
                    new ItemStack(Item.DYE, 1, i), new ItemStack(Block.WOOL, 8, 0)
            });
        }
        addCauldronRecipe(new ItemStack(Block.TNT), new ItemStack[]{
                new ItemStack(Block.SAND, 4), new ItemStack(Item.GUNPOWDER, 5)
        });
        addCauldronRecipe(new ItemStack(Block.WOOL), new ItemStack[]{
                new ItemStack(Item.STRING, 4)
        });
        addCauldronRecipe(new ItemStack(Item.DYE, 1, 2), new ItemStack[]{
                new ItemStack(Block.CACTUS)
        });
        if (!BetterThanWolves.isHarderThanWolvesPresent && ConfigListener.wolvesGlass.difficulty.complexSoulFiltering) {
            addCauldronRecipe(new ItemStack(ItemListener.soulFilter, 1), new ItemStack[]{
                    new ItemStack(ItemListener.hempCloth, 2), new ItemStack(Block.SOUL_SAND, 1)
            });
        }
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(Item.LEATHER, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(ItemListener.tannedLeather, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(ItemListener.scouredLeather, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(ItemListener.belt, 2)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(Item.BONE, 8)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(ItemListener.strap, 8)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(Block.WOOL, 16)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(Item.FEATHER, 16)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 1), new ItemStack[]{
                new ItemStack(Item.STRING, 64)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 5), new ItemStack[]{
                new ItemStack(Item.LEATHER_HELMET, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 8), new ItemStack[]{
                new ItemStack(Item.LEATHER_CHESTPLATE, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 7), new ItemStack[]{
                new ItemStack(Item.LEATHER_LEGGINGS, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.glue, 4), new ItemStack[]{
                new ItemStack(Item.LEATHER_BOOTS, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.tallow, 1), new ItemStack[]{
                new ItemStack(Item.COOKED_PORKCHOP, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.tallow, 1), new ItemStack[]{
                new ItemStack(Item.RAW_PORKCHOP, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.tallow, 1), new ItemStack[]{
                new ItemStack(ItemListener.wolfCooked, 1)
        });
        addStokedCauldronRecipe(new ItemStack(ItemListener.tallow, 1), new ItemStack[]{
                new ItemStack(ItemListener.wolfRaw, 1)
        });
    }

    private static void addMillingRecipes() {
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemRegistry.INSTANCE.getId(Item.WHEAT), new ItemStack(ItemListener.flour, 1));
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemRegistry.INSTANCE.getId(Item.LEATHER), new ItemStack(ItemListener.scouredLeather, 1));
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemListener.NAMESPACE.id("hemp"), new ItemStack(ItemListener.hempFibers, 4));
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemRegistry.INSTANCE.getId(Item.SUGAR_CANE), new ItemStack(Item.SUGAR, 1));
        if (!BetterThanWolves.isHarderThanWolvesPresent) {
            MillingRecipeRegistry.getInstance().addMillingRecipe(BlockRegistry.INSTANCE.getId(Block.NETHERRACK), new ItemStack(ItemListener.groundNetherrack, 1));
        }
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemRegistry.INSTANCE.getId(Item.BONE), new ItemStack(Item.DYE, 3, 15));
        MillingRecipeRegistry.getInstance().addMillingRecipe(ItemRegistry.INSTANCE.getId(Item.COAL), new ItemStack(ItemListener.coalDust, 1));
        MillingRecipeRegistry.getInstance().addMillingRecipe(BlockRegistry.INSTANCE.getId(Block.ROSE), new ItemStack(Item.DYE, 2, 1));
        MillingRecipeRegistry.getInstance().addMillingRecipe(BlockRegistry.INSTANCE.getId(Block.DANDELION), new ItemStack(Item.DYE, 2, 11));
    }

    private static void addTurntableRecipes() {
        TurntableRecipeRegistry.getInstance().addTurntableRecipe(new TurntableRecipe(new TurntableInput(Block.CLAY, 0), new TurntableResult(new TurntableOutput(BlockListener.unfiredPottery, 8, 0), new TurntableByproduct(Item.CLAY, 1))));
        TurntableRecipeRegistry.getInstance().addTurntableRecipe(new TurntableRecipe(new TurntableInput(BlockListener.unfiredPottery, 0), new TurntableResult(new TurntableOutput(BlockListener.unfiredPottery, 4, 1), new TurntableByproduct(Item.CLAY, 1))));
        TurntableRecipeRegistry.getInstance().addTurntableRecipe(new TurntableRecipe(new TurntableInput(BlockListener.unfiredPottery, 1), new TurntableResult(new TurntableOutput(BlockListener.unfiredPottery, 4, 2), new TurntableByproduct(ItemListener.nothing, 0))));
        TurntableRecipeRegistry.getInstance().addTurntableRecipe(new TurntableRecipe(new TurntableInput(BlockListener.unfiredPottery, 2), new TurntableResult(new TurntableOutput(Block.LOCKED_CHEST, 4, 0), new TurntableByproduct(Item.CLAY, 2))));
        TurntableRecipeRegistry.getInstance().addRotation(Block.PUMPKIN.id, new Integer[][]{new Integer[]{0, 1, 2, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.JACK_O_LANTERN.id, new Integer[][]{new Integer[]{0, 1, 2, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.REPEATER.id, new Integer[][]{
                new Integer[]{0, 1, 2, 3},
                new Integer[]{4, 5, 6, 7},
                new Integer[]{8, 9, 10, 11},
                new Integer[]{12, 13, 14, 15}
        });
        TurntableRecipeRegistry.getInstance().addRotation(Block.POWERED_REPEATER.id, new Integer[][]{
                new Integer[]{0, 1, 2, 3},
                new Integer[]{4, 5, 6, 7},
                new Integer[]{8, 9, 10, 11},
                new Integer[]{12, 13, 14, 15}
        });
        TurntableRecipeRegistry.getInstance().addRotation(Block.PISTON.id, new Integer[][]{new Integer[]{4, 2, 5, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.STICKY_PISTON.id, new Integer[][]{new Integer[]{4, 2, 5, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.FURNACE.id, new Integer[][]{new Integer[]{4, 2, 5, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.LIT_FURNACE.id, new Integer[][]{new Integer[]{4, 2, 5, 3}});
        TurntableRecipeRegistry.getInstance().addRotation(Block.DISPENSER.id, new Integer[][]{new Integer[]{4, 2, 5, 3}});
    }

    private static void addMultiblockRecipes() {
        String[][] automaticAnvilLayers = new String[][] {
                new String[]{"fpcof", "fffff", "fffff", "fffff", "fffff"},
                new String[]{"iiiii", "iiiii", "iiiii", "iiiii", "iiiii"}
        };
        List<BlockPatternEntry> automaticAnvilPatterns = List.of(
                new BlockPatternEntry('f', BlockListener.anvilFrame.getDefaultState(), 0, new ItemStack(BlockListener.anvilFrame.asItem())),
                new BlockPatternEntry('p', BlockListener.machinePowerInput.getDefaultState(), 2, new ItemStack(BlockListener.machinePowerInput.asItem())),
                new BlockPatternEntry('c', BlockListener.automaticAnvil.getDefaultState(), 2, new ItemStack(BlockListener.automaticAnvil.asItem())),
                new BlockPatternEntry('o', BlockListener.outputBus.getDefaultState(), 0, new ItemStack(BlockListener.outputBus.asItem())),
                new BlockPatternEntry('i', BlockListener.inputBus.getDefaultState(), 0, new ItemStack(BlockListener.inputBus.asItem()))
        );
        List<Object> automaticAnvilDescription = new ArrayList<>() {
            {
                this.add("Automatic Anvil");
                this.add("Automatically processes anvil recipes.");
                this.add("Each input bus represents a slot.");
                this.add("Output bus and power input can be");
                this.add("placed anywhere in the lower half.");
                this.add("Power input must be powered like a gear box.");
            }
        };
        if(ConfigListener.wolvesGlass.content.autoanvil_blocks) {
            MultiBlockRecipeRegistry.INSTANCE.addMultiblockRecipe(Identifier.of(NAMESPACE, "automatic_anvil"), automaticAnvilDescription, automaticAnvilLayers, automaticAnvilPatterns);
        }

        String[][] crucibleHardeningLayers = new String[][] {
                new String[]{" h ", "   "},
                new String[]{" f ", " s "},
                new String[]{" b ", "   "},
                new String[]{"bcb", " b "},
                new String[]{" b ", "   "},

        };
        List<BlockPatternEntry> crucibleHardeningPatterns = List.of(
                new BlockPatternEntry('b', Block.BRICKS.getDefaultState(), 0, new ItemStack(Block.BRICKS.asItem())),
                new BlockPatternEntry('c', BlockListener.unfiredPottery.getDefaultState(), 0, new ItemStack(BlockListener.unfiredPottery.asItem())),
                new BlockPatternEntry('f', BlockListener.stokedFire.getDefaultState(), 0, new ItemStack(BlockListener.stokedFire.asItem())),
                new BlockPatternEntry('h', BlockListener.hibachi.getDefaultState(), 0, new ItemStack(BlockListener.hibachi.asItem())),
                new BlockPatternEntry('s', BlockListener.bellows.getDefaultState(), 0, new ItemStack(BlockListener.bellows.asItem()))
        );
        List<Object> crucibleHardeningDescription = new ArrayList<>() {
            {
                this.add("Crucible hardening");
                this.add("An unfired crucible must be put");
                this.add("inside a brick structure and heated");
                this.add("with a stoked flame. It will gradually");
                this.add("harden until it is done and pop");
                this.add("out as an item.");
            }
        };
        MultiBlockRecipeRegistry.INSTANCE.addMultiblockRecipe(Identifier.of(NAMESPACE, "crucible_hardening"), crucibleHardeningDescription, crucibleHardeningLayers, crucibleHardeningPatterns);

        String[][] planterHardeningLayers = new String[][] {
                new String[]{" h ", "   "},
                new String[]{" f ", " s "},
                new String[]{" b ", "   "},
                new String[]{"bcb", " b "},
                new String[]{" b ", "   "},

        };
        List<BlockPatternEntry> planterHardeningPatterns = List.of(
                new BlockPatternEntry('b', Block.BRICKS.getDefaultState(), 0, new ItemStack(Block.BRICKS.asItem())),
                new BlockPatternEntry('c', BlockListener.unfiredPottery.getDefaultState(), 1, new ItemStack(BlockListener.unfiredPottery.asItem(), 1, 1)),
                new BlockPatternEntry('f', BlockListener.stokedFire.getDefaultState(), 0, new ItemStack(BlockListener.stokedFire.asItem())),
                new BlockPatternEntry('h', BlockListener.hibachi.getDefaultState(), 0, new ItemStack(BlockListener.hibachi.asItem())),
                new BlockPatternEntry('s', BlockListener.bellows.getDefaultState(), 0, new ItemStack(BlockListener.bellows.asItem()))
        );
        List<Object> planterHardeningDescription = new ArrayList<>() {
            {
                this.add("Planter hardening");
                this.add("An unfired planter must be put");
                this.add("inside a brick structure and heated");
                this.add("with a stoked flame. It will gradually");
                this.add("harden until it is done and pop");
                this.add("out as an item.");
            }
        };
        MultiBlockRecipeRegistry.INSTANCE.addMultiblockRecipe(Identifier.of(NAMESPACE, "planter_hardening"), planterHardeningDescription, planterHardeningLayers, planterHardeningPatterns);

        String[][] vaseHardeningLayers = new String[][] {
                new String[]{" h ", "   "},
                new String[]{" f ", " s "},
                new String[]{" b ", "   "},
                new String[]{"bcb", " b "},
                new String[]{" b ", "   "},

        };
        List<BlockPatternEntry> vaseHardeningPatterns = List.of(
                new BlockPatternEntry('b', Block.BRICKS.getDefaultState(), 0, new ItemStack(Block.BRICKS.asItem())),
                new BlockPatternEntry('c', BlockListener.unfiredPottery.getDefaultState(), 2, new ItemStack(BlockListener.unfiredPottery.asItem(), 1, 2)),
                new BlockPatternEntry('f', BlockListener.stokedFire.getDefaultState(), 0, new ItemStack(BlockListener.stokedFire.asItem())),
                new BlockPatternEntry('h', BlockListener.hibachi.getDefaultState(), 0, new ItemStack(BlockListener.hibachi.asItem())),
                new BlockPatternEntry('s', BlockListener.bellows.getDefaultState(), 0, new ItemStack(BlockListener.bellows.asItem()))
        );
        List<Object> vaseHardeningDescription = new ArrayList<>() {
            {
                this.add("Vase hardening");
                this.add("An unfired vase must be put");
                this.add("inside a brick structure and heated");
                this.add("with a stoked flame. It will gradually");
                this.add("harden until it is done and pop");
                this.add("out as an item.");
            }
        };
        MultiBlockRecipeRegistry.INSTANCE.addMultiblockRecipe(Identifier.of(NAMESPACE, "vase_hardening"), vaseHardeningDescription, vaseHardeningLayers, vaseHardeningPatterns);
    }

    private static void addCrucibleRecipes() {
        // Material processing
        if (!BetterThanWolves.isHarderThanWolvesPresent && !BetterThanWolves.isNewFrontierCraftPresent) {
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 4), new ItemStack[]{new ItemStack(Item.IRON_INGOT, 3), new ItemStack(ItemListener.concentratedHellfire), new ItemStack(ItemListener.coalDust)});
        }

        // Recycling (iron)
        if (BetterThanWolves.isNewFrontierCraftPresent) {
            addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 4), new ItemStack[]{new ItemStack(Block.IRON_BLOCK)});
        } else {
            addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 9), new ItemStack[]{new ItemStack(Block.IRON_BLOCK)});
        }
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 8), new ItemStack[]{new ItemStack(Item.IRON_CHESTPLATE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 7), new ItemStack[]{new ItemStack(Item.IRON_LEGGINGS, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 6), new ItemStack[]{new ItemStack(Item.IRON_DOOR)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 6), new ItemStack[]{new ItemStack(Block.RAIL, 16)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 5), new ItemStack[]{new ItemStack(Item.IRON_HELMET, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 5), new ItemStack[]{new ItemStack(Item.MINECART)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 5), new ItemStack[]{new ItemStack(Item.CHEST_MINECART)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 5), new ItemStack[]{new ItemStack(Item.FURNACE_MINECART)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 4), new ItemStack[]{new ItemStack(Item.IRON_BOOTS, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 4), new ItemStack[]{new ItemStack(Item.COMPASS)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 4), new ItemStack[]{new ItemStack(Item.MAP)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.BUCKET)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.LAVA_BUCKET)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.WATER_BUCKET)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.MILK_BUCKET)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(ItemListener.bucketCement)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.IRON_PICKAXE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 3), new ItemStack[]{new ItemStack(Item.IRON_AXE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 2), new ItemStack[]{new ItemStack(Item.IRON_SWORD, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 2), new ItemStack[]{new ItemStack(Item.IRON_HOE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 2), new ItemStack[]{new ItemStack(Item.SHEARS)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 1), new ItemStack[]{new ItemStack(Item.IRON_SHOVEL, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 1), new ItemStack[]{new ItemStack(Item.FLINT_AND_STEEL, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 1), new ItemStack[]{new ItemStack(Block.DETECTOR_RAIL)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 1), new ItemStack[]{new ItemStack(BlockListener.detectorRailWood)});
        addCrucibleRecipe(new ItemStack(Item.IRON_INGOT, 1), new ItemStack[]{new ItemStack(BlockListener.detectorRailObsidian)});

        // Recycling (gold)
        if (BetterThanWolves.isNewFrontierCraftPresent) {
            addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 4), new ItemStack[]{new ItemStack(Block.GOLD_BLOCK)});
        } else {
            addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 9), new ItemStack[]{new ItemStack(Block.GOLD_BLOCK)});
        }
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 9), new ItemStack[]{new ItemStack(Block.GOLD_BLOCK)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 8), new ItemStack[]{new ItemStack(Item.GOLDEN_CHESTPLATE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 7), new ItemStack[]{new ItemStack(Item.GOLDEN_LEGGINGS, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 5), new ItemStack[]{new ItemStack(Item.GOLDEN_HELMET, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 4), new ItemStack[]{new ItemStack(Item.GOLDEN_BOOTS, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 4), new ItemStack[]{new ItemStack(Item.CLOCK)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 3), new ItemStack[]{new ItemStack(Item.GOLDEN_PICKAXE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 3), new ItemStack[]{new ItemStack(Item.GOLDEN_AXE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 2), new ItemStack[]{new ItemStack(Item.GOLDEN_SWORD, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 2), new ItemStack[]{new ItemStack(Item.GOLDEN_HOE, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 1), new ItemStack[]{new ItemStack(Item.GOLDEN_SHOVEL, 1, -1)});
        addCrucibleRecipe(new ItemStack(Item.GOLD_INGOT, 1), new ItemStack[]{new ItemStack(Block.POWERED_RAIL)});

        // Recycling (steel)
        if (ConfigListener.wolvesGlass.difficulty.difficultSoulforgedSteelRecipes) {
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 26), new ItemStack[]{new ItemStack(ItemListener.chestPlateSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 29), new ItemStack[]{new ItemStack(ItemListener.leggingsSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 18), new ItemStack[]{new ItemStack(ItemListener.helmetSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 12), new ItemStack[]{new ItemStack(ItemListener.bootsSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 5), new ItemStack[]{new ItemStack(ItemListener.refinedPickAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 5), new ItemStack[]{new ItemStack(ItemListener.refinedAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 7), new ItemStack[]{new ItemStack(ItemListener.refinedBattleAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 6), new ItemStack[]{new ItemStack(ItemListener.refinedSword, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 6), new ItemStack[]{new ItemStack(ItemListener.refinedMattock, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 3), new ItemStack[]{new ItemStack(ItemListener.refinedHoe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 6), new ItemStack[]{new ItemStack(ItemListener.refinedShovel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 3), new ItemStack[]{new ItemStack(ItemListener.armourPlateSteel)});
        } else {
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 8), new ItemStack[]{new ItemStack(ItemListener.chestPlateSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 7), new ItemStack[]{new ItemStack(ItemListener.leggingsSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 6), new ItemStack[]{new ItemStack(ItemListener.helmetSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 5), new ItemStack[]{new ItemStack(ItemListener.refinedBattleAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 4), new ItemStack[]{new ItemStack(ItemListener.refinedMattock, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 3), new ItemStack[]{new ItemStack(ItemListener.refinedAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 4), new ItemStack[]{new ItemStack(ItemListener.bootsSteel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 3), new ItemStack[]{new ItemStack(ItemListener.refinedPickAxe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 2), new ItemStack[]{new ItemStack(ItemListener.refinedSword, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 2), new ItemStack[]{new ItemStack(ItemListener.refinedHoe, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 1), new ItemStack[]{new ItemStack(ItemListener.refinedShovel, 1, -1)});
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 1), new ItemStack[]{new ItemStack(ItemListener.armourPlateSteel)});
        }
        addCrucibleRecipe(new ItemStack(ItemListener.steel, 7), new ItemStack[]{new ItemStack(BlockListener.anvil)});
        addCrucibleRecipe(new ItemStack(ItemListener.steel, 1), new ItemStack[]{new ItemStack(ItemListener.broadHeadArrowhead, 4)});
        addCrucibleRecipe(new ItemStack(ItemListener.steel, 1), new ItemStack[]{new ItemStack(ItemListener.broadHeadArrow, 16)});
        if(ConfigListener.wolvesGlass.content.steelminecart) {
            addCrucibleRecipe(new ItemStack(ItemListener.steel, 5), new ItemStack[]{new ItemStack(ItemListener.steelMinecart)});
        }

    }

    private static void addHopperRecipes() {
        HopperPurifyingRecipeRegistry.getInstance().addHopperHauntingRecipe(ItemListener.NAMESPACE.id("groundNetherrack"), new ItemStack(ItemListener.hellfireDust, 1));
    }

    private static void addSawingRecipes() {
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(Block.LOG, 1, 0), new ItemStack(Block.PLANKS, 4));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(Block.LOG, 1, 1), new ItemStack(Block.PLANKS, 4));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(Block.LOG, 1, 2), new ItemStack(Block.PLANKS, 4));

        if(ConfigListener.wolvesGlass.content.verticalSlabs) {
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(Block.PLANKS, 1), new ItemStack(BlockListener.panelWooden, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.panelWooden, 1, 0), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.panelWooden, 1, 1), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.panelWooden, 1, 2), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.panelWooden, 1, 3), new ItemStack(BlockListener.moulding, 2));
        }else{
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(Block.PLANKS, 1), new ItemStack(BlockListener.omniSlab, 2, 1));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 1), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 3), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 5), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 7), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 9), new ItemStack(BlockListener.moulding, 2));
            SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.omniSlab, 1, 11), new ItemStack(BlockListener.moulding, 2));
        }

        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 0), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 1), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 2), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 3), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 4), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 5), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 6), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 7), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 8), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 9), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 10), new ItemStack(BlockListener.corner, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.moulding, 1, 11), new ItemStack(BlockListener.corner, 2));

        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 0), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 1), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 2), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 3), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 4), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 5), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 6), new ItemStack(ItemListener.gear, 2));
        SawingRecipeRegistry.getInstance().addSawingRecipe(new ItemStack(BlockListener.corner, 1, 7), new ItemStack(ItemListener.gear, 2));

    }

    private static void addDebugRecipes() {
    }

    private static void addFurnaceFuel(){
        FuelRegistry.addFuelItem(ItemListener.netherCoal, 3200);
    }

    public static TagKey<Item> getPlanksTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:planks"));
    }

    public static TagKey<Item> getStoneTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:stones"));
    }

    public static TagKey<Item> getCobblestoneTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:cobblestones"));
    }

    public static TagKey<Item> getGravelTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:gravels"));
    }

    public static TagKey<Item> getGlassTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:glass_blocks"));
    }

    public static TagKey<Item> getObsidianTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:obsidians"));
    }

    public static TagKey<Item> getStickTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks"));
    }

    public static TagKey<Item> getSlimeBallTagKey() {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:slime_balls"));
    }

    public static TagKey<Item> getDustTagKey(String tag) {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:dusts/" + tag));
    }

    public static TagKey<Item> getIngotTagKey(String tag) {
        return TagKey.of(ItemRegistry.KEY, Identifier.of("c:ingots/" + tag));
    }
}
