package com.govee.base_h71xx.temp71xx.utils;

import com.govee.base_h71xx.temp71xx.utils.IotGetThValueHelper;
import com.govee.base_h71xx.utils.TimerCountDownUtils;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class IotGetThValueHelper {

    /* renamed from: a, reason: collision with root package name */
    private final String f79187a = IotGetThValueHelper.class.getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f79188b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private TimerCountDownUtils f79189c;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(IotGetThValueHelper iotGetThValueHelper, long j2) {
        Function0<Unit> function0 = iotGetThValueHelper.f79188b;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void startTimer$default(IotGetThValueHelper iotGetThValueHelper, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        iotGetThValueHelper.d(z2);
    }

    public final void b() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f79187a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        companion.i(TAG, "cancelTimer");
        TimerCountDownUtils timerCountDownUtils = this.f79189c;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
    }

    public final void c(@NotNull Function0<Unit> getCmdListener) {
        Intrinsics.checkNotNullParameter(getCmdListener, "getCmdListener");
        this.f79188b = getCmdListener;
    }

    public final void d(boolean z2) {
        String TAG = this.f79187a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "startTimer getTherm Value");
        if (this.f79189c == null) {
            this.f79189c = new TimerCountDownUtils();
        }
        TimerCountDownUtils timerCountDownUtils = this.f79189c;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        TimerCountDownUtils timerCountDownUtils2 = this.f79189c;
        if (timerCountDownUtils2 != null) {
            timerCountDownUtils2.d(24, 60000L, null, new Function1() { // from class: i0.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IotGetThValueHelper.e(this.f141482c, ((Long) obj).longValue());
                }
            }, z2);
        }
    }
}