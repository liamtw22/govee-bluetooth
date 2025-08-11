package com.govee.base_h71xx.airBind71xx.view;

import android.os.Handler;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.base_h71xx.airBind71xx.model.BindStatus;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1;
import com.govee.base_h71xx.databinding.H71xxComponentBindAirqualityBinding;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.ui.R;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.ext.MainThreadLiveData;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirBindItemViewV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindItemViewV1.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindItemViewV1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,230:1\n32#2,4:231\n32#2,4:235\n70#2,4:239\n18#2,4:243\n18#2,4:247\n32#2,4:251\n*S KotlinDebug\n*F\n+ 1 AirBindItemViewV1.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindItemViewV1\n*L\n87#1:231,4\n94#1:235,4\n135#1:239,4\n152#1:243,4\n160#1:247,4\n172#1:251,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindItemViewV1 implements DefaultLifecycleObserver {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f76051c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final H71xxComponentBindAirqualityBinding f76052d;

    @Nullable
    private AirBindShareVmV1 f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f76053g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private AirBindCallback f76054p;

    /* renamed from: v, reason: collision with root package name */
    private boolean f76055v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private Runnable f76056w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private String f76057x;

    public interface AirBindCallback {
        void toBind();

        void unBindDialog(@NotNull ResponseSupportDevice.Device device);
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76058a;

        static {
            int[] iArr = new int[BindStatus.values().length];
            try {
                iArr[BindStatus.BIND_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BindStatus.BIND_CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BindStatus.BIND_CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BindStatus.BIND_CONNECT_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f76058a = iArr;
        }
    }

    public AirBindItemViewV1(@NotNull FragmentActivity activity, @NotNull H71xxComponentBindAirqualityBinding binding) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f76051c = activity;
        this.f76052d = binding;
        activity.getLifecycle().addObserver(this);
        this.f76053g = true;
        this.f76056w = new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.view.s
            @Override // java.lang.Runnable
            public final void run() {
                AirBindItemViewV1.i(this.f76086c);
            }
        };
        this.f76057x = ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_1) + "\n\n\t" + ResUtil.getString(R.string.airquality_dialog_disconnect_hint);
    }

    private final void f() {
        AirExpandInfo airExpandInfoS;
        MainThreadLiveData<ResponseSupportDevice.Device> mainThreadLiveDataU;
        AirExpandInfo airExpandInfoS2;
        MainThreadLiveData<BindStatus> mainThreadLiveDataA;
        AirBindShareVmV1 airBindShareVmV1 = (AirBindShareVmV1) new ViewModelProvider(this.f76051c).get(AirBindShareVmV1.class);
        this.f = airBindShareVmV1;
        if (airBindShareVmV1 != null && (airExpandInfoS2 = airBindShareVmV1.S()) != null && (mainThreadLiveDataA = airExpandInfoS2.A()) != null) {
            mainThreadLiveDataA.observe(this.f76051c, new AirBindItemViewV1$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AirBindItemViewV1.h(this.f76084c, (BindStatus) obj);
                }
            }));
        }
        AirBindShareVmV1 airBindShareVmV12 = this.f;
        if (airBindShareVmV12 == null || (airExpandInfoS = airBindShareVmV12.S()) == null || (mainThreadLiveDataU = airExpandInfoS.u()) == null) {
            return;
        }
        mainThreadLiveDataU.observe(this.f76051c, new AirBindItemViewV1$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindItemViewV1.g(this.f76085c, (ResponseSupportDevice.Device) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(AirBindItemViewV1 airBindItemViewV1, ResponseSupportDevice.Device device) {
        String deviceName;
        AirExpandInfo airExpandInfoS;
        ResponseSupportDevice.Device deviceT;
        AirExpandInfo airExpandInfoS2;
        MainThreadLiveData<BindStatus> mainThreadLiveDataA;
        AirBindShareVmV1 airBindShareVmV1 = airBindItemViewV1.f;
        if (((airBindShareVmV1 == null || (airExpandInfoS2 = airBindShareVmV1.S()) == null || (mainThreadLiveDataA = airExpandInfoS2.A()) == null) ? null : mainThreadLiveDataA.getValue()) != BindStatus.BIND_NONE) {
            TextView textView = airBindItemViewV1.f76052d.A;
            AirBindShareVmV1 airBindShareVmV12 = airBindItemViewV1.f;
            if (airBindShareVmV12 == null || (airExpandInfoS = airBindShareVmV12.S()) == null || (deviceT = airExpandInfoS.t()) == null || (deviceName = deviceT.getDeviceName()) == null) {
                deviceName = "";
            }
            textView.setText(deviceName);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(AirBindItemViewV1 airBindItemViewV1, BindStatus bindStatus) {
        AirExpandInfo airExpandInfoS;
        ResponseSupportDevice.Device deviceT;
        String deviceName;
        AirExpandInfo airExpandInfoS2;
        ResponseSupportDevice.Device deviceT2;
        String deviceName2;
        AirExpandInfo airExpandInfoS3;
        ResponseSupportDevice.Device deviceT3;
        String deviceName3;
        int i2 = bindStatus == null ? -1 : WhenMappings.f76058a[bindStatus.ordinal()];
        if (i2 != 1) {
            String str = "";
            if (i2 == 2) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d("AirBindCtrShareVm", "ui刷新------绑定中loading");
                }
                TextView textView = airBindItemViewV1.f76052d.A;
                AirBindShareVmV1 airBindShareVmV1 = airBindItemViewV1.f;
                if (airBindShareVmV1 != null && (airExpandInfoS = airBindShareVmV1.S()) != null && (deviceT = airExpandInfoS.t()) != null && (deviceName = deviceT.getDeviceName()) != null) {
                    str = deviceName;
                }
                textView.setText(str);
                airBindItemViewV1.f76052d.A.setAlpha(airBindItemViewV1.k());
                airBindItemViewV1.v();
            } else if (i2 == 3) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d("AirBindCtrShareVm", "ui刷新------已绑定");
                }
                airBindItemViewV1.f76052d.f76997x.setAlpha(airBindItemViewV1.k());
                TextView textView2 = airBindItemViewV1.f76052d.A;
                AirBindShareVmV1 airBindShareVmV12 = airBindItemViewV1.f;
                if (airBindShareVmV12 != null && (airExpandInfoS2 = airBindShareVmV12.S()) != null && (deviceT2 = airExpandInfoS2.t()) != null && (deviceName2 = deviceT2.getDeviceName()) != null) {
                    str = deviceName2;
                }
                textView2.setText(str);
                airBindItemViewV1.f76052d.A.setAlpha(airBindItemViewV1.k());
                airBindItemViewV1.f76052d.f76995v.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_link));
                ConstraintLayout containerBindTemperatureDisconnect = airBindItemViewV1.f76052d.f76991c;
                Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnect, "containerBindTemperatureDisconnect");
                Ext4ViewKt.gone(containerBindTemperatureDisconnect);
            } else if (i2 == 4) {
                SafeLog.Companion companion3 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w("AirBindCtrShareVm", "绑定设备失败");
                }
                airBindItemViewV1.f76052d.f76997x.setAlpha(airBindItemViewV1.k());
                TextView textView3 = airBindItemViewV1.f76052d.A;
                AirBindShareVmV1 airBindShareVmV13 = airBindItemViewV1.f;
                if (airBindShareVmV13 != null && (airExpandInfoS3 = airBindShareVmV13.S()) != null && (deviceT3 = airExpandInfoS3.t()) != null && (deviceName3 = deviceT3.getDeviceName()) != null) {
                    str = deviceName3;
                }
                textView3.setText(str);
                airBindItemViewV1.f76052d.A.setAlpha(0.3f);
                airBindItemViewV1.f76052d.f76995v.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
                ConstraintLayout containerBindTemperatureDisconnect2 = airBindItemViewV1.f76052d.f76991c;
                Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnect2, "containerBindTemperatureDisconnect");
                Ext4ViewKt.visibleByBoolean(containerBindTemperatureDisconnect2, true);
                ConstraintLayout containerBindTemperatureDisconnectConnecting = airBindItemViewV1.f76052d.f76992d;
                Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectConnecting, "containerBindTemperatureDisconnectConnecting");
                Ext4ViewKt.gone(containerBindTemperatureDisconnectConnecting);
                ConstraintLayout containerBindTemperatureDisconnectReason = airBindItemViewV1.f76052d.f;
                Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectReason, "containerBindTemperatureDisconnectReason");
                Ext4ViewKt.visible(containerBindTemperatureDisconnectReason);
            }
        } else {
            SafeLog.Companion companion4 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e("AirBindCtrShareVm", "ui刷新------未绑定设备");
            }
            airBindItemViewV1.f76052d.f76997x.setAlpha(airBindItemViewV1.k());
            airBindItemViewV1.f76052d.A.setAlpha(airBindItemViewV1.k());
            airBindItemViewV1.f76052d.A.setText(ResUtil.getString(R.string.airquality_bind_label));
            airBindItemViewV1.f76052d.f76995v.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            ConstraintLayout containerBindTemperatureDisconnect3 = airBindItemViewV1.f76052d.f76991c;
            Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnect3, "containerBindTemperatureDisconnect");
            Ext4ViewKt.gone(containerBindTemperatureDisconnect3);
            Handler handler = airBindItemViewV1.f76052d.f76992d.getHandler();
            if (handler != null) {
                handler.removeCallbacks(airBindItemViewV1.f76056w);
            }
            airBindItemViewV1.f76055v = false;
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AirBindItemViewV1 airBindItemViewV1) {
        ConstraintLayout containerBindTemperatureDisconnectConnecting = airBindItemViewV1.f76052d.f76992d;
        Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectConnecting, "containerBindTemperatureDisconnectConnecting");
        Ext4ViewKt.gone(containerBindTemperatureDisconnectConnecting);
        ConstraintLayout containerBindTemperatureDisconnectReason = airBindItemViewV1.f76052d.f;
        Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectReason, "containerBindTemperatureDisconnectReason");
        Ext4ViewKt.visible(containerBindTemperatureDisconnectReason);
    }

    private final float k() {
        return this.f76053g ? 1.0f : 0.3f;
    }

    private final ViewGroup l() {
        ConstraintLayout containerBottomBind = this.f76052d.f76993g;
        Intrinsics.checkNotNullExpressionValue(containerBottomBind, "containerBottomBind");
        return containerBottomBind;
    }

    private final void n() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.airquality_dialog_disconnect) + " ");
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        this.f76052d.f76999z.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.u
            @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
            public final void OnClickListener(int i2) {
                AirBindItemViewV1.o(this.f76088a, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(AirBindItemViewV1 airBindItemViewV1, int i2) {
        airBindItemViewV1.w();
    }

    private final void p() {
        Ext4ViewKt.clickDelay$default(l(), 0L, new Function0() { // from class: com.govee.base_h71xx.airBind71xx.view.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindItemViewV1.q(this.f76087c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(AirBindItemViewV1 airBindItemViewV1) {
        AirExpandInfo airExpandInfoS;
        AirBindShareVmV1 airBindShareVmV1 = airBindItemViewV1.f;
        ResponseSupportDevice.Device deviceT = (airBindShareVmV1 == null || (airExpandInfoS = airBindShareVmV1.S()) == null) ? null : airExpandInfoS.t();
        if (deviceT != null) {
            AirBindCallback airBindCallback = airBindItemViewV1.f76054p;
            if (airBindCallback != null) {
                airBindCallback.unBindDialog(deviceT);
            }
        } else {
            AirBindCallback airBindCallback2 = airBindItemViewV1.f76054p;
            if (airBindCallback2 != null) {
                airBindCallback2.toBind();
            }
        }
        return Unit.f141676a;
    }

    private final void v() {
        String deviceName;
        AirExpandInfo airExpandInfoS;
        ResponseSupportDevice.Device deviceT;
        this.f76052d.f76997x.setAlpha(k());
        TextView textView = this.f76052d.A;
        AirBindShareVmV1 airBindShareVmV1 = this.f;
        if (airBindShareVmV1 == null || (airExpandInfoS = airBindShareVmV1.S()) == null || (deviceT = airExpandInfoS.t()) == null || (deviceName = deviceT.getDeviceName()) == null) {
            deviceName = "";
        }
        textView.setText(deviceName);
        this.f76052d.A.setAlpha(k());
        this.f76052d.f76995v.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
        ConstraintLayout containerBindTemperatureDisconnectConnecting = this.f76052d.f76992d;
        Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectConnecting, "containerBindTemperatureDisconnectConnecting");
        Ext4ViewKt.visible(containerBindTemperatureDisconnectConnecting);
        ConstraintLayout containerBindTemperatureDisconnectReason = this.f76052d.f;
        Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnectReason, "containerBindTemperatureDisconnectReason");
        Ext4ViewKt.gone(containerBindTemperatureDisconnectReason);
        ConstraintLayout containerBindTemperatureDisconnect = this.f76052d.f76991c;
        Intrinsics.checkNotNullExpressionValue(containerBindTemperatureDisconnect, "containerBindTemperatureDisconnect");
        Ext4ViewKt.visible(containerBindTemperatureDisconnect);
    }

    private final void w() {
        DefScrollHintDialog.createDialog(this.f76051c, true).x0(R.string.airquality_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(this.f76057x).show();
    }

    @NotNull
    public final FragmentActivity j() {
        return this.f76051c;
    }

    @NotNull
    public final ConstraintLayout m() {
        ConstraintLayout containerBottomBind = this.f76052d.f76993g;
        Intrinsics.checkNotNullExpressionValue(containerBottomBind, "containerBottomBind");
        return containerBottomBind;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onCreate(owner);
        p();
        n();
        f();
    }

    public final void r(boolean z2) {
        if (z2) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w("Felix", "refreshIfShareDev isSharedDev " + z2);
            }
            l().setTag("clickUnEnable");
            this.f76053g = false;
            Ext4ViewKt.setAlphaClickByTag$default(l(), false, 0.0f, 4, null);
        }
    }

    public final void s(@NotNull AirBindCallback airBindCallback) {
        Intrinsics.checkNotNullParameter(airBindCallback, "airBindCallback");
        this.f76054p = airBindCallback;
    }

    public final void t(boolean z2, float f) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w("Felix", "setClickAble canClick4BindAction :" + this.f76053g + " clickAble:" + z2);
        }
        if (this.f76053g) {
            Ext4ViewKt.setAlphaClickByBoolean(l(), z2, f);
        }
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.f76057x = str;
    }
}