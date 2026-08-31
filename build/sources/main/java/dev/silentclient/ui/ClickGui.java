package dev.silentclient.ui;

import dev.silentclient.SilentClient;
import dev.silentclient.core.Module;
import net.minecraft.client.gui.GuiScreen;

import java.awt.Color;
import java.io.IOException;
import java.util.List;

public class ClickGui extends GuiScreen {

    private final SilentClient silentClient;

    public ClickGui(SilentClient silentClient) {
        this.silentClient = silentClient;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawString(mc.fontRendererObj, "SilentClient ClickGUI", 10, 10, Color.WHITE.getRGB());

        List<Module> modules = silentClient.getModuleManager().getModules();
        int y = 30;
        for (Module module : modules) {
            drawString(mc.fontRendererObj, module.getName(), 20, y, Color.LIGHT_GRAY.getRGB());
            y += 12;
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        super.keyTyped(typedChar, keyCode);
        if (keyCode == 1) {
            mc.displayGuiScreen(null);
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
