package dev.featherweight.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.featherweight.Config;
import dev.featherweight.Hooks;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderDispatcher.class)
public class EntityCullMixin {
    // Matched by name only: 26.3 added a parameter to shouldRender.
    @ModifyReturnValue(method = "shouldRender", at = @At("RETURN"))
    private boolean featherweight$cull(boolean visible,
            @Local(argsOnly = true) Entity entity,
            @Local(argsOnly = true, ordinal = 0) double camX,
            @Local(argsOnly = true, ordinal = 1) double camY,
            @Local(argsOnly = true, ordinal = 2) double camZ) {
        Hooks.seen("entity culling");
        if (!visible || entity.hasCustomName() || entity.isCurrentlyGlowing()) {
            return visible;
        }
        int limit;
        if (entity instanceof ItemEntity) {
            limit = Config.ITEM_DISTANCE;
        } else if (entity instanceof ExperienceOrb) {
            limit = Config.XP_ORB_DISTANCE;
        } else if (entity instanceof ItemFrame) {
            limit = Config.ITEM_FRAME_DISTANCE;
        } else if (entity instanceof ArmorStand) {
            limit = Config.ARMOR_STAND_DISTANCE;
        } else {
            return visible;
        }
        return limit == 0 || entity.distanceToSqr(camX, camY, camZ) <= (double) limit * limit;
    }
}
