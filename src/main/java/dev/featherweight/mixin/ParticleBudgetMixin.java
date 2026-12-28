package dev.featherweight.mixin;

import dev.featherweight.Config;
import dev.featherweight.Hooks;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleEngine.class)
public class ParticleBudgetMixin {
    @Unique private long featherweight$windowStart;
    @Unique private int featherweight$count;

    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void featherweight$budget(Particle particle, CallbackInfo ci) {
        Hooks.seen("particle budget");
        if (Config.PARTICLES_PER_TICK == 0) {
            return;
        }
        long now = System.nanoTime();
        if (now - featherweight$windowStart >= 50_000_000L) { // one tick
            featherweight$windowStart = now;
            featherweight$count = 0;
        }
        if (++featherweight$count > Config.PARTICLES_PER_TICK) {
            ci.cancel();
        }
    }
}
