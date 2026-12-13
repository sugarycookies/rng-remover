package vibenexor.rngremover;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RNGRemover implements ModInitializer {

  public static final String MOD_ID = "rng-remover";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			dispatcher.register(Commands.literal("getrngstate").executes(context -> {
				Component xor;
				String xors = Long.toString(RNGData.xoroshiroSeed);
				Component leg;
				String legs = Long.toString(RNGData.legacySeed);
				Component sin;
				String sins = Long.toString(RNGData.singleThreadedSeed);
				Component thr;
				String thrs = Long.toString(RNGData.threadSafeLegacySeed);
				Component gau;
				String gaus = Double.toString(RNGData.gaussianValue);
				Component uuid;
				Component farl;
				Component fstr;
				Component fnoi;
				Component fnch;
				String ncho = Byte.toString(RNGData.noiseChoice);
				if (RNGData.disableXoroshiro) {
					xor = Component.translatable("generic.disabled");
				} else {
                    xor = Component.translatable("generic.enabled");
                }
                if (RNGData.disableLegacy) {
					leg = Component.translatable("generic.disabled");
				} else {
                    leg = Component.translatable("generic.enabled");
                }
                if (RNGData.disableSingleThreaded) {
					sin = Component.translatable("generic.disabled");
				} else {
                    sin = Component.translatable("generic.enabled");
                }
                if (RNGData.disableThreadSafeLegacy) {
					thr = Component.translatable("generic.disabled");
				} else {
                    thr = Component.translatable("generic.enabled");
                }
                if (RNGData.disableGaussian) {
					gau = Component.translatable("generic.disabled");
				} else {
                    gau = Component.translatable("generic.enabled");
                }
                if (RNGData.forceUUIDsRandom) {
					uuid = Component.translatable("generic.on");
				} else {
                    uuid = Component.translatable("generic.off");
                }
				if (RNGData.unfixFarlands) {
					farl = Component.translatable("generic.on");
				} else {
					farl = Component.translatable("generic.off");
				}
				if (RNGData.forceStructureSpawn) {
					fstr = Component.translatable("generic.on");
				} else {
					fstr = Component.translatable("generic.off");
				}
				if (RNGData.forceNoiseRepeat) {
					fnoi = Component.translatable("generic.on");
				} else {
					fnoi = Component.translatable("generic.off");
				}
				if (RNGData.forceNoiseChoice) {
					fnch = Component.translatable("generic.on");
				} else {
					fnch = Component.translatable("generic.off");
				}
                context.getSource().sendSuccess(() -> Component.translatable("commands.getrngstate", xor, xors, leg, legs, sin, sins, thr, thrs, gau, gaus, uuid, farl, fstr, fnoi, fnch, ncho), false);
				return 1;
			}));
		});
	}

	public static Identifier id(String path) {

		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
