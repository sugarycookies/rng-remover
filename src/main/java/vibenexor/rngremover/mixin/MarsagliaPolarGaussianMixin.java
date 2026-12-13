package vibenexor.rngremover.mixin;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.MarsagliaPolarGaussian;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vibenexor.rngremover.RNGData;

@Mixin(MarsagliaPolarGaussian.class)
public abstract class MarsagliaPolarGaussianMixin {
    @Shadow
    @Final
    public RandomSource randomSource;

    @Shadow
    private double nextNextGaussian;

    @Shadow
    private boolean haveNextNextGaussian;

    @Inject(method = "nextGaussian", at = @At("HEAD"), cancellable = true)
    private void rngremover$nextGaussian(CallbackInfoReturnable<Double> cir) {
        if (RNGData.disableGaussian) {
            cir.setReturnValue(RNGData.gaussianValue);
        } else if (RNGData.disableXoroshiro || RNGData.disableLegacy || RNGData.disableThreadSafeLegacy || RNGData.disableSingleThreaded) {
            if (haveNextNextGaussian) {
                haveNextNextGaussian = false;
                cir.setReturnValue(nextNextGaussian);
            } else {
                double x;
                double y;
                double radiusSquared;
                byte i = 0;
                do {
                    x = (double)2.0F * randomSource.nextDouble() - (double)1.0F;
                    y = (double)2.0F * randomSource.nextDouble() - (double)1.0F;
                    radiusSquared = Mth.square(x) + Mth.square(y);
                    i++;
                    if (i >= 7) {
                        radiusSquared = Math.clamp(radiusSquared, Double.MIN_NORMAL, 0.9999999999999999);
                        break;
                    }
                } while(radiusSquared >= (double)1.0F || radiusSquared == (double)0.0F);

                double multiplier = Math.sqrt((double)-2.0F * Math.log(radiusSquared) / radiusSquared);
                nextNextGaussian = y * multiplier;
                haveNextNextGaussian = true;
                cir.setReturnValue(x * multiplier);
            }
        }
    }
}