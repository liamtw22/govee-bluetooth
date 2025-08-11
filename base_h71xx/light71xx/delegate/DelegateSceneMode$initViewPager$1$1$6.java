package com.govee.base_h71xx.light71xx.delegate;

import androidx.viewpager2.widget.ViewPager2;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nDelegateSceneMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$initViewPager$1$1$6\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,578:1\n63#2,4:579\n*S KotlinDebug\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$initViewPager$1$1$6\n*L\n399#1:579,4\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateSceneMode$initViewPager$1$1$6 extends ViewPager2.OnPageChangeCallback {
    DelegateSceneMode$initViewPager$1$1$6() {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i2) {
        super.onPageSelected(i2);
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77419a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "viewPager onPageSelected() " + i2);
        }
        this.f77419a.A.removeCallbacksAndMessages(null);
        this.f77419a.A.post(new CaughtRunnable() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode$initViewPager$1$1$6$onPageSelected$pageRefreshRunnable$1

            /* renamed from: d */
            final /* synthetic */ int f77421d;

            DelegateSceneMode$initViewPager$1$1$6$onPageSelected$pageRefreshRunnable$1(int i22) {
                i2 = i22;
            }

            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                SafeLog.Companion companion2 = SafeLog.Companion;
                String strE2 = delegateSceneMode.e();
                Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE2, "viewPager pageRefreshRunnable() ");
                }
                delegateSceneMode.p0(i2, false);
                int i3 = i2;
                if (i3 != 0) {
                    delegateSceneMode.P = i3;
                }
            }
        });
    }
}