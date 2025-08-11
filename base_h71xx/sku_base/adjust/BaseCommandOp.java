package com.govee.base_h71xx.sku_base.adjust;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.ble.controller.SwitchController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.IUiResult4BleIot;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base2light.pact.ble.IBleOpResult;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base2light.pact.iot.IIotOpResultV1;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import com.govee.base_h71xx.sku_base.iot.CmdStatus;
import com.govee.base_h71xx.sku_base.iot.CmdTurn;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.liveeventbus.LiveEventBus;
import com.zhy.android.percent.support.PercentRelativeLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseCommandOp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,626:1\n18#2,4:627\n12#3,2:631\n12#3,2:633\n12#3,2:635\n12#3,2:637\n12#3,2:639\n12#3,2:641\n12#3,2:643\n*S KotlinDebug\n*F\n+ 1 BaseCommandOp.kt\ncom/govee/base_h71xx/sku_base/adjust/BaseCommandOp\n*L\n56#1:627,4\n248#1:631,2\n250#1:633,2\n252#1:635,2\n258#1:637,2\n267#1:639,2\n302#1:641,2\n303#1:643,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseCommandOp {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final Companion f78048p = new Companion(null);

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final String f78049q = "BaseCommandOp";

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String f78050r = "tag_iot";

    /* renamed from: s, reason: collision with root package name */
    public static final int f78051s = -1;

    /* renamed from: t, reason: collision with root package name */
    public static final int f78052t = 1;

    /* renamed from: u, reason: collision with root package name */
    public static final int f78053u = 2;

    /* renamed from: v, reason: collision with root package name */
    public static final int f78054v = 2;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private IUiResult4BleIot f78055a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private BleIotInfo f78056b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private FragmentActivity f78057c;

    /* renamed from: d, reason: collision with root package name */
    private int f78058d;

    /* renamed from: e, reason: collision with root package name */
    private int f78059e;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f78060g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private final Lazy f78061h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private PlugOpCallbackManager f78062i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    private final Lazy f78063j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    private final Lazy f78064k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private final Lazy f78065l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f78066m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private Integer f78067n;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private Integer f78068o;

    public interface BleOpCallback {
        void bleWrite(byte b3, boolean z2);
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface IotOpCallback {
        void iotOpMultiSyncWriteSuc(@NotNull CmdMultiSync cmdMultiSync, @NotNull String str);

        void iotOpOnline(@NotNull String str, @NotNull String str2, @NotNull String str3);

        void iotOpPtFail(@NotNull AbsCmd absCmd);

        void iotOpPtRead(@NotNull String str);

        void iotOpPtWriteSuc(@NotNull CmdPtReal cmdPtReal, @NotNull String str);
    }

    public interface UiCallback {
        void uiBindData();

        void uiDestroy();

        void uiInit(@NotNull PercentRelativeLayout percentRelativeLayout);

        void uiVisible(boolean z2);
    }

    public BaseCommandOp(@NotNull IUiResult4BleIot uiResult, @NotNull BleIotInfo info) {
        Intrinsics.checkNotNullParameter(uiResult, "uiResult");
        Intrinsics.checkNotNullParameter(info, "info");
        this.f78055a = uiResult;
        this.f78056b = info;
        info.wifiHardVersion = info.versionHard;
        info.wifiSoftVersion = info.versionSoft;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(f78049q, " bleIotInfo:" + KtExtKt.toJson(this.f78056b));
        }
        this.f78058d = -1;
        this.f78059e = -1;
        this.f78060g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCommandOp.j(this.f78357c);
            }
        });
        this.f78061h = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCommandOp.L(this.f78358c);
            }
        });
        this.f78063j = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCommandOp.K(this.f78359c);
            }
        });
        this.f78064k = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCommandOp.i(this.f78360c);
            }
        });
        this.f78065l = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseCommandOp.c0(this.f78414c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IotOpCallback K(BaseCommandOp baseCommandOp) {
        return baseCommandOp.I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbsIotOpV1 L(BaseCommandOp baseCommandOp) {
        return baseCommandOp.H();
    }

    private final void O(boolean z2) {
        if (z2) {
            C().uiBindData();
        }
        C().uiVisible(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addControllerCmd$default(BaseCommandOp baseCommandOp, AbsSingleController absSingleController, boolean z2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addControllerCmd");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        baseCommandOp.f(absSingleController, z2, function0);
    }

    public static /* synthetic */ void addViewMargin$default(BaseCommandOp baseCommandOp, PercentRelativeLayout percentRelativeLayout, View view, int i2, int i3, int i5, int i6, int i7, int i8, int i9, Object obj) {
        int i10;
        BaseCommandOp baseCommandOp2;
        PercentRelativeLayout percentRelativeLayout2;
        View view2;
        int i11;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addViewMargin");
        }
        if ((i9 & 8) != 0) {
            i3 = -1;
        }
        int i12 = i3;
        int i13 = (i9 & 16) != 0 ? -2 : i5;
        int i14 = (i9 & 32) != 0 ? 0 : i6;
        int i15 = (i9 & 64) != 0 ? 0 : i7;
        if ((i9 & 128) != 0) {
            i10 = 0;
            baseCommandOp2 = baseCommandOp;
            view2 = view;
            i11 = i2;
            percentRelativeLayout2 = percentRelativeLayout;
        } else {
            i10 = i8;
            baseCommandOp2 = baseCommandOp;
            percentRelativeLayout2 = percentRelativeLayout;
            view2 = view;
            i11 = i2;
        }
        baseCommandOp2.h(percentRelativeLayout2, view2, i11, i12, i13, i14, i15, i10);
    }

    private final void b0() {
        UtlisKt.logi(f78049q, "startOpComm() opCommEnableBle = " + s().isOpCommEnable());
        UtlisKt.logi(f78049q, "startOpComm() opCommEnableIot = " + x().isOpCommEnable());
        if (!s().isOpCommEnable()) {
            this.f78058d = -1;
            s().beOpComm(this.f78055a.getCurBluetoothDevice());
        }
        if (!x().isOpCommEnable()) {
            this.f78059e = -1;
            AbsIotOpV1 absIotOpV1X = x();
            BleIotInfo bleIotInfo = this.f78056b;
            absIotOpV1X.beOpComm(bleIotInfo.sku, bleIotInfo.device, bleIotInfo.topic);
        }
        m(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiCallback c0(BaseCommandOp baseCommandOp) {
        return baseCommandOp.J();
    }

    public static /* synthetic */ void clearControllersExt4CmdWrite$default(BaseCommandOp baseCommandOp, boolean z2, byte b3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearControllersExt4CmdWrite");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        baseCommandOp.n(z2, b3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean exeControllerCmd$default(BaseCommandOp baseCommandOp, AbsSingleController absSingleController, boolean z2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exeControllerCmd");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return baseCommandOp.p(absSingleController, z2, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void exeControllerCmds$default(BaseCommandOp baseCommandOp, List list, boolean z2, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exeControllerCmds");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        baseCommandOp.q(list, z2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BleOpCallback i(BaseCommandOp baseCommandOp) {
        return baseCommandOp.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbsBleOp j(BaseCommandOp baseCommandOp) {
        return baseCommandOp.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        int i2;
        UtlisKt.logi(f78049q, "bleUnable2CheckIot() uiTypeIot = " + this.f78059e + " ; retry = " + this.f);
        if (this.f78059e == 1 || (i2 = this.f) >= 2) {
            return;
        }
        this.f = i2 + 1;
        if (x().isOpCommEnable()) {
            x().readCmd(new CmdStatus());
            return;
        }
        this.f78059e = -1;
        AbsIotOpV1 absIotOpV1X = x();
        BleIotInfo bleIotInfo = this.f78056b;
        absIotOpV1X.beOpComm(bleIotInfo.sku, bleIotInfo.device, bleIotInfo.topic);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void l(boolean r9) {
        /*
            r8 = this;
            boolean r0 = r8.f78066m
            if (r0 == 0) goto L6
            goto Ldc
        L6:
            r8.D()
            int r0 = r8.f78058d
            int r1 = r8.f78059e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "checkUi() bleStatus = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = " ; iotStatus = "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            java.lang.String r1 = "BaseCommandOp"
            com.govee.base_h71xx.utils.UtlisKt.logi(r1, r0)
            java.lang.Integer r0 = r8.f78067n
            int r1 = r8.f78058d
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L34
            goto L4a
        L34:
            int r0 = r0.intValue()
            if (r0 != r1) goto L4a
            java.lang.Integer r0 = r8.f78068o
            int r1 = r8.f78059e
            if (r0 != 0) goto L41
            goto L4a
        L41:
            int r0 = r0.intValue()
            if (r0 == r1) goto L48
            goto L4a
        L48:
            r0 = r2
            goto L4b
        L4a:
            r0 = r3
        L4b:
            int r1 = r8.f78058d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r8.f78067n = r1
            int r1 = r8.f78059e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r8.f78068o = r1
            int r1 = r8.f78058d
            java.lang.String r4 = "is_device_connect"
            r5 = 2
            java.lang.Class<java.lang.Boolean> r6 = java.lang.Boolean.class
            if (r1 == r3) goto L96
            int r7 = r8.f78059e
            if (r7 != r3) goto L69
            goto L96
        L69:
            if (r1 != r5) goto L8a
            if (r7 != r5) goto L8a
            r8.f = r2
            if (r0 == 0) goto L7a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.liveeventbus.core.Observable r1 = com.liveeventbus.LiveEventBus.get(r4, r6)
            r1.g(r0)
        L7a:
            com.govee.base2light.pact.iot.AbsIotOpV1 r0 = r8.x()
            r0.destroy()
            com.govee.base2light.pact.ble.AbsBleOp r0 = r8.s()
            r0.destroy()
            r3 = 3
            goto Lcb
        L8a:
            if (r0 == 0) goto Lcb
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.liveeventbus.core.Observable r1 = com.liveeventbus.LiveEventBus.get(r4, r6)
            r1.g(r0)
            goto Lcb
        L96:
            r8.f = r2
            com.govee.base2light.pact.BleIotInfo r2 = r8.f78056b
            if (r1 != r3) goto L9e
            r7 = r3
            goto L9f
        L9e:
            r7 = r5
        L9f:
            r2.headerOpType = r7
            if (r0 == 0) goto Lc9
            if (r1 != r3) goto Lb1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r1 = "is_device_ble_connected"
            com.liveeventbus.core.Observable r1 = com.liveeventbus.LiveEventBus.get(r1, r6)
            r1.g(r0)
            goto Lc0
        Lb1:
            int r0 = r8.f78059e
            if (r0 != r3) goto Lc0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.String r1 = "is_device_wifi_connected"
            com.liveeventbus.core.Observable r1 = com.liveeventbus.LiveEventBus.get(r1, r6)
            r1.g(r0)
        Lc0:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.liveeventbus.core.Observable r1 = com.liveeventbus.LiveEventBus.get(r4, r6)
            r1.g(r0)
        Lc9:
            r2 = r3
            r3 = r5
        Lcb:
            r8.E()
            r8.O(r2)
            if (r9 == 0) goto Ldc
            com.govee.base2light.pact.IUiResult4BleIot r9 = r8.f78055a
            int r0 = r8.f78058d
            int r1 = r8.f78059e
            r9.uiResult(r0, r1, r3)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.BaseCommandOp.l(boolean):void");
    }

    static /* synthetic */ void m(BaseCommandOp baseCommandOp, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkConnectStatus");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        baseCommandOp.l(z2);
    }

    public static /* synthetic */ void showLoading$default(BaseCommandOp baseCommandOp, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i2 & 1) != 0) {
            j2 = 60000;
        }
        baseCommandOp.Y(j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void startControllerCmd$default(BaseCommandOp baseCommandOp, AbsSingleController absSingleController, boolean z2, boolean z5, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startControllerCmd");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            z5 = true;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        baseCommandOp.a0(absSingleController, z2, z5, function0);
    }

    private final IBleOpResult u() {
        return new IBleOpResult() { // from class: com.govee.base_h71xx.sku_base.adjust.BaseCommandOp$bleOpResult$1
            @Override // com.govee.base2light.pact.ble.IBleOpResult
            public void bleWrite(byte b3, boolean z2) {
                this.f78069a.t().bleWrite(b3, z2);
                PlugOpCallbackManager plugOpCallbackManagerB = this.f78069a.B();
                if (plugOpCallbackManagerB != null) {
                    plugOpCallbackManagerB.bleWrite(b3, z2);
                }
                UtlisKt.logi(BaseCommandOp.f78049q, "bleWrite() proCommandType = " + ((int) b3) + " ; result = " + z2);
                BaseCommandOp.m(this.f78069a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.ble.IBleOpResult
            public void infoOver() {
                this.f78069a.T(1);
                BaseCommandOp.m(this.f78069a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.ble.IBleOpResult
            public void noConnect() {
                this.f78069a.T(2);
                LiveEventBus.get(BusKey.f79072d, Boolean.class).g(Boolean.FALSE);
                this.f78069a.k();
                BaseCommandOp.m(this.f78069a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.ble.IBleOpResult
            public void onOffChange() {
                this.f78069a.E();
            }
        };
    }

    private final IIotOpResultV1 z() {
        return new IIotOpResultV1() { // from class: com.govee.base_h71xx.sku_base.adjust.BaseCommandOp$iotOpResult$1
            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void cmdMultiSync(AbsCmd absCmd, String cmdJsonStr) {
                Intrinsics.checkNotNullParameter(absCmd, "absCmd");
                Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
                if (absCmd instanceof CmdMultiSync) {
                    CmdMultiSync cmdMultiSync = (CmdMultiSync) absCmd;
                    this.f78070a.y().iotOpMultiSyncWriteSuc(cmdMultiSync, cmdJsonStr);
                    PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
                    if (plugOpCallbackManagerB != null) {
                        plugOpCallbackManagerB.iotOpMultiSyncWriteSuc(cmdMultiSync, cmdJsonStr);
                    }
                }
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void cmdOnline(String softVersion, String cmdJsonStr, String wifiSoftVersion) {
                Intrinsics.checkNotNullParameter(softVersion, "softVersion");
                Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
                Intrinsics.checkNotNullParameter(wifiSoftVersion, "wifiSoftVersion");
                if (this.f78070a.v() == 1) {
                    return;
                }
                this.f78070a.y().iotOpOnline(softVersion, cmdJsonStr, wifiSoftVersion);
                PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
                if (plugOpCallbackManagerB != null) {
                    plugOpCallbackManagerB.iotOpOnline(softVersion, cmdJsonStr, wifiSoftVersion);
                }
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void cmdRead(String cmd, String cmdJsonStr) {
                Intrinsics.checkNotNullParameter(cmd, "cmd");
                Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
                if (this.f78070a.v() == 1) {
                    return;
                }
                this.f78070a.y().iotOpPtRead(cmdJsonStr);
                PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
                if (plugOpCallbackManagerB != null) {
                    plugOpCallbackManagerB.iotOpPtRead(cmdJsonStr);
                }
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void cmdWriteFail(boolean z2, AbsCmd absCmd) {
                Intrinsics.checkNotNullParameter(absCmd, "absCmd");
                if (Intrinsics.areEqual("ptReal", absCmd.getCmd()) || Intrinsics.areEqual("multiSync", absCmd.getCmd())) {
                    this.f78070a.y().iotOpPtFail(absCmd);
                    PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
                    if (plugOpCallbackManagerB != null) {
                        plugOpCallbackManagerB.iotOpPtFail(absCmd);
                    }
                }
                if (z2) {
                    this.f78070a.V(2);
                    LiveEventBus.get(BusKey.f79073e, Boolean.class).g(Boolean.FALSE);
                    this.f78070a.M();
                }
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void cmdWriteSuc(AbsCmd absCmd) {
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResultV1
            public void cmdWriteSuc4Pt(AbsCmd absCmd, String cmdJsonStr) {
                Intrinsics.checkNotNullParameter(absCmd, "absCmd");
                Intrinsics.checkNotNullParameter(cmdJsonStr, "cmdJsonStr");
                if (absCmd instanceof CmdPtReal) {
                    CmdPtReal cmdPtReal = (CmdPtReal) absCmd;
                    this.f78070a.y().iotOpPtWriteSuc(cmdPtReal, cmdJsonStr);
                    PlugOpCallbackManager plugOpCallbackManagerB = this.f78070a.B();
                    if (plugOpCallbackManagerB != null) {
                        plugOpCallbackManagerB.iotOpPtWriteSuc(cmdPtReal, cmdJsonStr);
                    }
                }
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }

            @Override // com.govee.base2light.pact.iot.IIotOpResult
            public void noConnectIot() {
                this.f78070a.V(2);
                LiveEventBus.get(BusKey.f79073e, Boolean.class).g(Boolean.FALSE);
                this.f78070a.M();
                BaseCommandOp.m(this.f78070a, false, 1, null);
            }
        };
    }

    public final int A() {
        return this.f78059e;
    }

    @Nullable
    public final PlugOpCallbackManager B() {
        return this.f78062i;
    }

    @NotNull
    public final UiCallback C() {
        return (UiCallback) this.f78065l.getValue();
    }

    public void D() {
    }

    public final void E() {
        LoadingDialog.hideDialog(f78049q);
    }

    @NotNull
    public abstract AbsBleOp F();

    @NotNull
    public abstract BleOpCallback G();

    @NotNull
    public abstract AbsIotOpV1 H();

    @NotNull
    public abstract IotOpCallback I();

    @NotNull
    public abstract UiCallback J();

    public final void M() {
        int i2;
        UtlisKt.logi(f78049q, "iotUnable2CheckBle() uiTypeBle = " + this.f78058d + " ; retry = " + this.f);
        if (this.f78058d == 1 || (i2 = this.f) >= 2) {
            return;
        }
        this.f = i2 + 1;
        if (s().isOpCommEnable()) {
            return;
        }
        this.f78058d = -1;
        s().beOpComm(this.f78055a.getCurBluetoothDevice());
    }

    public final void N(@NotNull PercentRelativeLayout viewContainer, @NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f78057c = activity;
        C().uiInit(viewContainer);
        s().setOpResult(u());
        s().f(new AbsBleOp.OnStatusChangeByHeartListener() { // from class: com.govee.base_h71xx.sku_base.adjust.BaseCommandOp$layout$1
            @Override // com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
            public void onActiveReporting(byte b3, byte[] bytes) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                PlugOpCallbackManager plugOpCallbackManagerB = this.f78071a.B();
                if (plugOpCallbackManagerB != null) {
                    plugOpCallbackManagerB.onActiveReporting(b3, bytes);
                }
            }

            @Override // com.govee.base2light.pact.ble.AbsBleOp.OnStatusChangeByHeartListener
            public void onStatusChange(int i2) {
                PlugOpCallbackManager plugOpCallbackManagerB = this.f78071a.B();
                if (plugOpCallbackManagerB != null) {
                    plugOpCallbackManagerB.onStatusChange(i2);
                }
            }
        });
        x().setOpResult(z());
        b0();
    }

    public final void P(boolean z2) {
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
        } else if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    public final void Q() {
        if (s().isOpCommEnable()) {
            showLoading$default(this, 0L, 1, null);
            s().e(new SwitchController(!this.f78056b.open));
        } else if (x().isOpCommEnable()) {
            showLoading$default(this, 0L, 1, null);
            x().writeCmd(new CmdTurn(!this.f78056b.open));
        }
    }

    public final void R(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f78057c = activity;
    }

    public final void S(@Nullable FragmentActivity fragmentActivity) {
        this.f78057c = fragmentActivity;
    }

    public final void T(int i2) {
        this.f78058d = i2;
    }

    public final void U(@NotNull BleIotInfo bleIotInfo) {
        Intrinsics.checkNotNullParameter(bleIotInfo, "<set-?>");
        this.f78056b = bleIotInfo;
    }

    public final void V(int i2) {
        this.f78059e = i2;
    }

    public final void W(@Nullable PlugOpCallbackManager plugOpCallbackManager) {
        this.f78062i = plugOpCallbackManager;
    }

    public final void X() {
        if (this.f78058d == 1 || this.f78059e == 1) {
            this.f78058d = 2;
            this.f78059e = 2;
            Boolean bool = Boolean.FALSE;
            LiveEventBus.get(BusKey.f79073e, Boolean.class).g(bool);
            LiveEventBus.get(BusKey.f79072d, Boolean.class).g(bool);
            l(false);
        }
    }

    public final void Y(long j2) {
        LoadingDialog.createDialog(BaseApplication.getBaseApplication().getTopActivity(), R.style.DialogDim, j2).setEventKey(f78049q).show();
    }

    @Nullable
    public final synchronized PlugOpCallbackManager Z() {
        try {
            if (this.f78062i == null) {
                this.f78062i = new PlugOpCallbackManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f78062i;
    }

    public final void a0(@NotNull AbsSingleController controller, boolean z2, boolean z5, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (s().isOpCommEnable()) {
            if (z5) {
                showLoading$default(this, 0L, 1, null);
            }
            s().executeOp(controller);
        } else if (x().isOpCommEnable()) {
            if (z5) {
                showLoading$default(this, 0L, 1, null);
            }
            x().writeCmd(z2 ? new CmdMultiSync(controller) : new CmdPtReal(controller));
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    public final void f(@NotNull AbsSingleController controller, boolean z2, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (s().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            s().e(controller);
        } else if (x().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            x().writeCmd(new CmdPtReal(controller));
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean g(@NotNull AbsSingleController controller, boolean z2, boolean z5, boolean z6, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (s().isOpCommEnable()) {
            if (z5) {
                showLoading$default(this, 0L, 1, null);
            }
            if (z6) {
                s().M(controller.getCommandType());
            }
            s().e(controller);
            return true;
        }
        if (!x().isOpCommEnable()) {
            return false;
        }
        if (z5) {
            showLoading$default(this, 0L, 1, null);
        }
        x().writeCmd(z2 ? new CmdMultiSync(controller) : new CmdPtReal(controller));
        return true;
    }

    public final void h(@NotNull PercentRelativeLayout contentParent, @NotNull View subView, int i2, int i3, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(contentParent, "contentParent");
        Intrinsics.checkNotNullParameter(subView, "subView");
        PercentRelativeLayout.LayoutParams layoutParams = new PercentRelativeLayout.LayoutParams(i3, i5);
        layoutParams.addRule(3, i2);
        ((RelativeLayout.LayoutParams) layoutParams).leftMargin = i8;
        ((RelativeLayout.LayoutParams) layoutParams).rightMargin = i8;
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = i6;
        ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = i7;
        contentParent.addView(subView, layoutParams);
    }

    public final void n(boolean z2, byte b3) {
        if (s().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            s().k(b3);
        }
    }

    public final void o() {
        if (this.f78066m) {
            return;
        }
        this.f78066m = true;
        s().destroy();
        x().destroy();
        this.f78057c = null;
        C().uiDestroy();
        E();
    }

    public final boolean p(@NotNull AbsSingleController controller, boolean z2, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (s().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            s().executeOp(controller);
            return true;
        }
        if (x().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            x().writeCmd(new CmdPtReal(controller));
            return true;
        }
        if (function0 == null) {
            return false;
        }
        function0.invoke();
        return false;
    }

    public final void q(@NotNull List<? extends AbsSingleController> controllers, boolean z2, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        if (s().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            s().u(controllers);
        } else if (x().isOpCommEnable()) {
            if (z2) {
                showLoading$default(this, 0L, 1, null);
            }
            x().writeCmd(CmdPtReal.Companion.b(controllers));
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    @Nullable
    public final FragmentActivity r() {
        return this.f78057c;
    }

    @NotNull
    public final AbsBleOp s() {
        return (AbsBleOp) this.f78060g.getValue();
    }

    @NotNull
    public final BleOpCallback t() {
        return (BleOpCallback) this.f78064k.getValue();
    }

    public final int v() {
        return this.f78058d;
    }

    @NotNull
    public final BleIotInfo w() {
        return this.f78056b;
    }

    @NotNull
    public final AbsIotOpV1 x() {
        return (AbsIotOpV1) this.f78061h.getValue();
    }

    @NotNull
    public final IotOpCallback y() {
        return (IotOpCallback) this.f78063j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean addControllerCmd$default(BaseCommandOp baseCommandOp, AbsSingleController absSingleController, boolean z2, boolean z5, boolean z6, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addControllerCmd");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            z5 = true;
        }
        if ((i2 & 8) != 0) {
            z6 = false;
        }
        if ((i2 & 16) != 0) {
            function0 = null;
        }
        return baseCommandOp.g(absSingleController, z2, z5, z6, function0);
    }
}