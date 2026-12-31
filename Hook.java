package dev.worldw1.fullbrighttoggle.mixin;

import dev.worldw1.fullbrighttoggle.FullbrightToggle;
import net.minecraft.client.*;
import net.minecraft.client.gui.*;
import net.minecraft.world.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(net.minecraft.client.renderer.LightTexture.class)
public class Hook {
  @Redirect(
      method = "updateLightTexture",
      at = @At(value = "INVOKE", target = "Ljava/lang/Double;floatValue()F", ordinal = 1))
  private float brighten(Double value) {
    return FullbrightToggle.enabled
        ? Math.clamp(FullbrightToggle.num("brightness", 12), 1, 30)
        : value.floatValue();
  }
}
