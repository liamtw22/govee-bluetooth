package com.govee.base_h71xx.sku_base.adjust;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.govee.base2home.BaseRPNetActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.custom.AppOlderDialog;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.device.DeviceM;
import com.govee.base2home.device.EventDeviceTopic;
import com.govee.base2home.device.IDeviceNet;
import com.govee.base2home.device.net.DevicePactRequest;
import com.govee.base2home.device.net.DevicePactResponse;
import com.govee.base2home.event.NameUpdateEvent;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2home.sku.ShopGuideM;
import com.govee.base2home.support.SupManager;
import com.govee.base2home.support.UiConfig;
import com.govee.base2home.ui.showguide.ShowGuideView;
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
import com.govee.base2light.light.EventBleTimeMillsUpdate;
import com.govee.base2light.light.v1.AbsMicFragmentV4;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.EventReportPact;
import com.govee.base2light.pact.IFrame;
import com.govee.base2light.pact.IFrameResult;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.header.AbsHeadUI;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsPactAdjustAc4BleIot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsPactAdjustAc4BleIot.kt\ncom/govee/base_h71xx/sku_base/adjust/AbsPactAdjustAc4BleIot\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,784:1\n70#2,4:785\n*S KotlinDebug\n*F\n+ 1 AbsPactAdjustAc4BleIot.kt\ncom/govee/base_h71xx/sku_base/adjust/AbsPactAdjustAc4BleIot\n*L\n441#1:785,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsPactAdjustAc4BleIot extends BaseRPNetActivity implements ShopGuideM.OnShowListener {
    public NestedScrollView A;
    public PercentRelativeLayout B;
    protected View G;
    protected ImageView H;
    protected ImageView L;

    @Nullable
    private SupManager M;
    public ConnectUIV1 N;
    public AbsHeadUI P;

    @Nullable
    private IFrame Q;

    @Nullable
    private BleIotInfo R;
    private boolean T;
    private boolean V;
    private boolean V0;
    private boolean W;
    private boolean X;

    @Nullable
    private ShopGuideM Z;

    /* renamed from: k0, reason: collision with root package name */
    private long f78041k0;

    @Nullable
    private Handler S = new Handler(Looper.getMainLooper());

    @NotNull
    private final ConcurrentLinkedQueue<String> Y = new ConcurrentLinkedQueue<>();
    private boolean j1 = true;

    private final void E2(View view, PercentRelativeLayout.LayoutParams layoutParams) {
        N2().addView(view, layoutParams);
    }

    private final void H2() {
        BleIotInfo bleIotInfo = this.R;
        if (bleIotInfo == null || !AbsMicFragmentV4.isMicModeByPhoneColorMode(bleIotInfo.sku, bleIotInfo.device)) {
            return;
        }
        AbsMicFragmentV4.saveMicModeByPhone(bleIotInfo.sku, bleIotInfo.device, false);
    }

    private final void I2() {
        if (this.X) {
            this.X = false;
            BleUpdateHintDialog.hideDialog(getClass().getName());
        }
    }

    private final void I3(boolean z2) {
        if (z2) {
            SupManager supManager = this.M;
            if (supManager != null) {
                supManager.show();
                return;
            }
            return;
        }
        SupManager supManager2 = this.M;
        if (supManager2 != null) {
            supManager2.dismiss();
        }
    }

    private final PercentRelativeLayout.LayoutParams U2(int i2, int i3) {
        return new PercentRelativeLayout.LayoutParams(i2, i3);
    }

    private final void e3(int i2) {
        B3(V2());
        Q2().s();
        View viewE = Q2().e();
        if (viewE != null) {
            viewE.setId(i2);
            G2(viewE, -1, -2, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        ShopGuideM shopGuideM = absPactAdjustAc4BleIot.Z;
        if (shopGuideM != null) {
            shopGuideM.m();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        ShopGuideM shopGuideM = absPactAdjustAc4BleIot.Z;
        if (shopGuideM != null) {
            shopGuideM.n();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot, View view) {
        view.setEnabled(false);
        absPactAdjustAc4BleIot.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        absPactAdjustAc4BleIot.K3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        absPactAdjustAc4BleIot.L3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        absPactAdjustAc4BleIot.K3();
    }

    private final void s3() {
        if (this.T) {
            return;
        }
        this.T = true;
        BleIotInfo bleIotInfo = this.R;
        if (bleIotInfo != null && BleController.getInstance().w()) {
            EventBleTimeMillsUpdate.sendEventBleTimeMillsUpdate(bleIotInfo.sku, bleIotInfo.device);
        }
        this.S = null;
        SupManager supManager = this.M;
        if (supManager != null) {
            supManager.onDestroy();
        }
        IFrame iFrame = this.Q;
        if (iFrame != null) {
            iFrame.destroy();
        }
        BleUpdateHintDialog.hideDialog(getClass().getName());
        AppOlderDialog.hideDialog();
        L2().f();
        k3();
    }

    public final void A3(@Nullable Handler handler) {
        this.S = handler;
    }

    public final void B3(@NotNull AbsHeadUI absHeadUI) {
        Intrinsics.checkNotNullParameter(absHeadUI, "<set-?>");
        this.P = absHeadUI;
    }

    public final void C3(boolean z2) {
        this.V = z2;
    }

    public int D2() {
        return R.id.top_flag;
    }

    public final void D3(@Nullable BleIotInfo bleIotInfo) {
        this.R = bleIotInfo;
    }

    public final void E3(long j2) {
        this.f78041k0 = j2;
    }

    public final void F2(@Nullable View view, int i2, int i3, int i5) {
        PercentRelativeLayout.LayoutParams layoutParamsU2 = U2(i3, i5);
        layoutParamsU2.addRule(3, i2);
        E2(view, layoutParamsU2);
    }

    public final void F3(@NotNull NestedScrollView nestedScrollView) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<set-?>");
        this.A = nestedScrollView;
    }

    public final void G2(@Nullable View view, int i2, int i3, int i5) {
        PercentRelativeLayout.LayoutParams layoutParamsU2 = U2(i2, i3);
        ((RelativeLayout.LayoutParams) layoutParamsU2).topMargin = i5;
        E2(view, layoutParamsU2);
    }

    protected final void G3(@Nullable ShopGuideM shopGuideM) {
        this.Z = shopGuideM;
    }

    protected final void H3(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.G = view;
    }

    @NotNull
    protected final ImageView J2() {
        ImageView imageView = this.H;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnGuide");
        return null;
    }

    public abstract boolean J3();

    @NotNull
    protected final ImageView K2() {
        ImageView imageView = this.L;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnGuideClose");
        return null;
    }

    protected final void K3() {
        IFrame iFrame = this.Q;
        if (iFrame != null) {
            iFrame.toSettingAc(this);
        }
    }

    @NotNull
    public final ConnectUIV1 L2() {
        ConnectUIV1 connectUIV1 = this.N;
        if (connectUIV1 != null) {
            return connectUIV1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectUI");
        return null;
    }

    public final void L3() {
        BleIotInfo bleIotInfo = this.R;
        if (bleIotInfo != null) {
            bleIotInfo.canUpdate();
        }
        IFrame iFrame = this.Q;
        if (iFrame != null) {
            iFrame.toUpdateAc(this);
        }
    }

    public int M2() {
        return R.layout.h71xx_component_connect_ui;
    }

    @NotNull
    public final PercentRelativeLayout N2() {
        PercentRelativeLayout percentRelativeLayout = this.B;
        if (percentRelativeLayout != null) {
            return percentRelativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException(FirebaseAnalytics.Param.P);
        return null;
    }

    @Nullable
    public final IFrame O2() {
        return this.Q;
    }

    @Nullable
    public final Handler P2() {
        return this.S;
    }

    @NotNull
    public final AbsHeadUI Q2() {
        AbsHeadUI absHeadUI = this.P;
        if (absHeadUI != null) {
            return absHeadUI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerUI");
        return null;
    }

    public final boolean R2() {
        return this.V;
    }

    public void S0() {
        final NestedScrollView nestedScrollViewW2 = W2();
        nestedScrollViewW2.post(new CaughtRunnable() { // from class: com.govee.base_h71xx.sku_base.adjust.AbsPactAdjustAc4BleIot$calculateHeight$1$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            protected void runSafe() {
                int height = nestedScrollViewW2.getHeight();
                View fucView = this.L2().f136507d;
                Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
                ViewGroup.LayoutParams layoutParams = fucView.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                layoutParams.height = height;
                fucView.setLayoutParams(layoutParams);
            }
        });
    }

    @Nullable
    public final BleIotInfo S2() {
        return this.R;
    }

    public final long T2() {
        return this.f78041k0;
    }

    @NotNull
    public abstract AbsHeadUI V2();

    @NotNull
    public final NestedScrollView W2() {
        NestedScrollView nestedScrollView = this.A;
        if (nestedScrollView != null) {
            return nestedScrollView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollContainer");
        return null;
    }

    @Nullable
    protected final ShopGuideM X2() {
        return this.Z;
    }

    @NotNull
    public abstract String Y2();

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @NotNull
    protected final View Z2() {
        View view = this.G;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("versionFlag");
        return null;
    }

    public void a3() {
        CheckVersion checkVersion;
        if (h1()) {
            return;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "inFail()");
        }
        if (!BleController.getInstance().w()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
            }
            BleIotInfo bleIotInfo = this.R;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(1);
        this.V = true;
        this.j1 = true;
        BleIotInfo bleIotInfo2 = this.R;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = 1;
            Q2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
        }
        I3(true);
        L2().i();
        L2().v(2);
        UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_FAIL);
        S0();
        I2();
        BleIotInfo bleIotInfo3 = this.R;
        if (bleIotInfo3 != null) {
            Z2().setVisibility((p3() && (checkVersion = bleIotInfo3.checkVersion) != null && checkVersion.isNeedUpdate()) ? 0 : 8);
        }
    }

    public void b3() {
        CheckVersion checkVersion;
        if (h1()) {
            return;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "inFinding()");
        }
        if (!BleController.getInstance().w()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
            }
            BleIotInfo bleIotInfo = this.R;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(0);
        this.V = false;
        this.j1 = true;
        BleIotInfo bleIotInfo2 = this.R;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = 1;
            Q2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
        }
        I3(false);
        L2().i();
        L2().v(1);
        UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_ING);
        S0();
        I2();
        BleIotInfo bleIotInfo3 = this.R;
        if (bleIotInfo3 != null) {
            Z2().setVisibility((p3() && (checkVersion = bleIotInfo3.checkVersion) != null && checkVersion.isNeedUpdate()) ? 0 : 8);
        }
    }

    public void c3() {
        CheckVersion checkVersion;
        if (h1()) {
            return;
        }
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "inNormal()");
        }
        if (!BleController.getInstance().w()) {
            if (LogInfra.openLog()) {
                LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
            }
            BleIotInfo bleIotInfo = this.R;
            if (bleIotInfo != null) {
                bleIotInfo.checkVersion = null;
            }
        }
        EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(2);
        this.V = false;
        this.j1 = false;
        BleIotInfo bleIotInfo2 = this.R;
        if (bleIotInfo2 != null) {
            bleIotInfo2.headerType = bleIotInfo2.open ? 3 : 2;
            Q2().x(bleIotInfo2.headerOpType, bleIotInfo2.headerType, bleIotInfo2.open);
            I3(false);
            EventInfoUpdate.sendEventInfoUpdate(bleIotInfo2.sku, bleIotInfo2.device, bleIotInfo2.deviceName, bleIotInfo2.versionHard, bleIotInfo2.versionSoft, bleIotInfo2.checkVersion, bleIotInfo2.dspVersion, bleIotInfo2.aiVersion);
            if (bleIotInfo2.open) {
                L2().b();
            } else {
                L2().i();
                L2().v(3);
            }
            UpdateConnectUIEvent.Companion.a(UpdateConnectState.STATUS_DEVICE_CLOSE);
            if (bleIotInfo2.canUpdate()) {
                I2();
            }
            Z2().setVisibility((p3() && (checkVersion = bleIotInfo2.checkVersion) != null && checkVersion.isNeedUpdate()) ? 0 : 8);
        }
    }

    public void d3() {
        int i2 = com.govee.ui.R.string.b2light_ble_wifi_fail_des;
        String string = ResUtil.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = ResUtil.getString(i2) + ResUtil.getString(com.govee.ui.R.string.gps_close_4_detail_ac_ble_device_found);
        String string2 = ResUtil.getString(com.govee.ui.R.string.b2light_reconnect);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        v3(new ConnectUIV1((AppCompatActivity) this, M2(), (CharSequence) string, (CharSequence) string2, (CharSequence) "", false, (CharSequence) str));
    }

    public void f3() {
        F3((NestedScrollView) findViewById(R.id.scroll_container));
        w3((PercentRelativeLayout) findViewById(R.id.content));
        H3(findViewById(com.govee.base2newth.R.id.version_flag));
        t3((ImageView) findViewById(com.govee.base2home.R.id.btn_guide));
        Ext4ViewKt.clickDelay$default(J2(), 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsPactAdjustAc4BleIot.g3(this.f78073c);
            }
        }, 1, null);
        u3((ImageView) findViewById(com.govee.base2home.R.id.btn_guide_close));
        Ext4ViewKt.clickDelay$default(K2(), 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsPactAdjustAc4BleIot.h3(this.f78074c);
            }
        }, 1, null);
        ((ImageView) findViewById(R.id.btn_back)).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbsPactAdjustAc4BleIot.i3(this.f78075c, view);
            }
        });
        View viewFindViewById = findViewById(com.govee.base2light.R.id.btn_setting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsPactAdjustAc4BleIot.j3(this.f78350c);
            }
        }, 1, null);
    }

    @Override // android.app.Activity
    public void finish() {
        s3();
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public boolean h1() {
        return this.T || super.h1();
    }

    protected final void k3() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "innerRecycler()");
        }
    }

    @Override // com.govee.base2home.BaseRPNetActivity
    protected void l2() {
        super.l2();
        IFrame iFrame = this.Q;
        if (iFrame != null) {
            iFrame.findDevice();
        }
    }

    public final boolean l3() {
        return this.V0;
    }

    public final boolean m3() {
        return this.j1;
    }

    @NotNull
    public abstract IFrame n3(@NotNull IFrameResult iFrameResult, @NotNull BleIotInfo bleIotInfo);

    @Nullable
    public abstract BleIotInfo o3(@Nullable Intent intent);

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        s3();
        super.onBackPressed();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onCheckVersion(@NotNull VersionUIEvent event) {
        CheckVersion checkVersion;
        Intrinsics.checkNotNullParameter(event, "event");
        BleIotInfo bleIotInfo = this.R;
        if (event.a(bleIotInfo != null ? bleIotInfo.sku : null, bleIotInfo != null ? bleIotInfo.device : null)) {
            if (LogInfra.openLog()) {
                LogInfra.Log.i(this.f26536c, "onCheckVersion()");
            }
            if (!BleController.getInstance().w()) {
                if (LogInfra.openLog()) {
                    LogInfra.Log.w(this.f26536c, "蓝牙未连接,清空升级信息");
                }
                BleIotInfo bleIotInfo2 = this.R;
                if (bleIotInfo2 != null) {
                    bleIotInfo2.checkVersion = null;
                    return;
                }
                return;
            }
            BleIotInfo bleIotInfo3 = this.R;
            if (bleIotInfo3 != null) {
                bleIotInfo3.checkVersion = event.f34701a;
            }
            if (bleIotInfo3 != null) {
                bleIotInfo3.aiVersion = event.f34702b;
            }
            if (bleIotInfo3 != null) {
                EventInfoUpdate.sendEventInfoUpdate(bleIotInfo3.sku, bleIotInfo3.device, bleIotInfo3.deviceName, bleIotInfo3.versionHard, bleIotInfo3.versionSoft, bleIotInfo3.checkVersion, bleIotInfo3.dspVersion, bleIotInfo3.aiVersion);
                Z2().setVisibility((p3() && (checkVersion = bleIotInfo3.checkVersion) != null && checkVersion.isNeedUpdate()) ? 0 : 8);
            }
        }
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.f78041k0 = getIntent().getLongExtra("jumpStartTime", System.currentTimeMillis());
            this.V0 = getIntent().getBooleanExtra("isDevListJumpStart", false);
        }
        f3();
        this.R = o3(getIntent());
        ColorsM.f34423p.l(true);
        int[] iArr = {1, 2, 3, 4, 5, 6};
        e3(iArr[0]);
        d3();
        View fucView = L2().f136507d;
        Intrinsics.checkNotNullExpressionValue(fucView, "fucView");
        fucView.setId(iArr[1]);
        G2(fucView, L2().f136510v, L2().f136511w, 0);
        H2();
        AbsPactAdjustAc4BleIot$onCreate$frameResult$1 absPactAdjustAc4BleIot$onCreate$frameResult$1 = new AbsPactAdjustAc4BleIot$onCreate$frameResult$1(this);
        BleIotInfo bleIotInfo = this.R;
        if (bleIotInfo != null) {
            this.Q = n3(absPactAdjustAc4BleIot$onCreate$frameResult$1, bleIotInfo);
            AbsHeadUI absHeadUIQ2 = Q2();
            String deviceName = bleIotInfo.deviceName;
            Intrinsics.checkNotNullExpressionValue(deviceName, "deviceName");
            absHeadUIQ2.w(deviceName);
        }
        UiConfig config4Content = UiConfig.getConfig4Content();
        BleIotInfo bleIotInfo2 = this.R;
        this.M = new SupManager(this, config4Content, bleIotInfo2 != null ? bleIotInfo2.sku : null);
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        BleIotInfo bleIotInfo3 = this.R;
        analyticsRecorder.f("use_count", "into_detail", bleIotInfo3 != null ? bleIotInfo3.sku : null);
        K0(D2(), (AppUtil.getScreenWidth() * 61) / 750);
        p2();
        BleIotInfo bleIotInfo4 = this.R;
        Intrinsics.checkNotNull(bleIotInfo4);
        String str = bleIotInfo4.sku;
        BleIotInfo bleIotInfo5 = this.R;
        Intrinsics.checkNotNull(bleIotInfo5);
        this.Z = new ShopGuideM(this, str, bleIotInfo5.device, this);
        BleIotInfo bleIotInfo6 = this.R;
        if (bleIotInfo6 != null) {
            ShowGuideView.Companion companion = ShowGuideView.f;
            ImageView imageViewJ2 = J2();
            String sku = bleIotInfo6.sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            String device = bleIotInfo6.device;
            Intrinsics.checkNotNullExpressionValue(device, "device");
            companion.a(this, imageViewJ2, sku, device);
        }
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        H2();
        s3();
        ShopGuideM shopGuideM = this.Z;
        if (shopGuideM != null) {
            shopGuideM.onDestroy();
        }
        Q2().u();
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
            this.Y.add(str);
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
        if (event.f136667a != 1 || (iFrame = this.Q) == null) {
            return;
        }
        iFrame.findDevice();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventDeviceTopic(@NotNull EventDeviceTopic event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onEventDeviceTopic() sku = " + event.f32142a + " ; device = " + event.f32143b + "\ntopic = " + event.f32144c);
        }
        BleIotInfo bleIotInfo = this.R;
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
                if (!this.Y.contains(str)) {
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
        BleIotInfo bleIotInfo = this.R;
        if (Intrinsics.areEqual(sku, bleIotInfo != null ? bleIotInfo.sku : null)) {
            BleIotInfo bleIotInfo2 = this.R;
            if (Intrinsics.areEqual(device, bleIotInfo2 != null ? bleIotInfo2.device : null)) {
                boolean zNeedShowUpdateHint = UpdateHint4VersionConfig.read().needShowUpdateHint(sku, device, newSoftVersion, newHardVersion);
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(this.f26536c, "onEventShowUpdateHintDialog() needShowUpdateHint = " + zNeedShowUpdateHint);
                }
                if (zNeedShowUpdateHint) {
                    UpdateHint4VersionConfig.read().recordUpdateHint(sku, device, newSoftVersion, newHardVersion);
                    this.X = true;
                    BleIotInfo bleIotInfo3 = this.R;
                    BleUpdateHintDialog.showDialog(this, bleIotInfo3 != null ? bleIotInfo3.sku : null, new BleUpdateHintDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.f
                        @Override // com.govee.ui.dialog.BleUpdateHintDialog.DoneListener
                        public final void doDone() {
                            AbsPactAdjustAc4BleIot.q3(this.f78352a);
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
            LogInfra.Log.i(this.f26536c, "onEventTryConnectDevice() isFail = " + this.j1);
        }
        if (!this.j1 && !event.f43018a) {
            if (LogInfra.openLog()) {
                LogInfra.Log.e(this.f26536c, "已经连接");
            }
            EventTryConnectDeviceResult.sendEventTryConnectDeviceResult(2);
        } else {
            IFrame iFrame = this.Q;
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
        BleIotInfo bleIotInfo = this.R;
        if (bleIotInfo != null) {
            bleIotInfo.deviceName = strA;
        }
        Q2().w(strA);
    }

    @Override // com.govee.base2home.BaseRPNetActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.V0) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                BleIotInfo bleIotInfo = this.R;
                String str = bleIotInfo != null ? bleIotInfo.sku : null;
                LogInfra.Log.e("LogMonitor", str + " 详情页跳转时间:" + (System.currentTimeMillis() - this.f78041k0));
            }
        }
        if (this.V) {
            p2();
        } else {
            EventDiyModeShowingChange.sendEventDiyModeShowingChange();
        }
        LoadingDialog.hideAllLoadingDialog();
        if (J3()) {
            DeviceM.f32137d.a(this, new ConfirmDialogV3.ClickDoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.e
                @Override // com.govee.ui.dialog.ConfirmDialogV3.ClickDoneListener
                public final void doDone() {
                    AbsPactAdjustAc4BleIot.r3(this.f78351a);
                }
            });
        }
        ShopGuideM shopGuideM = this.Z;
        Intrinsics.checkNotNull(shopGuideM);
        shopGuideM.v();
    }

    @Override // com.govee.base2home.sku.ShopGuideM.OnShowListener
    public void onShow(boolean z2, @Nullable String str, boolean z5) {
        J2().setVisibility(z2 ? 0 : 8);
        K2().setVisibility(z5 ? 0 : 8);
        if (z2) {
            Glide.with((FragmentActivity) this).p(str).u1(J2());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateResultEvent(@NotNull UpdateResultEvent event) {
        BleIotInfo bleIotInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onUpdateResultEvent()");
        }
        if (!event.b() || (bleIotInfo = this.R) == null) {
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
        IFrame iFrame = this.Q;
        if (iFrame != null) {
            iFrame.findDevice();
        }
        EventInfoUpdate.sendEventInfoUpdate(bleIotInfo.sku, bleIotInfo.device, bleIotInfo.deviceName, bleIotInfo.versionHard, bleIotInfo.versionSoft, bleIotInfo.checkVersion, bleIotInfo.dspVersion, bleIotInfo.aiVersion);
    }

    public boolean p3() {
        return false;
    }

    protected final void t3(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.H = imageView;
    }

    protected final void u3(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.L = imageView;
    }

    public final void v3(@NotNull ConnectUIV1 connectUIV1) {
        Intrinsics.checkNotNullParameter(connectUIV1, "<set-?>");
        this.N = connectUIV1;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }

    public final void w3(@NotNull PercentRelativeLayout percentRelativeLayout) {
        Intrinsics.checkNotNullParameter(percentRelativeLayout, "<set-?>");
        this.B = percentRelativeLayout;
    }

    public final void x3(boolean z2) {
        this.V0 = z2;
    }

    public final void y3(boolean z2) {
        this.j1 = z2;
    }

    public final void z3(@Nullable IFrame iFrame) {
        this.Q = iFrame;
    }
}