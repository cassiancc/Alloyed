package com.molybdenum.alloyed.common.integration.rrv;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import com.molybdenum.alloyed.Alloyed;
import com.molybdenum.alloyed.common.registry.ModBlocks;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class ForgingClientRecipeType implements ReliableClientRecipeType {

    public static final ForgingClientRecipeType INSTANCE = new ForgingClientRecipeType();

    @Override
    public Component getDisplayName() {
        return Component.translatable("recipe.alloyed.forging");
    }

    @Override
    public int getDisplayWidth() {
        return 120;
    }

    @Override
    public int getDisplayHeight() {
        return 60;
    }

    @Override
    public @Nullable Identifier getGuiTexture() {
        return Alloyed.asResource("textures/gui/forge_gui_rrv.png");
    }

    @Override
    public int getPriority() {
        return 5;
    }

    @Override
    public Identifier getId() {
        return Alloyed.asResource("forging");
    }

    @Override
    public ItemStack getIcon() {
        return ModBlocks.FORGE.get().asItem().getDefaultInstance();
    }

    @Override
    public List<ItemStack> getCraftReferences() {
        return List.of(ModBlocks.FORGE.get().asItem().getDefaultInstance());
    }

}
