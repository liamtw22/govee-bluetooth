package com.govee.base_h71xx.sku_base.chart.readData.ble;

import com.govee.base2home.pact.BleUtil;
import com.govee.base2light.ble.comm.AbsNotifyParse;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nChartNotifyParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartNotifyParser.kt\ncom/govee/base_h71xx/sku_base/chart/readData/ble/ChartNotifyParser\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,33:1\n1#2:34\n46#3,4:35\n46#3,4:39\n*S KotlinDebug\n*F\n+ 1 ChartNotifyParser.kt\ncom/govee/base_h71xx/sku_base/chart/readData/ble/ChartNotifyParser\n*L\n25#1:35,4\n28#1:39,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ChartNotifyParser extends AbsNotifyParse {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f78938a = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String f78939b = "71xxChart";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    public byte c() {
        return (byte) -1;
    }

    @Override // com.govee.base2light.ble.comm.AbsNotifyParse
    public void e(@NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if ((!(value.length == 0) ? value : null) != null) {
            byte b3 = value[0];
            if (b3 != 1) {
                if (b3 == 2) {
                    SafeLog.Companion companion = SafeLog.Companion;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.v(f78939b, "设备端 chart 数据查询中");
                    }
                    EventDataQuerying.f78945a.a();
                    return;
                }
                return;
            }
            byte[] bArr = new byte[2];
            System.arraycopy(value, 1, bArr, 0, 2);
            int signedInt = BleUtil.getSignedInt(bArr, true);
            SafeLog.Companion companion2 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.v(f78939b, "设备端 chart 数据读取完成,packs:" + signedInt);
            }
            EventDataOver.f78943b.a(signedInt);
        }
    }
}