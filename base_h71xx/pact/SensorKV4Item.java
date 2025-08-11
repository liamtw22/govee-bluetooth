package com.govee.base_h71xx.pact;

import android.text.TextUtils;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.util.Ex4RecordKt;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SensorKV4Item extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static SensorKV4Item sp;

    @NotNull
    private HashMap<String, Boolean> showSensorUiMap = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SensorKV4Item a() {
            if (b() == null) {
                SensorKV4Item sensorKV4Item = (SensorKV4Item) StorageInfra.get(SensorKV4Item.class);
                if (sensorKV4Item == null) {
                    sensorKV4Item = new SensorKV4Item();
                    sensorKV4Item.writeDef();
                }
                c(sensorKV4Item);
            }
            SensorKV4Item sensorKV4ItemB = b();
            Intrinsics.checkNotNull(sensorKV4ItemB);
            return sensorKV4ItemB;
        }

        @Nullable
        public final SensorKV4Item b() {
            return SensorKV4Item.sp;
        }

        public final void c(@Nullable SensorKV4Item sensorKV4Item) {
            SensorKV4Item.sp = sensorKV4Item;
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

    public final boolean getShowSensorUi(@Nullable String str, @Nullable String str2) {
        Boolean bool = this.showSensorUiMap.get(getKey(str, str2));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final void saveShowSensorUi(@Nullable String str, @Nullable String str2, boolean z2) {
        if (str != null && str.length() != 0) {
            Ex4RecordKt.recordUseCnt(str, ParamKey.w9);
        }
        String key = getKey(str, str2);
        if (TextUtils.isEmpty(key)) {
            return;
        }
        this.showSensorUiMap.put(key, Boolean.valueOf(z2));
        writeDef();
    }
}