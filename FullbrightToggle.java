package dev.worldw1.fullbrighttoggle;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;

public final class FullbrightToggle implements ClientModInitializer {
  private static final Config C = new Config("resetOnLeave", "1", "brightness", "12");

  public static int num(String key, int fallback) {
    return switch (key) {
      case "resetOnLeave" -> C.number(key, fallback, 0, 1);
      case "brightness" -> C.number(key, fallback, 1, 30);
      default -> fallback;
    };
  }

  public static boolean enabled;

  public void onInitializeClient() {
    var key =
        KeyBindingHelper.registerKeyBinding(
            new KeyMapping("Fullbright Toggle", 66, KeyMapping.Category.MISC));
    ClientTickEvents.END_CLIENT_TICK.register(
        mc -> {
          var p = mc.player;
          if(p==null&&num("resetOnLeave",1)==1){enabled=false;while(key.consumeClick()){}return;}
          while (key.consumeClick()) {
            enabled = !enabled;
            if (p != null)
              p.displayClientMessage(
                  Component.literal("Fullbright " + (enabled ? "ON" : "OFF")), true);
          }
        });
  }
}
