package com.govee.base_h71xx.airBind71xx.view;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.base_h71xx.airBind71xx.model.BindStatus;
import com.govee.base_h71xx.airBind71xx.viewModel.AirBindCtrShareVm;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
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

@SourceDebugExtension({"SMAP\nAirBindItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindItemView.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindItemView\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,230:1\n70#2,4:231\n18#2,4:235\n18#2,4:239\n32#2,4:243\n*S KotlinDebug\n*F\n+ 1 AirBindItemView.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindItemView\n*L\n148#1:231,4\n161#1:235,4\n167#1:239,4\n177#1:243,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindItemView extends AbsComponentContainer {

    @NotNull
    private final IAirBindConfig f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f76035g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private AirBindCtrShareVm f76036h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private ImageView f76037i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private TextView f76038j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private ImageView f76039k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private View f76040l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private View f76041m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private View f76042n;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private SpanTextView f76043o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private AirBindCallback f76044p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f76045q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f76046r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private Runnable f76047s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private String f76048t;

    public interface AirBindCallback {
        void toBind();

        void unBindDialog(@NotNull ResponseSupportDevice.Device device);
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76049a;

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
            f76049a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AirBindItemView(@NotNull IAirBindConfig skuConfig, @NotNull FragmentActivity activity, @Nullable View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = skuConfig;
        this.f76035g = activity;
        this.f76045q = true;
        this.f76047s = new Runnable() { // from class: com.govee.base_h71xx.airBind71xx.view.l
            @Override // java.lang.Runnable
            public final void run() {
                AirBindItemView.A(this.f76080c);
            }
        };
        this.f76048t = ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_1) + "\n\n\t" + ResUtil.getString(R.string.airquality_dialog_disconnect_hint);
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(AirBindItemView airBindItemView) {
        View view = airBindItemView.f76042n;
        if (view != null) {
            Ext4ViewKt.gone(view);
        }
        View view2 = airBindItemView.f76041m;
        if (view2 != null) {
            Ext4ViewKt.visible(view2);
        }
    }

    private final float C() {
        return this.f76045q ? 1.0f : 0.3f;
    }

    private final void D() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.airquality_dialog_disconnect) + " ");
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        SpanTextView spanTextView = this.f76043o;
        if (spanTextView != null) {
            spanTextView.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.k
                @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
                public final void OnClickListener(int i2) {
                    AirBindItemView.E(this.f76079a, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(AirBindItemView airBindItemView, int i2) {
        airBindItemView.N();
    }

    private final void F() {
        o(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AirBindItemView.G(this.f76081c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(AirBindItemView airBindItemView) {
        AirExpandInfo airExpandInfoG0;
        AirBindCtrShareVm airBindCtrShareVm = airBindItemView.f76036h;
        ResponseSupportDevice.Device deviceT = (airBindCtrShareVm == null || (airExpandInfoG0 = airBindCtrShareVm.g0()) == null) ? null : airExpandInfoG0.t();
        if (deviceT != null) {
            AirBindCallback airBindCallback = airBindItemView.f76044p;
            if (airBindCallback != null) {
                airBindCallback.unBindDialog(deviceT);
            }
        } else {
            AirBindCallback airBindCallback2 = airBindItemView.f76044p;
            if (airBindCallback2 != null) {
                airBindCallback2.toBind();
            }
        }
        return Unit.f141676a;
    }

    private final void H() {
        View viewE = e();
        if (viewE != null) {
            this.f76037i = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_icon);
            this.f76038j = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_title);
            this.f76039k = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_arrow);
            this.f76040l = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect);
            this.f76041m = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_reason);
            this.f76042n = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_connecting);
            this.f76043o = (SpanTextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_disconnect);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(View view) {
    }

    private final void M() {
        String deviceName;
        AirExpandInfo airExpandInfoG0;
        ResponseSupportDevice.Device deviceT;
        ImageView imageView = this.f76037i;
        if (imageView != null) {
            imageView.setAlpha(C());
        }
        TextView textView = this.f76038j;
        if (textView != null) {
            AirBindCtrShareVm airBindCtrShareVm = this.f76036h;
            if (airBindCtrShareVm == null || (airExpandInfoG0 = airBindCtrShareVm.g0()) == null || (deviceT = airExpandInfoG0.t()) == null || (deviceName = deviceT.getDeviceName()) == null) {
                deviceName = "";
            }
            textView.setText(deviceName);
        }
        TextView textView2 = this.f76038j;
        if (textView2 != null) {
            textView2.setAlpha(C());
        }
        ImageView imageView2 = this.f76039k;
        if (imageView2 != null) {
            imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
        }
        View view = this.f76042n;
        if (view != null) {
            Ext4ViewKt.visible(view);
        }
        View view2 = this.f76041m;
        if (view2 != null) {
            Ext4ViewKt.gone(view2);
        }
        View view3 = this.f76040l;
        if (view3 != null) {
            Ext4ViewKt.visible(view3);
        }
    }

    private final void N() {
        DefScrollHintDialog.createDialog(g(), true).x0(R.string.airquality_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(this.f76048t).show();
    }

    private final void x() {
        AirExpandInfo airExpandInfoG0;
        MainThreadLiveData<ResponseSupportDevice.Device> mainThreadLiveDataU;
        AirExpandInfo airExpandInfoG02;
        MainThreadLiveData<BindStatus> mainThreadLiveDataA;
        AirBindCtrShareVm airBindCtrShareVmA = AirBindCtrShareVm.W.a(this.f, this.f76035g);
        this.f76036h = airBindCtrShareVmA;
        if (airBindCtrShareVmA != null && (airExpandInfoG02 = airBindCtrShareVmA.g0()) != null && (mainThreadLiveDataA = airExpandInfoG02.A()) != null) {
            mainThreadLiveDataA.observe(this.f76035g, new AirBindItemView$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AirBindItemView.z(this.f76082c, (BindStatus) obj);
                }
            }));
        }
        AirBindCtrShareVm airBindCtrShareVm = this.f76036h;
        if (airBindCtrShareVm == null || (airExpandInfoG0 = airBindCtrShareVm.g0()) == null || (mainThreadLiveDataU = airExpandInfoG0.u()) == null) {
            return;
        }
        mainThreadLiveDataU.observe(this.f76035g, new AirBindItemView$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindItemView.y(this.f76083c, (ResponseSupportDevice.Device) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(AirBindItemView airBindItemView, ResponseSupportDevice.Device device) {
        TextView textView;
        String deviceName;
        AirExpandInfo airExpandInfoG0;
        ResponseSupportDevice.Device deviceT;
        AirExpandInfo airExpandInfoG02;
        MainThreadLiveData<BindStatus> mainThreadLiveDataA;
        AirBindCtrShareVm airBindCtrShareVm = airBindItemView.f76036h;
        if (((airBindCtrShareVm == null || (airExpandInfoG02 = airBindCtrShareVm.g0()) == null || (mainThreadLiveDataA = airExpandInfoG02.A()) == null) ? null : mainThreadLiveDataA.getValue()) != BindStatus.BIND_NONE && (textView = airBindItemView.f76038j) != null) {
            AirBindCtrShareVm airBindCtrShareVm2 = airBindItemView.f76036h;
            if (airBindCtrShareVm2 == null || (airExpandInfoG0 = airBindCtrShareVm2.g0()) == null || (deviceT = airExpandInfoG0.t()) == null || (deviceName = deviceT.getDeviceName()) == null) {
                deviceName = "";
            }
            textView.setText(deviceName);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(AirBindItemView airBindItemView, BindStatus bindStatus) {
        Handler handler;
        AirExpandInfo airExpandInfoG0;
        ResponseSupportDevice.Device deviceT;
        String deviceName;
        AirExpandInfo airExpandInfoG02;
        ResponseSupportDevice.Device deviceT2;
        String deviceName2;
        AirExpandInfo airExpandInfoG03;
        ResponseSupportDevice.Device deviceT3;
        String deviceName3;
        int i2 = bindStatus == null ? -1 : WhenMappings.f76049a[bindStatus.ordinal()];
        if (i2 != 1) {
            String str = "";
            if (i2 == 2) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d("AirBindCtrShareVm", "ui刷新------绑定中loading");
                }
                TextView textView = airBindItemView.f76038j;
                if (textView != null) {
                    AirBindCtrShareVm airBindCtrShareVm = airBindItemView.f76036h;
                    if (airBindCtrShareVm != null && (airExpandInfoG0 = airBindCtrShareVm.g0()) != null && (deviceT = airExpandInfoG0.t()) != null && (deviceName = deviceT.getDeviceName()) != null) {
                        str = deviceName;
                    }
                    textView.setText(str);
                }
                TextView textView2 = airBindItemView.f76038j;
                if (textView2 != null) {
                    textView2.setAlpha(airBindItemView.C());
                }
                airBindItemView.M();
            } else if (i2 == 3) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d("AirBindCtrShareVm", "ui刷新------已绑定");
                }
                ImageView imageView = airBindItemView.f76037i;
                if (imageView != null) {
                    imageView.setAlpha(airBindItemView.C());
                }
                TextView textView3 = airBindItemView.f76038j;
                if (textView3 != null) {
                    AirBindCtrShareVm airBindCtrShareVm2 = airBindItemView.f76036h;
                    if (airBindCtrShareVm2 != null && (airExpandInfoG02 = airBindCtrShareVm2.g0()) != null && (deviceT2 = airExpandInfoG02.t()) != null && (deviceName2 = deviceT2.getDeviceName()) != null) {
                        str = deviceName2;
                    }
                    textView3.setText(str);
                }
                TextView textView4 = airBindItemView.f76038j;
                if (textView4 != null) {
                    textView4.setAlpha(airBindItemView.C());
                }
                ImageView imageView2 = airBindItemView.f76039k;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_link));
                }
                View view = airBindItemView.f76040l;
                if (view != null) {
                    Ext4ViewKt.gone(view);
                }
            } else if (i2 == 4) {
                SafeLog.Companion companion3 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w("AirBindCtrShareVm", "绑定设备失败");
                }
                ImageView imageView3 = airBindItemView.f76037i;
                if (imageView3 != null) {
                    imageView3.setAlpha(airBindItemView.C());
                }
                TextView textView5 = airBindItemView.f76038j;
                if (textView5 != null) {
                    AirBindCtrShareVm airBindCtrShareVm3 = airBindItemView.f76036h;
                    if (airBindCtrShareVm3 != null && (airExpandInfoG03 = airBindCtrShareVm3.g0()) != null && (deviceT3 = airExpandInfoG03.t()) != null && (deviceName3 = deviceT3.getDeviceName()) != null) {
                        str = deviceName3;
                    }
                    textView5.setText(str);
                }
                TextView textView6 = airBindItemView.f76038j;
                if (textView6 != null) {
                    textView6.setAlpha(0.3f);
                }
                ImageView imageView4 = airBindItemView.f76039k;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
                }
                View view2 = airBindItemView.f76040l;
                if (view2 != null) {
                    Ext4ViewKt.visibleByBoolean(view2, true);
                }
                View view3 = airBindItemView.f76042n;
                if (view3 != null) {
                    Ext4ViewKt.gone(view3);
                }
                View view4 = airBindItemView.f76041m;
                if (view4 != null) {
                    Ext4ViewKt.visible(view4);
                }
            }
        } else {
            SafeLog.Companion companion4 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e("AirBindCtrShareVm", "ui刷新------未绑定设备");
            }
            ImageView imageView5 = airBindItemView.f76037i;
            if (imageView5 != null) {
                imageView5.setAlpha(airBindItemView.C());
            }
            TextView textView7 = airBindItemView.f76038j;
            if (textView7 != null) {
                textView7.setAlpha(airBindItemView.C());
            }
            TextView textView8 = airBindItemView.f76038j;
            if (textView8 != null) {
                textView8.setText(airBindItemView.g().getString(R.string.airquality_bind_label));
            }
            ImageView imageView6 = airBindItemView.f76039k;
            if (imageView6 != null) {
                imageView6.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            }
            View view5 = airBindItemView.f76040l;
            if (view5 != null) {
                Ext4ViewKt.gone(view5);
            }
            View view6 = airBindItemView.f76042n;
            if (view6 != null && (handler = view6.getHandler()) != null) {
                handler.removeCallbacks(airBindItemView.f76047s);
            }
            airBindItemView.f76046r = false;
        }
        return Unit.f141676a;
    }

    @NotNull
    public final FragmentActivity B() {
        return this.f76035g;
    }

    public final void I(boolean z2) {
        if (z2) {
            View viewE = e();
            if (viewE != null) {
                viewE.setTag("clickUnEnable");
            }
            this.f76045q = false;
            View viewE2 = e();
            if (viewE2 != null) {
                viewE2.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AirBindItemView.J(view);
                    }
                });
            }
            Ext4ViewKt.setAlphaClickByTag$default(e(), false, 0.0f, 4, null);
        }
    }

    public final void K(@NotNull AirBindCallback airBindCallback) {
        Intrinsics.checkNotNullParameter(airBindCallback, "airBindCallback");
        this.f76044p = airBindCallback;
    }

    public final void L(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.f76048t = str;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public int f() {
        return com.govee.base_h71xx.R.id.container_bottom_bind;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public boolean i() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void j() {
        H();
        F();
        D();
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void k(boolean z2, float f) {
        if (this.f76045q) {
            super.k(z2, f);
        }
    }
}