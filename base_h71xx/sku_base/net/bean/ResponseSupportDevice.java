package com.govee.base_h71xx.sku_base.net.bean;

import androidx.annotation.Keep;
import com.ihoment.base2app.network.BaseResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ResponseSupportDevice extends BaseResponse {

    @Nullable
    private Data data;

    @Keep
    public static final class Data {

        @NotNull
        private List<Device> support = new ArrayList();

        @NotNull
        public final List<Device> getSupport() {
            return this.support;
        }

        public final void setSupport(@NotNull List<Device> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.support = list;
        }
    }

    @Keep
    public static final class Device {
        private int humCali;
        private boolean isBind;
        private int temCali;

        @NotNull
        private String sku = "";

        @NotNull
        private String device = "";

        @NotNull
        private String deviceName = "";

        @NotNull
        private String bleAddress = "";

        public final boolean check4SameSetting(@NotNull Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return Intrinsics.areEqual(this.bleAddress, device.bleAddress) && this.temCali == device.temCali && this.humCali == device.humCali && Intrinsics.areEqual(this.deviceName, device.deviceName);
        }

        @NotNull
        public final String getBleAddress() {
            return this.bleAddress;
        }

        @NotNull
        public final String getDevice() {
            return this.device;
        }

        @NotNull
        public final String getDeviceName() {
            return this.deviceName;
        }

        public final int getHumCali() {
            return this.humCali;
        }

        @NotNull
        public final String getSku() {
            return this.sku;
        }

        public final int getTemCali() {
            return this.temCali;
        }

        public final boolean isBind() {
            return this.isBind;
        }

        public final boolean isSame(@Nullable String str) {
            if (str != null) {
                return Intrinsics.areEqual(str, this.bleAddress);
            }
            return false;
        }

        public final void setBind(boolean z2) {
            this.isBind = z2;
        }

        public final void setBleAddress(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.bleAddress = str;
        }

        public final void setDevice(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.device = str;
        }

        public final void setDeviceName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.deviceName = str;
        }

        public final void setHumCali(int i2) {
            this.humCali = i2;
        }

        public final void setSku(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.sku = str;
        }

        public final void setTemCali(int i2) {
            this.temCali = i2;
        }
    }

    @Nullable
    public final Data getData() {
        return this.data;
    }

    public final void setData(@Nullable Data data) {
        this.data = data;
    }
}