package com.govee.base_h71xx.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@SourceDebugExtension({"SMAP\nTimerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerManager.kt\ncom/govee/base_h71xx/utils/TimerHelper\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,112:1\n70#2,4:113\n*S KotlinDebug\n*F\n+ 1 TimerManager.kt\ncom/govee/base_h71xx/utils/TimerHelper\n*L\n87#1:113,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerHelper {

    @Nullable
    private Function0<Unit> callback;

    @NotNull
    private final Handler handler;
    private boolean isTimerRunning;

    @NotNull
    private String tag;

    @Nullable
    private Runnable timerRunnable;

    public TimerHelper(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.handler = new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void startTimer$default(TimerHelper timerHelper, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = 60000;
        }
        if ((i2 & 2) != 0) {
            j3 = 60000;
        }
        timerHelper.startTimer(j2, j3);
    }

    public final void setCallback(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void startTimer(long j2, final long j3) {
        if (this.isTimerRunning) {
            return;
        }
        if (this.callback != null) {
            this.isTimerRunning = true;
            Runnable runnable = new Runnable() { // from class: com.govee.base_h71xx.utils.TimerHelper.startTimer.2
                @Override // java.lang.Runnable
                public void run() {
                    SafeLog.Companion companion = SafeLog.Companion;
                    TimerHelper timerHelper = TimerHelper.this;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(TimerManager.f79277b, "Runnable()  timerRunnable tag = " + timerHelper.tag + " ");
                    }
                    Function0 function0 = TimerHelper.this.callback;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    TimerHelper.this.handler.postDelayed(this, j3);
                }
            };
            this.timerRunnable = runnable;
            Handler handler = this.handler;
            Intrinsics.checkNotNull(runnable);
            handler.postDelayed(runnable, j2);
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TimerManager.f79277b, "startTimer()   tag = " + this.tag + "  callback == null ");
        }
    }

    public final void stopTimer() {
        if (this.isTimerRunning) {
            this.isTimerRunning = false;
            Runnable runnable = this.timerRunnable;
            if (runnable != null) {
                this.handler.removeCallbacks(runnable);
            }
        }
    }
}