package com.govee.base_h71xx.recommend;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSceneRecommendSpConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneRecommendSpConfig.kt\ncom/govee/base_h71xx/recommend/SceneRecommendSpConfig\n+ 2 KtEx.kt\ncom/govee/base_h71xx/base/utils/KtExKt\n*L\n1#1,82:1\n57#2:83\n*S KotlinDebug\n*F\n+ 1 SceneRecommendSpConfig.kt\ncom/govee/base_h71xx/recommend/SceneRecommendSpConfig\n*L\n79#1:83\n*E\n"})
/* loaded from: classes9.dex */
public final class SceneRecommendSpConfig extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static SceneRecommendSpConfig instance;

    @NotNull
    private HashMap<String, Boolean> hasShowNewFlagMaps = new HashMap<>();

    @NotNull
    private HashMap<String, Boolean> hasSelectAutoFlagMaps = new HashMap<>();

    @NotNull
    private HashMap<String, String> autoFlagRecommend = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final SceneRecommendSpConfig a() {
            return SceneRecommendSpConfig.instance;
        }

        @NotNull
        public final synchronized SceneRecommendSpConfig b() {
            if (a() != null) {
                SceneRecommendSpConfig sceneRecommendSpConfigA = a();
                Intrinsics.checkNotNull(sceneRecommendSpConfigA);
                return sceneRecommendSpConfigA;
            }
            SceneRecommendSpConfig sceneRecommendSpConfig = (SceneRecommendSpConfig) StorageInfra.get(SceneRecommendSpConfig.class);
            if (sceneRecommendSpConfig == null) {
                sceneRecommendSpConfig = new SceneRecommendSpConfig();
                sceneRecommendSpConfig.writeDef();
            }
            c(sceneRecommendSpConfig);
            return sceneRecommendSpConfig;
        }

        public final void c(@Nullable SceneRecommendSpConfig sceneRecommendSpConfig) {
            SceneRecommendSpConfig.instance = sceneRecommendSpConfig;
        }

        private Companion() {
        }
    }

    public final void clearAtoFlagRecommend(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.autoFlagRecommend.remove(sku + "_" + device);
        writeDef();
    }

    @Nullable
    public final AutoSceneRecommend.Scence getAtoFlagRecommend(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        String str = this.autoFlagRecommend.get(sku + "_" + device);
        if (str == null || str.length() == 0) {
            return null;
        }
        return (AutoSceneRecommend.Scence) new Gson().fromJson(str, new TypeToken<AutoSceneRecommend.Scence>() { // from class: com.govee.base_h71xx.recommend.SceneRecommendSpConfig$getAtoFlagRecommend$$inlined$toObject$1
        }.getType());
    }

    public final boolean getHasSelectAutoFlag(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Boolean bool = this.hasSelectAutoFlagMaps.get(sku);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getHasShowNewFlag(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Boolean bool = this.hasShowNewFlagMaps.get(sku);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final void setAtoFlagRecommend(@Nullable String str, @Nullable String str2, @NotNull AutoSceneRecommend.Scence scence) {
        Intrinsics.checkNotNullParameter(scence, "scence");
        this.autoFlagRecommend.put(str + "_" + str2, KtExKt.toJson(scence));
        writeDef();
    }

    public final void setHasSelectAutoFlag(@NotNull String sku, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.hasSelectAutoFlagMaps.put(sku, Boolean.valueOf(z2));
        writeDef();
    }

    public final void setHasShowNewFlag(@NotNull String sku, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.hasShowNewFlagMaps.put(sku, Boolean.valueOf(z2));
        writeDef();
    }
}