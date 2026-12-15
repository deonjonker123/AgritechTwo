package com.misterd.agritechtwo;

import com.misterd.agritechtwo.block.ATBlocks;
import com.misterd.agritechtwo.blockentity.ATBlockEntities;
import com.misterd.agritechtwo.client.ber.PlanterBlockEntityRenderer;
import com.misterd.agritechtwo.client.ber.RaisedBedBlockEntityRenderer;
import com.misterd.agritechtwo.datamap.ATDataMaps;
import com.misterd.agritechtwo.gui.ATMenuTypes;
import com.misterd.agritechtwo.gui.custom.CrateBlockScreen;
import com.misterd.agritechtwo.gui.custom.PlanterBlockScreen;
import com.misterd.agritechtwo.gui.custom.RaisedBedBlockScreen;
import com.misterd.agritechtwo.item.ATCreativeTab;
import com.misterd.agritechtwo.item.ATItems;
import com.misterd.agritechtwo.network.ATNetwork;
import com.misterd.agritechtwo.recipe.ATRecipe;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(AgritechTwo.MODID)
public class AgritechTwo {
    public static final String MODID = "agritechtwo";
    public static int RECIPE_REVISION = 0;

    public AgritechTwo(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        ATItems.register(modEventBus);
        ATBlocks.register(modEventBus);
        ATCreativeTab.register(modEventBus);
        ATBlockEntities.register(modEventBus);
        ATMenuTypes.register(modEventBus);
        ATNetwork.register(modEventBus);
        ATRecipe.register(modEventBus);
        ATDataMaps.register(modEventBus);
        Config.register(modContainer);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @SubscribeEvent
    public void onServerReload(AddServerReloadListenersEvent event) {
        event.addListener(Identifier.fromNamespaceAndPath(MODID, "recipe_revision_tracker"),
                new SimplePreparableReloadListener<Void>() {
                    @Override
                    protected Void prepare(ResourceManager manager, ProfilerFiller profiler) {
                        return null;
                    }
                    @Override
                    protected void apply(Void object, ResourceManager manager, ProfilerFiller profiler) {
                        RECIPE_REVISION++;
                    }
                });
    }

    @EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }

        @SubscribeEvent
        public static void registerClientObjects(RegisterEvent event) {
            event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper -> {
                ber(helper, "planter_block_be", PlanterBlockEntityRenderer::new);
                ber(helper, "raised_bed_block_be", RaisedBedBlockEntityRenderer::new);
            });
            event.register(ClientRegistries.MENU_SCREEN, helper -> {
                screen(helper, ATMenuTypes.PLANTER_BLOCK_MENU, PlanterBlockScreen::new);
                screen(helper, ATMenuTypes.RAISED_BED_BLOCK_MENU, RaisedBedBlockScreen::new);
                screen(helper, ATMenuTypes.CRATE_BLOCK_MENU, CrateBlockScreen::new);
            });
        }

        private static <B extends BlockEntity, S extends BlockEntityRenderState> void ber(RegisterEvent.RegisterHelper<BlockEntityRendererProvider<?, ?>> helper, String name, BlockEntityRendererProvider<B, S> provider) {
            helper.register(Identifier.fromNamespaceAndPath(MODID, name), provider);
        }

        private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void screen(RegisterEvent.RegisterHelper<MenuScreens.ScreenConstructor<?, ?>> helper, DeferredHolder<MenuType<?>, MenuType<M>> menu, MenuScreens.ScreenConstructor<M, U> constructor) {
            helper.register(menu.getId(), constructor);
        }

        @SubscribeEvent
        public static void onRegisterStandaloneModels(ModelEvent.RegisterStandalone event) {
            PlanterBlockEntityRenderer.onRegisterStandaloneModels(event);
        }
    }
}