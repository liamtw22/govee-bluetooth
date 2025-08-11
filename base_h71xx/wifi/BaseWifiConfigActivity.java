package com.govee.base_h71xx.wifi;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.govee.base2home.Constant;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.EventKey;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.analytics.service.Wifi;
import com.govee.base2home.custom.ClearPwdEditText;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.custom.wifi.WifiListViewV1;
import com.govee.base2home.custom.wifi.WifiModel;
import com.govee.base2home.event.WifiInputLimitEvent;
import com.govee.base2home.h5.WebActivity;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2home.pact.BleUtil;
import com.govee.base2home.sku.WifiPswConfig;
import com.govee.base2home.support.SupManager;
import com.govee.base2home.support.UiConfig;
import com.govee.base2home.util.InputUtil;
import com.govee.base2home.util.StrUtil;
import com.govee.base2home.util.WifiUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ai4picture.SquareAiRefreshHelper;
import com.govee.base2light.ble.controller.DynamicApiSupportController;
import com.govee.base2light.ble.controller.EventDynamicApiSupport;
import com.govee.base2light.ble.controller.MultipleWifiController;
import com.govee.base2light.config.DynamicDomainConfig;
import com.govee.base2light.databinding.B2lightAcWifiChooseBinding;
import com.govee.base2light.light.ILightNet;
import com.govee.base2light.light.LightWifiRequest;
import com.govee.ble.BleController;
import com.govee.ble.event.BTStatusEvent;
import com.govee.ble.scan.ScanManager;
import com.govee.ctlchannel.ClientUnionMgr;
import com.govee.ctlchannel.ble.BluetoothManagerKt;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.message.ParserAdapter;
import com.govee.ctlchannel.resp.ApiResponse;
import com.govee.matter.pact.MtPairProtocol;
import com.govee.matter.pair.Dialog4ChangeWifiRemind;
import com.govee.matter.pair.MatterInfo;
import com.govee.mvvm.ActivityShareVmMgr;
import com.govee.mvvm.ScopeConfigKt;
import com.govee.skubusiness.activity.Activity4MatterGuideNew;
import com.govee.skubusiness.activity.BaseSkuRPActivity;
import com.govee.skubusiness.chain.HandleGms4Matter;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialog;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import com.zhy.android.percent.support.PercentRelativeLayout;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseWifiConfigActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1235:1\n18#2,4:1236\n18#2,4:1241\n18#2,4:1245\n18#2,4:1249\n32#2,4:1253\n18#2,4:1257\n18#2,4:1261\n63#2,4:1265\n18#2,4:1269\n18#2,4:1286\n18#2,4:1290\n32#2,4:1294\n18#2,4:1298\n63#2,4:1302\n18#2,4:1306\n18#2,4:1310\n1#3:1240\n739#4,9:1273\n37#5:1282\n36#5,3:1283\n*S KotlinDebug\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity\n*L\n240#1:1236,4\n502#1:1241,4\n515#1:1245,4\n518#1:1249,4\n612#1:1253,4\n655#1:1257,4\n660#1:1261,4\n692#1:1265,4\n714#1:1269,4\n803#1:1286,4\n1042#1:1290,4\n1047#1:1294,4\n1052#1:1298,4\n1125#1:1302,4\n698#1:1306,4\n709#1:1310,4\n782#1:1273,9\n782#1:1282\n782#1:1283,3\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseWifiConfigActivity extends BaseSkuRPActivity<B2lightAcWifiChooseBinding> {

    @NotNull
    public static final Companion n1 = new Companion(null);

    @NotNull
    public static final String o1 = "intent_wifi_config_params";

    @NotNull
    public static final String p1 = "intent_wifi_config_support";

    @Nullable
    private String H;
    private boolean L;
    private boolean M;

    @Nullable
    private String N;
    private boolean R;

    @Nullable
    private UIType T;

    @Nullable
    private WifiModel V;

    @Nullable
    private SupManager V0;

    @Nullable
    private BaseSkuSharedViewModel<?, ?> X;
    private boolean Y;

    @Nullable
    private MatterInfo k1;
    private boolean l1;

    @Nullable
    private Dialog4ChangeWifiRemind m1;

    @NotNull
    private final Lazy P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.wifi.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWifiConfigActivity.x3(this.f79317c);
        }
    });

    @NotNull
    private final Lazy Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.wifi.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWifiConfigActivity.y3(this.f79318c);
        }
    });

    @NotNull
    private UIType S = UIType.wifi_searching;
    private int W = -1;
    private final long Z = 60000;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    private Handler f79289k0 = new Handler(Looper.getMainLooper());

    @NotNull
    private final Lazy j1 = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.wifi.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseWifiConfigActivity.l4(this.f79319c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Bundle a(@NotNull WifiConfigParams wifiConfigParams, @NotNull WifiConfigSupport wifiConfigSupport) {
            Intrinsics.checkNotNullParameter(wifiConfigParams, "wifiConfigParams");
            Intrinsics.checkNotNullParameter(wifiConfigSupport, "wifiConfigSupport");
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaseWifiConfigActivity.o1, wifiConfigParams);
            bundle.putSerializable(BaseWifiConfigActivity.p1, wifiConfigSupport);
            return bundle;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79290a;

        static {
            int[] iArr = new int[UIType.values().length];
            try {
                iArr[UIType.wifi_searching.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UIType.wifi_choose_other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UIType.wifi_choose_normal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UIType.wifi_expand.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UIType.ble_unable.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UIType.ble_disconnect.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f79290a = iArr;
        }
    }

    private final boolean B3() {
        ClientUnionMgr clientUnionMgrF;
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
        return ExtKt.isFalse((baseSkuSharedViewModel == null || (clientUnionMgrF = baseSkuSharedViewModel.F()) == null) ? null : Boolean.valueOf(clientUnionMgrF.supportBleProxy()));
    }

    private final void C3() {
        UIType uIType = UIType.wifi_searching;
        UIType uIType2 = this.S;
        if (uIType == uIType2) {
            return;
        }
        UIType uIType3 = UIType.wifi_expand;
        if (uIType3 == uIType2) {
            UIType uIType4 = this.T;
            Intrinsics.checkNotNull(uIType4);
            this.S = uIType4;
        } else {
            this.S = uIType3;
            g3();
        }
        g4();
    }

    private final void D3() {
        if (!BluetoothManagerKt.checkBlueToothOpen()) {
            y1(R.string.bluetooth_unable_des);
        }
        T3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E3(BaseWifiConfigActivity baseWifiConfigActivity, String str, String str2, boolean z2) {
        baseWifiConfigActivity.R2(str, str2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F3(BaseWifiConfigActivity baseWifiConfigActivity) {
        baseWifiConfigActivity.V3();
    }

    private final void I3(boolean z2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(z2 ? ParamKey.f27179o : ParamKey.f27181p, a3().getSku());
        AnalyticsRecorder.getInstance().c(EventKey.f27017m, map);
        Wifi.recordWifi(z2);
    }

    private final void K3(boolean z2) {
        this.L = z2;
        N1().V0.f();
        if (z2) {
            return;
        }
        j2();
    }

    private final void L3(String str, String str2, boolean z2) {
        z3(str, str2);
        j2();
        P2(str, str2, false);
        U2(str, str2, z2);
    }

    private final boolean O2() {
        return b3().getBleDisconnectCloseAc();
    }

    private final void P2(String str, String str2, boolean z2) {
        MultipleWifiController multipleWifiController;
        int iJ3 = J3();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "bleSendWifiInfo() runModeVersion = " + iJ3 + "  mShareViewModel:" + this.X);
        }
        String strY2 = Y2();
        String TAG2 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "bleSendWifiInfo() dynamicApi = " + strY2);
        }
        if (TextUtils.isEmpty(strY2)) {
            MultipleWifiController multipleWifiController2 = new MultipleWifiController(str, str2, iJ3);
            if (v3()) {
                if (z2) {
                    multipleWifiController2.w(new byte[]{0, 0, 1});
                } else {
                    multipleWifiController2.w(new byte[]{0, 0, 0});
                }
            }
            multipleWifiController = multipleWifiController2;
        } else {
            MultipleWifiController multipleWifiController3 = new MultipleWifiController(str, str2, iJ3, strY2);
            if (v3()) {
                if (z2) {
                    multipleWifiController3.w(new byte[]{1});
                } else {
                    multipleWifiController3.w(new byte[]{0});
                }
            }
            multipleWifiController = multipleWifiController3;
        }
        String TAG3 = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG3, "AbsBleWifiChooseActivity--bleSendWifiInfo-->sendData=>" + BleUtil.bytesToHexString(multipleWifiController.getValue()));
        }
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
        if (baseSkuSharedViewModel != null) {
            BaseSkuSharedViewModel.sendController$default(baseSkuSharedViewModel, multipleWifiController, false, null, null, new Function2() { // from class: com.govee.base_h71xx.wifi.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BaseWifiConfigActivity.Q2(this.f79320c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
                }
            }, 14, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q2(BaseWifiConfigActivity baseWifiConfigActivity, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = baseWifiConfigActivity.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onEventMultipleWifi() result = " + z2);
        }
        baseWifiConfigActivity.W2(z2);
        return Unit.f141676a;
    }

    private final void R2(final String str, final String str2, final boolean z2) {
        if (WifiUtil.isWifiPasswordContainSpace(str2)) {
            ConfirmDialog.createConfirmDialog(this, ResUtil.getString(R.string.password_include_space), ResUtil.getString(R.string.no), ResUtil.getString(R.string.yes), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.wifi.a
                @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
                public final void doDone() {
                    BaseWifiConfigActivity.S2(this.f79304a, str, str2, z2);
                }
            }).show();
        } else {
            L3(str, str2, z2);
        }
    }

    private final void R3() {
        P1();
        if (isDestroyed()) {
            return;
        }
        y1(R.string.wifi_connect_fail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(BaseWifiConfigActivity baseWifiConfigActivity, String str, String str2, boolean z2) {
        baseWifiConfigActivity.L3(str, str2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T2(WifiModel wifiModel) {
        this.H = wifiModel.f29874b;
        this.S = wifiModel.b() ? UIType.wifi_choose_normal : UIType.wifi_choose_other;
        this.V = wifiModel;
        d4();
        g4();
    }

    private final void T3() {
        j2();
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
        if (baseSkuSharedViewModel != null) {
            baseSkuSharedViewModel.triggerConnect();
        }
    }

    private final void U3() {
        if (isDestroyed()) {
            return;
        }
        N1().V0.scrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(BaseWifiConfigActivity baseWifiConfigActivity) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = baseWifiConfigActivity.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "wifiConnectOvertime");
        }
        baseWifiConfigActivity.Y = true;
        baseWifiConfigActivity.R3();
        baseWifiConfigActivity.I3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y3() {
        boolean z2 = (UIType.wifi_choose_other == this.S && !TextUtils.isEmpty(N1().G.getText().toString())) || UIType.wifi_choose_normal == this.S;
        N1().N.setEnabled(z2);
        N1().N.setAlpha(z2 ? 1.0f : 0.3f);
    }

    private final void Z3(boolean z2, boolean z5) {
        B2lightAcWifiChooseBinding b2lightAcWifiChooseBindingN1 = N1();
        ImageView back = b2lightAcWifiChooseBindingN1.f;
        Intrinsics.checkNotNullExpressionValue(back, "back");
        Ext4ViewKt.visibleByBoolean(back, z2);
        TextView skip = b2lightAcWifiChooseBindingN1.P;
        Intrinsics.checkNotNullExpressionValue(skip, "skip");
        Ext4ViewKt.visibleByBoolean(skip, z5);
    }

    private final void a4(boolean z2) {
        PercentRelativeLayout controller2 = N1().f48297x;
        Intrinsics.checkNotNullExpressionValue(controller2, "controller2");
        Ext4ViewKt.visibleByBoolean(controller2, z2);
        TextView controller2Bg = N1().f48298y;
        Intrinsics.checkNotNullExpressionValue(controller2Bg, "controller2Bg");
        Ext4ViewKt.visibleByBoolean(controller2Bg, z2);
    }

    private final void b4(int i2) {
        ViewGroup.LayoutParams layoutParams = N1().M.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.zhy.android.percent.support.PercentRelativeLayout.LayoutParams");
        PercentRelativeLayout.LayoutParams layoutParams2 = (PercentRelativeLayout.LayoutParams) layoutParams;
        layoutParams2.addRule(3, i2);
        N1().M.setLayoutParams(layoutParams2);
    }

    private final void c4() {
        Drawable drawable = ResUtil.getDrawable(R.drawable.component_checkbox_selector);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, (AppUtil.getScreenWidth() * 21) / 375, (AppUtil.getScreenWidth() * 21) / 375);
        N1().S.setCompoundDrawables(drawable, null, null, null);
    }

    private final void d3() {
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel;
        WifiConfigParams wifiConfigParamsA3 = a3();
        if (this.l1 || B3() || (baseSkuSharedViewModel = this.X) == null) {
            return;
        }
        Intrinsics.checkNotNull(baseSkuSharedViewModel);
        String str = baseSkuSharedViewModel.B().wifiHardVersion;
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel2 = this.X;
        Intrinsics.checkNotNull(baseSkuSharedViewModel2);
        String str2 = baseSkuSharedViewModel2.B().wifiSoftVersion;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("xiaobing", "BaseWifiConfigActivity--getMatterWifiSsid-->bleHv: " + wifiConfigParamsA3.getVersionHard() + ",bleSv: " + wifiConfigParamsA3.getVersionSoft() + ",wifiHv: " + str + ",wifiSv: " + str2);
        }
        if (MtPairProtocol.f120286a.b(wifiConfigParamsA3.getGoodsType(), wifiConfigParamsA3.getSku(), wifiConfigParamsA3.getVersionSoft(), wifiConfigParamsA3.getVersionHard(), str2, str)) {
            this.l1 = true;
            BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel3 = this.X;
            Intrinsics.checkNotNull(baseSkuSharedViewModel3);
            ScopeConfigKt.lifecycleScopeLaunch(this, Dispatchers.getIO(), new BaseWifiConfigActivity$getMatterWifiSsid$1$2(new HandleGms4Matter(baseSkuSharedViewModel3.F()), this, null));
        }
    }

    private final void d4() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "uiType" + this.S + "-----chooseWifiName:" + this.H);
        }
        if (UIType.wifi_choose_normal != this.S || TextUtils.isEmpty(this.H)) {
            return;
        }
        N1().L.o(WifiPswConfig.read().getSavePsw(this.H));
    }

    private final ArrayList<SpanTextView.BaseSpanModel> e3() {
        List listEmptyList;
        ArrayList<SpanTextView.BaseSpanModel> arrayList = new ArrayList<>();
        String string = BaseApplication.getContext().getString(R.string.mt_to_see_matter_remind_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = BaseApplication.getContext().getString(R.string.mt_to_see_matter_remind_1_text);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, string2, 0, false, 6, (Object) null);
        List<String> listSplit = new Regex("=").split(new Regex(string2).replaceFirst(string, "="), 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        int length = 0;
        for (String str : (String[]) listEmptyList.toArray(new String[0])) {
            length += str.length();
            SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
            textSpanModel.c(str);
            textSpanModel.d(ResUtil.getColor(R.color.font_style_16_4_textColor));
            arrayList.add(textSpanModel);
            if (length == iIndexOf$default) {
                SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
                clickSpanModel.c(string2);
                clickSpanModel.d(ResUtil.getColor(R.color.font_style_9_1_textColor));
                arrayList.add(clickSpanModel);
                length += string2.length();
            }
        }
        return arrayList;
    }

    private final void e4(boolean z2) {
        TextView sendWifi = N1().N;
        Intrinsics.checkNotNullExpressionValue(sendWifi, "sendWifi");
        Ext4ViewKt.visibleByBoolean(sendWifi, z2);
        N1().N.setEnabled(true);
        N1().N.setAlpha(1.0f);
        if (z2) {
            SupManager supManager = this.V0;
            if (supManager != null) {
                supManager.show();
                return;
            }
            return;
        }
        SupManager supManager2 = this.V0;
        if (supManager2 != null) {
            supManager2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseWifiConfigActivity$wifiNotifyReport$2$1 f3() {
        return (BaseWifiConfigActivity$wifiNotifyReport$2$1) this.j1.getValue();
    }

    private final void f4(boolean z2) {
        B2lightAcWifiChooseBinding b2lightAcWifiChooseBindingN1 = N1();
        TextView wifiHintTips = b2lightAcWifiChooseBindingN1.X;
        Intrinsics.checkNotNullExpressionValue(wifiHintTips, "wifiHintTips");
        Ext4ViewKt.visibleByBoolean(wifiHintTips, z2);
        TextView wifiLimitHint = b2lightAcWifiChooseBindingN1.Z;
        Intrinsics.checkNotNullExpressionValue(wifiLimitHint, "wifiLimitHint");
        Ext4ViewKt.visibleByBoolean(wifiLimitHint, z2);
        TextView wifiLimitHint2 = b2lightAcWifiChooseBindingN1.f48293k0;
        Intrinsics.checkNotNullExpressionValue(wifiLimitHint2, "wifiLimitHint2");
        Ext4ViewKt.visibleByBoolean(wifiLimitHint2, z2);
        if (this.k1 != null) {
            SpanTextView stvWifiMtText = b2lightAcWifiChooseBindingN1.Q;
            Intrinsics.checkNotNullExpressionValue(stvWifiMtText, "stvWifiMtText");
            Ext4ViewKt.visibleByBoolean(stvWifiMtText, z2);
        }
    }

    private final void g3() {
        if (isDestroyed()) {
            return;
        }
        InputUtil.hideInputMethod(N1().L);
        InputUtil.hideInputMethod(N1().G);
    }

    @JvmStatic
    @NotNull
    public static final Bundle getJumpBundle(@NotNull WifiConfigParams wifiConfigParams, @NotNull WifiConfigSupport wifiConfigSupport) {
        return n1.a(wifiConfigParams, wifiConfigSupport);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h4(BaseWifiConfigActivity baseWifiConfigActivity) {
        baseWifiConfigActivity.U3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.D3();
        return Unit.f141676a;
    }

    private final void i4(boolean z2, boolean z5) {
        ImageView wifiArrow = N1().T;
        Intrinsics.checkNotNullExpressionValue(wifiArrow, "wifiArrow");
        Ext4ViewKt.visibleByBoolean(wifiArrow, z2);
        if (z2) {
            N1().T.setImageDrawable(ResUtil.getDrawable(z5 ? R.mipmap.new_update_list_arrow_on : R.mipmap.new_update_list_arrow_under));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(BaseWifiConfigActivity baseWifiConfigActivity, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!baseWifiConfigActivity.K1()) {
            return Unit.f141676a;
        }
        baseWifiConfigActivity.K3(false);
        return Unit.f141676a;
    }

    private final void j4(boolean z2) {
        float f = z2 ? 0.18f : 0.08f;
        ViewGroup.LayoutParams layoutParams = N1().V.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.zhy.android.percent.support.PercentRelativeLayout.LayoutParams");
        PercentRelativeLayout.LayoutParams layoutParams2 = (PercentRelativeLayout.LayoutParams) layoutParams;
        PercentLayoutHelper.PercentLayoutInfo.PercentVal percentVal = layoutParams2.a().f141453o;
        if (percentVal != null) {
            percentVal.f141458a = f;
        }
        N1().V.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k3(BaseWifiConfigActivity baseWifiConfigActivity, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.C3();
        return Unit.f141676a;
    }

    private final void k4() {
        B2lightAcWifiChooseBinding b2lightAcWifiChooseBindingN1 = N1();
        StrUtil.setInputMax(b2lightAcWifiChooseBindingN1.G, a3().getWifiSsidInputLimit());
        b2lightAcWifiChooseBindingN1.L.setInputMax(a3().getWifiPasswordInputLimit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.C3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseWifiConfigActivity$wifiNotifyReport$2$1 l4(BaseWifiConfigActivity baseWifiConfigActivity) {
        return new BaseWifiConfigActivity$wifiNotifyReport$2$1(baseWifiConfigActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(BaseWifiConfigActivity baseWifiConfigActivity, int i2) {
        baseWifiConfigActivity.P3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.onClickSavePsw();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o3(BaseWifiConfigActivity baseWifiConfigActivity, PercentRelativeLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.g3();
        return Unit.f141676a;
    }

    private final void onClickSavePsw() {
        boolean zIsSelected = N1().S.isSelected();
        boolean z2 = !zIsSelected;
        AnalyticsRecorder.getInstance().f("use_count", ParamKey.f27159h1, !zIsSelected ? ParamFixedValue.H2 : ParamFixedValue.I2);
        N1().S.setSelected(z2);
        c4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReadWifiListOver(List<? extends WifiModel> list) {
        if (isDestroyed()) {
            return;
        }
        if (!this.L) {
            P1();
        }
        N1().W.setVisibility(list.size() == 1 ? 0 : 8);
        if (!this.L || this.M) {
            return;
        }
        String curConnectWifiName = WifiUtil.getCurConnectWifiName();
        if (LogInfra.openLog()) {
            LogInfra.Log.w(this.f26536c, "curConnectWifiName = " + curConnectWifiName);
        }
        if (curConnectWifiName != null && !TextUtils.isEmpty(curConnectWifiName)) {
            for (WifiModel wifiModel : list) {
                if (Intrinsics.areEqual(curConnectWifiName, wifiModel.f29874b)) {
                    T2(wifiModel);
                    return;
                }
            }
        }
        T2(list.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.onClickSendWifi(it2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q3(BaseWifiConfigActivity baseWifiConfigActivity, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.setEnabled(false);
        baseWifiConfigActivity.S3();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseWifiConfigActivity.onClickSkipWifi(it2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s3(BaseWifiConfigActivity baseWifiConfigActivity, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        WebActivity.jump2WebAc(baseWifiConfigActivity, ResUtil.getString(R.string.ap_wifi_fail_h5_title), Constant.getBleWifiFailFaqUrl());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WifiConfigParams x3(BaseWifiConfigActivity baseWifiConfigActivity) {
        Serializable serializableExtra = baseWifiConfigActivity.getIntent().getSerializableExtra(o1);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.govee.base_h71xx.wifi.WifiConfigParams");
        return (WifiConfigParams) serializableExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WifiConfigSupport y3(BaseWifiConfigActivity baseWifiConfigActivity) {
        Serializable serializableExtra = baseWifiConfigActivity.getIntent().getSerializableExtra(p1);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.govee.base_h71xx.wifi.WifiConfigSupport");
        return (WifiConfigSupport) serializableExtra;
    }

    protected boolean A3() {
        return true;
    }

    public void G3(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "onEventNotifyWifiConnect() connectSuc = " + z2);
        }
        P1();
        if (z2) {
            y1(R.string.wifi_connect_suc);
            String TAG2 = this.f26536c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG2, "设备连接Wi-Fi成功");
            }
            this.R = true;
            I3(true);
            if (A3()) {
                LightWifiRequest lightWifiRequest = new LightWifiRequest(SquareAiRefreshHelper.f44714c.transactions.createTransaction(), a3().getSku(), a3().getDevice(), this.N);
                ((ILightNet) Cache.get(ILightNet.class)).updateLightWifi(lightWifiRequest).enqueue(new Network.IHCallBack(lightWifiRequest));
            }
            if (w3()) {
                S3();
            } else {
                W3();
            }
        } else {
            if (!this.Y) {
                I3(false);
            }
            y1(R.string.wifi_connect_fail);
        }
        this.Y = false;
    }

    protected void H3() {
        d3();
    }

    protected abstract int J3();

    protected final void M3(@Nullable String str, @NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        N1().V.setText(str);
        j2();
        Intrinsics.checkNotNull(str);
        P2(str, password, true);
        U2(str, password, false);
    }

    protected void N2() {
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel;
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "bleConnected()");
        }
        if (!Q3() || (baseSkuSharedViewModel = this.X) == null) {
            return;
        }
        BaseSkuSharedViewModel.sendController$default(baseSkuSharedViewModel, new DynamicApiSupportController(), false, null, new ParserAdapter<Object>() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$bleConnected$2
            @Override // com.govee.ctlchannel.message.ParserAdapter, com.govee.ctlchannel.resp.IParser
            public Object transObj4Ble(byte[] bArr, byte b3, byte b5, SourceType sourceType, Continuation<? super Integer> continuation) {
                this.f79291b.W = BleUtil.getUnsignedByte(bArr[0]);
                return Boxing.boxInt(this.f79291b.W);
            }
        }, null, 22, null);
    }

    protected final void N3(@Nullable Dialog4ChangeWifiRemind dialog4ChangeWifiRemind) {
        this.m1 = dialog4ChangeWifiRemind;
    }

    protected final void O3(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.f79289k0 = handler;
    }

    protected void P3() {
        if (B3()) {
            return;
        }
        Activity4MatterGuideNew.Companion companion = Activity4MatterGuideNew.T;
        String sku = a3().getSku();
        String device = a3().getDevice();
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
        Intrinsics.checkNotNull(baseSkuSharedViewModel);
        companion.a(this, sku, device, baseSkuSharedViewModel);
    }

    @Override // com.govee.skubusiness.activity.BaseSkuRPActivity
    public int Q1() {
        return com.govee.base2light.R.layout.b2light_ac_wifi_choose;
    }

    public boolean Q3() {
        return false;
    }

    @Override // com.govee.skubusiness.activity.BaseSkuRPActivity
    protected boolean R1() {
        return true;
    }

    protected abstract void S3();

    protected void U2(@NotNull String wifiName, @Nullable String str, boolean z2) {
        Intrinsics.checkNotNullParameter(wifiName, "wifiName");
        if (z2) {
            WifiModel wifiModel = this.V;
            if ((wifiModel != null ? wifiModel.a() : null) != null) {
                WifiModel wifiModel2 = this.V;
                if (Intrinsics.areEqual(wifiName, wifiModel2 != null ? wifiModel2.f29874b : null)) {
                    String sku = a3().getSku();
                    WifiModel wifiModel3 = this.V;
                    Intrinsics.checkNotNull(wifiModel3);
                    Wifi.makeWaitingRecordWifi(sku, wifiModel3.a(), str);
                    return;
                }
            }
        }
        Wifi.makeWaitingRecordWifi(wifiName, str, a3().getSku());
    }

    public void V2() {
        Lifecycle.State state = Lifecycle.State.STARTED;
        ScopeConfigKt.launchRepeatOnLifecycle(this, state, new BaseWifiConfigActivity$createObserver$1(this, null));
        ScopeConfigKt.launchRepeatOnLifecycle(this, state, new BaseWifiConfigActivity$createObserver$2(this, null));
    }

    protected abstract void V3();

    protected void W2(boolean z2) {
        if (!z2) {
            P1();
            y1(R.string.wifi_setting_fail);
            return;
        }
        LoadingDialog.createDialog(this, this.Z, new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.wifi.d
            @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
            public final void autoClose() {
                BaseWifiConfigActivity.X2(this.f79310a);
            }
        }).setEventKey(L1()).show();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "发送Wi-Fi成功；等待Wi-Fi连接");
        }
        y1(R.string.wifi_setting_suc);
    }

    protected void W3() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "toWifiSetSuc()");
        }
    }

    public void X3(boolean z2) {
        UIType uIType;
        if (z2) {
            d3();
        }
        if (O2()) {
            if (z2) {
                return;
            }
            y1(R.string.bluetooth_disconnect);
            S3();
            return;
        }
        if (z2) {
            N2();
            uIType = UIType.wifi_choose_normal;
        } else {
            uIType = UIType.ble_disconnect;
        }
        this.S = uIType;
        g4();
    }

    @NotNull
    protected String Y2() {
        if (!Q3()) {
            this.W = DynamicDomainConfig.f47317c.a().a(a3().getSku());
        }
        String dynamicApi = EventDynamicApiSupport.getDynamicApi(this.W);
        Intrinsics.checkNotNullExpressionValue(dynamicApi, "getDynamicApi(...)");
        return dynamicApi;
    }

    @Nullable
    protected final Dialog4ChangeWifiRemind Z2() {
        return this.m1;
    }

    @NotNull
    public final WifiConfigParams a3() {
        return (WifiConfigParams) this.P.getValue();
    }

    @NotNull
    public final WifiConfigSupport b3() {
        return (WifiConfigSupport) this.Q.getValue();
    }

    @Override // com.govee.skubusiness.activity.BaseSkuRPActivity
    protected void c2() {
        super.c2();
        if (O2()) {
            if (BleController.getInstance().v()) {
                return;
            }
            y1(R.string.bluetooth_disconnect);
            S3();
            return;
        }
        if (BleController.getInstance().v()) {
            return;
        }
        this.S = UIType.ble_unable;
        g4();
    }

    @NotNull
    protected final Handler c3() {
        return this.f79289k0;
    }

    protected void g4() {
        B2lightAcWifiChooseBinding b2lightAcWifiChooseBindingN1 = N1();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "uiType = " + this.S);
        }
        if (BluetoothManagerKt.checkBlueToothOpen()) {
            BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
            if (!ExtKt.isTrue(baseSkuSharedViewModel != null ? Boolean.valueOf(baseSkuSharedViewModel.hasBleConnected()) : null)) {
                this.S = UIType.ble_disconnect;
            }
        } else {
            this.S = UIType.ble_unable;
        }
        switch (WhenMappings.f79290a[this.S.ordinal()]) {
            case 1:
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(8);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(8);
                ProgressBar wifiSearching = N1().k1;
                Intrinsics.checkNotNullExpressionValue(wifiSearching, "wifiSearching");
                Ext4ViewKt.visibleByBoolean(wifiSearching, true);
                j4(false);
                b2lightAcWifiChooseBindingN1.V.setText(this.H);
                i4(false, false);
                ImageView wifiRefresh = N1().j1;
                Intrinsics.checkNotNullExpressionValue(wifiRefresh, "wifiRefresh");
                Ext4ViewKt.visibleByBoolean(wifiRefresh, false);
                a4(false);
                PercentRelativeLayout controller3 = N1().f48299z;
                Intrinsics.checkNotNullExpressionValue(controller3, "controller3");
                Ext4ViewKt.visibleByBoolean(controller3, false);
                e4(false);
                WifiListViewV1 wifiList = N1().V0;
                Intrinsics.checkNotNullExpressionValue(wifiList, "wifiList");
                Ext4ViewKt.visibleByBoolean(wifiList, false);
                f4(false);
                b2lightAcWifiChooseBindingN1.S.setVisibility(8);
                break;
            case 2:
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(8);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(8);
                this.T = this.S;
                i4(true, false);
                a4(true);
                PercentRelativeLayout controller32 = N1().f48299z;
                Intrinsics.checkNotNullExpressionValue(controller32, "controller3");
                Ext4ViewKt.visibleByBoolean(controller32, true);
                e4(true);
                b4(com.govee.base2home.R.id.other_wifi_name);
                j4(false);
                b2lightAcWifiChooseBindingN1.V.setText(this.H);
                ProgressBar wifiSearching2 = N1().k1;
                Intrinsics.checkNotNullExpressionValue(wifiSearching2, "wifiSearching");
                Ext4ViewKt.visibleByBoolean(wifiSearching2, false);
                ImageView wifiRefresh2 = N1().j1;
                Intrinsics.checkNotNullExpressionValue(wifiRefresh2, "wifiRefresh");
                Ext4ViewKt.visibleByBoolean(wifiRefresh2, false);
                WifiListViewV1 wifiList2 = N1().V0;
                Intrinsics.checkNotNullExpressionValue(wifiList2, "wifiList");
                Ext4ViewKt.visibleByBoolean(wifiList2, false);
                f4(true);
                b2lightAcWifiChooseBindingN1.L.o("");
                b2lightAcWifiChooseBindingN1.S.setVisibility(0);
                H3();
                break;
            case 3:
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(8);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(8);
                this.T = this.S;
                i4(true, false);
                PercentRelativeLayout controller33 = N1().f48299z;
                Intrinsics.checkNotNullExpressionValue(controller33, "controller3");
                Ext4ViewKt.visibleByBoolean(controller33, true);
                e4(true);
                b4(com.govee.base2home.R.id.wifi_choose);
                j4(false);
                b2lightAcWifiChooseBindingN1.V.setText(this.H);
                a4(false);
                ProgressBar wifiSearching3 = N1().k1;
                Intrinsics.checkNotNullExpressionValue(wifiSearching3, "wifiSearching");
                Ext4ViewKt.visibleByBoolean(wifiSearching3, false);
                ImageView wifiRefresh3 = N1().j1;
                Intrinsics.checkNotNullExpressionValue(wifiRefresh3, "wifiRefresh");
                Ext4ViewKt.visibleByBoolean(wifiRefresh3, false);
                WifiListViewV1 wifiList3 = N1().V0;
                Intrinsics.checkNotNullExpressionValue(wifiList3, "wifiList");
                Ext4ViewKt.visibleByBoolean(wifiList3, false);
                b2lightAcWifiChooseBindingN1.W.setVisibility(8);
                f4(true);
                b2lightAcWifiChooseBindingN1.S.setVisibility(0);
                H3();
                break;
            case 4:
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(8);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(8);
                i4(true, true);
                WifiListViewV1 wifiList4 = N1().V0;
                Intrinsics.checkNotNullExpressionValue(wifiList4, "wifiList");
                Ext4ViewKt.visibleByBoolean(wifiList4, true);
                ImageView wifiRefresh4 = N1().j1;
                Intrinsics.checkNotNullExpressionValue(wifiRefresh4, "wifiRefresh");
                Ext4ViewKt.visibleByBoolean(wifiRefresh4, true);
                j4(true);
                b2lightAcWifiChooseBindingN1.V.setText(this.H);
                PercentRelativeLayout controller34 = N1().f48299z;
                Intrinsics.checkNotNullExpressionValue(controller34, "controller3");
                Ext4ViewKt.visibleByBoolean(controller34, false);
                e4(false);
                a4(false);
                ProgressBar wifiSearching4 = N1().k1;
                Intrinsics.checkNotNullExpressionValue(wifiSearching4, "wifiSearching");
                Ext4ViewKt.visibleByBoolean(wifiSearching4, false);
                f4(false);
                this.f79289k0.postDelayed(new Runnable() { // from class: com.govee.base_h71xx.wifi.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseWifiConfigActivity.h4(this.f79315c);
                    }
                }, 200L);
                b2lightAcWifiChooseBindingN1.S.setVisibility(8);
                break;
            case 5:
                g3();
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(8);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(0);
                b2lightAcWifiChooseBindingN1.S.setVisibility(8);
                SupManager supManager = this.V0;
                if (supManager != null) {
                    supManager.show();
                    break;
                }
                break;
            case 6:
                g3();
                b2lightAcWifiChooseBindingN1.f48292g.setVisibility(0);
                b2lightAcWifiChooseBindingN1.f48295v.setVisibility(8);
                b2lightAcWifiChooseBindingN1.S.setVisibility(8);
                SupManager supManager2 = this.V0;
                if (supManager2 != null) {
                    supManager2.show();
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Y3();
        P1();
    }

    public void h3() {
        final B2lightAcWifiChooseBinding b2lightAcWifiChooseBindingN1 = N1();
        b2lightAcWifiChooseBindingN1.f48293k0.setText(ResUtil.fromHtml(ResUtil.getString(R.string.wifi_fail_reason_tips)));
        b2lightAcWifiChooseBindingN1.V0.setListener(new WifiListViewV1.WifiChooseListener() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$initEvent$1$1
            @Override // com.govee.base2home.custom.wifi.WifiListViewV1.WifiChooseListener
            public void chooseWifi(WifiModel wifiModel) {
                Intrinsics.checkNotNullParameter(wifiModel, "wifiModel");
                if (this.f79296c.isDestroyed()) {
                    return;
                }
                this.f79296c.M = true;
                this.f79296c.T2(wifiModel);
            }

            @Override // com.govee.base2home.custom.wifi.WifiListViewV1.WifiChooseListener
            public void onReadWifiListOver(List<WifiModel> wifiModels) {
                Intrinsics.checkNotNullParameter(wifiModels, "wifiModels");
                this.f79296c.onReadWifiListOver(wifiModels);
            }
        });
        b2lightAcWifiChooseBindingN1.S.setSelected(WifiPswConfig.read().getSavePswOpen());
        b2lightAcWifiChooseBindingN1.G.addTextChangedListener(new TextWatcher() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$initEvent$1$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Intrinsics.checkNotNullParameter(s2, "s");
                this.f79297c.Y3();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s2, int i2, int i3, int i5) {
                Intrinsics.checkNotNullParameter(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s2, int i2, int i3, int i5) {
                Intrinsics.checkNotNullParameter(s2, "s");
            }
        });
        b2lightAcWifiChooseBindingN1.L.n(true);
        b2lightAcWifiChooseBindingN1.L.c(new ClearPwdEditText.OnChangeListener() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$initEvent$1$3
            @Override // com.govee.base2home.custom.ClearPwdEditText.OnChangeListener
            public void onFocusChange(ClearPwdEditText clearPwdEditText, boolean z2) {
                Intrinsics.checkNotNullParameter(clearPwdEditText, "clearPwdEditText");
                if (z2 && this.f79298a.S == UIType.wifi_choose_other) {
                    String string = b2lightAcWifiChooseBindingN1.G.getText().toString();
                    int length = string.length() - 1;
                    int i2 = 0;
                    boolean z5 = false;
                    while (i2 <= length) {
                        boolean z6 = Intrinsics.compare((int) string.charAt(!z5 ? i2 : length), 32) <= 0;
                        if (z5) {
                            if (!z6) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z6) {
                            i2++;
                        } else {
                            z5 = true;
                        }
                    }
                    b2lightAcWifiChooseBindingN1.L.o(WifiPswConfig.read().getSavePsw(string.subSequence(i2, length + 1).toString()));
                }
            }

            @Override // com.govee.base2home.custom.ClearPwdEditText.OnChangeListener
            public void onPwdShowChange(ClearPwdEditText clearPwdEditText, boolean z2) {
                Intrinsics.checkNotNullParameter(clearPwdEditText, "clearPwdEditText");
            }
        });
        c4();
        b2lightAcWifiChooseBindingN1.Q.f(e3(), new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.wifi.l
            @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
            public final void OnClickListener(int i2) {
                BaseWifiConfigActivity.m3(this.f79321a, i2);
            }
        });
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.S, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.n3(this.f79323c, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.f48290c, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.o3(this.f79324c, (PercentRelativeLayout) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.N, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.p3(this.f79325c, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.f, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.q3(this.f79326c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.P, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.r3(this.f79327c, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.f48293k0, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.s3(this.f79328c, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.f48294p, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.i3(this.f79329c, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.j1, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.j3(this.f79308c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.T, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.k3(this.f79309c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(b2lightAcWifiChooseBindingN1.V, 0L, new Function1() { // from class: com.govee.base_h71xx.wifi.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseWifiConfigActivity.l3(this.f79322c, (TextView) obj);
            }
        }, 1, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public void onBTStatusEvent(@NotNull BTStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zA = event.a();
        if (O2()) {
            if (zA) {
                return;
            }
            y1(R.string.bluetooth_disconnect);
            S3();
            return;
        }
        if (zA) {
            T3();
        } else {
            this.S = UIType.ble_unable;
            g4();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (b3().isCanPhysicalBtnBack()) {
            super.onBackPressed();
        }
    }

    public void onClickSendWifi(@Nullable View view) {
        final String string;
        final boolean z2 = UIType.wifi_choose_normal == this.S;
        if (z2) {
            string = this.H;
            Intrinsics.checkNotNull(string);
        } else {
            string = N1().G.getText().toString();
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "wifiName = " + string);
        }
        if (TextUtils.isEmpty(string)) {
            y1(R.string.wifi_name_empty);
            return;
        }
        if (string.length() <= a3().getWifiSsidInputLimit()) {
            String byUtf = StrUtil.formatByUtf(string);
            Intrinsics.checkNotNullExpressionValue(byUtf, "formatByUtf(...)");
            Charset charset = Charsets.f142324b;
            byte[] bytes = byUtf.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= a3().getWifiSsidInputLimit()) {
                this.N = string;
                final String text = N1().L.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                String TAG2 = this.f26536c;
                Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(TAG2, "password = " + text);
                }
                if (!TextUtils.isEmpty(text)) {
                    String byUtf2 = StrUtil.formatByUtf(text);
                    Intrinsics.checkNotNullExpressionValue(byUtf2, "formatByUtf(...)");
                    byte[] bytes2 = byUtf2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    int length = bytes2.length;
                    String TAG3 = this.f26536c;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.d(TAG3, "passwordBytesLen = " + length);
                    }
                    if (length > a3().getWifiPasswordInputLimit()) {
                        y1(R.string.wifi_password_too_long);
                        return;
                    }
                }
                if (WifiUtil.isWifiNameLike5g(string)) {
                    ConfirmDialog.createConfirmDialog(this, ResUtil.getString(R.string.wifi_name_hint_2), ResUtil.getString(R.string.no), ResUtil.getString(R.string.yes), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.wifi.e
                        @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
                        public final void doDone() {
                            BaseWifiConfigActivity.E3(this.f79311a, string, text, z2);
                        }
                    }).show();
                    return;
                } else {
                    R2(string, text, z2);
                    return;
                }
            }
        }
        y1(R.string.wifi_name_too_long);
    }

    public void onClickSkipWifi(@Nullable View view) {
        ConfirmDialog.showConfirmDialog(this, ResUtil.getString(R.string.dialog_skip_wifi_des), ResUtil.getString(R.string.cancel), ResUtil.getString(R.string.confirm), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.wifi.g
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                BaseWifiConfigActivity.F3(this.f79316a);
            }
        });
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) throws ClassNotFoundException {
        super.onCreate(bundle);
        t3();
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        u3(bundle);
        g2();
        h3();
        V2();
    }

    @Override // com.govee.skubusiness.activity.BaseSkuRPActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        P1();
        this.f79289k0.removeCallbacksAndMessages(null);
        N1().V0.e();
        ScanManager.getInstance().g();
        SupManager supManager = this.V0;
        if (supManager != null) {
            supManager.onDestroy();
        }
        super.onDestroy();
        EventBus eventBus = EventBus.getDefault();
        EventBus eventBus2 = eventBus.l(this) ? eventBus : null;
        if (eventBus2 != null) {
            eventBus2.x(this);
        }
    }

    @Override // com.govee.skubusiness.activity.BaseSkuRPActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (O2()) {
            BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.X;
            if (!ExtKt.isTrue(baseSkuSharedViewModel != null ? Boolean.valueOf(baseSkuSharedViewModel.hasBleConnected()) : null)) {
                S3();
                return;
            }
            N2();
        } else if (BluetoothManagerKt.checkBlueToothOpen()) {
            BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel2 = this.X;
            if (ExtKt.isTrue(baseSkuSharedViewModel2 != null ? Boolean.valueOf(baseSkuSharedViewModel2.hasBleConnected()) : null)) {
                N2();
            } else {
                this.S = UIType.ble_disconnect;
            }
        } else {
            this.S = UIType.ble_unable;
        }
        g4();
        K3(true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWifiInputLimitEvent(@NotNull WifiInputLimitEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iB = event.b();
        int iA = event.a();
        a3().setWifiSsidInputLimit(iB);
        a3().setWifiPasswordInputLimit(iA);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onWifiInputLimitEvent() wifiInputLimitSsid = " + iB + " ; wifiInputLimitPassword = " + iA);
        }
        k4();
    }

    public void t3() throws ClassNotFoundException {
        EventBus eventBus = EventBus.getDefault();
        if (eventBus.l(this)) {
            eventBus = null;
        }
        if (eventBus != null) {
            eventBus.s(this);
        }
        Class<?> cls = Class.forName(a3().getSkuShareVmClassName());
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel<*, *>>");
        ActivityShareVmMgr activityShareVmMgr = ActivityShareVmMgr.f120348a;
        String sku = a3().getSku();
        String device = a3().getDevice();
        if (device == null) {
            device = "";
        }
        this.X = (BaseSkuSharedViewModel) ActivityShareVmMgr.createAcSharedVmSafe$default(activityShareVmMgr, sku, device, this, cls, false, 16, null);
    }

    public void u3(@Nullable Bundle bundle) {
        this.V0 = new SupManager(this, UiConfig.getConfig4InputContent(), a3().getSku());
        k4();
        this.H = ResUtil.getString(R.string.wifi_searching);
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        Z3(b3().isCanPhysicalBtnBack(), b3().getSupportSkip());
    }

    public boolean v3() {
        MatterInfo matterInfo = this.k1;
        if (matterInfo == null) {
            return false;
        }
        Intrinsics.checkNotNull(matterInfo);
        return matterInfo.hasMatterWifi();
    }

    protected boolean w3() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.govee.base2home.ac.AbsBaseActivity
    public void y1(int i2) {
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            super.y1(i2);
        }
    }

    protected void z3(@Nullable String str, @Nullable String str2) {
        WifiPswConfig.read().savePswOpen(N1().S.isSelected());
        WifiPswConfig.read().savePsw(N1().S.isSelected(), str, str2);
    }
}