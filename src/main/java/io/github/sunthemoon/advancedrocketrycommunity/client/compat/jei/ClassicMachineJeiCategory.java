package io.github.sunthemoon.advancedrocketrycommunity.client.compat.jei;

import io.github.sunthemoon.advancedrocketrycommunity.ModIdentity;
import io.github.sunthemoon.advancedrocketrycommunity.machine.classic.runtime.ClassicMachineRecipe;
import java.util.ArrayList;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

/** Optional client-only view of synced authored rows, using the client's own bounded tags. */
final class ClassicMachineJeiCategory extends AbstractRecipeCategory<ClassicMachineRecipe> {
    static final RecipeType<ClassicMachineRecipe> LATHE = RecipeType.create(ModIdentity.MOD_ID, "lathe", ClassicMachineRecipe.class);
    static final RecipeType<ClassicMachineRecipe> ARC_FURNACE = RecipeType.create(ModIdentity.MOD_ID, "arc_furnace", ClassicMachineRecipe.class);
    static final RecipeType<ClassicMachineRecipe> CUTTING = RecipeType.create(ModIdentity.MOD_ID, "cutting", ClassicMachineRecipe.class);
    private final IDrawable arrow;
    private final RecipeCostCaption cost;
    static final RecipeType<ClassicMachineRecipe> CRYSTALLIZER = RecipeType.create(ModIdentity.MOD_ID, "crystallizing", ClassicMachineRecipe.class);
    static final RecipeType<ClassicMachineRecipe> CHEMICAL_REACTOR = RecipeType.create(ModIdentity.MOD_ID, "chemical_reacting", ClassicMachineRecipe.class);
    static final RecipeType<ClassicMachineRecipe> PRECISION_LASER_ETCHER = RecipeType.create(ModIdentity.MOD_ID, "laser_etching", ClassicMachineRecipe.class);
    static final RecipeType<ClassicMachineRecipe> CENTRIFUGE = RecipeType.create(ModIdentity.MOD_ID, "centrifuging", ClassicMachineRecipe.class);
    ClassicMachineJeiCategory(IGuiHelper helper, RecipeType<ClassicMachineRecipe> type, String block, ItemLike catalyst) {
        super(type, Component.translatable("block.advancedrocketrycommunity." + block),
                helper.createDrawableItemLike(catalyst), ClassicJeiLayout.WIDTH,
                type == CENTRIFUGE ? ClassicJeiLayout.CENTRIFUGE_HEIGHT : ClassicJeiLayout.HEIGHT);
        arrow = helper.getRecipeArrow();
        cost = ClassicJeiLayout.costCaption(ClassicJeiLayout.costY(getRecipeType() == CENTRIFUGE));
    }
    @Override public void setRecipe(IRecipeLayoutBuilder builder, ClassicMachineRecipe recipe, IFocusGroup focuses) {
        var alternatives = recipe.resolveInputs();
        var special = recipe.special().orElse(null);
        for (int index = 0; index < alternatives.size(); index++) {
            var stacks = new ArrayList<ItemStack>();
            for (String id : alternatives.get(index)) {
                stacks.add(new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.tryParse(id)), recipe.rows().itemInputs().get(index).count()));
            }
            if (special != null && index == 0) {
                // The subject leaves as its changed self in the first output slot, never as a second Item.
                var inputs = stacks.stream().map(special::previewInput).toList();
                var input = builder.addInputSlot(4, 4).setStandardSlotBackground().addItemStacks(inputs);
                var output = builder.addOutputSlot(132, 4).setStandardSlotBackground()
                        .addItemStacks(stacks.stream().map(special::preview).toList())
                        .addRichTooltipCallback((view, tooltip) -> tooltip.add(Component.translatable("jei.advancedrocketrycommunity.special_subject")));
                builder.createFocusLink(input, output);
                continue;
            }
            var slot = builder.addInputSlot(4, 4 + index * 18).setStandardSlotBackground().addItemStacks(stacks);
            if (stacks.stream().anyMatch(stack -> BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(ModIdentity.id("laser_lens")))
                    && recipe.rows().type().equals("advancedrocketrycommunity:laser_etching")) {
                slot.addRichTooltipCallback((view, tooltip) -> tooltip.add(Component.translatable("jei.advancedrocketrycommunity.retained")));
            }
        }
        int shift = special == null ? 0 : 1;
        for (int index = 0; index < recipe.rows().itemOutputs().size(); index++) {
            builder.addOutputSlot(132, 4 + (index + shift) * 18).setStandardSlotBackground().addItemStack(recipe.output(index));
        }
        for (int index = 0; index < recipe.rows().fluidInputs().size(); index++) {
            var row = recipe.rows().fluidInputs().get(index);
            builder.addInputSlot(30, 4 + index * 18).setStandardSlotBackground().setFluidRenderer(row.amount(), false, 16, 16)
                    .addFluidStack(BuiltInRegistries.FLUID.get(row.fluidId()), row.amount());
        }
        for (int index = 0; index < recipe.rows().fluidOutputs().size(); index++) {
            var row = recipe.rows().fluidOutputs().get(index);
            builder.addOutputSlot(106, 4 + index * 18).setStandardSlotBackground().setFluidRenderer(row.amount(), false, 16, 16)
                    .addFluidStack(BuiltInRegistries.FLUID.get(row.fluidId()), row.amount());
        }
        for (int index = 0; index < recipe.rows().chanceOutputs().size(); index++) {
            var row = recipe.rows().chanceOutputs().get(index);
            builder.addOutputSlot(ClassicJeiLayout.chanceX(index), ClassicJeiLayout.chanceY(index)).setStandardSlotBackground()
                    .addItemStack(new ItemStack(BuiltInRegistries.ITEM.get(row.itemId()), row.count()))
                    .addRichTooltipCallback((slot, tooltip) -> {
                        tooltip.add(Component.translatable("jei.advancedrocketrycommunity.chance", row.weight()));
                        if (recipe.getId().equals(ModIdentity.id("centrifuging_enriched_lava"))) {
                            tooltip.add(Component.translatable("jei.advancedrocketrycommunity.iridium_cap"));
                        }
                    });
        }
    }
    @Override public void draw(ClassicMachineRecipe recipe, IRecipeSlotsView slots, GuiGraphics graphics, double mouseX, double mouseY) {
        arrow.draw(graphics, 63, 25);
        var font = Minecraft.getInstance().font;
        graphics.drawString(font, cost.display(costCaption(recipe), font::width),
                cost.left(), cost.top(), 0xFF555555, false);
    }

    @Override public void getTooltip(ITooltipBuilder tooltip, ClassicMachineRecipe recipe, IRecipeSlotsView slots,
                                     double mouseX, double mouseY) {
        var font = Minecraft.getInstance().font;
        if (!cost.contains(mouseX, mouseY, font.lineHeight)) {
            return;
        }
        cost.overflowTooltip(costCaption(recipe), font::width, mouseX, mouseY, font.lineHeight)
                .ifPresent(caption -> tooltip.addAll(font.getSplitter().splitLines(caption, cost.width(), Style.EMPTY)));
    }

    private static Component costCaption(ClassicMachineRecipe recipe) {
        return RecipeCostCaption.text(recipe.rows().processingTicks(), recipe.rows().energyPerTick());
    }

    @Override public ResourceLocation getRegistryName(ClassicMachineRecipe recipe) { return recipe.getId(); }
}
