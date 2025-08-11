package com.govee.base_h71xx.light71xx.delegate;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nDelegateSceneMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$initObserver$2$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,578:1\n63#2,4:579\n*S KotlinDebug\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode$initObserver$2$2\n*L\n173#1:579,4\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateSceneMode$initObserver$2$2 implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ DelegateSceneMode f77416c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ H71xxSceneDataVM f77417d;

    DelegateSceneMode$initObserver$2$2(DelegateSceneMode delegateSceneMode, H71xxSceneDataVM h71xxSceneDataVM) {
        this.f77416c = delegateSceneMode;
        this.f77417d = h71xxSceneDataVM;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY && this.f77416c.f77413z.isShowNewRed()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (KtExtKt.inSize(this.f77416c.Q, Integer.valueOf(this.f77416c.L))) {
                List list = this.f77416c.Q;
                DelegateSceneMode delegateSceneMode = this.f77416c;
                H71xxSceneDataVM h71xxSceneDataVM = this.f77417d;
                int size = ((CategoryV1) list.get(delegateSceneMode.L)).scenes.size();
                for (int i2 = 0; i2 < size; i2++) {
                    CategoryV1.SceneV1 sceneV1 = ((CategoryV1) list.get(delegateSceneMode.L)).scenes.get(i2);
                    if (sceneV1 != null && sceneV1.showNew) {
                        delegateSceneMode.U().R1(sceneV1.sceneId, jCurrentTimeMillis);
                        sceneV1.showNew = false;
                        SafeLog.Companion companion = SafeLog.Companion;
                        String strG = h71xxSceneDataVM.g();
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.i(strG, "消除当前页红点 ");
                        }
                    }
                }
            }
        }
    }
}