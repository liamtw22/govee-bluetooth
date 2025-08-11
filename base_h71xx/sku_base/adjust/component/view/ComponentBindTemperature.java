package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import com.govee.base_h71xx.sku_base.adjust.component.bean.ThermometerInfo;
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
public final class ComponentBindTemperature extends AbsComponentContainer {

    @Nullable
    private ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TextView f78246g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private ImageView f78247h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private View f78248i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private View f78249j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private View f78250k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private SpanTextView f78251l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private View f78252m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private ImageView f78253n;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private ThermometerCallback f78254o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private ResponseSupportDevice.Device f78255p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f78256q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f78257r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private ThermometerInfo f78258s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private Runnable f78259t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private String f78260u;

    public interface ThermometerCallback {
        void onUnitsChange(boolean z2);

        void toBind();

        void unBindDialog(@NotNull ResponseSupportDevice.Device device);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentBindTemperature(@NotNull Context context, @Nullable View view) {
        super(context, view);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78256q = true;
        this.f78258s = new ThermometerInfo(false, false, null, null, null, 0, 63, null);
        this.f78259t = new Runnable() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.a
            @Override // java.lang.Runnable
            public final void run() {
                ComponentBindTemperature.w(this.f78324c);
            }
        };
        this.f78260u = StringsKt.trimIndent("\n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_1) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_2) + "\n           \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_3) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_4) + "\n            \n            " + ResUtil.getString(R.string.humidify_4_h7141_dialog_disconnect_hint_5) + "\n            ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(ComponentBindTemperature componentBindTemperature) {
        ResponseSupportDevice.Device device = componentBindTemperature.f78255p;
        if (device != null) {
            ThermometerCallback thermometerCallback = componentBindTemperature.f78254o;
            if (thermometerCallback != null) {
                Intrinsics.checkNotNull(device);
                thermometerCallback.unBindDialog(device);
            }
        } else {
            ThermometerCallback thermometerCallback2 = componentBindTemperature.f78254o;
            if (thermometerCallback2 != null) {
                thermometerCallback2.toBind();
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(ComponentBindTemperature componentBindTemperature) {
        componentBindTemperature.f78258s.w(!r0.p());
        ImageView imageView = componentBindTemperature.f78253n;
        if (imageView != null) {
            imageView.setSelected(componentBindTemperature.f78258s.p());
        }
        ThermometerCallback thermometerCallback = componentBindTemperature.f78254o;
        if (thermometerCallback != null) {
            thermometerCallback.onUnitsChange(componentBindTemperature.f78258s.p());
        }
        return Unit.f141676a;
    }

    private final void C() {
        View viewE = e();
        if (viewE != null) {
            this.f = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_icon);
            this.f78246g = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_title);
            this.f78247h = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_bind_temperature_arrow);
            this.f78248i = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect);
            this.f78249j = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_reason);
            this.f78250k = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_disconnect_connecting);
            this.f78251l = (SpanTextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_bind_temperature_disconnect);
            this.f78252m = viewE.findViewById(com.govee.base_h71xx.R.id.container_bind_temperature_connect);
            this.f78253n = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_temperature_units);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(View view) {
    }

    private final void H() {
        String strH = h();
        Intrinsics.checkNotNullExpressionValue(strH, "<get-TAG>(...)");
        UtlisKt.logi(strH, "toShowDisThConnectDialog()");
        DefScrollHintDialog.createDialog(g(), true).x0(R.string.humidity_4_h7141_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(this.f78260u).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(ComponentBindTemperature componentBindTemperature) {
        View view = componentBindTemperature.f78250k;
        if (view != null) {
            Ext4ViewKt.gone(view);
        }
        View view2 = componentBindTemperature.f78249j;
        if (view2 != null) {
            Ext4ViewKt.visible(view2);
        }
    }

    private final void x() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect));
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        SpanTextView spanTextView = this.f78251l;
        if (spanTextView != null) {
            spanTextView.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.c
                @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
                public final void OnClickListener(int i2) {
                    ComponentBindTemperature.y(this.f78325a, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(ComponentBindTemperature componentBindTemperature, int i2) {
        componentBindTemperature.H();
    }

    private final void z() {
        o(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentBindTemperature.A(this.f78326c);
            }
        });
        ImageView imageView = this.f78253n;
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentBindTemperature.B(this.f78327c);
                }
            }, 1, null);
        }
    }

    public final void D(boolean z2) {
        if (z2) {
            this.f78256q = false;
            View viewE = e();
            if (viewE != null) {
                viewE.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ComponentBindTemperature.E(view);
                    }
                });
            }
            View view = this.f78252m;
            if (view != null) {
                view.setTag("clickEnable");
            }
            Ext4ViewKt.setAlphaClickByTag$default(e(), false, 0.0f, 4, null);
        }
    }

    public final void F(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.f78260u = str;
    }

    public final void G(@NotNull ThermometerCallback thermometerCallback) {
        Intrinsics.checkNotNullParameter(thermometerCallback, "thermometerCallback");
        this.f78254o = thermometerCallback;
    }

    public final void I(@Nullable ResponseSupportDevice.Device device, @NotNull ThermometerInfo info) {
        Handler handler;
        Intrinsics.checkNotNullParameter(info, "info");
        this.f78255p = device;
        this.f78258s = info;
        if (device == null) {
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setAlpha(0.3f);
            }
            TextView textView = this.f78246g;
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            TextView textView2 = this.f78246g;
            if (textView2 != null) {
                textView2.setText(g().getString(R.string.humidity_4_h7141_bind_thermometer));
            }
            ImageView imageView2 = this.f78247h;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            }
            View view = this.f78248i;
            if (view != null) {
                Ext4ViewKt.gone(view);
            }
            View view2 = this.f78252m;
            if (view2 != null) {
                Ext4ViewKt.gone(view2);
            }
            View view3 = this.f78250k;
            if (view3 != null && (handler = view3.getHandler()) != null) {
                handler.removeCallbacks(this.f78259t);
            }
            this.f78257r = false;
            return;
        }
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            imageView3.setAlpha(1.0f);
        }
        TextView textView3 = this.f78246g;
        if (textView3 != null) {
            textView3.setText(device.getDeviceName());
        }
        if (info.o()) {
            TextView textView4 = this.f78246g;
            if (textView4 != null) {
                textView4.setAlpha(1.0f);
            }
            ImageView imageView4 = this.f78247h;
            if (imageView4 != null) {
                imageView4.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_link));
            }
        } else {
            TextView textView5 = this.f78246g;
            if (textView5 != null) {
                textView5.setAlpha(0.3f);
            }
            ImageView imageView5 = this.f78247h;
            if (imageView5 != null) {
                imageView5.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            }
        }
        View view4 = this.f78248i;
        if (view4 != null) {
            Ext4ViewKt.visibleByBoolean(view4, !info.o());
        }
        if (!info.o() && !this.f78257r) {
            this.f78257r = true;
            View view5 = this.f78250k;
            if (view5 != null) {
                Ext4ViewKt.visible(view5);
            }
            View view6 = this.f78249j;
            if (view6 != null) {
                Ext4ViewKt.gone(view6);
            }
            View view7 = this.f78250k;
            if (view7 != null) {
                view7.postDelayed(this.f78259t, 90000L);
            }
        }
        View view8 = this.f78252m;
        if (view8 != null) {
            Ext4ViewKt.visibleByBoolean(view8, info.o());
        }
        ImageView imageView6 = this.f78253n;
        if (imageView6 != null) {
            imageView6.setSelected(info.p());
        }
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
        C();
        z();
        x();
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void k(boolean z2, float f) {
        if (this.f78256q) {
            super.k(z2, f);
        }
    }
}