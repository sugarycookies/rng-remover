package vibenexor.rngremover.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.SharedConstants;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.synth.GradientNoise;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vibenexor.rngremover.RNGData;

import static java.lang.IO.print;

@Mixin(GradientNoise.class)
public class GradientNoiseMixin {
    @Final
    @Shadow
    protected byte[] perms;

    @Inject(method = "wrap", at = @At("HEAD"), cancellable = true)
    private static void rngremover$wrap(double x, CallbackInfoReturnable<Double> cir) {
        if (RNGData.unfixFarlands || SharedConstants.DEBUG_ENABLE_FARLANDS) {
            cir.setReturnValue(x);
        }
    }

    @Inject(method = "<init>(Lnet/minecraft/util/RandomSource;D)V", at = @At("TAIL"))
    private void rngremover$GradientNoise(RandomSource random, double noiseOffsetScale, CallbackInfo ci) {
        if (RNGData.forceNoiseChoice) {
            for (int i = 0; i < 256; i++) {
                perms[i] = RNGData.noiseChoice;
            }
        }
    }
}
