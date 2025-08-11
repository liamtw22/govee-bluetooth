package com.govee.base_h71xx.base.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.R;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.ui.dialog.TimeDialogV1;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightIndicator2Dialog extends Dialog {

    @Nullable
    private View A;

    @Nullable
    private View B;

    @Nullable
    private Function1<? super NotDisturbInfo, Unit> G;

    @Nullable
    private String H;

    @Nullable
    private Integer L;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private NotDisturbInfo f76376c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private ImageView f76377d;

    @Nullable
    private View f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ImageView f76378g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private View f76379p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private ImageView f76380v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private View f76381w;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private TextView f76382x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private ImageView f76383y;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private TextView f76384z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightIndicator2Dialog(@NotNull NotDisturbInfo notDisturbInfo, @NotNull Context context) {
        super(context, R.style.commonDialog);
        Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76376c = notDisturbInfo;
    }

    private final void i() {
        ImageView imageView = this.f76377d;
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.e0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LightIndicator2Dialog.m(this.f76431c);
                }
            }, 1, null);
        }
        View view = this.f;
        if (view != null) {
            Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LightIndicator2Dialog.n(this.f76433c);
                }
            }, 1, null);
        }
        View view2 = this.f76379p;
        if (view2 != null) {
            Ext4ViewKt.clickDelay$default(view2, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.g0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LightIndicator2Dialog.j(this.f76435c);
                }
            }, 1, null);
        }
        View view3 = this.f76381w;
        if (view3 != null) {
            Ext4ViewKt.clickDelay$default(view3, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.h0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LightIndicator2Dialog.k(this.f76437c);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(LightIndicator2Dialog lightIndicator2Dialog) {
        NotDisturbInfo notDisturbInfo = lightIndicator2Dialog.f76376c;
        Function1<? super NotDisturbInfo, Unit> function1 = lightIndicator2Dialog.G;
        if (function1 != null) {
            function1.invoke(NotDisturbInfo.copy$default(notDisturbInfo, false, false, 0, 0, 0, 0, 61, null));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(final LightIndicator2Dialog lightIndicator2Dialog) {
        final NotDisturbInfo notDisturbInfo = lightIndicator2Dialog.f76376c;
        TimeDialogV1.createDialog(lightIndicator2Dialog.getContext(), notDisturbInfo.getStartHour(), notDisturbInfo.getStartMin(), notDisturbInfo.getEndHour(), notDisturbInfo.getEndMin(), true, new TimeDialogV1.DoneListener() { // from class: com.govee.base_h71xx.base.dialog.j0
            @Override // com.govee.ui.dialog.TimeDialogV1.DoneListener
            public final void chooseTime(int i2, int i3, int i5, int i6) {
                LightIndicator2Dialog.l(this.f76441c, notDisturbInfo, i2, i3, i5, i6);
            }
        }).show();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(LightIndicator2Dialog lightIndicator2Dialog, NotDisturbInfo notDisturbInfo, int i2, int i3, int i5, int i6) {
        Function1<? super NotDisturbInfo, Unit> function1 = lightIndicator2Dialog.G;
        if (function1 != null) {
            NotDisturbInfo notDisturbInfoCopy$default = NotDisturbInfo.copy$default(notDisturbInfo, false, false, 0, 0, 0, 0, 63, null);
            notDisturbInfoCopy$default.setForever(false);
            notDisturbInfoCopy$default.setStartHour(i2);
            notDisturbInfoCopy$default.setStartMin(i3);
            notDisturbInfoCopy$default.setEndHour(i5);
            notDisturbInfoCopy$default.setEndMin(i6);
            function1.invoke(notDisturbInfoCopy$default);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(LightIndicator2Dialog lightIndicator2Dialog) {
        NotDisturbInfo notDisturbInfo = lightIndicator2Dialog.f76376c;
        Function1<? super NotDisturbInfo, Unit> function1 = lightIndicator2Dialog.G;
        if (function1 != null) {
            function1.invoke(NotDisturbInfo.copy$default(notDisturbInfo, !notDisturbInfo.isEnable(), false, 0, 0, 0, 0, 62, null));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(LightIndicator2Dialog lightIndicator2Dialog) {
        NotDisturbInfo notDisturbInfo = lightIndicator2Dialog.f76376c;
        Function1<? super NotDisturbInfo, Unit> function1 = lightIndicator2Dialog.G;
        if (function1 != null) {
            function1.invoke(NotDisturbInfo.copy$default(notDisturbInfo, false, true, 0, 0, 0, 0, 61, null));
        }
        return Unit.f141676a;
    }

    private final void o(View view) {
        if (view != null) {
            View viewFindViewById = view.findViewById(com.govee.base_h71xx.R.id.iv_dialog_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.i0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LightIndicator2Dialog.p(this.f76439c);
                }
            }, 1, null);
            this.f76377d = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.dialog_iv_not_disturb_switch);
            this.f = view.findViewById(com.govee.base_h71xx.R.id.dialog_container_not_disturb_checkbox_forever);
            this.f76378g = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.dialog_iv_not_disturb_checkbox_forever);
            this.f76379p = view.findViewById(com.govee.base_h71xx.R.id.dialog_container_not_disturb_checkbox_period);
            this.f76380v = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.dialog_iv_not_disturb_checkbox_period);
            this.f76381w = view.findViewById(com.govee.base_h71xx.R.id.dialog_container_not_disturb_period_choose);
            this.f76382x = (TextView) view.findViewById(com.govee.base_h71xx.R.id.dialog_tv_not_disturb_period_choose);
            this.A = view.findViewById(com.govee.base_h71xx.R.id.dialog_iv_not_disturb_line1);
            this.B = view.findViewById(com.govee.base_h71xx.R.id.dialog_iv_not_disturb_line2);
            this.f76383y = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.iv_not_disturb);
            TextView textView = (TextView) view.findViewById(com.govee.base_h71xx.R.id.tv_not_disturb_title);
            this.f76384z = textView;
            String str = this.H;
            if (str != null && textView != null) {
                textView.setText(str);
            }
            Integer num = this.L;
            if (num != null) {
                ResUtil.setImageResource(this.f76383y, num.intValue());
            }
            i();
            g(this.f76376c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(LightIndicator2Dialog lightIndicator2Dialog) {
        lightIndicator2Dialog.dismiss();
        return Unit.f141676a;
    }

    private final void t(boolean z2) {
        View view;
        if (z2) {
            ImageView imageView = this.f76378g;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_calibration_icon_choose));
            }
            ImageView imageView2 = this.f76380v;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_calibration_icon_unchoose));
            }
            View view2 = this.f76381w;
            if (view2 != null) {
                Ext4ViewKt.gone(view2);
                return;
            }
            return;
        }
        ImageView imageView3 = this.f76380v;
        if (imageView3 != null) {
            imageView3.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_calibration_icon_choose));
        }
        ImageView imageView4 = this.f76378g;
        if (imageView4 != null) {
            imageView4.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_calibration_icon_unchoose));
        }
        if (!this.f76376c.isEnable() || (view = this.f76381w) == null) {
            return;
        }
        Ext4ViewKt.visible(view);
    }

    private final void u(boolean z2) {
        if (z2) {
            ImageView imageView = this.f76377d;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_btn_switch_on));
            }
            View view = this.A;
            if (view != null) {
                Ext4ViewKt.visible(view);
            }
            View view2 = this.f;
            if (view2 != null) {
                Ext4ViewKt.visible(view2);
            }
            View view3 = this.f76379p;
            if (view3 != null) {
                Ext4ViewKt.visible(view3);
            }
            View view4 = this.B;
            if (view4 != null) {
                Ext4ViewKt.visible(view4);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f76377d;
        if (imageView2 != null) {
            imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_btn_switch_off));
        }
        View view5 = this.A;
        if (view5 != null) {
            Ext4ViewKt.gone(view5);
        }
        View view6 = this.f;
        if (view6 != null) {
            Ext4ViewKt.gone(view6);
        }
        View view7 = this.f76379p;
        if (view7 != null) {
            Ext4ViewKt.gone(view7);
        }
        View view8 = this.f76381w;
        if (view8 != null) {
            Ext4ViewKt.gone(view8);
        }
        View view9 = this.B;
        if (view9 != null) {
            Ext4ViewKt.gone(view9);
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void v(int i2, int i3, int i5, int i6) {
        String strW = TimeFormatM.getInstance().w(i2, i3);
        String strW2 = TimeFormatM.getInstance().w(i5, i6);
        TextView textView = this.f76382x;
        if (textView != null) {
            textView.setText(strW + " - " + strW2);
        }
    }

    public final void g(@NotNull NotDisturbInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.isForever()) {
            this.f76376c.setEnable(info.isEnable());
            this.f76376c.setForever(true);
        } else {
            this.f76376c = info;
        }
        NotDisturbInfo notDisturbInfo = this.f76376c;
        u(notDisturbInfo.isEnable());
        t(notDisturbInfo.isForever());
        v(notDisturbInfo.getStartHour(), notDisturbInfo.getStartMin(), notDisturbInfo.getEndHour(), notDisturbInfo.getEndMin());
    }

    @NotNull
    public final NotDisturbInfo h() {
        return this.f76376c;
    }

    @Override // android.app.Dialog
    @SuppressLint({"InflateParams"})
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.govee.base_h71xx.R.layout.h71xx_dialog_light_indicator2, (ViewGroup) null);
        setContentView(viewInflate);
        o(viewInflate);
    }

    public final void q(@NotNull Function1<? super NotDisturbInfo, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.G = listener;
    }

    public final void r(@NotNull NotDisturbInfo notDisturbInfo) {
        Intrinsics.checkNotNullParameter(notDisturbInfo, "<set-?>");
        this.f76376c = notDisturbInfo;
    }

    public final void s(@NotNull String title, int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.H = title;
        this.L = Integer.valueOf(i2);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = AppUtil.getScreenWidth();
            attributes.height = Ext4ViewKt.toScreenW(312);
            attributes.gravity = 80;
            attributes.dimAmount = 0.3f;
            window.setBackgroundDrawableResource(android.R.color.transparent);
            setCanceledOnTouchOutside(true);
        }
    }
}