package com.govee.base_h71xx.sku_base.ble.compose;

import android.annotation.SuppressLint;
import com.alibaba.android.arouter.utils.Consts;
import com.google.android.material.timepicker.TimeModel;
import com.govee.base2home.pact.BleUtil;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.kt.ble.AbsMustController4Read;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.ble.compose.VersionUuidInfoController;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class VersionUuidInfoController extends AbsMustController4Read {

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final Companion f78537l = new Companion(null);

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public static final String f78538m = "DeviceBasicInfoController";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"DefaultLocale"})
        private final String b(byte[] bArr) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
            String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(bArr[1])}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(bArr[2])}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return ((int) bArr[0]) + Consts.f2003h + str + Consts.f2003h + str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function4 function4, byte[] validBytes) {
            Intrinsics.checkNotNullParameter(validBytes, "validBytes");
            SafeLog.Companion.i("DeviceBasicInfoController", "validBytes, parse: " + BleUtils.f35496a.k(validBytes));
            byte[] bArr = new byte[8];
            System.arraycopy(validBytes, 1, bArr, 0, 8);
            String addressBytes = BleUtil.toAddressBytes(bArr, false);
            Intrinsics.checkNotNull(addressBytes);
            if (StringsKt.startsWith$default(addressBytes, "00:00:", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(addressBytes);
                addressBytes = new Regex("00:00:").replaceFirst(addressBytes, "");
            }
            byte[] bArr2 = new byte[3];
            System.arraycopy(validBytes, 9, bArr2, 0, 3);
            Companion companion = VersionUuidInfoController.f78537l;
            String strB = companion.b(bArr2);
            byte[] bArr3 = new byte[3];
            System.arraycopy(validBytes, 12, bArr3, 0, 3);
            String strB2 = companion.b(bArr3);
            System.arraycopy(validBytes, 15, bArr3, 0, 1);
            Intrinsics.checkNotNull(addressBytes);
            function4.invoke(addressBytes, strB, strB2, Integer.valueOf(new byte[1][0]));
            return Unit.f141676a;
        }

        @NotNull
        public final VersionUuidInfoController c(@NotNull final Function4<? super String, ? super String, ? super String, ? super Integer, Unit> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            VersionUuidInfoController versionUuidInfoController = new VersionUuidInfoController();
            versionUuidInfoController.k(new Function1() { // from class: h0.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VersionUuidInfoController.Companion.d(result, (byte[]) obj);
                }
            });
            return versionUuidInfoController;
        }

        public final void e(@NotNull byte[] bytes20, @NotNull Function4<? super String, ? super String, ? super String, ? super Integer, Unit> result) {
            Intrinsics.checkNotNullParameter(bytes20, "bytes20");
            Intrinsics.checkNotNullParameter(result, "result");
            byte[] bArr = new byte[17];
            System.arraycopy(bytes20, 2, bArr, 0, 17);
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, 1, bArr2, 0, 8);
            String addressBytes = BleUtil.toAddressBytes(bArr2, false);
            Intrinsics.checkNotNull(addressBytes);
            if (StringsKt.startsWith$default(addressBytes, "00:00:", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(addressBytes);
                addressBytes = new Regex("00:00:").replaceFirst(addressBytes, "");
            }
            byte[] bArr3 = new byte[3];
            System.arraycopy(bArr, 9, bArr3, 0, 3);
            String strB = b(bArr3);
            byte[] bArr4 = new byte[3];
            System.arraycopy(bArr, 12, bArr4, 0, 3);
            String strB2 = b(bArr4);
            System.arraycopy(bArr, 15, bArr4, 0, 1);
            Intrinsics.checkNotNull(addressBytes);
            result.invoke(addressBytes, strB, strB2, Integer.valueOf(new byte[1][0]));
        }

        private Companion() {
        }
    }

    public VersionUuidInfoController() {
        super(new byte[]{BleProtocolConstants.f77953a.y()});
    }

    @Override // com.govee.base2light.ble.controller.ICommProtocol
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.J();
    }
}