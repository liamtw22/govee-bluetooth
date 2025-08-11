package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.AbsComponentSwitch;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentLightIndicator extends AbsComponentSwitch {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private Context f78267g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f78268h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private View f78269i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private TextView f78270j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private TextView f78271k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private ImageView f78272l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentLightIndicator(@NotNull Context context, @Nullable View view) {
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78267g = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(ComponentLightIndicator componentLightIndicator) {
        Function0<Unit> function0 = componentLightIndicator.f78268h;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    @SuppressLint({"SetTextI18n"})
    public final void A(@NotNull NotDisturbInfo notDisturbInfo) {
        Intrinsics.checkNotNullParameter(notDisturbInfo, "notDisturbInfo");
        if (!notDisturbInfo.isEnable()) {
            TextView textView = this.f78270j;
            if (textView != null) {
                textView.setText("");
            }
            View view = this.f78269i;
            if (view != null) {
                Ext4ViewKt.gone(view);
                return;
            }
            return;
        }
        View view2 = this.f78269i;
        if (view2 != null) {
            Ext4ViewKt.visible(view2);
        }
        if (notDisturbInfo.isForever()) {
            TextView textView2 = this.f78270j;
            if (textView2 != null) {
                textView2.setText(this.f78267g.getString(R.string.air_clear_4_h7122_forever_open_hint));
                return;
            }
            return;
        }
        String strW = TimeFormatM.getInstance().w(notDisturbInfo.getStartHour(), notDisturbInfo.getStartMin());
        String strW2 = TimeFormatM.getInstance().w(notDisturbInfo.getEndHour(), notDisturbInfo.getEndMin());
        TextView textView3 = this.f78270j;
        if (textView3 != null) {
            textView3.setText(strW + " - " + strW2);
        }
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int f() {
        return com.govee.base_h71xx.R.id.container_light_indicator;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public int i() {
        return com.govee.base_h71xx.R.id.iv_light_indicator_switch;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentSwitch
    public void l() {
        super.l();
        View viewD = d();
        if (viewD != null) {
            this.f78270j = (TextView) viewD.findViewById(com.govee.base_h71xx.R.id.tv_light_indicator_value);
            this.f78271k = (TextView) viewD.findViewById(com.govee.base_h71xx.R.id.tv_light_indicator_title);
            this.f78272l = (ImageView) viewD.findViewById(com.govee.base_h71xx.R.id.iv_light_indicator_icon);
            View viewFindViewById = viewD.findViewById(com.govee.base_h71xx.R.id.container_light_indicator_arrow);
            this.f78269i = viewFindViewById;
            if (viewFindViewById != null) {
                Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentLightIndicator.w(this.f78333c);
                    }
                }, 1, null);
            }
        }
    }

    @NotNull
    public final Context v() {
        return this.f78267g;
    }

    public final void x(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f78268h = listener;
    }

    public final void y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.f78267g = context;
    }

    public final void z(@NotNull String title, @DrawableRes int i2) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.f78271k;
        if (textView != null) {
            textView.setText(title);
        }
        ResUtil.setImageResource(this.f78272l, i2);
    }
}