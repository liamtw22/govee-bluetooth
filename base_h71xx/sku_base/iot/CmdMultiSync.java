package com.govee.base_h71xx.sku_base.iot;

import androidx.annotation.Keep;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.util.Encode;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.comm.MultipleBleBytes;
import com.govee.base2light.ble.controller.AbsMultipleControllerV1;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class CmdMultiSync extends AbsCmd {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "CmdMultiSync";

    @NotNull
    private final List<String> command;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CmdMultiSync a(@NotNull AbsMultipleControllerV1 controller) {
            Intrinsics.checkNotNullParameter(controller, "controller");
            List<byte[]> multipleWriteBytesV1 = MultipleBleBytes.getMultipleWriteBytesV1(controller);
            Intrinsics.checkNotNull(multipleWriteBytesV1);
            return new CmdMultiSync(multipleWriteBytesV1);
        }

        @JvmStatic
        @NotNull
        public final CmdMultiSync b(@NotNull List<? extends AbsSingleController> controllers) {
            Intrinsics.checkNotNullParameter(controllers, "controllers");
            ArrayList arrayList = new ArrayList();
            Iterator<? extends AbsSingleController> it2 = controllers.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().getValue());
            }
            return new CmdMultiSync(arrayList);
        }

        private Companion() {
        }
    }

    public CmdMultiSync(@NotNull AbsSingleController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        ArrayList arrayList = new ArrayList();
        this.command = arrayList;
        String strEncryptByBase64 = Encode.encryptByBase64(controller.getValue());
        Intrinsics.checkNotNullExpressionValue(strEncryptByBase64, "encryptByBase64(...)");
        arrayList.add(strEncryptByBase64);
    }

    @JvmStatic
    @NotNull
    public static final CmdMultiSync toCmdPtReal(@NotNull List<? extends AbsSingleController> list) {
        return Companion.b(list);
    }

    public final boolean checkChangeDiyModeCommandBytes() {
        byte[] bArrDecryByBase64;
        byte[] bArrDecryByBase642;
        if (this.command.isEmpty() || this.command.size() != 2 || (bArrDecryByBase64 = Encode.decryByBase64(this.command.get(0))) == null || (bArrDecryByBase642 = Encode.decryByBase64(this.command.get(1))) == null) {
            return false;
        }
        if (!(bArrDecryByBase64.length == 0)) {
            if (!(bArrDecryByBase642.length == 0)) {
                byte b3 = bArrDecryByBase64[1];
                BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
                if (b3 == bleProtocolConstants.d0() && bArrDecryByBase64[2] == ((byte) bleProtocolConstants.k0()) && bArrDecryByBase642[1] == bleProtocolConstants.d0() && bArrDecryByBase642[2] == ((byte) bleProtocolConstants.k0())) {
                    UtlisKt.loge(TAG, "checkChangeDiyModeCommandBytes() bytes1 = " + BleUtil.bytesToHexString(bArrDecryByBase64));
                    UtlisKt.loge(TAG, "checkChangeDiyModeCommandBytes() bytes2 = " + BleUtil.bytesToHexString(bArrDecryByBase642));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.govee.base2home.iot.AbsCmd
    @NotNull
    public String getCmd() {
        return "multiSync";
    }

    @NotNull
    public final List<String> getCommand() {
        return this.command;
    }

    @Nullable
    public final Byte getOpCommandByte() {
        if (this.command.isEmpty()) {
            return null;
        }
        List<String> list = this.command;
        byte[] bArrDecryByBase64 = Encode.decryByBase64(list.get(list.size() - 1));
        if (LogInfra.openLog()) {
            LogInfra.Log.i(TAG, "getOpCommandByte() bytes = " + BleUtil.bytesToHexString(bArrDecryByBase64));
        }
        if (bArrDecryByBase64 == null || bArrDecryByBase64.length != 20) {
            return null;
        }
        return Byte.valueOf(bArrDecryByBase64[1]);
    }

    @Nullable
    public final byte[] getOpCommandBytes() {
        if (this.command.isEmpty()) {
            return null;
        }
        return Encode.decryByBase64(this.command.get(this.command.size() - 1));
    }

    public CmdMultiSync(@NotNull List<byte[]> multipleBytes) {
        Intrinsics.checkNotNullParameter(multipleBytes, "multipleBytes");
        this.command = new ArrayList();
        for (byte[] bArr : multipleBytes) {
            List<String> list = this.command;
            String strEncryptByBase64 = Encode.encryptByBase64(bArr);
            Intrinsics.checkNotNullExpressionValue(strEncryptByBase64, "encryptByBase64(...)");
            list.add(strEncryptByBase64);
        }
    }

    public CmdMultiSync(@NotNull byte[] multipleBytes) {
        Intrinsics.checkNotNullParameter(multipleBytes, "multipleBytes");
        ArrayList arrayList = new ArrayList();
        this.command = arrayList;
        String strEncryptByBase64 = Encode.encryptByBase64(multipleBytes);
        Intrinsics.checkNotNullExpressionValue(strEncryptByBase64, "encryptByBase64(...)");
        arrayList.add(strEncryptByBase64);
    }
}