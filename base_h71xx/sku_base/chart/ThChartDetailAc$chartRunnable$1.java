package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.db.DbController;
import com.govee.base2newth.db.DbDataViewMode;
import com.govee.base2newth.db.ModeGearEntity;
import com.govee.base2newth.db.TemHum;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$chartRunnable$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,878:1\n63#2,4:879\n63#2,4:883\n*S KotlinDebug\n*F\n+ 1 ThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/ThChartDetailAc$chartRunnable$1\n*L\n650#1:879,4\n660#1:883,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ThChartDetailAc$chartRunnable$1 extends CaughtRunnable {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ThChartDetailAc f78836c;

    ThChartDetailAc$chartRunnable$1(ThChartDetailAc thChartDetailAc) {
        this.f78836c = thChartDetailAc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(final ThChartDetailAc thChartDetailAc, final List list) {
        return Boolean.valueOf(thChartDetailAc.f78833s1.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.g0
            @Override // java.lang.Runnable
            public final void run() {
                ThChartDetailAc$chartRunnable$1.f(thChartDetailAc, list);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(ThChartDetailAc thChartDetailAc, List list) {
        ChartController4Mode chartController4Mode = thChartDetailAc.f78830k0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        Intrinsics.checkNotNull(list);
        chartController4Mode.updateRealData(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(final ThChartDetailAc thChartDetailAc, final List list) {
        return Boolean.valueOf(thChartDetailAc.f78833s1.post(new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.d0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ThChartDetailAc$chartRunnable$1.h(thChartDetailAc, list);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(ThChartDetailAc thChartDetailAc, List list) throws Throwable {
        DbDataViewMode dbDataViewMode = thChartDetailAc.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.y(list, true);
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        String str;
        String str2;
        String str3;
        if (this.f78836c.h1()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ThConsV1.I;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        SafeLog.Companion companion = SafeLog.Companion;
        String str4 = ((AbsBaseActivity) this.f78836c).f26536c;
        Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$p$s1863107613(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(str4, "runSafe 读取启动时间 = " + TimeFormatM.getInstance().r(jCurrentTimeMillis) + " ； 读取截止时间 = " + TimeFormatM.getInstance().r(jCurrentTimeMillis2));
        }
        String str5 = this.f78836c.G;
        DbDataViewMode dbDataViewMode = null;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        } else {
            str = str5;
        }
        String str6 = this.f78836c.H;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str2 = null;
        } else {
            str2 = str6;
        }
        final List<TemHum> listQueryAllData = DbController.queryAllData(str, str2, jCurrentTimeMillis, jCurrentTimeMillis2);
        String str7 = this.f78836c.G;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str7 = null;
        }
        String str8 = this.f78836c.H;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str3 = null;
        } else {
            str3 = str8;
        }
        List<ModeGearEntity> listQueryAllModeData = DbController.queryAllModeData(str7, str3, jCurrentTimeMillis, jCurrentTimeMillis2);
        if (!this.f78836c.T.isEmpty()) {
            Intrinsics.checkNotNull(listQueryAllData);
            if (!listQueryAllData.isEmpty() && ((TemHum) this.f78836c.T.get(0)).getTime() == listQueryAllData.get(0).getTime() && ((TemHum) this.f78836c.T.get(this.f78836c.T.size() - 1)).getTime() == listQueryAllData.get(listQueryAllData.size() - 1).getTime()) {
                String str9 = ((AbsBaseActivity) this.f78836c).f26536c;
                Intrinsics.checkNotNullExpressionValue(str9, "access$getTAG$p$s1863107613(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(str9, "数据没有变化");
                }
                this.f78836c.f78833s1.sendEmptyMessage(100);
                this.f78836c.f78833s1.sendEmptyMessage(101);
                return;
            }
        }
        this.f78836c.T.clear();
        List list = this.f78836c.T;
        Intrinsics.checkNotNull(listQueryAllData);
        list.addAll(listQueryAllData);
        if (listQueryAllData.size() != 0) {
            DbDataViewMode dbDataViewMode2 = this.f78836c.A;
            if (dbDataViewMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            } else {
                dbDataViewMode = dbDataViewMode2;
            }
            final ThChartDetailAc thChartDetailAc = this.f78836c;
            dbDataViewMode.w(listQueryAllData, listQueryAllModeData, new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThChartDetailAc$chartRunnable$1.g(thChartDetailAc, listQueryAllData);
                }
            });
            return;
        }
        this.f78836c.k1 = 0L;
        DbDataViewMode dbDataViewMode3 = this.f78836c.A;
        if (dbDataViewMode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
        } else {
            dbDataViewMode = dbDataViewMode3;
        }
        final ThChartDetailAc thChartDetailAc2 = this.f78836c;
        dbDataViewMode.w(listQueryAllData, listQueryAllModeData, new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThChartDetailAc$chartRunnable$1.e(thChartDetailAc2, listQueryAllData);
            }
        });
        this.f78836c.f78833s1.sendEmptyMessage(100);
        this.f78836c.f78833s1.sendEmptyMessage(101);
    }
}