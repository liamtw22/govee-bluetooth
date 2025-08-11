package com.govee.base_h71xx.utils;

import android.os.CountDownTimer;
import android.os.Looper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerCountDownUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerCountDownUtils.kt\ncom/govee/base_h71xx/utils/TimerCountDownUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerCountDownUtils {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f79264c = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    public static final long f79265d = 1000;

    /* renamed from: e, reason: collision with root package name */
    public static final long f79266e = 60000;
    public static final long f = 3600000;

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private CountDownTimer f79267a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f79268b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Timer a(long j2) {
            int i2 = 0;
            Timer timer = new Timer(i2, i2, 3, null);
            long j3 = 3600;
            timer.f((int) (j2 / j3));
            long j5 = 60;
            timer.g((int) ((j2 % j3) / j5));
            if (j2 % j5 >= 30) {
                timer.g(timer.e() + 1);
            }
            if (timer.e() == 60) {
                timer.f(timer.d() + 1);
                timer.g(0);
            }
            return timer;
        }

        private Companion() {
        }
    }

    public static final class Timer {

        /* renamed from: a, reason: collision with root package name */
        private int f79269a;

        /* renamed from: b, reason: collision with root package name */
        private int f79270b;

        /* JADX WARN: Illegal instructions before constructor call */
        public Timer() {
            int i2 = 0;
            this(i2, i2, 3, null);
        }

        public static /* synthetic */ Timer copy$default(Timer timer, int i2, int i3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = timer.f79269a;
            }
            if ((i5 & 2) != 0) {
                i3 = timer.f79270b;
            }
            return timer.c(i2, i3);
        }

        public final int a() {
            return this.f79269a;
        }

        public final int b() {
            return this.f79270b;
        }

        @NotNull
        public final Timer c(int i2, int i3) {
            return new Timer(i2, i3);
        }

        public final int d() {
            return this.f79269a;
        }

        public final int e() {
            return this.f79270b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timer)) {
                return false;
            }
            Timer timer = (Timer) obj;
            return this.f79269a == timer.f79269a && this.f79270b == timer.f79270b;
        }

        public final void f(int i2) {
            this.f79269a = i2;
        }

        public final void g(int i2) {
            this.f79270b = i2;
        }

        public int hashCode() {
            return (Integer.hashCode(this.f79269a) * 31) + Integer.hashCode(this.f79270b);
        }

        @NotNull
        public String toString() {
            return "Timer(hour=" + this.f79269a + ", min=" + this.f79270b + ")";
        }

        public Timer(int i2, int i3) {
            this.f79269a = i2;
            this.f79270b = i3;
        }

        public /* synthetic */ Timer(int i2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3);
        }
    }

    private final void b(long j2, final long j3, final Function0<Unit> function0, final Function1<? super Long, Unit> function1, boolean z2) {
        this.f79268b = z2;
        try {
            Result.Companion companion = Result.Companion;
            Looper.prepare();
            Result.m7396constructorimpl(Unit.f141676a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m7396constructorimpl(ResultKt.createFailure(th));
        }
        final long j5 = (1000 * j2) + 300;
        this.f79267a = new CountDownTimer(j3, j5) { // from class: com.govee.base_h71xx.utils.TimerCountDownUtils$runTimer$2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                cancel();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j6) {
                if (this.f79268b) {
                    this.f79268b = false;
                } else {
                    function1.invoke(Long.valueOf(j6 / 1000));
                }
            }
        }.start();
    }

    static /* synthetic */ void c(TimerCountDownUtils timerCountDownUtils, long j2, long j3, Function0 function0, Function1 function1, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j3 = 1000;
        }
        long j5 = j3;
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        timerCountDownUtils.b(j2, j5, function0, function1, (i2 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ void runTimerHourUnit$default(TimerCountDownUtils timerCountDownUtils, int i2, long j2, Function0 function0, Function1 function1, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j2 = f;
        }
        long j3 = j2;
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        Function0 function02 = function0;
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        timerCountDownUtils.d(i2, j3, function02, function1, z2);
    }

    public static /* synthetic */ void runTimerMinUnit$default(TimerCountDownUtils timerCountDownUtils, int i2, long j2, Function0 function0, Function1 function1, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            j2 = 60000;
        }
        long j3 = j2;
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        Function0 function02 = function0;
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        timerCountDownUtils.e(i2, j3, function02, function1, z2);
    }

    public final void a() {
        CountDownTimer countDownTimer = this.f79267a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f79267a = null;
    }

    public final void d(int i2, long j2, @Nullable Function0<Unit> function0, @NotNull Function1<? super Long, Unit> timerTick, boolean z2) {
        Intrinsics.checkNotNullParameter(timerTick, "timerTick");
        b(3600 * i2, j2, function0, timerTick, z2);
    }

    public final void e(int i2, long j2, @Nullable Function0<Unit> function0, @NotNull Function1<? super Long, Unit> timerTick, boolean z2) {
        Intrinsics.checkNotNullParameter(timerTick, "timerTick");
        b(60 * i2, j2, function0, timerTick, z2);
    }
}