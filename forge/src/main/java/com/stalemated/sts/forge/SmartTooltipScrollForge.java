package com.stalemated.sts.forge;

import com.stalemated.sts.SmartTooltipScrollClient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(SmartTooltipScrollClient.MOD_ID)
@SuppressWarnings("removal")
public class SmartTooltipScrollForge {
    public SmartTooltipScrollForge() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            MinecraftForge.EVENT_BUS.addListener(this::onItemTooltip);
            FMLJavaModLoadingContext.get().getModEventBus().addListener(this::onRegisterKeyMappings);

            initClient();
        }
    }

    private void initClient() {
        SmartTooltipScrollClient.init();
    }

    private void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        ForgePlatformHelper.KEYBINDINGS.forEach(event::register);
    }

    private void onItemTooltip(ItemTooltipEvent event) {
        SmartTooltipScrollClient.onItemTooltip(event.getItemStack());
    }
}
