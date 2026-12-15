package com.workshopcraft.simplegolems.fabric;

//? if fabric {
import com.workshopcraft.simplegolems.client.CookieHud;
import com.workshopcraft.simplegolems.client.GolemMesh;
import com.workshopcraft.simplegolems.client.GolemRenderer;
import com.workshopcraft.simplegolems.registry.ModContent;
import com.workshopcraft.simplegolems.client.ProgrammerScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? if >=26.4 {
/*import com.workshopcraft.simplegolems.SimpleGolems;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
*///?} else {
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
//?}
import net.minecraft.client.gui.screens.MenuScreens;
//? if >=1.21.2 {
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
//?} else {
/*import com.workshopcraft.simplegolems.SimpleGolems;
import com.workshopcraft.simplegolems.client.GolemItemColours;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.renderer.item.ItemProperties;
*///?}

public class SimpleGolemsFabricClient implements ClientModInitializer {
    //? if >=26.4 {
    /*private static <T extends net.minecraft.world.entity.Entity> net.minecraft.client.renderer.entity.EntityRendererProvider<?> entityRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider<T> p) {
        return p;
    }

    private static <M extends net.minecraft.world.inventory.AbstractContainerMenu, U extends net.minecraft.client.gui.screens.Screen & net.minecraft.client.gui.screens.inventory.MenuAccess<M>> MenuScreens.ScreenConstructor<?, ?> menuScreen(MenuScreens.ScreenConstructor<M, U> f) {
        return f;
    }
    *///?}
    @Override
    public void onInitializeClient() {
        //? if >=1.21.2 {
        ModelLayerRegistry.registerModelLayer(GolemRenderer.LAYER, GolemMesh::create);
        //?} else {
        /*EntityModelLayerRegistry.registerModelLayer(GolemRenderer.LAYER, GolemMesh::create);
        ColorProviderRegistry.ITEM.register(GolemItemColours::colour, ModContent.GOLEM);
        ItemProperties.register(ModContent.GOLEM, SimpleGolems.id("job"), (stack, level, entity, seed) -> GolemItemColours.job(stack));
        *///?}
        //? if >=26.4 {
        /*// 26.4 renderers and menu screens live in client registries, keyed by the entity or menu type id
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, SimpleGolems.id("golem"), entityRenderer(GolemRenderer::new));
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, SimpleGolems.id("programmer"), menuScreen(ProgrammerScreen::new));
        *///?} else {
        EntityRendererRegistry.register(ModContent.GOLEM_ENTITY, GolemRenderer::new);
        MenuScreens.register(ModContent.PROGRAMMER_MENU, ProgrammerScreen::new);
        //?}
        ClientTickEvents.END_CLIENT_TICK.register(CookieHud::tick);
    }
}
//?}
