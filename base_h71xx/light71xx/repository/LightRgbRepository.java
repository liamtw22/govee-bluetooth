package com.govee.base_h71xx.light71xx.repository;

import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.vm.BaseRepository;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightRgbRepository extends BaseRepository {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f77610c = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String f77611d = "NightLight";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final Lazy f77612a = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LightRgbRepository.i();
        }
    });

    /* renamed from: b, reason: collision with root package name */
    private boolean f77613b = true;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LightRgbSp i() {
        return LightRgbSp.Companion.a();
    }

    public static /* synthetic */ int loadLocalBrightness$default(LightRgbRepository lightRgbRepository, String str, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 100;
        }
        return lightRgbRepository.d(str, i2);
    }

    public static /* synthetic */ ModeDiy loadLocalDiyParams$default(LightRgbRepository lightRgbRepository, String str, ModeDiy modeDiy, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            modeDiy = new ModeDiy(0, 0, null, 7, null);
        }
        return lightRgbRepository.e(str, modeDiy);
    }

    public static /* synthetic */ ModeColor loadLocalModeColor$default(LightRgbRepository lightRgbRepository, String str, ModeColor modeColor, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            int i3 = 0;
            modeColor = new ModeColor(i3, i3, 3, null);
        }
        return lightRgbRepository.f(str, modeColor);
    }

    public static /* synthetic */ ModeScene loadLocalModeScene$default(LightRgbRepository lightRgbRepository, String str, ModeScene modeScene, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            modeScene = new ModeScene(0, 1, null);
        }
        return lightRgbRepository.g(str, modeScene);
    }

    public static /* synthetic */ int loadLocalSubMode$default(LightRgbRepository lightRgbRepository, String str, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = LightSubMode.COLOR.getByteValue();
        }
        return lightRgbRepository.h(str, i2);
    }

    @NotNull
    public final LightRgbSp b() {
        return (LightRgbSp) this.f77612a.getValue();
    }

    public final boolean c() {
        return this.f77613b;
    }

    public final int d(@Nullable String str, int i2) {
        if (str != null) {
            return b().getLightBrightness(str);
        }
        UtlisKt.loge("NightLight", "loadLocalBrightness  sku null");
        return i2;
    }

    @NotNull
    public final ModeDiy e(@Nullable String str, @NotNull ModeDiy modeDiy) {
        Intrinsics.checkNotNullParameter(modeDiy, "default");
        if (str == null) {
            UtlisKt.loge("NightLight", "loadLocalDiyParams  sku null");
            return modeDiy;
        }
        ModeDiy diyParams = b().getDiyParams(str);
        if (diyParams.f().isEmpty()) {
            UtlisKt.loge("NightLight", "loadLocalDiyParam  getDefaultColors");
            diyParams.k(ModeDiy.f77595e.a());
        }
        UtlisKt.logd("NightLight", "加载diy参数:" + KtExKt.toJson(diyParams));
        return diyParams;
    }

    @NotNull
    public final ModeColor f(@Nullable String str, @NotNull ModeColor modeColor) {
        Intrinsics.checkNotNullParameter(modeColor, "default");
        if (str == null) {
            UtlisKt.loge("NightLight", "loadLocalModeColor  sku null");
            return modeColor;
        }
        ModeColor lightModeColor = b().getLightModeColor(str);
        UtlisKt.logd("NightLight", "加载color参数:" + KtExKt.toJson(lightModeColor));
        return lightModeColor;
    }

    @NotNull
    public final ModeScene g(@Nullable String str, @NotNull ModeScene modeScene) {
        Intrinsics.checkNotNullParameter(modeScene, "default");
        if (str == null) {
            UtlisKt.loge("NightLight", "loadLocalModeScene  sku null");
            return modeScene;
        }
        ModeScene lightModeScene = b().getLightModeScene(str);
        UtlisKt.logd("NightLight", "加载scene参数:" + KtExKt.toJson(lightModeScene));
        return lightModeScene;
    }

    public final int h(@Nullable String str, int i2) {
        if (str != null) {
            return b().getLightSubMode(str);
        }
        UtlisKt.loge("NightLight", "loadLocalSubMode  sku null");
        return i2;
    }

    public final void j(@Nullable String str, @Nullable ModeDiy modeDiy) {
        if (!this.f77613b || modeDiy == null || str == null) {
            return;
        }
        UtlisKt.logd("NightLight", "缓存diy参数:" + KtExKt.toJson(modeDiy));
        b().saveDiyParams(str, modeDiy);
    }

    public final void k(@Nullable String str, int i2) {
        if (this.f77613b && str != null) {
            UtlisKt.logd("NightLight", "saveLocalBrightness  brightness :" + i2);
            b().saveLightBrightness(str, i2);
        }
    }

    public final void l(@Nullable String str, @Nullable ModeColor modeColor) {
        if (this.f77613b && str != null) {
            UtlisKt.logd("NightLight", "缓存颜色模式:" + (modeColor != null ? KtExKt.toJson(modeColor) : null));
            if (modeColor != null) {
                b().saveLightModeColor(str, modeColor);
            }
        }
    }

    public final void m(@Nullable String str, @Nullable ModeScene modeScene) {
        if (this.f77613b && str != null) {
            UtlisKt.logd("NightLight", "缓存场景模式:" + (modeScene != null ? KtExKt.toJson(modeScene) : null));
            if (modeScene != null) {
                b().saveLightModeScene(str, modeScene);
            }
        }
    }

    public final void n(@Nullable String str, int i2) {
        if (this.f77613b && str != null) {
            UtlisKt.logd("NightLight", "saveLocalSubMode subMode :" + i2);
            b().saveLightSubMode(str, i2);
        }
    }

    public final void o(boolean z2) {
        this.f77613b = z2;
    }
}