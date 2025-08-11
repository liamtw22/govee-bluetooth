package com.govee.base_h71xx.light71xx.repository;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ac.AbsIotManagerV1;
import com.govee.base_h71xx.sku_base.iot.ResultPt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JsonUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class IotCmdStatusParseV1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f77608a = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    private static final String f77609b = IotCmdStatusParseV1.class.getSimpleName();

    @SourceDebugExtension({"SMAP\nIotCmdStatusParseV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IotCmdStatusParseV1.kt\ncom/govee/base_h71xx/light71xx/repository/IotCmdStatusParseV1$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,84:1\n63#2,4:85\n63#2,4:89\n*S KotlinDebug\n*F\n+ 1 IotCmdStatusParseV1.kt\ncom/govee/base_h71xx/light71xx/repository/IotCmdStatusParseV1$Companion\n*L\n39#1:85,4\n65#1:89,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [byte[], java.lang.Object] */
        @JvmStatic
        public final void a(@Nullable String str, @NotNull Function2<? super Boolean, ? super byte[], Unit> transByteArrayBack) {
            Intrinsics.checkNotNullParameter(transByteArrayBack, "transByteArrayBack");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String jsonObjectStr = AbsIotManagerV1.getJsonObjectStr(str, "state");
            String str2 = IotCmdStatusParseV1.f77609b;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
            UtlisKt.logi(str2, "stateJsonStr = " + jsonObjectStr);
            String jsonObjectStr2 = AbsIotManagerV1.getJsonObjectStr(str, "op");
            if (jsonObjectStr2 != null) {
                ResultPt resultPt = (ResultPt) JsonUtil.fromJson(jsonObjectStr2, ResultPt.class);
                if (resultPt == null) {
                    transByteArrayBack.invoke(Boolean.FALSE, null);
                }
                if (resultPt != null) {
                    List<byte[]> ptBytes = resultPt.getPtBytes();
                    if (ptBytes.isEmpty()) {
                        String str3 = IotCmdStatusParseV1.f77609b;
                        Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                        UtlisKt.logi(str3, "getPtBytes is empty");
                        transByteArrayBack.invoke(Boolean.FALSE, null);
                        return;
                    }
                    for (byte[] bArr : ptBytes) {
                        if (bArr.length == 20) {
                            SafeLog.Companion companion = SafeLog.Companion;
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i("AirBindCtrShareVm", "parseJson()  ptByte = " + BleUtils.f35496a.k(bArr) + " ");
                            }
                            transByteArrayBack.invoke(Boolean.TRUE, bArr);
                        }
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [byte[], java.lang.Object] */
        @JvmStatic
        public final void b(@NotNull String json, @NotNull Function1<? super byte[], Unit> transByteArrayBack) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(transByteArrayBack, "transByteArrayBack");
            try {
                String jsonObjectStr = AbsIotManagerV1.getJsonObjectStr(json, "op");
                if (jsonObjectStr != null) {
                    String str = IotCmdStatusParseV1.f77609b;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    UtlisKt.logi(str, "parsePtrRead opJsonStr = " + jsonObjectStr);
                    ResultPt resultPt = (ResultPt) JsonUtil.fromJson(jsonObjectStr, ResultPt.class);
                    if (resultPt != null) {
                        List<byte[]> ptBytes = resultPt.getPtBytes();
                        if (ptBytes.isEmpty()) {
                            return;
                        }
                        for (byte[] bArr : ptBytes) {
                            if (bArr.length == 20) {
                                SafeLog.Companion companion = SafeLog.Companion;
                                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                    LogInfra.Log.i("AirBindCtrShareVm", "parsePtrRead()  ptByte = " + BleUtils.f35496a.k(bArr) + " ");
                                }
                                transByteArrayBack.invoke(bArr);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }

        private Companion() {
        }
    }

    @Keep
    public static final class State {
        private final int onOff;
        private final int result;

        public State(int i2, int i3) {
            this.onOff = i2;
            this.result = i3;
        }

        public static /* synthetic */ State copy$default(State state, int i2, int i3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = state.onOff;
            }
            if ((i5 & 2) != 0) {
                i3 = state.result;
            }
            return state.copy(i2, i3);
        }

        public final int component1() {
            return this.onOff;
        }

        public final int component2() {
            return this.result;
        }

        @NotNull
        public final State copy(int i2, int i3) {
            return new State(i2, i3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return this.onOff == state.onOff && this.result == state.result;
        }

        public final int getOnOff() {
            return this.onOff;
        }

        public final int getResult() {
            return this.result;
        }

        public int hashCode() {
            return (Integer.hashCode(this.onOff) * 31) + Integer.hashCode(this.result);
        }

        @NotNull
        public String toString() {
            return "State(onOff=" + this.onOff + ", result=" + this.result + ")";
        }
    }

    @JvmStatic
    public static final void parseJson(@Nullable String str, @NotNull Function2<? super Boolean, ? super byte[], Unit> function2) {
        f77608a.a(str, function2);
    }

    @JvmStatic
    public static final void parsePtrRead(@NotNull String str, @NotNull Function1<? super byte[], Unit> function1) {
        f77608a.b(str, function1);
    }
}