package com.workshopcraft.simplegolems.neoforge;

//? if neoforge {
/*import com.workshopcraft.simplegolems.SimpleGolems;
import com.workshopcraft.simplegolems.client.CookieHud;
import com.workshopcraft.simplegolems.client.GolemMesh;
import com.workshopcraft.simplegolems.client.GolemRenderer;
import com.workshopcraft.simplegolems.registry.ModContent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.minecraft.client.Minecraft;
import com.workshopcraft.simplegolems.client.ProgrammerScreen;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
//? if <26.4 {
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
//?}
import net.neoforged.neoforge.common.NeoForge;
//? if <1.21.4 {
/^import com.workshopcraft.simplegolems.client.GolemItemColours;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
^///?}

@Mod(value = SimpleGolems.MOD_ID, dist = Dist.CLIENT)
public class SimpleGolemsNeoForgeClient {
    //? if >=26.4 {
    /^private static <T extends net.minecraft.world.entity.Entity> net.minecraft.client.renderer.entity.EntityRendererProvider<?> entityRenderer(net.minecraft.client.renderer.entity.EntityRendererProvider<T> p) {
        return p;
    }

    private static <M extends net.minecraft.world.inventory.AbstractContainerMenu, U extends net.minecraft.client.gui.screens.Screen & net.minecraft.client.gui.screens.inventory.MenuAccess<M>> net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<?, ?> menuScreen(net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<M, U> f) {
        return f;
    }
    ^///?}
    public SimpleGolemsNeoForgeClient(IEventBus modBus) {
        modBus.addListener((EntityRenderersEvent.RegisterLayerDefinitions e) -> e.registerLayerDefinition(GolemRenderer.LAYER, GolemMesh::create));
        //? if >=26.4 {
        /^// 26.4 renderers and menu screens live in client registries, keyed by the entity or menu type id
        modBus.addListener((net.neoforged.neoforge.registries.RegisterEvent e) -> {
            e.register(net.minecraft.client.core.registries.ClientRegistries.ENTITY_RENDERER, SimpleGolems.id("golem"), () -> entityRenderer(GolemRenderer::new));
            e.register(net.minecraft.client.core.registries.ClientRegistries.MENU_SCREEN, SimpleGolems.id("programmer"), () -> menuScreen(ProgrammerScreen::new));
        });
        ^///?} else {
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> e.registerEntityRenderer(ModContent.GOLEM_ENTITY, GolemRenderer::new));
        modBus.addListener((RegisterMenuScreensEvent e) -> e.register(ModContent.PROGRAMMER_MENU, ProgrammerScreen::new));
        //?}
        //? if <1.21.4 {
        /^modBus.addListener((RegisterColorHandlersEvent.Item e) -> e.register(GolemItemColours::colour, ModContent.GOLEM));
        modBus.addListener((FMLClientSetupEvent e) -> e.enqueueWork(() ->
                ItemProperties.register(ModContent.GOLEM, SimpleGolems.id("job"), (stack, level, entity, seed) -> GolemItemColours.job(stack))));
        ^///?}
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> CookieHud.tick(Minecraft.getInstance()));
    }
}
*///?}
