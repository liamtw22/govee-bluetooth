package com.govee.base_h71xx.light71xx.repository;

import android.text.TextUtils;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightRgbSp extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static LightRgbSp sp;

    @NotNull
    private HashMap<String, ModeColor> mLightModeColorMaps = new HashMap<>();

    @NotNull
    private HashMap<String, ModeScene> mLightModeSceneMaps = new HashMap<>();

    @NotNull
    private HashMap<String, ModeDiy> mDiyParamsMaps = new HashMap<>();

    @NotNull
    private HashMap<String, Integer> mLightBrightnessMaps = new HashMap<>();

    @NotNull
    private HashMap<String, Integer> mLightSubModeMaps = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LightRgbSp a() {
            if (b() == null) {
                LightRgbSp lightRgbSp = (LightRgbSp) StorageInfra.get(LightRgbSp.class);
                if (lightRgbSp == null) {
                    lightRgbSp = new LightRgbSp();
                    lightRgbSp.writeDef();
                }
                c(lightRgbSp);
            }
            LightRgbSp lightRgbSpB = b();
            Intrinsics.checkNotNull(lightRgbSpB);
            return lightRgbSpB;
        }

        @Nullable
        public final LightRgbSp b() {
            return LightRgbSp.sp;
        }

        public final void c(@Nullable LightRgbSp lightRgbSp) {
            LightRgbSp.sp = lightRgbSp;
        }

        private Companion() {
        }
    }

    private final String getKey(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        return str + "_" + str2;
    }

    @NotNull
    public final ModeDiy getDiyParams(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        ModeDiy modeDiy = this.mDiyParamsMaps.get(sku);
        return modeDiy == null ? new ModeDiy(0, 0, null, 7, null) : modeDiy;
    }

    public final int getLightBrightness(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Integer num = this.mLightBrightnessMaps.get(sku);
        if (num != null) {
            return num.intValue();
        }
        return 100;
    }

    @NotNull
    public final ModeColor getLightModeColor(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        ModeColor modeColor = this.mLightModeColorMaps.get(sku);
        if (modeColor != null) {
            return modeColor;
        }
        int i2 = 0;
        return new ModeColor(i2, i2, 3, null);
    }

    @NotNull
    public final ModeScene getLightModeScene(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        ModeScene modeScene = this.mLightModeSceneMaps.get(sku);
        if (modeScene != null) {
            return modeScene;
        }
        return new ModeScene(0, 1, null);
    }

    public final int getLightSubMode(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Integer num = this.mLightSubModeMaps.get(sku);
        return num != null ? num.intValue() : LightSubMode.COLOR.getByteValue();
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final void saveDiyParams(@NotNull String sku, @NotNull ModeDiy modeDiy) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(modeDiy, "modeDiy");
        this.mDiyParamsMaps.put(sku, modeDiy);
        writeDef();
    }

    public final void saveLightBrightness(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.mLightBrightnessMaps.put(sku, Integer.valueOf(i2));
        writeDef();
    }

    public final void saveLightModeColor(@NotNull String sku, @NotNull ModeColor modeColor) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(modeColor, "modeColor");
        this.mLightModeColorMaps.put(sku, modeColor);
        writeDef();
    }

    public final void saveLightModeScene(@NotNull String sku, @NotNull ModeScene modeScene) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(modeScene, "modeScene");
        this.mLightModeSceneMaps.put(sku, modeScene);
        writeDef();
    }

    public final void saveLightSubMode(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.mLightSubModeMaps.put(sku, Integer.valueOf(i2));
        writeDef();
    }

    @NotNull
    public final ModeColor getLightModeColor(@NotNull String sku, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        ModeColor modeColor = this.mLightModeColorMaps.get(sku);
        if (modeColor != null) {
            return modeColor;
        }
        return new ModeColor(i2, 0, 2, null);
    }
}