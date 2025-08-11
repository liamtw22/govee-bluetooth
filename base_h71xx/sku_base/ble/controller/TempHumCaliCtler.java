package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.temp71xx.config.TempCaliProtocol;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTempHumCaliCtler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TempHumCaliCtler.kt\ncom/govee/base_h71xx/sku_base/ble/controller/TempHumCaliCtler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,168:1\n1#2:169\n70#3,4:170\n*S KotlinDebug\n*F\n+ 1 TempHumCaliCtler.kt\ncom/govee/base_h71xx/sku_base/ble/controller/TempHumCaliCtler\n*L\n81#1:170,4\n*E\n"})
/* loaded from: classes9.dex */
public final class TempHumCaliCtler extends AbsSingleController {
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f78592g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f78593h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private TempCaliProtocol f78594i;

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78595a;

        static {
            int[] iArr = new int[TempCaliProtocol.values().length];
            try {
                iArr[TempCaliProtocol.PROTOCOL_V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TempCaliProtocol.PROTOCOL_V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TempCaliProtocol.PROTOCOL_V3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78595a = iArr;
        }
    }

    public /* synthetic */ TempHumCaliCtler(boolean z2, int i2, boolean z5, TempCaliProtocol tempCaliProtocol, boolean z6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i3 & 2) != 0 ? 0 : i2, z5, tempCaliProtocol, (i3 & 16) != 0 ? false : z6);
    }

    public final void A(boolean z2) {
        this.f = z2;
    }

    public final void B(@NotNull TempCaliProtocol tempCaliProtocol) {
        Intrinsics.checkNotNullParameter(tempCaliProtocol, "<set-?>");
        this.f78594i = tempCaliProtocol;
    }

    public final void C(int i2) {
        this.f78592g = i2;
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        TempHumCaliCtlerEvent.f78596j.a(true, getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.i1();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                int unsignedByte = BleUtil.getUnsignedByte(bArr[1]);
                BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
                boolean z2 = unsignedByte == bleProtocolConstants.Q0();
                int i2 = WhenMappings.f78595a[this.f78594i.ordinal()];
                if (i2 == 1) {
                    TempHumCaliCtlerEvent.f78596j.b(isWrite(), getCommandType(), getProType(), z2, bArr[2] == bleProtocolConstants.R0(), BleUtil.getSignedShort(bArr[3], bArr[4]));
                } else {
                    if (i2 != 2 && i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TempHumCaliCtlerEvent.f78596j.b(isWrite(), getCommandType(), getProType(), z2, this.f78593h, BleUtil.getSignedShort(bArr[2], bArr[3]));
                }
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] q() {
        int iQ0 = this.f ? BleProtocolConstants.f77953a.Q0() : BleProtocolConstants.f77953a.S0();
        byte bR0 = this.f78593h ? BleProtocolConstants.f77953a.R0() : BleProtocolConstants.f77953a.P0();
        int i2 = WhenMappings.f78595a[this.f78594i.ordinal()];
        if (i2 == 1) {
            return new byte[]{1, (byte) iQ0, bR0};
        }
        if (i2 == 2) {
            return new byte[]{(byte) iQ0, bR0};
        }
        if (i2 == 3) {
            return new byte[]{bR0, (byte) iQ0};
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        int iQ0 = this.f ? BleProtocolConstants.f77953a.Q0() : BleProtocolConstants.f77953a.S0();
        byte bR0 = this.f78593h ? BleProtocolConstants.f77953a.R0() : BleProtocolConstants.f77953a.P0();
        byte[] signedBytesFor2 = BleUtil.getSignedBytesFor2(this.f78592g, true);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f45814a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(TAG, "写精度：" + this.f78592g + "  是否设备：" + this.f + "  是否温度" + this.f78593h);
        }
        int i2 = WhenMappings.f78595a[this.f78594i.ordinal()];
        if (i2 == 1) {
            return new byte[]{1, (byte) iQ0, bR0, signedBytesFor2[0], signedBytesFor2[1]};
        }
        if (i2 == 2) {
            return new byte[]{(byte) iQ0, bR0, signedBytesFor2[0], signedBytesFor2[1]};
        }
        if (i2 == 3) {
            return new byte[]{bR0, (byte) iQ0, signedBytesFor2[0], signedBytesFor2[1]};
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        TempHumCaliCtlerEvent.f78596j.c(z2, getCommandType(), getProType(), this.f, this.f78593h, this.f78592g);
        return true;
    }

    public final boolean v() {
        return this.f78593h;
    }

    @NotNull
    public final TempCaliProtocol w() {
        return this.f78594i;
    }

    public final int x() {
        return this.f78592g;
    }

    public final boolean y() {
        return this.f;
    }

    public final void z(boolean z2) {
        this.f78593h = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumCaliCtler(boolean z2, int i2, boolean z5, @NotNull TempCaliProtocol tempcaliProtocol, boolean z6) {
        super(z6);
        Intrinsics.checkNotNullParameter(tempcaliProtocol, "tempcaliProtocol");
        this.f = z2;
        this.f78592g = i2;
        this.f78593h = z5;
        this.f78594i = tempcaliProtocol;
    }
}