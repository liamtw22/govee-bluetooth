package com.govee.base_h71xx.airBind71xx.utils;

import android.os.Handler;
import android.os.Looper;
import com.govee.base_h71xx.airBind71xx.utils.IotGetAirValueHelper;
import com.govee.base_h71xx.utils.TimerCountDownUtils;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nIotGetAirValueHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IotGetAirValueHelper.kt\ncom/govee/base_h71xx/airBind71xx/utils/IotGetAirValueHelper\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,67:1\n70#2,4:68\n*S KotlinDebug\n*F\n+ 1 IotGetAirValueHelper.kt\ncom/govee/base_h71xx/airBind71xx/utils/IotGetAirValueHelper\n*L\n51#1:68,4\n*E\n"})
/* loaded from: classes8.dex */
public final class IotGetAirValueHelper {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f76017e = new Companion(null);

    @NotNull
    private static final String f = "IotGetAirValueHelper";

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f76018a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private TimerCountDownUtils f76019b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final AtomicBoolean f76020c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Handler f76021d = new Handler(Looper.getMainLooper());

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(IotGetAirValueHelper iotGetAirValueHelper) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(f, "---------cancelIotTimer " + Thread.currentThread());
        }
        TimerCountDownUtils timerCountDownUtils = iotGetAirValueHelper.f76019b;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        iotGetAirValueHelper.f76020c.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(IotGetAirValueHelper iotGetAirValueHelper) {
        iotGetAirValueHelper.k();
    }

    private final void k() {
        UtlisKt.logi(f, "startTimer getAirQuality");
        this.f76020c.set(true);
        if (this.f76019b == null) {
            this.f76019b = new TimerCountDownUtils();
        }
        TimerCountDownUtils timerCountDownUtils = this.f76019b;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        TimerCountDownUtils timerCountDownUtils2 = this.f76019b;
        if (timerCountDownUtils2 != null) {
            TimerCountDownUtils.runTimerHourUnit$default(timerCountDownUtils2, 24, 60000L, null, new Function1() { // from class: b0.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IotGetAirValueHelper.l(this.f1838c, ((Long) obj).longValue());
                }
            }, false, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(IotGetAirValueHelper iotGetAirValueHelper, long j2) {
        UtlisKt.logi(f, "to getCmdListener");
        Function0<Unit> function0 = iotGetAirValueHelper.f76018a;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    public final void d() {
        this.f76021d.post(new Runnable() { // from class: b0.a
            @Override // java.lang.Runnable
            public final void run() {
                IotGetAirValueHelper.e(this.f1837c);
            }
        });
    }

    public final boolean f() {
        return this.f76020c.get();
    }

    public final void g() {
        this.f76021d.removeCallbacksAndMessages(null);
        TimerCountDownUtils timerCountDownUtils = this.f76019b;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        this.f76020c.set(false);
    }

    public final void h(@NotNull Function0<Unit> getCmdListener) {
        Intrinsics.checkNotNullParameter(getCmdListener, "getCmdListener");
        this.f76018a = getCmdListener;
    }

    public final void i() {
        this.f76021d.post(new Runnable() { // from class: b0.c
            @Override // java.lang.Runnable
            public final void run() {
                IotGetAirValueHelper.j(this.f1839c);
            }
        });
    }
}