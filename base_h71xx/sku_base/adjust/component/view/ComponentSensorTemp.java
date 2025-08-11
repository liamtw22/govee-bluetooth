package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentSensorTemp extends AbsComponentContainer {

    @Nullable
    private ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TextView f78304g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private ImageView f78305h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private View f78306i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private View f78307j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private View f78308k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private SpanTextView f78309l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private ThermometerCallback f78310m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private ResponseSupportDevice.Device f78311n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f78312o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f78313p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f78314q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f78315r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private ThermometerSensorInfo f78316s;

    /* renamed from: t, reason: collision with root package name */
    @Nullable
    private String f78317t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private Runnable f78318u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private String f78319v;

    public interface ThermometerCallback {
        void onConnecting(boolean z2);

        void toBind();

        void unBindDialog(@NotNull ResponseSupportDevice.Device device);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentSensorTemp(@NotNull Context context, @Nullable View view) {
        super(context, view);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78314q = true;
        this.f78316s = new ThermometerSensorInfo(false, false, 0, 0, false, 0, 63, null);
        this.f78318u = new Runnable() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.u
            @Override // java.lang.Runnable
            public final void run() {
                ComponentSensorTemp.v(this.f78344c);
            }
        };
        this.f78319v = StringsKt.trimIndent("\n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_1) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_2) + "\n           \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_3) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_4) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_5) + "\n            ");
    }

    private final void A() {
        o(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentSensorTemp.B(this.f78346c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ComponentSensorTemp componentSensorTemp) {
        ResponseSupportDevice.Device device = componentSensorTemp.f78311n;
        if (device != null) {
            ThermometerCallback thermometerCallback = componentSensorTemp.f78310m;
            if (thermometerCallback != null) {
                Intrinsics.checkNotNull(device);
                thermometerCallback.unBindDialog(device);
            }
        } else {
            ThermometerCallback thermometerCallback2 = componentSensorTemp.f78310m;
            if (thermometerCallback2 != null) {
                thermometerCallback2.toBind();
            }
        }
        return Unit.f141676a;
    }

    private final void C() {
        View viewE = e();
        if (viewE != null) {
            this.f = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_icon);
            this.f78304g = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_title);
            this.f78305h = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_arrow);
            this.f78306i = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect);
            this.f78307j = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_reason);
            this.f78308k = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_connecting);
            this.f78309l = (SpanTextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_disconnect);
        }
        this.f78317t = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(View view) {
    }

    private final void G() {
        Handler handler;
        String strH = h();
        Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
        UtlisKt.logd(strH, "清除了连接中向断开连接的延迟过程");
        View view = this.f78308k;
        if (view != null && (handler = view.getHandler()) != null) {
            handler.removeCallbacks(this.f78318u);
        }
        this.f78312o = false;
        this.f78313p = false;
    }

    private final void K() {
        String strH = h();
        Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
        UtlisKt.logi(strH, "toShowDisThConnectDialog()");
        DefScrollHintDialog.createDialog(g(), true).x0(R.string.humidity_4_h7141_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(this.f78319v).show();
    }

    public static /* synthetic */ void updateThermometer$default(ComponentSensorTemp componentSensorTemp, ResponseSupportDevice.Device device, ThermometerSensorInfo thermometerSensorInfo, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        componentSensorTemp.L(device, thermometerSensorInfo, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(ComponentSensorTemp componentSensorTemp) {
        String strH = componentSensorTemp.h();
        Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
        UtlisKt.logd(strH, "连接失败，用于超时显示");
        ResponseSupportDevice.Device device = componentSensorTemp.f78311n;
        if (device != null) {
            componentSensorTemp.f78317t = device.getBleAddress();
        }
        componentSensorTemp.f78312o = false;
        componentSensorTemp.f78313p = false;
        View view = componentSensorTemp.f78308k;
        if (view != null) {
            Ext4ViewKt.gone(view);
        }
        View view2 = componentSensorTemp.f78307j;
        if (view2 != null) {
            Ext4ViewKt.visible(view2);
        }
    }

    private final float x() {
        return this.f78314q ? 1.0f : 0.3f;
    }

    private final void y() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect));
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        SpanTextView spanTextView = this.f78309l;
        if (spanTextView != null) {
            spanTextView.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.v
                @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
                public final void OnClickListener(int i2) {
                    ComponentSensorTemp.z(this.f78345a, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(ComponentSensorTemp componentSensorTemp, int i2) {
        componentSensorTemp.K();
    }

    public final void D(boolean z2) {
        if (z2) {
            this.f78314q = false;
            View viewE = e();
            if (viewE != null) {
                viewE.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ComponentSensorTemp.E(view);
                    }
                });
            }
            Ext4ViewKt.setAlphaClickByTag$default(e(), false, 0.0f, 4, null);
        }
    }

    public final void F() {
        this.f78315r = true;
        G();
    }

    public final void H(@Nullable ResponseSupportDevice.Device device) {
        this.f78311n = device;
    }

    public final void I(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.f78319v = str;
    }

    public final void J(@NotNull ThermometerCallback thermometerCallback) {
        Intrinsics.checkNotNullParameter(thermometerCallback, "thermometerCallback");
        this.f78310m = thermometerCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(@org.jetbrains.annotations.Nullable com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice.Device r7, @org.jetbrains.annotations.NotNull com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.view.ComponentSensorTemp.L(com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice$Device, com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerSensorInfo, boolean):void");
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public int f() {
        return com.govee.base_h71xx.R.id.container_bind_temperature;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public boolean i() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void j() {
        C();
        A();
        y();
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void k(boolean z2, float f) {
        if (this.f78314q) {
            super.k(z2, f);
        }
    }

    @Nullable
    public final ResponseSupportDevice.Device w() {
        return this.f78311n;
    }
}