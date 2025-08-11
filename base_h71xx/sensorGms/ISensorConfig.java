package com.govee.base_h71xx.sensorGms;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface ISensorConfig<T> {

    public static final class DefaultImpls {
        public static <T> boolean bindStatusOtherOrigin(@NotNull ISensorConfig<T> iSensorConfig) {
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onNeedUnbindTh$default(ISensorConfig iSensorConfig, String str, Function1 function1, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNeedUnbindTh");
            }
            if ((i2 & 2) != 0) {
                function1 = null;
            }
            iSensorConfig.onNeedUnbindTh(str, function1);
        }
    }

    boolean bindStatusOtherOrigin();

    T getDefSensorInfo();

    boolean isTimerReadSensorInfo();

    void onNeedUnbindTh(@NotNull String str, @Nullable Function1<? super Boolean, Unit> function1);

    void readSensorInfoCmd();

    @NotNull
    SensorType sensorType();

    void showUnbindDialog();

    void writeHumCaliCmd(boolean z2, boolean z5, int i2);

    void writeTemCaliCmd(boolean z2, boolean z5, int i2);
}