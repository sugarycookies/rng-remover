package vibenexor.rngremover.client.gui.screens;

import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.layouts.GridLayout;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LayoutSettings;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import vibenexor.rngremover.RNGData;
import vibenexor.rngremover.WorldDataRNGDataAccessor;
import vibenexor.rngremover.client.CreateWorldScreenRNGHaver;

import java.security.NoSuchAlgorithmException;

public class RNGOptionsScreen extends Screen {
    private static final Component TITLE = Component.translatable("options.RNGOptions.title");
    private static final Component GAUSSIAN = Component.translatable("options.RNGOptions.gaussian");
    private static final Component LEGACY = Component.translatable("options.RNGOptions.legacy");
    private static final Component SINGLE_THREADED = Component.translatable("options.RNGOptions.singleThreaded");
    private static final Component THREAD_SAFE = Component.translatable("options.RNGOptions.threadSafeLegacy");
    private static final Component XOROSHIRO = Component.translatable("options.RNGOptions.xoroshiro");

    private static final Tooltip GAUSSIAN_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.gaussian.tooltip"));
    private static final Tooltip LEGACY_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.legacy.tooltip"));
    private static final Tooltip SINGLE_THREADED_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.singleThreaded.tooltip"));
    private static final Tooltip THREAD_SAFE_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.threadSafeLegacy.tooltip"));
    private static final Tooltip XOROSHIRO_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.xoroshiro.tooltip"));

    private static final Component MOB_FIX = Component.translatable("options.RNGOptions.mobFix");
    private static final Tooltip MOB_FIX_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.mobFix.tooltip"));
    private static final Component UNFIX_FARLANDS = Component.translatable("options.RNGButton.farlands");
    private static final Tooltip UNFIX_FARLANDS_TOOLTIP = Tooltip.create(Component.translatable("options.RNGButton.farlands.tooltip"));
    private static final Component STRUCTURE_FIX = Component.translatable("options.RNGOptions.structureFix");
    private static final Tooltip STRUCTURE_FIX_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.structureFix.tooltip"));
    private static final Component FORCE_NOISE_REPETITION = Component.translatable("options.RNGOptions.noiseRepetition");
    private static final Tooltip FORCE_NOISE_REPETITION_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.noiseRepetition.tooltip"));
    private static final Component FORCE_NOISE_CHOICE = Component.translatable("options.RNGOptions.noiseChoice");
    private static final Tooltip FORCE_NOISE_CHOICE_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.noiseChoice.tooltip"));

    private static final Component XOROSHIRO_SEED = Component.translatable("options.RNGOptions.xoroshiroSeed");
    private static final Component LEGACY_SEED = Component.translatable("options.RNGOptions.legacySeed");
    private static final Component SINGLE_THREADED_SEED = Component.translatable("options.RNGOptions.singleThreadedSeed");
    private static final Component THREAD_SAFE_LEGACY_SEED = Component.translatable("options.RNGOptions.threadSafeLegacySeed");
    private static final Component GAUSSIAN_VALUE = Component.translatable("options.RNGOptions.gaussianValue");
    private static final Component NOISE_CHOICE = Component.translatable("options.RNGOptions.noiseChoicePick");

    private static final Tooltip XOROSHIRO_SEED_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.xoroshiroSeed.tooltip"));
    private static final Tooltip LEGACY_SEED_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.legacySeed.tooltip"));
    private static final Tooltip SINGLE_THREADED_SEED_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.singleThreadedSeed.tooltip"));
    private static final Tooltip THREAD_SAFE_LEGACY_SEED_TOOLIP = Tooltip.create(Component.translatable("options.RNGOptions.threadSafeLegacySeed.tooltip"));
    private static final Tooltip GAUSSIAN_VALUE_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.gaussianValue.tooltip"));
    private static final Tooltip NOISE_CHOICE_TOOLTIP = Tooltip.create(Component.translatable("options.RNGOptions.noiseChoicePick.tooltip"));

    private final Screen lastScreen;

