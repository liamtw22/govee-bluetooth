package com.govee.base_h71xx.sku_base.adjust.thermometer;

import com.govee.base_h71xx.sku_base.adjust.thermometer.IotGetThermometerHelper;
import com.govee.base_h71xx.utils.TimerCountDownUtils;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class IotGetThermometerHelper {

    /* renamed from: a, reason: collision with root package name */
    private final String f78415a = IotGetThermometerHelper.class.getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f78416b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private TimerCountDownUtils f78417c;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(IotGetThermometerHelper iotGetThermometerHelper, long j2) {
        String TAG = iotGetThermometerHelper.f78415a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "to getThermometer");
        Function0<Unit> function0 = iotGetThermometerHelper.f78416b;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    public final void b() {
        String TAG = this.f78415a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "cancelTimer()");
        TimerCountDownUtils timerCountDownUtils = this.f78417c;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
    }

    public final void c(@NotNull Function0<Unit> getThermometerCmdListener) {
        Intrinsics.checkNotNullParameter(getThermometerCmdListener, "getThermometerCmdListener");
        this.f78416b = getThermometerCmdListener;
    }

    public final void d() {
        String TAG = this.f78415a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "startTimer getThermometer");
        if (this.f78417c == null) {
            this.f78417c = new TimerCountDownUtils();
        }
        TimerCountDownUtils timerCountDownUtils = this.f78417c;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        TimerCountDownUtils timerCountDownUtils2 = this.f78417c;
        if (timerCountDownUtils2 != null) {
            TimerCountDownUtils.runTimerHourUnit$default(timerCountDownUtils2, 24, 60000L, null, new Function1() { // from class: g0.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return IotGetThermometerHelper.e(this.f141476c, ((Long) obj).longValue());
                }
            }, false, 16, null);
        }
    }
}