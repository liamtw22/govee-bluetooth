package com.govee.base_h71xx.light71xx.effect;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.utils.ColorUtils;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.data.SkuCons;
import com.govee.eco.executeAction.data.BlueMsg;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class RhythmNightSwitchUI extends AbsRhyCommonSwitchUI {

    @NotNull
    private final Lazy P;

    @NotNull
    private final Lazy Q;

    @NotNull
    private final Lazy R;

    @Nullable
    private Function0<Unit> S;

    @Nullable
    private Function1<? super Boolean, Unit> T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RhythmNightSwitchUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @NotNull AbsRhythmUI.OnSelectChangeListener onSelectChangeListener) {
        super(ac, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(onSelectChangeListener, "onSelectChangeListener");
        this.P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RhythmNightSwitchUI.Z(this.f77555c);
            }
        });
        this.Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RhythmNightSwitchUI.W(this.f77556c);
            }
        });
        this.R = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RhythmNightSwitchUI.V(this.f77557c);
            }
        });
        this.tvLabel.setText(U() ? ResUtil.getText(R.string.text_4_wh_stove_model) : ResUtil.getText(R.string.b2light_scenes_night_light));
        this.ivIcon.setImageDrawable(ResUtil.getDrawable(U() ? R.mipmap.h7134_control_icon_mini_bilu : R.mipmap.new_control_icon_mini_yedeng_h7132));
        this.contentFrame.addView(View.inflate(ac, com.govee.base_h71xx.R.layout.h71xx_layout_rhythm_night_switch, null));
        v(false);
        Ext4ViewKt.clickWithTrigger$default(P(), 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RhythmNightSwitchUI.O(this.f77558c, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(RhythmNightSwitchUI rhythmNightSwitchUI, View view) {
        Function0<Unit> function0 = rhythmNightSwitchUI.S;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f141676a;
    }

    private final View P() {
        return (View) this.R.getValue();
    }

    private final ImageView Q() {
        return (ImageView) this.Q.getValue();
    }

    private final TextView T() {
        return (TextView) this.P.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View V(RhythmNightSwitchUI rhythmNightSwitchUI) {
        return rhythmNightSwitchUI.f136507d.findViewById(com.govee.base_h71xx.R.id.itemClick);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView W(RhythmNightSwitchUI rhythmNightSwitchUI) {
        return (ImageView) rhythmNightSwitchUI.f136507d.findViewById(com.govee.base_h71xx.R.id.ivColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Z(RhythmNightSwitchUI rhythmNightSwitchUI) {
        return (TextView) rhythmNightSwitchUI.f136507d.findViewById(com.govee.base_h71xx.R.id.tvUnSettingNlDetail);
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    public int B() {
        return U() ? 38 : 11;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    @NotNull
    public String C() {
        return BlueMsg.TYPE_NIGHT_LIGHT;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int D(@org.jetbrains.annotations.NotNull com.govee.base2light.rhythm.RhyRule r3) {
        /*
            r2 = this;
            java.lang.String r0 = "rhyRule"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r2.U()
            if (r0 == 0) goto L18
            r0 = 11
            boolean r1 = r3.containsEmptyJsonRule(r0)
            boolean r1 = com.ihoment.base2app.ext.ExtKt.isTrue(r1)
            if (r1 == 0) goto L18
            goto L1c
        L18:
            int r0 = r2.B()
        L1c:
            int r3 = r3.getCommonSwitchValue(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.light71xx.effect.RhythmNightSwitchUI.D(com.govee.base2light.rhythm.RhyRule):int");
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    @NotNull
    protected AbsController E() {
        return new BrightnessOnOffController(new BrightnessOnOff(this.N, 0, false, 2, null));
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    @NotNull
    protected AbsCmd G() {
        return new CmdMultiSync(new BrightnessOnOffController(new BrightnessOnOff(this.N, 0, false, 2, null)));
    }

    @Nullable
    public final Function0<Unit> R() {
        return this.S;
    }

    @Nullable
    public final Function1<Boolean, Unit> S() {
        return this.T;
    }

    public final boolean U() {
        return Intrinsics.areEqual(this.f66656z.getSku(), SkuCons.f);
    }

    public final void X(@Nullable Function0<Unit> function0) {
        this.S = function0;
    }

    public final void Y(@Nullable Function1<? super Boolean, Unit> function1) {
        this.T = function1;
    }

    public final void a0(@NotNull RhyRule item) {
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = new StringBuilder();
        if (item.containsBrightnessRule()) {
            sb.append(ResUtil.getString(R.string.app_rhythm_brightness_hint));
            sb.append(item.getBrightnessValue() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        }
        if (item.containsDiyRule()) {
            if (sb.length() > 0) {
                sb.append(" / ");
            }
            sb.append("diy");
        }
        if (item.containsScenesRule()) {
            if (sb.length() > 0) {
                sb.append(" / ");
            }
            sb.append(item.getScenesRes());
        }
        if (item.containsColorRule()) {
            if (sb.length() > 0) {
                sb.append(" / ");
            }
            sb.append(ResUtil.getString(R.string.color_fuc_label) + ": ");
            int colorValue = item.getColorValue();
            Drawable drawable = ResUtil.getDrawable(ColorUtils.f35500a.y(colorValue) ? R.drawable.component_color_round_12 : R.drawable.component_color_round_13);
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setColor(colorValue);
            }
            Q().setImageDrawable(drawable);
            Q().setVisibility(0);
        } else {
            Q().setVisibility(8);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TextView textViewT = T();
        if (string.length() == 0) {
            string = U() ? ResUtil.getString(R.string.wh_stove_label_setting_detail) : ResUtil.getString(R.string.nl_label_setting_detail);
        }
        textViewT.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI, com.govee.base2light.rhythm.ui.AbsRhythmUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(@org.jetbrains.annotations.Nullable com.govee.base2light.rhythm.RhyRule r3) {
        /*
            r2 = this;
            boolean r0 = r2.U()
            if (r0 == 0) goto L1b
            r0 = 11
            if (r3 == 0) goto L13
            boolean r1 = r3.containsEmptyJsonRule(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L14
        L13:
            r1 = 0
        L14:
            boolean r1 = com.ihoment.base2app.ext.ExtKt.isTrue(r1)
            if (r1 == 0) goto L1b
            goto L1f
        L1b:
            int r0 = r2.B()
        L1f:
            if (r3 == 0) goto L33
            boolean r0 = r3.containsEmptyJsonRule(r0)
            if (r0 == 0) goto L33
            r0 = 1
            r2.v(r0)
            int r3 = r2.D(r3)
            r2.J(r3)
            return
        L33:
            int r3 = r2.N
            r2.J(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.light71xx.effect.RhythmNightSwitchUI.l(com.govee.base2light.rhythm.RhyRule):void");
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void v(boolean z2) {
        super.v(z2);
        Function1<? super Boolean, Unit> function1 = this.T;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z2));
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI, com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void w() {
        super.w();
        int i2 = 8;
        P().setVisibility((s() && this.N == 1) ? 0 : 8);
        FrameLayout frameLayout = this.contentFrame;
        if (s() && this.N == 1) {
            i2 = 0;
        }
        frameLayout.setVisibility(i2);
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhyCommonSwitchUI
    @NotNull
    public Boolean y() {
        return Boolean.TRUE;
    }
}