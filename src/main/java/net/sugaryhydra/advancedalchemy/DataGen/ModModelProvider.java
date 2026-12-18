package net.sugaryhydra.advancedalchemy.DataGen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.sugaryhydra.advancedalchemy.AdvancedAlchemy;
import net.sugaryhydra.advancedalchemy.block.ModBlocks;
import net.sugaryhydra.advancedalchemy.item.ModItems;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, AdvancedAlchemy.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.SHULKERGUTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.WITHERBONE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ANCIENTCELL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.ELDERSPIKE.get(), ModelTemplates.FLAT_ITEM);

        itemModels.createFlatItemModel(ModItems.SLINGSHOT.get(), ModelTemplates.BOW);
        itemModels.generateBow(ModItems.SLINGSHOT.get());

        blockModels.createTrivialCube(ModBlocks.GLAUCOUS_LOG.get());
    }
}
