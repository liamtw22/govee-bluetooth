package com.govee.base_h71xx.config;

import android.text.TextUtils;
import com.govee.base2home.iot.ResultPt;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.ui.R;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.infra.StorageInfra;
import com.ihoment.base2app.util.JsonUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nFilterWaningConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterWaningConfig.kt\ncom/govee/base_h71xx/config/FilterWaningConfig\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,150:1\n63#2,4:151\n63#2,4:155\n63#2,4:159\n*S KotlinDebug\n*F\n+ 1 FilterWaningConfig.kt\ncom/govee/base_h71xx/config/FilterWaningConfig\n*L\n55#1:151,4\n78#1:155,4\n88#1:159,4\n*E\n"})
/* loaded from: classes9.dex */
public final class FilterWaningConfig extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int WARNING_TYPE_NONE;
    private final int WARNING_TYPE_INVALID = -1;
    private final int WARNING_TYPE_FIRST = 2;
    private final int WARNING_TYPE_SECOND = 1;

    @NotNull
    private final HashMap<String, Integer> filterWarns = new HashMap<>();

    @NotNull
    private final HashMap<String, Integer> filterWarnsV2 = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ int parseWarnRead$default(Companion companion, String str, byte b3, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                b3 = BleProtocolConstants.f77953a.w();
            }
            if ((i3 & 4) != 0) {
                i2 = 2;
            }
            return companion.b(str, b3, i2);
        }

        @NotNull
        public final String a(@Nullable String str, @Nullable String str2) {
            if (str != null && str2 != null) {
                try {
                    String string = new JSONObject(str).getJSONObject(str2).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return "";
        }

        @JvmStatic
        public final int b(@Nullable String str, byte b3, int i2) {
            ResultPt resultPt;
            if (!TextUtils.isEmpty(str) && (resultPt = (ResultPt) JsonUtil.fromJson(a(str, "op"), ResultPt.class)) != null) {
                for (byte[] bArr : resultPt.bytes()) {
                    if (bArr.length == 20 && bArr[1] == b3) {
                        return BleUtils.f35496a.H(bArr[i2]);
                    }
                }
            }
            return 0;
        }

        @NotNull
        public final FilterWaningConfig c() {
            FilterWaningConfig filterWaningConfig = (FilterWaningConfig) StorageInfra.get(FilterWaningConfig.class);
            if (filterWaningConfig != null) {
                return filterWaningConfig;
            }
            FilterWaningConfig filterWaningConfig2 = new FilterWaningConfig();
            filterWaningConfig2.writeDef();
            return filterWaningConfig2;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final int parseWarnRead(@Nullable String str, byte b3, int i2) {
        return Companion.b(str, b3, i2);
    }

    public final int getWARNING_TYPE_FIRST() {
        return this.WARNING_TYPE_FIRST;
    }

    public final int getWARNING_TYPE_INVALID() {
        return this.WARNING_TYPE_INVALID;
    }

    public final int getWARNING_TYPE_NONE() {
        return this.WARNING_TYPE_NONE;
    }

    public final int getWARNING_TYPE_SECOND() {
        return this.WARNING_TYPE_SECOND;
    }

    @NotNull
    public final String getWarnContent(int i2) {
        if (i2 == this.WARNING_TYPE_FIRST) {
            String string = ResUtil.getString(R.string.h7121_filter_warning_v1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = ResUtil.getString(R.string.h7121_filter_warning_v0);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final int getWarnStatus(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        if (TextUtils.isEmpty(uuid)) {
            return 0;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("saveFilterStateV2", "isNeedShowFlag() filterWarnsV2[uuid] " + this.filterWarnsV2.get(uuid));
        }
        Integer num = this.filterWarnsV2.get(uuid);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final boolean isNeedShowFlag(@NotNull String uuid) {
        Integer num;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        boolean z2 = false;
        if (TextUtils.isEmpty(uuid)) {
            return false;
        }
        if (this.filterWarnsV2.get(uuid) != null && (num = this.filterWarnsV2.get(uuid)) != null && num.intValue() == 1) {
            z2 = true;
        }
        if (z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i("saveFilterStateV2", "isNeedShowFlag() filterWarnsV2[uuid] " + this.filterWarnsV2.get(uuid));
            }
        }
        return z2;
    }

    public final boolean isNeedWarning(@NotNull String uuid, int i2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        boolean z2 = false;
        if (!TextUtils.isEmpty(uuid) && i2 != this.WARNING_TYPE_INVALID) {
            Integer num = this.filterWarns.get(uuid);
            if ((num == null || num.intValue() != i2) && this.WARNING_TYPE_NONE != i2) {
                z2 = true;
            }
            saveFilterState(uuid, i2);
        }
        return z2;
    }

    public final void saveFilterState(@NotNull String uuid, int i2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.filterWarns.put(uuid, Integer.valueOf(i2));
        this.filterWarnsV2.put(uuid, Integer.valueOf(i2 == this.WARNING_TYPE_FIRST ? 1 : 0));
        writeDef();
    }

    public final void saveFilterStateV2(@NotNull String uuid, int i2) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.filterWarnsV2.put(uuid, Integer.valueOf(i2 != 0 ? 1 : 0));
        if (i2 != 0) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i("saveFilterStateV2", " 滤网() warnState = " + i2);
            }
        }
        writeDef();
    }
}