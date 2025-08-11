package com.govee.base_h71xx.sku_base.chart;

import androidx.lifecycle.LifecycleOwnerKt;
import com.govee.base2newth.db.DbDataViewMode;
import com.ihoment.base2app.util.CaughtRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

@SourceDebugExtension({"SMAP\nH71xxThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$chartRunnable$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1326:1\n63#2,4:1327\n63#2,4:1331\n63#2,4:1335\n*S KotlinDebug\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$chartRunnable$1\n*L\n1061#1:1327,4\n1076#1:1331,4\n1088#1:1335,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxThChartDetailAc$chartRunnable$1 extends CaughtRunnable {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ H71xxThChartDetailAc f78811c;

    H71xxThChartDetailAc$chartRunnable$1(H71xxThChartDetailAc h71xxThChartDetailAc) {
        this.f78811c = h71xxThChartDetailAc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$chartRunnable$1.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(H71xxThChartDetailAc h71xxThChartDetailAc) {
        ChartController4Mode chartController4Mode = h71xxThChartDetailAc.V0;
        if (chartController4Mode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartOp");
            chartController4Mode = null;
        }
        chartController4Mode.updateRealData(new ArrayList());
        ChartControllerOnlyHum4Mode chartControllerOnlyHum4Mode = h71xxThChartDetailAc.j1;
        if (chartControllerOnlyHum4Mode != null) {
            chartControllerOnlyHum4Mode.updateRealData(new ArrayList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(H71xxThChartDetailAc h71xxThChartDetailAc, List list) throws Throwable {
        DbDataViewMode dbDataViewMode = h71xxThChartDetailAc.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.y(list, true);
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        if (this.f78811c.h1()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f78811c), Dispatchers.getIO(), null, new H71xxThChartDetailAc$chartRunnable$1$runSafe$1(this, null), 2, null);
    }
}