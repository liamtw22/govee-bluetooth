package com.govee.base_h71xx.sku_base.air_chart;

import androidx.lifecycle.LifecycleOwnerKt;
import com.govee.base2newth.db.DbDataViewMode;
import com.ihoment.base2app.util.CaughtRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

@SourceDebugExtension({"SMAP\nAirChartsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$chartRunnable$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1196:1\n63#2,4:1197\n63#2,4:1201\n63#2,4:1205\n*S KotlinDebug\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$chartRunnable$1\n*L\n875#1:1197,4\n890#1:1201,4\n901#1:1205,4\n*E\n"})
/* loaded from: classes9.dex */
public final class AirChartsActivity$chartRunnable$1 extends CaughtRunnable {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AirChartsActivity f78427c;

    AirChartsActivity$chartRunnable$1(AirChartsActivity airChartsActivity) {
        this.f78427c = airChartsActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$chartRunnable$1.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AirChartsActivity airChartsActivity, List list) throws Throwable {
        DbDataViewMode dbDataViewMode = airChartsActivity.A;
        if (dbDataViewMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewMode");
            dbDataViewMode = null;
        }
        dbDataViewMode.y(list, true);
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        if (this.f78427c.h1()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f78427c), Dispatchers.getIO(), null, new AirChartsActivity$chartRunnable$1$runSafe$1(this, null), 2, null);
    }
}