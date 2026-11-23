package net.itsthesky.upfall.content.gliding;

import net.itsthesky.upfall.Upfall;
import net.itsthesky.upfall.datagen.ModItemModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.world.item.ItemDisplayContext;

import java.util.List;

final class GlidingModels {
    private GlidingModels() {}

    static void itemModels(ModItemModelProvider models) {
        for (var glider : List.of(GliderItems.DOWN_GLIDER, GliderItems.DUSK_GLIDER)) {
            var icon = ItemModelUtils.plainModel(models.itemModels().createFlatItemModel(glider.get(), ModelTemplates.FLAT_ITEM));
            var inHand = ItemModelUtils.plainModel(Upfall.id("item/" + glider.getId().getPath() + "_3d"));
            models.blockModels().itemModelOutput.accept(glider.get(), ItemModelUtils.select(new DisplayContext(), inHand,
                    ItemModelUtils.when(List.of(ItemDisplayContext.GUI, ItemDisplayContext.FIXED), icon)));
        }
    }
}