    private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);

    private final RNGData uiRNGData;

    private final WorldCreationUiState state;

    public RNGOptionsScreen(final Screen lastScreen, WorldCreationUiState uiState) {
        super(TITLE);
        this.lastScreen = lastScreen;
        RNGData uiRNGData1 = new RNGData();
        if (uiState instanceof WorldDataRNGDataAccessor) {
            uiRNGData1 = ((WorldDataRNGDataAccessor)uiState).RNGState();
        }
        this.uiRNGData = uiRNGData1;
        this.state = uiState;
    }

    protected void init() {
        this.layout.addToHeader(new StringWidget(TITLE, this.font), LayoutSettings::alignHorizontallyCenter);

        GridLayout content = (GridLayout)this.layout.addToContents(new GridLayout(0, 0));
        GridLayout.RowHelper gridHelper = content.columnSpacing(8).rowSpacing(4).createRowHelper(2);
        gridHelper.addChild(this.createXoroshiroButton());
        gridHelper.addChild(this.createXoroshiroSeedButton());
        gridHelper.addChild(this.createLegacyButton());
        gridHelper.addChild(this.createLegacySeedButton());
        gridHelper.addChild(this.createSingleThreadedButton());
        gridHelper.addChild(this.createSingleThreadedSeedButton());
        gridHelper.addChild(this.createThreadSafeLegacyButton());
        gridHelper.addChild(this.createThreadSafeLegacySeedButton());
        gridHelper.addChild(this.createGaussianButton());
        gridHelper.addChild(this.createGaussianValueButton());
        gridHelper.addChild(this.createUUIDsButton());
        gridHelper.addChild(this.createFarlandsButton());
        gridHelper.addChild(this.createStructureButton());
        gridHelper.addChild(this.createNoiseRepetitionButton());
        gridHelper.addChild(this.createNoiseChoiceButton());
        gridHelper.addChild(this.createNoiseChoiceField());
        this.layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, (var1) -> this.onClose()).width(200).build());
        this.layout.visitWidgets((x$0) -> this.addRenderableWidget(x$0));
        this.state.onChanged();
        this.repositionElements();
    }

    private CycleButton<Boolean> createXoroshiroButton() {
        CycleButton<Boolean> xorButton = CycleButton.onOffBuilder(uiRNGData.disableXoroshiro()).withTooltip(value -> XOROSHIRO_TOOLTIP).create(XOROSHIRO, (var1, value) -> {
            uiRNGData.setDisableXoroshiro(value);
            this.state.onChanged();
        });
        xorButton.active = true;
        xorButton.setTooltip(XOROSHIRO_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            xorButton.setValue(((WorldDataRNGDataAccessor)data).getXoroshiroState());
        });
        return xorButton;
    }

    private EditBox createXoroshiroSeedButton() {
        EditBox xorSeeder = new EditBox(this.font, 150, 20, XOROSHIRO_SEED) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(XOROSHIRO_SEED);
            }
        };

        xorSeeder.setHint(XOROSHIRO_SEED);
        xorSeeder.setTooltip(XOROSHIRO_SEED_TOOLTIP);
        xorSeeder.setValue(String.valueOf(uiRNGData.xoroshiroSeed()));
        xorSeeder.setResponder((value) -> uiRNGData.setXoroshiroSeed(value));
        this.state.addListener((data) -> {
            this.onRNGChange();
            xorSeeder.setValue(((WorldDataRNGDataAccessor)data).getXoroshiroSeedS());
        });

        return xorSeeder;
    }

    private CycleButton<Boolean> createLegacyButton() {
        CycleButton<Boolean> legButton = CycleButton.onOffBuilder(uiRNGData.disableLegacy()).withTooltip(value -> LEGACY_TOOLTIP).create(LEGACY, (var1, value) -> {
            uiRNGData.setDisableLegacy(value);
            this.state.onChanged();
        });
        legButton.active = true;
        legButton.setTooltip(LEGACY_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            legButton.setValue(((WorldDataRNGDataAccessor)data).getLegacyState());
        });
        return legButton;
    }

    private EditBox createLegacySeedButton() {
        EditBox legSeeder = new EditBox(this.font, 150, 20, LEGACY_SEED) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(LEGACY_SEED);
            }
        };

        legSeeder.setHint(LEGACY_SEED);
        legSeeder.setTooltip(LEGACY_SEED_TOOLTIP);
        legSeeder.setValue(String.valueOf(uiRNGData.legacySeed()));
        legSeeder.setResponder((value) -> uiRNGData.setLegacySeed(value));
        this.state.addListener((data) -> {
            this.onRNGChange();
            legSeeder.setValue(((WorldDataRNGDataAccessor)data).getLegacySeedS());
        });

        return legSeeder;
    }

    private CycleButton<Boolean> createSingleThreadedButton() {
        CycleButton<Boolean> sinButton = CycleButton.onOffBuilder(uiRNGData.disableSingleThreaded()).withTooltip(value -> SINGLE_THREADED_TOOLTIP).create(SINGLE_THREADED, (var1, value) -> {
            uiRNGData.setDisableSingleThreaded(value);
            this.state.onChanged();
        });
        sinButton.active = true;
        sinButton.setTooltip(SINGLE_THREADED_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            sinButton.setValue(((WorldDataRNGDataAccessor)data).getSingleThreadedState());
        });
        return sinButton;
    }

    private EditBox createSingleThreadedSeedButton() {
        EditBox sinSeeder = new EditBox(this.font, 150, 20, SINGLE_THREADED_SEED) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(SINGLE_THREADED_SEED);
            }
        };

        sinSeeder.setHint(SINGLE_THREADED_SEED);
        sinSeeder.setTooltip(SINGLE_THREADED_SEED_TOOLTIP);
        sinSeeder.setValue(String.valueOf(uiRNGData.singleThreadedSeed()));
        sinSeeder.setResponder((value) -> uiRNGData.setSingleThreadedSeed(value));
        this.state.addListener((data) -> {
            sinSeeder.setValue(((WorldDataRNGDataAccessor)data).getSingleThreadedSeedS());
        });

        return sinSeeder;
    }

    private CycleButton<Boolean> createThreadSafeLegacyButton() {
        CycleButton<Boolean> thrButton = CycleButton.onOffBuilder(uiRNGData.disableThreadSafeLegacy()).withTooltip(value -> THREAD_SAFE_TOOLTIP).create(THREAD_SAFE, (var1, value) -> {
            uiRNGData.setDisableThreadSafeLegacy(value);
            this.state.onChanged();
        });
        thrButton.active = true;
        thrButton.setTooltip(THREAD_SAFE_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            thrButton.setValue(((WorldDataRNGDataAccessor)data).getThreadSafeLegacyState());
        });
        return thrButton;
    }

    private EditBox createThreadSafeLegacySeedButton() {
        EditBox thrSeeder = new EditBox(this.font, 150, 20, THREAD_SAFE_LEGACY_SEED) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(THREAD_SAFE_LEGACY_SEED);
            }
        };

        thrSeeder.setHint(THREAD_SAFE_LEGACY_SEED);
        thrSeeder.setTooltip(THREAD_SAFE_LEGACY_SEED_TOOLIP);
        thrSeeder.setValue(String.valueOf(uiRNGData.threadSafeLegacySeed()));
        thrSeeder.setResponder((value) -> uiRNGData.setThreadSafeLegacySeed(value));
        this.state.addListener((data) -> {
            this.onRNGChange();
            thrSeeder.setValue(((WorldDataRNGDataAccessor)data).getThreadSafeLegacySeedS());
        });

        return thrSeeder;
    }

    private CycleButton<Boolean> createGaussianButton() {
        CycleButton<Boolean> gauButton = CycleButton.onOffBuilder(uiRNGData.disableGaussian()).withTooltip(value -> GAUSSIAN_TOOLTIP).create(GAUSSIAN, (var1, value) -> {
            uiRNGData.setDisableGaussian(value);
            this.state.onChanged();
        });
        gauButton.active = true;
        gauButton.setTooltip(GAUSSIAN_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            gauButton.setValue(((WorldDataRNGDataAccessor)data).getGaussianState());
        });
        return gauButton;
    }

    private EditBox createGaussianValueButton() {
        EditBox gauSeeder = new EditBox(this.font, 150, 20, GAUSSIAN_VALUE) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(GAUSSIAN_VALUE);
            }
        };

        gauSeeder.setHint(GAUSSIAN_VALUE);
        gauSeeder.setTooltip(GAUSSIAN_VALUE_TOOLTIP);
        gauSeeder.setValue(String.valueOf(uiRNGData.gaussianValue()));
        gauSeeder.setResponder((value) -> {
            try {
                uiRNGData.setGaussianValue(value);
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        });
        this.state.addListener((data) -> {
            this.onRNGChange();
            gauSeeder.setValue(((WorldDataRNGDataAccessor)data).getGaussianValueS());
        });

        return gauSeeder;
    }

    private CycleButton<Boolean> createUUIDsButton() {
        CycleButton<Boolean> UUIDButton = CycleButton.onOffBuilder(uiRNGData.forceUUIDsRandom()).withTooltip(value -> MOB_FIX_TOOLTIP).create(MOB_FIX, (var1, value) -> {
            uiRNGData.setUUIDs(value);
            this.state.onChanged();
        });
        UUIDButton.active = true;
        UUIDButton.setTooltip(MOB_FIX_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            if (!((WorldDataRNGDataAccessor)data).getLegacyState()) {
                UUIDButton.active = false;
                UUIDButton.setValue(false);
            } else {
                UUIDButton.active = true;
            }
        });
        return UUIDButton;
    }

    private CycleButton<Boolean> createFarlandsButton() {
        CycleButton<Boolean> farlandsButton = CycleButton.onOffBuilder(uiRNGData.unfixFarlands()).withTooltip(value -> UNFIX_FARLANDS_TOOLTIP).create(UNFIX_FARLANDS, (var1, value) -> {
            uiRNGData.setUnfixFarlands(value);
            this.state.onChanged();
        });
        farlandsButton.active = true;
        farlandsButton.setTooltip(UNFIX_FARLANDS_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            farlandsButton.setValue(((WorldDataRNGDataAccessor)data).getUnfixFarlands());
        });
        return farlandsButton;
    }

    private CycleButton<Boolean> createStructureButton() {
        CycleButton<Boolean> structureButton = CycleButton.onOffBuilder(uiRNGData.forceStructuresSpawn()).withTooltip(value -> STRUCTURE_FIX_TOOLTIP).create(STRUCTURE_FIX, (var1, value) -> {
            uiRNGData.setForceStructureSpawn(value);
            this.state.onChanged();
        });
        structureButton.active = true;
        structureButton.setTooltip(STRUCTURE_FIX_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            if (!((WorldDataRNGDataAccessor)data).getLegacyState()) {
                structureButton.active = false;
                structureButton.setValue(false);
            } else {
                structureButton.active = true;
            }
        });
        return structureButton;
    }

    private CycleButton<Boolean> createNoiseRepetitionButton() {
        CycleButton<Boolean> noiseRepetitionButton = CycleButton.onOffBuilder(uiRNGData.forceNoiseRepeat()).withTooltip(value -> FORCE_NOISE_REPETITION_TOOLTIP).create(FORCE_NOISE_REPETITION, (var1, value) -> {
            uiRNGData.setForceNoiseRepeat(value);
            this.state.onChanged();
        });
        noiseRepetitionButton.active = true;
        noiseRepetitionButton.setTooltip(FORCE_NOISE_REPETITION_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            noiseRepetitionButton.setValue(((WorldDataRNGDataAccessor)data).getForceNoiseRepeat());
        });
        return noiseRepetitionButton;
    }

    private CycleButton<Boolean> createNoiseChoiceButton() {
        CycleButton<Boolean> noiseChoiceButton = CycleButton.onOffBuilder(uiRNGData.forceNoiseChoice()).withTooltip(value -> FORCE_NOISE_CHOICE_TOOLTIP).create(FORCE_NOISE_CHOICE, (var1, value) -> {
            uiRNGData.setForceNoiseChoice(value);
            this.state.onChanged();
        });
        noiseChoiceButton.active = true;
        noiseChoiceButton.setTooltip(FORCE_NOISE_CHOICE_TOOLTIP);
        this.state.addListener((data) -> {
            this.onRNGChange();
            noiseChoiceButton.setValue(((WorldDataRNGDataAccessor)data).getForceNoiseChoice());
        });
        return noiseChoiceButton;
    }

    private EditBox createNoiseChoiceField() {
        EditBox noiChoice = new EditBox(this.font, 150, 20, NOISE_CHOICE) {
            protected MutableComponent createNarrationMessage() {
                return super.createNarrationMessage().append(CommonComponents.NARRATION_SEPARATOR).append(NOISE_CHOICE);
            }
        };

        noiChoice.setHint(NOISE_CHOICE);
        noiChoice.setTooltip(NOISE_CHOICE_TOOLTIP);
        noiChoice.setValue(String.valueOf(uiRNGData.noiseChoice()));
        noiChoice.setResponder((value) -> uiRNGData.setNoiseChoice(value));
        this.state.addListener((data) -> {
            this.onRNGChange();
            noiChoice.setValue(((WorldDataRNGDataAccessor)data).getNoiseChoiceS());
        });

        return noiChoice;
    }

    protected void repositionElements() {
        this.layout.arrangeElements();
    }

    public void onClose() {
        if (this.lastScreen instanceof CreateWorldScreen) {
            ((CreateWorldScreenRNGHaver)this.lastScreen).uiStateOf(this.state);
        }
        this.minecraft.gui.setScreen(this.lastScreen);
    }
    //should also set WorldCreationUiState RNGData to equal uiRNGData

    public void onRNGChange() {
        long x = 1;
    }

    //if (this.state instanceof WorldDataRNGDataAccessor) {
    //            ((WorldDataRNGDataAccessor)this.state).setRNGState(uiRNGData);
    //        }
}
