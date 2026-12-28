package dev.featherweight.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.featherweight.Config;
import dev.featherweight.Hooks;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FramerateLimitTracker.class)
public class FramerateTrackerMixin {
    @ModifyReturnValue(method = "getFramerateLimit", at = @At("RETURN"))
    private int featherweight$limit(int original) {
        Hooks.seen("background FPS limit");
        if (Config.UNFOCUSED_FPS == 0 || Minecraft.getInstance().isWindowActive()) {
            return original;
        }
        return Math.min(original, Config.UNFOCUSED_FPS);
    }
}
