package dev.silentclient;

import dev.silentclient.core.Module;
import dev.silentclient.core.ModuleManager;
import dev.silentclient.ui.ClickGui;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = SilentClient.MOD_ID, name = SilentClient.MOD_NAME, version = SilentClient.VERSION)
public class SilentClient {

    public static final String MOD_ID = "silentclient";
    public static final String MOD_NAME = "SilentClient";
    public static final String VERSION = "1.0.0";

    private static SilentClient instance;
    private final ModuleManager moduleManager = new ModuleManager();

    @Mod.Instance(MOD_ID)
    public static SilentClient INSTANCE;

    public static SilentClient getInstance() {
        return instance;
    }

    public SilentClient() {
        instance = this;
    }

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Register your config / resources here.
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Initialize modules and GUI here.
        moduleManager.register(new Module("TestModule"));
        Minecraft.getMinecraft().displayGuiScreen(new ClickGui(this));
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        // Optional post init logic.
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }
}
