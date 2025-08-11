package com.govee.base_h71xx.light71xx.delegate.bean;

import androidx.annotation.Keep;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.BleUtil;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@SourceDebugExtension({"SMAP\nLightDiy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightDiy.kt\ncom/govee/base_h71xx/light71xx/delegate/bean/LightDiy\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,59:1\n63#2,4:60\n*S KotlinDebug\n*F\n+ 1 LightDiy.kt\ncom/govee/base_h71xx/light71xx/delegate/bean/LightDiy\n*L\n50#1:60,4\n*E\n"})
/* loaded from: classes9.dex */
public final class LightDiy {
    private int childMode;

    @NotNull
    private List<Integer> diyColorList;
    private int diyMode;
    private int speed;

    public LightDiy() {
        this(0, null, 0, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LightDiy copy$default(LightDiy lightDiy, int i2, List list, int i3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = lightDiy.diyMode;
        }
        if ((i5 & 2) != 0) {
            list = lightDiy.diyColorList;
        }
        if ((i5 & 4) != 0) {
            i3 = lightDiy.speed;
        }
        return lightDiy.copy(i2, list, i3);
    }

    public final int component1() {
        return this.diyMode;
    }

    @NotNull
    public final List<Integer> component2() {
        return this.diyColorList;
    }

    public final int component3() {
        return this.speed;
    }

    @NotNull
    public final LightDiy copy(int i2, @NotNull List<Integer> diyColorList, int i3) {
        Intrinsics.checkNotNullParameter(diyColorList, "diyColorList");
        return new LightDiy(i2, diyColorList, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightDiy)) {
            return false;
        }
        LightDiy lightDiy = (LightDiy) obj;
        return this.diyMode == lightDiy.diyMode && Intrinsics.areEqual(this.diyColorList, lightDiy.diyColorList) && this.speed == lightDiy.speed;
    }

    public final int getChildMode() {
        return this.childMode;
    }

    @NotNull
    public final List<Integer> getDiyColorList() {
        return this.diyColorList;
    }

    public final int getDiyMode() {
        return this.diyMode;
    }

    @NotNull
    public final byte[] getMultiBytes() {
        int size = !this.diyColorList.isEmpty() ? this.diyColorList.size() * 3 : 0;
        byte[] bArr = new byte[size + 4];
        bArr[0] = (byte) this.diyMode;
        bArr[1] = (byte) this.childMode;
        bArr[2] = (byte) this.speed;
        bArr[3] = (byte) size;
        if (size > 0) {
            byte[] bArr2 = new byte[size];
            Iterator<Integer> it2 = this.diyColorList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                int iIntValue = it2.next().intValue();
                byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(iIntValue, true);
                bArr2[i2] = signedBytesFor3[0];
                bArr2[i2 + 1] = signedBytesFor3[1];
                bArr2[i2 + 2] = signedBytesFor3[2];
                i2 += 3;
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i("LightDiy", "getMultiBytes() color = " + iIntValue + " ; rgbByteArr = " + BleUtils.f35496a.k(signedBytesFor3));
                }
            }
            System.arraycopy(bArr2, 0, bArr, 4, size);
        }
        return bArr;
    }

    public final int getSpeed() {
        return this.speed;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.diyMode) * 31) + this.diyColorList.hashCode()) * 31) + Integer.hashCode(this.speed);
    }

    public final void setChildMode(int i2) {
        this.childMode = i2;
    }

    public final void setDiyColorList(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.diyColorList = list;
    }

    public final void setDiyMode(int i2) {
        this.diyMode = i2;
    }

    public final void setSpeed(int i2) {
        this.speed = i2;
    }

    @NotNull
    public String toString() {
        return "LightDiy(diyMode=" + this.diyMode + ", diyColorList=" + this.diyColorList + ", speed=" + this.speed + ")";
    }

    public LightDiy(int i2, @NotNull List<Integer> diyColorList, int i3) {
        Intrinsics.checkNotNullParameter(diyColorList, "diyColorList");
        this.diyMode = i2;
        this.diyColorList = diyColorList;
        this.speed = i3;
    }

    public /* synthetic */ LightDiy(int i2, List list, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 17 : i2, (i5 & 2) != 0 ? CollectionsKt.mutableListOf(Integer.valueOf(ResUtil.getColor(R.color.red)), Integer.valueOf(ResUtil.getColor(R.color.orange)), Integer.valueOf(ResUtil.getColor(R.color.yellow))) : list, (i5 & 4) != 0 ? 50 : i3);
    }
}