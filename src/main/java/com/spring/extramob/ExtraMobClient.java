package com.spring.extramob;

import com.spring.extramob.entity.ModEntities;
import com.spring.extramob.entity.client.CubeMob.CubeMobModel;
import com.spring.extramob.entity.client.CubeMob.CubeMobRenderer;
import com.spring.extramob.entity.client.Giraffe.GiraffeModel;
import com.spring.extramob.entity.client.Giraffe.GiraffeRenderer;
import com.spring.extramob.entity.client.Giraffe.GiraffeSaddleModel;
import com.spring.extramob.entity.client.ModModelLayerLocations;
import com.spring.extramob.entity.client.PuffBall.PuffBallModel;
import com.spring.extramob.entity.client.PuffBall.PuffBallRenderer;
import com.spring.extramob.entity.client.Rock.RockModel;
import com.spring.extramob.entity.client.Rock.RockRenderer;
import com.spring.extramob.entity.client.Sanglier.BabySanglierModel;
import com.spring.extramob.entity.client.Sanglier.SanglierModel;
import com.spring.extramob.entity.client.Sanglier.SanglierModelAdult;
import com.spring.extramob.entity.client.Sanglier.SanglierRenderer;
import com.spring.extramob.entity.client.SeaHorse_Projectile.SeaHorse_Projectile_Model;
import com.spring.extramob.entity.client.SeaHorse_Projectile.SeaHorse_Projectile_Renderer;
import com.spring.extramob.entity.client.Seahorse.SeahorseModel;
import com.spring.extramob.entity.client.Seahorse.SeahorseRenderer;
import com.spring.extramob.entity.client.VoidProwler.VoidProwlerEyeModel;
import com.spring.extramob.entity.client.VoidProwler.VoidProwlerModel;
import com.spring.extramob.entity.client.VoidProwler.VoidProwlerMouthModel;
import com.spring.extramob.entity.client.VoidProwler.VoidProwlerRenderer;
import com.spring.extramob.entity.client.WarTurtle.WarTurtleModel;
import com.spring.extramob.entity.client.WarTurtle.WarTurtleRenderer;
import com.spring.extramob.keymapping.ModKeyMappings;
import com.spring.extramob.menu.ModMenuTypes;
import com.spring.extramob.menu.custom.WarTurtleScreen;
import com.spring.extramob.networking.packet.TestPacketC2S;
import com.spring.extramob.particles.ModParticles;
import com.spring.extramob.particles.TestParticle;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = ExtraMob.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = ExtraMob.MOD_ID, value = Dist.CLIENT)
public class ExtraMobClient {
    public ExtraMobClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        ModKeyMappings.register();
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        EntityRenderers.register(ModEntities.SANGLIER.get(), SanglierRenderer::new);
        EntityRenderers.register(ModEntities.VOIDPROWLER.get(), VoidProwlerRenderer::new);
        EntityRenderers.register(ModEntities.SEAHORSE.get(), SeahorseRenderer::new);
        EntityRenderers.register(ModEntities.SEAHORSE_PROJECTILE.get(), SeaHorse_Projectile_Renderer::new);


        EntityRenderers.register(ModEntities.CUBEMOB.get(), CubeMobRenderer::new);
        EntityRenderers.register(ModEntities.PUFFBALL.get(), PuffBallRenderer::new);
        EntityRenderers.register(ModEntities.WAR_TURTLE.get(), WarTurtleRenderer::new);
        EntityRenderers.register(ModEntities.GIRAFFE.get(), GiraffeRenderer::new);

        EntityRenderers.register(ModEntities.ROCK.get(), RockRenderer::new);
    }

    @SubscribeEvent
    public static void  registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(ModModelLayerLocations.SANGLIER, SanglierModelAdult::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.BABY_SANGLIER, BabySanglierModel::createBodyLayer);

        event.registerLayerDefinition(ModModelLayerLocations.VOIDPROWLER, VoidProwlerModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.VOIDPROWLER_EYE, VoidProwlerEyeModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.VOIDPROWLER_MOUTH, VoidProwlerMouthModel::createBodyLayer);

        event.registerLayerDefinition(ModModelLayerLocations.SEAHORSE, SeahorseModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.SEAHORSE_PROJECTILE, SeaHorse_Projectile_Model::createBodyLayer);

        event.registerLayerDefinition(ModModelLayerLocations.CUBEMOB, CubeMobModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.PUFFBALL, PuffBallModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.WARTURTLE, WarTurtleModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.WARTURTLE_ARMOR, WarTurtleModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.GIRAFFE, GiraffeModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayerLocations.GIRAFFE_SADDLE, GiraffeSaddleModel::createBodyLayer);

        event.registerLayerDefinition(ModModelLayerLocations.ROCK, RockModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event){
        event.register(ModMenuTypes.WARTURTLE_MENU.get(),WarTurtleScreen::new);
    }

    //Custom category
    public static final KeyMapping.Category EXAMPLE_CATEGORY = new KeyMapping.Category(Identifier.fromNamespaceAndPath("template", "category"));

    @SubscribeEvent
    public static void registerKeymapping(RegisterKeyMappingsEvent event){
        //category
        event.registerCategory(EXAMPLE_CATEGORY);

        //key
        event.register(ModKeyMappings.PRESS_TEST_KEY.get());
    }

    @SubscribeEvent
    public static void OnClientTick(ClientTickEvent.Post event){
        while(ModKeyMappings.PRESS_TEST_KEY.get().consumeClick()){
            ClientPacketDistributor.sendToServer(new TestPacketC2S("Spring",1));
        }
    }

    @SubscribeEvent
    public static void registerGUI(RegisterGuiLayersEvent event){
        event.registerAboveAll(Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID,"testgui"),(guiGraphics, deltaTracker) -> {
            int x = guiGraphics.guiWidth()/2;
            int y = guiGraphics.guiHeight();

            if(!Minecraft.getInstance().player.isCreative() && !Minecraft.getInstance().player.isSpectator()){
                for (int i = 0 ; i < 4; i++){
                    guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID,"testgui"),
                            16,16,0,0,x - 95 + i * 16,y-55,16,16);
                }
            }
        });
    }

    @SubscribeEvent
    public static void registerParticleFatory(RegisterParticleProvidersEvent event){
        event.registerSpriteSet(ModParticles.TEST_PARTICLE.get(), TestParticle.Provider::new);
    }

}
