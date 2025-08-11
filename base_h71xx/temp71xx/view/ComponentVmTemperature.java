package com.govee.base_h71xx.temp71xx.view;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.temp71xx.config.ITempConfig;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.model.ThermExpandInfo;
import com.govee.base_h71xx.temp71xx.viewModel.TempCtrShareVm;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nComponentVmTemperature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentVmTemperature.kt\ncom/govee/base_h71xx/temp71xx/view/ComponentVmTemperature\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,274:1\n63#2,4:275\n70#2,4:279\n18#2,4:283\n18#2,4:287\n32#2,4:291\n*S KotlinDebug\n*F\n+ 1 ComponentVmTemperature.kt\ncom/govee/base_h71xx/temp71xx/view/ComponentVmTemperature\n*L\n115#1:275,4\n161#1:279,4\n175#1:283,4\n181#1:287,4\n192#1:291,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ComponentVmTemperature extends AbsComponentContainer {

    @NotNull
    private final ITempConfig f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f79204g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f79205h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private TempCtrShareVm f79206i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private ImageView f79207j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private TextView f79208k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private ImageView f79209l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private View f79210m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private View f79211n;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private View f79212o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private SpanTextView f79213p;

    /* renamed from: q, reason: collision with root package name */
    @Nullable
    private View f79214q;

    /* renamed from: r, reason: collision with root package name */
    @Nullable
    private ImageView f79215r;

    /* renamed from: s, reason: collision with root package name */
    @Nullable
    private ThermometerCallback f79216s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f79217t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f79218u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private Runnable f79219v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f79220w;

    public interface ThermometerCallback {
        void onUnitsChange(boolean z2);

        void toBind();

        void unBindDialog(@NotNull ResponseSupportDevice.Device device);
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79221a;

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
            f79221a = iArr;
        }
    }

    public /* synthetic */ ComponentVmTemperature(ITempConfig iTempConfig, FragmentActivity fragmentActivity, View view, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iTempConfig, fragmentActivity, view, (i2 & 8) != 0 ? true : z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(ComponentVmTemperature componentVmTemperature, BindStatus bindStatus) {
        Handler handler;
        ThermExpandInfo thermExpandInfoD0;
        ResponseSupportDevice.Device deviceO;
        String deviceName;
        ThermExpandInfo thermExpandInfoD02;
        ResponseSupportDevice.Device deviceO2;
        String deviceName2;
        ThermExpandInfo thermExpandInfoD03;
        ResponseSupportDevice.Device deviceO3;
        String deviceName3;
        int i2 = bindStatus == null ? -1 : WhenMappings.f79221a[bindStatus.ordinal()];
        if (i2 != 1) {
            String str = "";
            if (i2 == 2) {
                SafeLog.Companion companion = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(ThermBindHelper.f79242g, "ui刷新------绑定中loading");
                }
                TextView textView = componentVmTemperature.f79208k;
                if (textView != null) {
                    TempCtrShareVm tempCtrShareVm = componentVmTemperature.f79206i;
                    if (tempCtrShareVm != null && (thermExpandInfoD0 = tempCtrShareVm.d0()) != null && (deviceO = thermExpandInfoD0.o()) != null && (deviceName = deviceO.getDeviceName()) != null) {
                        str = deviceName;
                    }
                    textView.setText(str);
                }
                TextView textView2 = componentVmTemperature.f79208k;
                if (textView2 != null) {
                    textView2.setAlpha(componentVmTemperature.F());
                }
                componentVmTemperature.S();
            } else if (i2 == 3) {
                SafeLog.Companion companion2 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.d(ThermBindHelper.f79242g, "ui刷新------已绑定");
                }
                ImageView imageView = componentVmTemperature.f79207j;
                if (imageView != null) {
                    imageView.setAlpha(componentVmTemperature.F());
                }
                TextView textView3 = componentVmTemperature.f79208k;
                if (textView3 != null) {
                    TempCtrShareVm tempCtrShareVm2 = componentVmTemperature.f79206i;
                    if (tempCtrShareVm2 != null && (thermExpandInfoD02 = tempCtrShareVm2.d0()) != null && (deviceO2 = thermExpandInfoD02.o()) != null && (deviceName2 = deviceO2.getDeviceName()) != null) {
                        str = deviceName2;
                    }
                    textView3.setText(str);
                }
                TextView textView4 = componentVmTemperature.f79208k;
                if (textView4 != null) {
                    textView4.setAlpha(componentVmTemperature.F());
                }
                ImageView imageView2 = componentVmTemperature.f79209l;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_link));
                }
                View view = componentVmTemperature.f79210m;
                if (view != null) {
                    Ext4ViewKt.gone(view);
                }
                View view2 = componentVmTemperature.f79214q;
                if (view2 != null) {
                    Ext4ViewKt.visibleByBoolean(view2, componentVmTemperature.f79205h);
                }
            } else if (i2 == 4) {
                SafeLog.Companion companion3 = SafeLog.Companion;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(ThermBindHelper.f79242g, "绑定温度计失败");
                }
                ImageView imageView3 = componentVmTemperature.f79207j;
                if (imageView3 != null) {
                    imageView3.setAlpha(componentVmTemperature.F());
                }
                TextView textView5 = componentVmTemperature.f79208k;
                if (textView5 != null) {
                    TempCtrShareVm tempCtrShareVm3 = componentVmTemperature.f79206i;
                    if (tempCtrShareVm3 != null && (thermExpandInfoD03 = tempCtrShareVm3.d0()) != null && (deviceO3 = thermExpandInfoD03.o()) != null && (deviceName3 = deviceO3.getDeviceName()) != null) {
                        str = deviceName3;
                    }
                    textView5.setText(str);
                }
                TextView textView6 = componentVmTemperature.f79208k;
                if (textView6 != null) {
                    textView6.setAlpha(0.3f);
                }
                ImageView imageView4 = componentVmTemperature.f79209l;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
                }
                View view3 = componentVmTemperature.f79210m;
                if (view3 != null) {
                    Ext4ViewKt.visibleByBoolean(view3, true);
                }
                View view4 = componentVmTemperature.f79214q;
                if (view4 != null) {
                    Ext4ViewKt.gone(view4);
                }
                View view5 = componentVmTemperature.f79212o;
                if (view5 != null) {
                    Ext4ViewKt.gone(view5);
                }
                View view6 = componentVmTemperature.f79211n;
                if (view6 != null) {
                    Ext4ViewKt.visible(view6);
                }
            }
        } else {
            SafeLog.Companion companion4 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(ThermBindHelper.f79242g, "ui刷新------未绑定设备");
            }
            ImageView imageView5 = componentVmTemperature.f79207j;
            if (imageView5 != null) {
                imageView5.setAlpha(componentVmTemperature.F());
            }
            TextView textView7 = componentVmTemperature.f79208k;
            if (textView7 != null) {
                textView7.setAlpha(componentVmTemperature.F());
            }
            TextView textView8 = componentVmTemperature.f79208k;
            if (textView8 != null) {
                textView8.setText(componentVmTemperature.g().getString(R.string.humidity_4_h7141_bind_thermometer));
            }
            ImageView imageView6 = componentVmTemperature.f79209l;
            if (imageView6 != null) {
                imageView6.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            }
            View view7 = componentVmTemperature.f79210m;
            if (view7 != null) {
                Ext4ViewKt.gone(view7);
            }
            View view8 = componentVmTemperature.f79214q;
            if (view8 != null) {
                Ext4ViewKt.gone(view8);
            }
            View view9 = componentVmTemperature.f79212o;
            if (view9 != null && (handler = view9.getHandler()) != null) {
                handler.removeCallbacks(componentVmTemperature.f79219v);
            }
            componentVmTemperature.f79218u = false;
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ComponentVmTemperature componentVmTemperature, ResponseSupportDevice.Device device) {
        TextView textView;
        String deviceName;
        ThermExpandInfo thermExpandInfoD0;
        ResponseSupportDevice.Device deviceO;
        ThermExpandInfo thermExpandInfoD02;
        MutableLiveData<BindStatus> mutableLiveDataS;
        TempCtrShareVm tempCtrShareVm = componentVmTemperature.f79206i;
        if (((tempCtrShareVm == null || (thermExpandInfoD02 = tempCtrShareVm.d0()) == null || (mutableLiveDataS = thermExpandInfoD02.s()) == null) ? null : mutableLiveDataS.getValue()) != BindStatus.BIND_NONE && (textView = componentVmTemperature.f79208k) != null) {
            TempCtrShareVm tempCtrShareVm2 = componentVmTemperature.f79206i;
            if (tempCtrShareVm2 == null || (thermExpandInfoD0 = tempCtrShareVm2.d0()) == null || (deviceO = thermExpandInfoD0.o()) == null || (deviceName = deviceO.getDeviceName()) == null) {
                deviceName = "";
            }
            textView.setText(deviceName);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(ComponentVmTemperature componentVmTemperature, Boolean bool) {
        ImageView imageView = componentVmTemperature.f79215r;
        if (imageView != null) {
            imageView.setSelected(bool.booleanValue());
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(ComponentVmTemperature componentVmTemperature) {
        View view = componentVmTemperature.f79212o;
        if (view != null) {
            Ext4ViewKt.gone(view);
        }
        View view2 = componentVmTemperature.f79211n;
        if (view2 != null) {
            Ext4ViewKt.visible(view2);
        }
    }

    private final float F() {
        return this.f79217t ? 1.0f : 0.3f;
    }

    private final void I() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect));
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        SpanTextView spanTextView = this.f79213p;
        if (spanTextView != null) {
            spanTextView.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.temp71xx.view.f
                @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
                public final void OnClickListener(int i2) {
                    ComponentVmTemperature.J(this.f79232a, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(ComponentVmTemperature componentVmTemperature, int i2) {
        componentVmTemperature.T();
    }

    private final void K() {
        o(new Function0() { // from class: com.govee.base_h71xx.temp71xx.view.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentVmTemperature.L(this.f79233c);
            }
        });
        ImageView imageView = this.f79215r;
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.temp71xx.view.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentVmTemperature.M(this.f79234c);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(ComponentVmTemperature componentVmTemperature) {
        ThermExpandInfo thermExpandInfoD0;
        TempCtrShareVm tempCtrShareVm = componentVmTemperature.f79206i;
        ResponseSupportDevice.Device deviceO = (tempCtrShareVm == null || (thermExpandInfoD0 = tempCtrShareVm.d0()) == null) ? null : thermExpandInfoD0.o();
        if (deviceO != null) {
            ThermometerCallback thermometerCallback = componentVmTemperature.f79216s;
            if (thermometerCallback != null) {
                thermometerCallback.unBindDialog(deviceO);
            }
        } else {
            SafeLog.Companion companion = SafeLog.Companion;
            String strH = componentVmTemperature.h();
            Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strH, "initListener() thermometerCallback = " + componentVmTemperature.f79216s);
            }
            ThermometerCallback thermometerCallback2 = componentVmTemperature.f79216s;
            if (thermometerCallback2 != null) {
                thermometerCallback2.toBind();
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(ComponentVmTemperature componentVmTemperature) {
        ImageView imageView = componentVmTemperature.f79215r;
        if (imageView != null) {
            imageView.setSelected((imageView == null || imageView.isSelected()) ? false : true);
        }
        ThermometerCallback thermometerCallback = componentVmTemperature.f79216s;
        if (thermometerCallback != null) {
            ImageView imageView2 = componentVmTemperature.f79215r;
            thermometerCallback.onUnitsChange(imageView2 != null && imageView2.isSelected());
        }
        return Unit.f141676a;
    }

    private final void N() {
        View viewE = e();
        if (viewE != null) {
            this.f79207j = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_icon);
            this.f79208k = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_title);
            this.f79209l = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_arrow);
            this.f79210m = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect);
            this.f79211n = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_reason);
            this.f79212o = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_connecting);
            this.f79213p = (SpanTextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_disconnect);
            this.f79214q = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_connect);
            this.f79215r = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_temperature_units);
            View view = this.f79214q;
            if (view != null) {
                Ext4ViewKt.visibleByBoolean(view, this.f79205h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(View view) {
    }

    private final void S() {
        String deviceName;
        ThermExpandInfo thermExpandInfoD0;
        ResponseSupportDevice.Device deviceO;
        ImageView imageView = this.f79207j;
        if (imageView != null) {
            imageView.setAlpha(F());
        }
        TextView textView = this.f79208k;
        if (textView != null) {
            TempCtrShareVm tempCtrShareVm = this.f79206i;
            if (tempCtrShareVm == null || (thermExpandInfoD0 = tempCtrShareVm.d0()) == null || (deviceO = thermExpandInfoD0.o()) == null || (deviceName = deviceO.getDeviceName()) == null) {
                deviceName = "";
            }
            textView.setText(deviceName);
        }
        TextView textView2 = this.f79208k;
        if (textView2 != null) {
            textView2.setAlpha(F());
        }
        ImageView imageView2 = this.f79209l;
        if (imageView2 != null) {
            imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
        }
        View view = this.f79212o;
        if (view != null) {
            Ext4ViewKt.visible(view);
        }
        View view2 = this.f79211n;
        if (view2 != null) {
            Ext4ViewKt.gone(view2);
        }
        View view3 = this.f79210m;
        if (view3 != null) {
            Ext4ViewKt.visible(view3);
        }
        View view4 = this.f79214q;
        if (view4 != null) {
            Ext4ViewKt.gone(view4);
        }
    }

    private final void T() {
        String strH = h();
        Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
        UtlisKt.logi(strH, "toShowDisThConnectDialog()");
        DefScrollHintDialog.createDialog(g(), true).x0(R.string.humidity_4_h7141_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(this.f79220w).show();
    }

    private final void z() {
        ThermExpandInfo thermExpandInfoD0;
        MutableLiveData<Boolean> mutableLiveDataY;
        ThermExpandInfo thermExpandInfoD02;
        MutableLiveData<ResponseSupportDevice.Device> mutableLiveDataP;
        ThermExpandInfo thermExpandInfoD03;
        MutableLiveData<BindStatus> mutableLiveDataS;
        TempCtrShareVm tempCtrShareVmA = TempCtrShareVm.V0.a(this.f, this.f79204g);
        this.f79206i = tempCtrShareVmA;
        if (tempCtrShareVmA != null && (thermExpandInfoD03 = tempCtrShareVmA.d0()) != null && (mutableLiveDataS = thermExpandInfoD03.s()) != null) {
            mutableLiveDataS.observe(this.f79204g, new ComponentVmTemperature$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.temp71xx.view.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentVmTemperature.A(this.f79228c, (BindStatus) obj);
                }
            }));
        }
        TempCtrShareVm tempCtrShareVm = this.f79206i;
        if (tempCtrShareVm != null && (thermExpandInfoD02 = tempCtrShareVm.d0()) != null && (mutableLiveDataP = thermExpandInfoD02.p()) != null) {
            mutableLiveDataP.observe(this.f79204g, new ComponentVmTemperature$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.temp71xx.view.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentVmTemperature.B(this.f79229c, (ResponseSupportDevice.Device) obj);
                }
            }));
        }
        TempCtrShareVm tempCtrShareVm2 = this.f79206i;
        if (tempCtrShareVm2 == null || (thermExpandInfoD0 = tempCtrShareVm2.d0()) == null || (mutableLiveDataY = thermExpandInfoD0.y()) == null) {
            return;
        }
        mutableLiveDataY.observe(this.f79204g, new ComponentVmTemperature$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.temp71xx.view.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentVmTemperature.C(this.f79230c, (Boolean) obj);
            }
        }));
    }

    @NotNull
    public final FragmentActivity E() {
        return this.f79204g;
    }

    public final boolean G() {
        return this.f79205h;
    }

    @NotNull
    public final ITempConfig H() {
        return this.f;
    }

    public final void O(boolean z2) {
        if (z2) {
            this.f79217t = false;
            View viewE = e();
            if (viewE != null) {
                viewE.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.temp71xx.view.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ComponentVmTemperature.P(view);
                    }
                });
            }
            View view = this.f79214q;
            if (view != null) {
                view.setTag("clickEnable");
            }
            Ext4ViewKt.setAlphaClickByTag$default(e(), false, 0.0f, 4, null);
        }
    }

    public final void Q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.f79220w = str;
    }

    public final void R(@NotNull ThermometerCallback thermometerCallback) {
        Intrinsics.checkNotNullParameter(thermometerCallback, "thermometerCallback");
        this.f79216s = thermometerCallback;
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
        N();
        K();
        I();
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void k(boolean z2, float f) {
        if (this.f79217t) {
            super.k(z2, f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentVmTemperature(@NotNull ITempConfig skuConfig, @NotNull FragmentActivity activity, @Nullable View view, boolean z2) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = skuConfig;
        this.f79204g = activity;
        this.f79205h = z2;
        this.f79217t = true;
        this.f79219v = new Runnable() { // from class: com.govee.base_h71xx.temp71xx.view.e
            @Override // java.lang.Runnable
            public final void run() {
                ComponentVmTemperature.D(this.f79231c);
            }
        };
        this.f79220w = StringsKt.trimIndent("\n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_1) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_2) + "\n           \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_3) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_4) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_5) + "\n            ");
        z();
    }
}