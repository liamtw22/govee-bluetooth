package com.govee.base_h71xx.sku_base.adjust;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import com.govee.base2home.BaseRPNetActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.custom.AppOlderDialog;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.device.DeviceM;
import com.govee.base2home.device.EventDeviceTopic;
import com.govee.base2home.device.IDeviceNet;
import com.govee.base2home.device.net.DevicePactRequest;
import com.govee.base2home.device.net.DevicePactResponse;
import com.govee.base2home.event.NameUpdateEvent;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2home.support.SupManager;
import com.govee.base2home.support.UiConfig;
import com.govee.base2home.update.UpdateHint4VersionConfig;
import com.govee.base2home.update.download.AiVersion;
import com.govee.base2home.update.download.CheckVersion;
import com.govee.base2home.update.event.EventShowUpdateHintDialog;
import com.govee.base2home.update.event.VersionUIEvent;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ac.diy.v3.EventDiyModeShowingChange;
import com.govee.base2light.ac.effect.EventTryConnectDevice;
import com.govee.base2light.ac.effect.EventTryConnectDeviceResult;
import com.govee.base2light.ac.update.UpdateResultEvent;
import com.govee.base2light.ble.controller.AbsMode;
import com.govee.base2light.ble.controller.ISubMode;
import com.govee.base2light.light.EventBleTimeMillsUpdate;
import com.govee.base2light.light.v1.AbsMicFragmentV4;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.EventReportPact;
import com.govee.base2light.pact.IFrame;
import com.govee.base2light.pact.IFrameResult;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.header.AbsHeadUI;
import com.govee.base_h71xx.base.view.H71xxToolBar;
import com.govee.base_h71xx.databinding.H71xxActivityAbsPactAdjustBinding;
import com.govee.base_h71xx.sku_base.adjust.notify_event.UpdateConnectState;
import com.govee.base_h71xx.sku_base.adjust.notify_event.UpdateConnectUIEvent;
import com.govee.ble.BleController;
import com.govee.home.account.config.AccountConfig;
import com.govee.ui.ac.EventInfoUpdate;
import com.govee.ui.component.ConnectUIV1;
import com.govee.ui.dialog.BleUpdateHintDialog;
import com.govee.ui.dialog.ConfirmDialogV3;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.NetUtil;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentRelativeLayout;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsPactAdjustAc4BleIotV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsPactAdjustAc4BleIotV2.kt\ncom/govee/base_h71xx/sku_base/adjust/AbsPactAdjustAc4BleIotV2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,743:1\n63#2,4:744\n63#2,4:748\n63#2,4:752\n*S KotlinDebug\n*F\n+ 1 AbsPactAdjustAc4BleIotV2.kt\ncom/govee/base_h71xx/sku_base/adjust/AbsPactAdjustAc4BleIotV2\n*L\n252#1:744,4\n270#1:748,4\n272#1:752,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsPactAdjustAc4BleIotV2 extends BaseRPNetActivity implements H71xxToolBar.IToolbarCallBack {
    public H71xxActivityAbsPactAdjustBinding A;

    @Nullable
    private SupManager B;
    public ConnectUIV1 G;
    public AbsHeadUI H;

    @Nullable
    private IFrame L;

    @Nullable
    private BleIotInfo M;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;

    @Nullable
    private Handler N = new Handler(Looper.getMainLooper());

    @NotNull
    private final ConcurrentLinkedQueue<String> T = new ConcurrentLinkedQueue<>();
    private boolean V = true;

    private final void C2() {
        CheckVersion checkVersion;
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo != null) {
            Ext4ViewKt.visibleByBoolean(F2().f76919g.getRightRedView(), Z2() && (checkVersion = bleIotInfo.checkVersion) != null && checkVersion.isNeedUpdate());
        }
    }

    private final void D2() {
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo == null || !AbsMicFragmentV4.isMicModeByPhoneColorMode(bleIotInfo.sku, bleIotInfo.device)) {
            return;
        }
        AbsMicFragmentV4.saveMicModeByPhone(bleIotInfo.sku, bleIotInfo.device, false);
    }

    private final void E2() {
        if (this.S) {
            this.S = false;
            BleUpdateHintDialog.hideDialog(getClass().getName());
        }
    }

    private final PercentRelativeLayout.LayoutParams N2(int i2, int i3) {
        return new PercentRelativeLayout.LayoutParams(i2, i3);
    }

    private final void U2(int i2) {
        i3(O2());
        K2().s();
        View viewE = K2().e();
        if (viewE != null) {
            viewE.setId(i2);
            B2(viewE, -1, -2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a3(AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2) {
        absPactAdjustAc4BleIotV2.o3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b3(AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2) {
        absPactAdjustAc4BleIotV2.n3();
    }

    private final void c3() {
        ISubMode iSubMode;
        if (this.P) {
            return;
        }
        this.P = true;
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo != null) {
            AbsMode absMode = bleIotInfo.mode;
            if (absMode != null && (iSubMode = absMode.subMode) != null) {
                String strBeModeUse = ParamFixedValue.beModeUse(iSubMode.getAnalyticModeName());
                Intrinsics.checkNotNullExpressionValue(strBeModeUse, "beModeUse(...)");
                AnalyticsRecorder.getInstance().f("use_count", bleIotInfo.sku, strBeModeUse);
            }
            if (BleController.getInstance().w()) {
                EventBleTimeMillsUpdate.sendEventBleTimeMillsUpdate(bleIotInfo.sku, bleIotInfo.device);
            }
        }
        this.N = null;
        SupManager supManager = this.B;
        if (supManager != null) {
            supManager.onDestroy();
        }
        IFrame iFrame = this.L;
        if (iFrame != null) {
            iFrame.destroy();
        }
        BleUpdateHintDialog.hideDialog(getClass().getName());
        AppOlderDialog.hideDialog();
        G2().f();
        V2();
    }

    private final void l3(boolean z2) {
        if (z2) {
            SupManager supManager = this.B;
            if (supManager != null) {
                supManager.show();
                return;
            }
            return;
        }
        SupManager supManager2 = this.B;
        if (supManager2 != null) {
            supManager2.dismiss();
        }
    }

    private final void n3() {
        IFrame iFrame = this.L;
        if (iFrame != null) {
            iFrame.toSettingAc(this);
        }
    }

    private final void z2(View view, PercentRelativeLayout.LayoutParams layoutParams) {
        F2().f76918d.addView(view, layoutParams);
    }

    public final void A2(@Nullable View view, int i2, int i3, int i5) {
        PercentRelativeLayout.LayoutParams layoutParamsN2 = N2(i3, i5);
        layoutParamsN2.addRule(3, i2);
        z2(view, layoutParamsN2);
    }

    public final void B2(@Nullable View view, int i2, int i3, int i5) {
        PercentRelativeLayout.LayoutParams layoutParamsN2 = N2(i2, i3);
        ((RelativeLayout.LayoutParams) layoutParamsN2).topMargin = i5;
        z2(view, layoutParamsN2);
    }

    @NotNull
    public final H71xxActivityAbsPactAdjustBinding F2() {
        H71xxActivityAbsPactAdjustBinding h71xxActivityAbsPactAdjustBinding = this.A;
        if (h71xxActivityAbsPactAdjustBinding != null) {
            return h71xxActivityAbsPactAdjustBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @NotNull
    public final ConnectUIV1 G2() {
        ConnectUIV1 connectUIV1 = this.G;
        if (connectUIV1 != null) {
            return connectUIV1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectUI");
        return null;
    }

    public int H2() {
        return R.layout.h71xx_component_connect_ui;
    }

    @Nullable
    public final IFrame I2() {
        return this.L;
    }

    @Nullable
    public final Handler J2() {
        return this.N;
    }

    @NotNull
    public final AbsHeadUI K2() {
        AbsHeadUI absHeadUI = this.H;
        if (absHeadUI != null) {
            return absHeadUI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerUI");
        return null;
    }

    public final boolean L2() {
        return this.Q;
    }

    @Nullable
    public final BleIotInfo M2() {
        return this.M;
    }

    @NotNull
    public abstract AbsHeadUI O2();

    @NotNull
    public abstract String P2();

    public void Q2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "inFail()");
        }
        if (!BleController.getInstance().w()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
            }
            BleIotInfo bleIotInfo = this.M;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(1);
        this.Q = true;
        this.V = true;
        BleIotInfo bleIotInfo2 = this.M;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = 1;
            K2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
        }
        l3(true);
        G2().i();
        G2().v(2);
        UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_FAIL);
        S0();
        E2();
        C2();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean R0(int i2) {
        d3((H71xxActivityAbsPactAdjustBinding) DataBindingUtil.setContentView(this, i2));
        return true;
    }

    public void R2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "inFinding()");
        }
        if (!BleController.getInstance().w()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
            }
            BleIotInfo bleIotInfo = this.M;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(0);
        this.Q = false;
        this.V = true;
        BleIotInfo bleIotInfo2 = this.M;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = 1;
            K2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
        }
        l3(false);
        G2().i();
        G2().v(1);
        UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_ING);
        S0();
        E2();
        C2();
    }

    public void S0() {
        final NestedScrollView nestedScrollView = F2().f;
        nestedScrollView.post(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.adjust.AbsPactAdjustAc4BleIotV2$calculateHeight$1$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                int height = nestedScrollView.getHeight();
                View fucView = this.G2().f136507d;
                Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
                ViewGroup.LayoutParams layoutParams = fucView.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                layoutParams.height = height;
                fucView.setLayoutParams(layoutParams);
            }
        });
    }

    public void S2() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "inNormal() ");
        }
        if (!BleController.getInstance().w()) {
            String TAG2 = this.f26536c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(TAG2, "inNormal() 蓝牙未连接,清空升级信息 ");
            }
            BleIotInfo bleIotInfo = this.M;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(2);
        this.Q = false;
        this.V = false;
        BleIotInfo bleIotInfo2 = this.M;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = bleIotInfo2.open ? 3 : 2;
            K2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
            l3(false);
            EventInfoUpdate.sendEventInfoUpdate(bleIotInfo2.sku, bleIotInfo2.device, bleIotInfo2.deviceName, bleIotInfo2.versionHard, bleIotInfo2.versionSoft, bleIotInfo2.checkVersion, bleIotInfo2.dspVersion, bleIotInfo2.aiVersion);
            if (bleIotInfo2.open) {
                G2().b();
            } else {
                G2().i();
                G2().v(3);
            }
            UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_DEVICE_CLOSE);
            if (bleIotInfo2.canUpdate()) {
                E2();
            }
            C2();
        }
    }

    public void T2() {
        int i2 = com.govee.ui.R.string.b2light_ble_wifi_fail_des;
        String string = ResUtil.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = ResUtil.getString(i2) + ResUtil.getString(com.govee.ui.R.string.gps_close_4_detail_ac_ble_device_found);
        String string2 = ResUtil.getString(com.govee.ui.R.string.b2light_reconnect);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        e3(new ConnectUIV1((AppCompatActivity) this, H2(), (CharSequence) string, (CharSequence) string2, (CharSequence) "", false, (CharSequence) str));
    }

    protected final void V2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "innerRecycler()");
        }
    }

    public final boolean W2() {
        return this.V;
    }

    @NotNull
    public abstract IFrame X2(@NotNull IFrameResult iFrameResult, @NotNull BleIotInfo bleIotInfo);

    @Nullable
    public abstract BleIotInfo Y2(@Nullable Intent intent);

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    public boolean Z2() {
        return false;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_activity_abs_pact_adjust;
    }

    public final void d3(@NotNull H71xxActivityAbsPactAdjustBinding h71xxActivityAbsPactAdjustBinding) {
        Intrinsics.checkNotNullParameter(h71xxActivityAbsPactAdjustBinding, "<set-?>");
        this.A = h71xxActivityAbsPactAdjustBinding;
    }

    public final void e3(@NotNull ConnectUIV1 connectUIV1) {
        Intrinsics.checkNotNullParameter(connectUIV1, "<set-?>");
        this.G = connectUIV1;
    }

    public final void f3(boolean z2) {
        this.V = z2;
    }

    @Override // android.app.Activity
    public void finish() {
        c3();
        super.finish();
    }

    public final void g3(@Nullable IFrame iFrame) {
        this.L = iFrame;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean h1() {
        return this.P || super.h1();
    }

    public final void h3(@Nullable Handler handler) {
        this.N = handler;
    }

    public final void i3(@NotNull AbsHeadUI absHeadUI) {
        Intrinsics.checkNotNullParameter(absHeadUI, "<set-?>");
        this.H = absHeadUI;
    }

    public final void j3(boolean z2) {
        this.Q = z2;
    }

    public final void k3(@Nullable BleIotInfo bleIotInfo) {
        this.M = bleIotInfo;
    }

    @Override // com.govee.base2home.BaseRPNetActivity
    protected void l2() {
        super.l2();
        IFrame iFrame = this.L;
        if (iFrame != null) {
            iFrame.findDevice();
        }
    }

    @Override // com.govee.base_h71xx.base.view.H71xxToolBar.IToolbarCallBack
    public void leftViewClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(false);
        onBackPressed();
    }

    public abstract boolean m3();

    public final void o3() {
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo != null) {
            bleIotInfo.canUpdate();
        }
        IFrame iFrame = this.L;
        if (iFrame != null) {
            iFrame.toUpdateAc(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        c3();
        super.onBackPressed();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onCheckVersion(@NotNull VersionUIEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BleIotInfo bleIotInfo = this.M;
        if (event.a(bleIotInfo != null ? bleIotInfo.sku : null, bleIotInfo != null ? bleIotInfo.device : null)) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(this.f26536c, "onCheckVersion()");
            }
            if (!BleController.getInstance().w()) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
                }
                BleIotInfo bleIotInfo2 = this.M;
                if (bleIotInfo2 != null) {
                    bleIotInfo2.checkVersion = null;
                    return;
                }
                return;
            }
            BleIotInfo bleIotInfo3 = this.M;
            if (bleIotInfo3 != null) {
                bleIotInfo3.checkVersion = event.f34701a;
            }
            if (bleIotInfo3 != null) {
                bleIotInfo3.aiVersion = event.f34702b;
            }
            if (bleIotInfo3 != null) {
                EventInfoUpdate.sendEventInfoUpdate(bleIotInfo3.sku, bleIotInfo3.device, bleIotInfo3.deviceName, bleIotInfo3.versionHard, bleIotInfo3.versionSoft, bleIotInfo3.checkVersion, bleIotInfo3.dspVersion, bleIotInfo3.aiVersion);
                C2();
            }
        }
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        F2().f76919g.setToolbarCallback(this);
        this.M = Y2(getIntent());
        ColorsM.f34423p.l(true);
        int[] iArr = {1, 2, 3, 4, 5, 6};
        U2(iArr[0]);
        T2();
        View fucView = G2().f136507d;
        Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
        fucView.setId(iArr[1]);
        B2(fucView, G2().f136510v, G2().f136511w, 0);
        D2();
        AbsPactAdjustAc4BleIotV2$onCreate$frameResult$1 absPactAdjustAc4BleIotV2$onCreate$frameResult$1 = new AbsPactAdjustAc4BleIotV2$onCreate$frameResult$1(this);
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo != null) {
            this.L = X2(absPactAdjustAc4BleIotV2$onCreate$frameResult$1, bleIotInfo);
            AbsHeadUI absHeadUIK2 = K2();
            String deviceName = bleIotInfo.deviceName;
            Intrinsics.checkNotNullExpressionValue(deviceName, "deviceName");
            absHeadUIK2.w(deviceName);
        }
        UiConfig config4Content = UiConfig.getConfig4Content();
        BleIotInfo bleIotInfo2 = this.M;
        this.B = new SupManager(this, config4Content, bleIotInfo2 != null ? bleIotInfo2.sku : null);
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        BleIotInfo bleIotInfo3 = this.M;
        analyticsRecorder.f("use_count", "into_detail", bleIotInfo3 != null ? bleIotInfo3.sku : null);
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        p2();
        BleIotInfo bleIotInfo4 = this.M;
        if (bleIotInfo4 != null) {
            H71xxToolBar h71xxToolBar = F2().f76919g;
            String sku = bleIotInfo4.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfo4.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            h71xxToolBar.g(this, sku, device);
        }
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        D2();
        c3();
        K2().u();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onDevicePactResponse(@NotNull DevicePactResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f25754x.isMyTransaction(response)) {
            DevicePactRequest request = response.getRequest();
            Intrinsics.checkNotNullExpressionValue(request, "getRequest(...)");
            String str = request.toStr();
            Intrinsics.checkNotNullExpressionValue(str, "toStr(...)");
            this.T.add(str);
            if (LogInfra.openLog()) {
                LogInfra.Log.i(this.f26536c, "onDevicePactResponse() request = " + str);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventClickConnectV1(@NotNull ConnectUIV1.EventClickConnectV1 event) {
        IFrame iFrame;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onEventClickConnectV1()");
        }
        if (event.f136667a != 1 || (iFrame = this.L) == null) {
            return;
        }
        iFrame.findDevice();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDeviceTopic(@NotNull EventDeviceTopic event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onEventDeviceTopic() sku = " + event.f32142a + " ; device = " + event.f32143b + "\ntopic = " + event.f32144c);
        }
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo == null || TextUtils.isEmpty(event.f32144c) || !bleIotInfo.isSameDevice(event.f32142a, event.f32143b)) {
            return;
        }
        bleIotInfo.topic = event.f32144c;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEventReportPact(@NotNull EventReportPact event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (NetUtil.isNetworkAvailable(this)) {
            String sku = event.f60726a;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = event.f60727b;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            int i2 = event.f60728c;
            int i3 = event.f60729d;
            if (LogInfra.openLog()) {
                LogInfra.Log.i(this.f26536c, "onEventReportPact() sku = " + sku + " ; device = " + device + " ; pactType = " + i2 + " ; pactCode = " + i3);
            }
            boolean zIsHadToken = AccountConfig.read().isHadToken();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(this.f26536c, "onEventReportPact() hadToken = " + zIsHadToken);
            }
            if (zIsHadToken) {
                DevicePactRequest devicePactRequest = new DevicePactRequest(this.f25754x.createTransaction(), sku, device, i2, i3);
                String str = devicePactRequest.toStr();
                Intrinsics.checkNotNullExpressionValue(str, "toStr(...)");
                if (!this.T.contains(str)) {
                    ((IDeviceNet) Cache.get(IDeviceNet.class)).updateDevicePact(devicePactRequest).enqueue(new Network.IHCallBack(devicePactRequest));
                    return;
                }
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(this.f26536c, "onEventReportPact() 已上报过 key = " + str);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventShowUpdateHintDialog(@NotNull EventShowUpdateHintDialog event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String sku = event.f34684a;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = event.f34685b;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        String newSoftVersion = event.f34686c;
        Intrinsics.checkNotNullExpressionValue(newSoftVersion, "newSoftVersion");
        String newHardVersion = event.f34687d;
        Intrinsics.checkNotNullExpressionValue(newHardVersion, "newHardVersion");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onEventShowUpdateHintDialog() sku = " + sku + " ; device = " + device);
            LogInfra.Log.i(this.f26536c, "onEventShowUpdateHintDialog() newSoftVersion = " + newSoftVersion + " ; newHardVersion = " + newHardVersion);
        }
        if (TextUtils.isEmpty(sku) || TextUtils.isEmpty(device) || TextUtils.isEmpty(newSoftVersion) || TextUtils.isEmpty(newHardVersion)) {
            return;
        }
        BleIotInfo bleIotInfo = this.M;
        if (Intrinsics.areEqual(sku, bleIotInfo != null ? bleIotInfo.sku : null)) {
            BleIotInfo bleIotInfo2 = this.M;
            if (Intrinsics.areEqual(device, bleIotInfo2 != null ? bleIotInfo2.device : null)) {
                boolean zNeedShowUpdateHint = UpdateHint4VersionConfig.read().needShowUpdateHint(sku, device, newSoftVersion, newHardVersion);
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(this.f26536c, "onEventShowUpdateHintDialog() needShowUpdateHint = " + zNeedShowUpdateHint);
                }
                if (zNeedShowUpdateHint) {
                    UpdateHint4VersionConfig.read().recordUpdateHint(sku, device, newSoftVersion, newHardVersion);
                    this.S = true;
                    BleIotInfo bleIotInfo3 = this.M;
                    BleUpdateHintDialog.showDialog(this, bleIotInfo3 != null ? bleIotInfo3.sku : null, new BleUpdateHintDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.h
                        @Override // com.govee.ui.dialog.BleUpdateHintDialog.DoneListener
                        public final void doDone() {
                            AbsPactAdjustAc4BleIotV2.a3(this.f78354a);
                        }
                    }, getClass().getName());
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventTryConnectDevice(@NotNull EventTryConnectDevice event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onEventTryConnectDevice() isFail = " + this.V);
        }
        if (!this.V && !event.f43018a) {
            if (LogInfra.openLog()) {
                LogInfra.Log.e(this.f26536c, "已经连接");
            }
            EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(2);
        } else {
            IFrame iFrame = this.L;
            if (iFrame != null) {
                iFrame.findDevice();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNameUpdateEvent(@NotNull NameUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String strA = event.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getNewDeviceName(...)");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onNameUpdateEvent() newDeviceName = " + strA);
        }
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        BleIotInfo bleIotInfo = this.M;
        if (bleIotInfo != null) {
            bleIotInfo.deviceName = strA;
        }
        K2().w(strA);
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.Q) {
            p2();
        } else {
            EventDiyModeShowingChange.sendEventDiyModeShowingChange();
        }
        LoadingDialog.hideAllLoadingDialog();
        if (m3()) {
            DeviceM.f32137d.a(this, new ConfirmDialogV3.ClickDoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.i
                @Override // com.govee.ui.dialog.ConfirmDialogV3.ClickDoneListener
                public final void doDone() {
                    AbsPactAdjustAc4BleIotV2.b3(this.f78355a);
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateResultEvent(@NotNull UpdateResultEvent event) {
        BleIotInfo bleIotInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onUpdateResultEvent()");
        }
        if (!event.b() || (bleIotInfo = this.M) == null) {
            return;
        }
        CheckVersion checkVersion = bleIotInfo.checkVersion;
        if (checkVersion != null) {
            bleIotInfo.versionSoft = checkVersion.getVersionSoft();
        }
        AiVersion aiVersion = bleIotInfo.aiVersion;
        if (aiVersion != null) {
            bleIotInfo.versionSoft = aiVersion.getVersionSoft();
        }
        bleIotInfo.checkVersion = null;
        bleIotInfo.aiVersion = null;
        IFrame iFrame = this.L;
        if (iFrame != null) {
            iFrame.findDevice();
        }
        EventInfoUpdate.sendEventInfoUpdate(bleIotInfo.sku, bleIotInfo.device, bleIotInfo.deviceName, bleIotInfo.versionHard, bleIotInfo.versionSoft, bleIotInfo.checkVersion, bleIotInfo.dspVersion, bleIotInfo.aiVersion);
    }

    @Override // com.govee.base_h71xx.base.view.H71xxToolBar.IToolbarCallBack
    public void rightViewClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        n3();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}