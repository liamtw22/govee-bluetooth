package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.util.TimeUtils;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import com.govee.base_h71xx.sku_base.adjust.component.bean.DelayOffInfo;
import com.govee.base_h71xx.utils.TimerCountDownUtils;
import com.govee.ui.R;
import com.govee.ui.dialog.TimeDialogV10;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentDelayOff extends AbsComponentContainer {

    @NotNull
    private String f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TextView f78261g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private DelayOffInfo f78262h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private TimerCountDownUtils f78263i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> f78264j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentDelayOff(@NotNull Context context, @NotNull String sku, @Nullable View view) {
        super(context, view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sku, "sku");
        this.f = sku;
        this.f78262h = new DelayOffInfo(0, 0, 0, 7, null);
    }

    private final void A() {
        String string = ResUtil.getString(R.string.heater_4_h7130_delay_off);
        String string2 = ResUtil.getString(R.string.time_select_dialog_close_hint);
        String string3 = ResUtil.getString(R.string.done);
        int leaveSecond = this.f78262h.getLeaveSecond() / 3600;
        int leaveSecond2 = (this.f78262h.getLeaveSecond() / 60) % 60;
        final boolean z2 = (leaveSecond == 0 && leaveSecond2 == 0) ? false : true;
        AnalyticsRecorder.getInstance().g(this.f, ParamFixedValue.If);
        TimeDialogV10.showTimeDialogV10(g(), leaveSecond, leaveSecond2, string, string2, false, string3, new TimeDialogV10.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.f
            @Override // com.govee.ui.dialog.TimeDialogV10.DoneListener
            public final void onDone(int i2, int i3) {
                ComponentDelayOff.B(z2, this, i2, i3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(boolean z2, ComponentDelayOff componentDelayOff, int i2, int i3) {
        boolean z5 = (i2 == 0 && i3 == 0) ? false : true;
        if (z5 != z2) {
            AnalyticsRecorder.getInstance().g(componentDelayOff.f, z5 ? ParamFixedValue.is : ParamFixedValue.js);
        }
        Function2<? super Integer, ? super Integer, Unit> function2 = componentDelayOff.f78264j;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
        }
        TimeDialogV10.hideDialog("");
    }

    private final void C(int i2) {
        if (this.f78263i == null) {
            this.f78263i = new TimerCountDownUtils();
        }
        TimerCountDownUtils timerCountDownUtils = this.f78263i;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
        TimerCountDownUtils timerCountDownUtils2 = this.f78263i;
        if (timerCountDownUtils2 != null) {
            TimerCountDownUtils.runTimerMinUnit$default(timerCountDownUtils2, i2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentDelayOff.D(this.f78330c);
                }
            }, new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentDelayOff.E(this.f78331c, ((Long) obj).longValue());
                }
            }, false, 18, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(ComponentDelayOff componentDelayOff) {
        TextView textView = componentDelayOff.f78261g;
        if (textView != null) {
            Ext4ViewKt.gone(textView);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(ComponentDelayOff componentDelayOff, long j2) {
        TimerCountDownUtils.Timer timerA = TimerCountDownUtils.f79264c.a(j2);
        if (timerA.d() == 0 && timerA.e() == 0) {
            return Unit.f141676a;
        }
        componentDelayOff.f78262h.setLeaveSecond((timerA.d() * 3600) + (timerA.e() * 60));
        componentDelayOff.G(timerA.d(), timerA.e());
        return Unit.f141676a;
    }

    private final void G(int i2, int i3) {
        TextView textView = this.f78261g;
        if (textView != null) {
            Ext4ViewKt.visible(textView);
        }
        String stringFormat = ResUtil.getStringFormat(R.string.b2light_delay_close_count_down_3, TimeUtils.getFormatTime((i2 * 60) + i3));
        TextView textView2 = this.f78261g;
        if (textView2 != null) {
            textView2.setText(stringFormat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(ComponentDelayOff componentDelayOff) {
        componentDelayOff.A();
        return Unit.f141676a;
    }

    public final void F(@NotNull DelayOffInfo delayOffInfo) {
        Intrinsics.checkNotNullParameter(delayOffInfo, "delayOffInfo");
        this.f78262h = delayOffInfo;
        if (delayOffInfo.isOpen() == 1 && delayOffInfo.getLeaveSecond() > 0) {
            int leaveSecond = delayOffInfo.getLeaveSecond() / 60;
            if (delayOffInfo.getLeaveSecond() % 60 > 0) {
                leaveSecond++;
            }
            C(leaveSecond);
            return;
        }
        TextView textView = this.f78261g;
        if (textView != null) {
            Ext4ViewKt.gone(textView);
        }
        TimerCountDownUtils timerCountDownUtils = this.f78263i;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public int f() {
        return com.govee.base_h71xx.R.id.container_delay_off;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public boolean i() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void j() {
        View viewE = e();
        this.f78261g = viewE != null ? (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_delay_off_hint) : null;
        o(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentDelayOff.x(this.f78332c);
            }
        });
    }

    public final void v() {
        TimerCountDownUtils timerCountDownUtils = this.f78263i;
        if (timerCountDownUtils != null) {
            timerCountDownUtils.a();
        }
    }

    @NotNull
    public final String w() {
        return this.f;
    }

    public final void y(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final void z(@NotNull Function2<? super Integer, ? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78264j = callback;
    }
}