package com.govee.base_h71xx.utils;

import android.os.CountDownTimer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class TimerCountDownUtils$runTimer$2 extends CountDownTimer {

    /* renamed from: a */
    final /* synthetic */ Function0<Unit> f79271a;

    /* renamed from: b */
    final /* synthetic */ TimerCountDownUtils f79272b;

    /* renamed from: c */
    final /* synthetic */ Function1<Long, Unit> f79273c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TimerCountDownUtils$runTimer$2(long j2, Function0<Unit> function0, TimerCountDownUtils timerCountDownUtils, Function1<? super Long, Unit> function1, long j3) {
        super(j3, j2);
        function0 = function0;
        this = timerCountDownUtils;
        function1 = function1;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        Function0<Unit> function0 = function0;
        if (function0 != null) {
            function0.invoke();
        }
        cancel();
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j2) {
        if (this.f79268b) {
            this.f79268b = false;
        } else {
            function1.invoke(Long.valueOf(j2 / 1000));
        }
    }
}