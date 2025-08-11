package com.govee.base_h71xx.light71xx.delegate;

import android.annotation.SuppressLint;
import com.govee.base2light.pact.newdetail.content.scene.Adapter4ScenePage;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nDelegateSceneMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$freshSingleCategoryRun$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,578:1\n63#2,4:579\n*S KotlinDebug\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$freshSingleCategoryRun$1\n*L\n95#1:579,4\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateSceneMode$freshSingleCategoryRun$1 extends CaughtRunnable {
    DelegateSceneMode$freshSingleCategoryRun$1() {
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    @SuppressLint({"NotifyDataSetChanged"})
    protected void runSafe() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77415c.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "runSafe() ");
        }
        Adapter4ScenePage adapter4ScenePage = this.f77415c.N;
        if (adapter4ScenePage != null) {
            adapter4ScenePage.r(this.f77415c.L);
        }
        this.f77415c.O();
    }
}