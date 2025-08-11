package com.govee.base_h71xx.sku_base.push;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class MsgPush {

    @NotNull
    private final String deviceName;

    @NotNull
    private final String message;

    @NotNull
    private final String type;

    public MsgPush(@NotNull String type, @NotNull String message, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.type = type;
        this.message = message;
        this.deviceName = deviceName;
    }

    public static /* synthetic */ MsgPush copy$default(MsgPush msgPush, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = msgPush.type;
        }
        if ((i2 & 2) != 0) {
            str2 = msgPush.message;
        }
        if ((i2 & 4) != 0) {
            str3 = msgPush.deviceName;
        }
        return msgPush.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final String component3() {
        return this.deviceName;
    }

    @NotNull
    public final MsgPush copy(@NotNull String type, @NotNull String message, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        return new MsgPush(type, message, deviceName);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgPush)) {
            return false;
        }
        MsgPush msgPush = (MsgPush) obj;
        return Intrinsics.areEqual(this.type, msgPush.type) && Intrinsics.areEqual(this.message, msgPush.message) && Intrinsics.areEqual(this.deviceName, msgPush.deviceName);
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.message.hashCode()) * 31) + this.deviceName.hashCode();
    }

    @NotNull
    public String toString() {
        return "MsgPush(type=" + this.type + ", message=" + this.message + ", deviceName=" + this.deviceName + ")";
    }
}