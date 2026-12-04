package io.github.sunthemoon.advancedrocketrycommunity.gametest;

import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;
import io.github.sunthemoon.advancedrocketrycommunity.registry.ModItems;
import java.util.List;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(ModIdentity.MOD_ID)
@PrefixGameTestTemplate(false)
public final class SolarPanelCraftingGameTests {
    private SolarPanelCraftingGameTests() { }

    @GameTest(template = "empty", batch = "solar_panel_crafting", timeoutTicks = 20)
    public static void ordinaryCraftingSelectsOneDistinctRecipeForEachPanel(GameTestHelper helper) {
        assertPanelCraft(helper, "solar_panel", ModItems.SOLAR_PANEL.get(), "GGGSSSCCC");
        assertPanelCraft(helper, "solar_array_panel", ModItems.SOLAR_ARRAY_PANEL.get(), "GSGSGSCCC");
        helper.succeed();
    }

    @GameTest(template = "empty", batch = "solar_panel_crafting", timeoutTicks = 20)
    public static void panelRecipesAcceptMixedGlassButRejectAnUnrelatedGrid(GameTestHelper helper) {
        assertPanelCraft(helper, "solar_panel", ModItems.SOLAR_PANEL.get(), "RGGSSSCCC");
        assertPanelCraft(helper, "solar_array_panel", ModItems.SOLAR_ARRAY_PANEL.get(), "RSGSGSCCC");
        var level = helper.getLevel();
        var mismatched = craftingGrid("SGGGSSCCC");
        var matches = level.getRecipeManager().getRecipesFor(RecipeType.CRAFTING, mismatched, level);
        helper.assertTrue(matches.stream().noneMatch(recipe -> recipe.getId().equals(ModIdentity.id("solar_panel"))
                || recipe.getId().equals(ModIdentity.id("solar_array_panel"))), "A different grid with the same materials crafted a panel");
        helper.succeed();
    }

    private static void assertPanelCraft(GameTestHelper helper, String name, Item expectedItem, String layout) {
        var level = helper.getLevel();
        var manager = level.getRecipeManager();
        var grid = craftingGrid(layout);
        var expectedId = ModIdentity.id(name);
        var matchingIds = manager.getRecipesFor(RecipeType.CRAFTING, grid, level).stream()
                .map(CraftingRecipe::getId).toList();
        helper.assertTrue(matchingIds.equals(List.of(expectedId)), "Grid for " + name + " matches " + matchingIds);
        var selected = manager.getRecipeFor(RecipeType.CRAFTING, grid, level).orElseThrow();
        ItemStack result = selected.assemble(grid, level.registryAccess());
        helper.assertTrue(selected.getId().equals(expectedId) && result.is(expectedItem)
                && result.getCount() == 1 && !result.hasTag(), "Wrong ordinary crafting result for " + name);
    }

    private static TransientCraftingContainer craftingGrid(String layout) {
        var grid = new TransientCraftingContainer(new NoMenu(), 3, 3);
        for (int slot = 0; slot < layout.length(); slot++) {
            Item ingredient = switch (layout.charAt(slot)) {
                case 'G' -> Items.GLASS;
                case 'R' -> Items.RED_STAINED_GLASS;
                case 'S' -> ModItems.SILICON_WAFER.get();
                case 'C' -> Items.COPPER_INGOT;
                default -> throw new IllegalArgumentException("Unknown panel fixture ingredient");
            };
            grid.setItem(slot, new ItemStack(ingredient));
        }
        return grid;
    }

    private static final class NoMenu extends AbstractContainerMenu {
        private NoMenu() { super(null, 0); }
        @Override public ItemStack quickMoveStack(Player player, int index) { return ItemStack.EMPTY; }
        @Override public boolean stillValid(Player player) { return false; }
    }
}
