package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2newth.db.TemHum;
import com.govee.db.table.H71xxModeChartTable;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nH71xxChartUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartUtil.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxChartUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,53:1\n1869#2:54\n1870#2:63\n32#3,4:55\n32#3,4:59\n*S KotlinDebug\n*F\n+ 1 H71xxChartUtil.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxChartUtil\n*L\n20#1:54\n20#1:63\n24#1:55,4\n30#1:59,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxChartUtil {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final H71xxChartUtil f78802a = new H71xxChartUtil();

    private H71xxChartUtil() {
    }

    @NotNull
    public final List<TemHum> a(@NotNull String sku, @NotNull List<H71xxModeChartTable> charBean) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(charBean, "charBean");
        ArrayList arrayList = new ArrayList();
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        boolean zK = h71xxChartCons.k(sku);
        boolean zL = h71xxChartCons.l(sku);
        int iM = -1;
        for (H71xxModeChartTable h71xxModeChartTable : charBean) {
            if (zK && ((h71xxModeChartTable.l() <= 0 || h71xxModeChartTable.l() >= 9990) && h71xxModeChartTable.l() != 32767)) {
                if (h71xxModeChartTable.m() != -1) {
                    iM = h71xxModeChartTable.m();
                }
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w("H71xxChartUtil", "transformTemHum()  湿度为无效数据，不添加  it = " + KtExtKt.toJson(h71xxModeChartTable));
                }
            } else if (!zL || ((h71xxModeChartTable.p() <= 10000 && h71xxModeChartTable.p() > -10000) || h71xxModeChartTable.p() == 32767)) {
                TemHum temHum = new TemHum();
                temHum.setTime(h71xxModeChartTable.q());
                temHum.setTem(h71xxModeChartTable.p());
                temHum.setHum(h71xxModeChartTable.l());
                temHum.setFrom(h71xxModeChartTable.j());
                if (h71xxModeChartTable.m() == -1) {
                    temHum.setModeGear(iM);
                } else {
                    temHum.setModeGear(h71xxModeChartTable.m());
                    iM = h71xxModeChartTable.m();
                }
                temHum.setPm25(h71xxModeChartTable.n());
                arrayList.add(temHum);
            } else {
                if (h71xxModeChartTable.m() != -1) {
                    iM = h71xxModeChartTable.m();
                }
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w("H71xxChartUtil", zL + " transformTemHum()  温度为效数据，不添加  it = " + KtExtKt.toJson(h71xxModeChartTable));
                }
            }
        }
        return arrayList;
    }
}