package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.databinding.H71xxLayoutTimersetHeaderBinding;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.ui.R;
import com.govee.ui.dialog.TimeDialogV2;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerSetHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerSetHeader.kt\ncom/govee/base_h71xx/base/view/TimerSetHeader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1869#2,2:173\n*S KotlinDebug\n*F\n+ 1 TimerSetHeader.kt\ncom/govee/base_h71xx/base/view/TimerSetHeader\n*L\n98#1:173,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerSetHeader extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutTimersetHeaderBinding f76775c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private List<TextView> f76776d;

    @Nullable
    private TimerInfoV2 f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ICallBack f76777g;

    public interface ICallBack {
        void timerSwitch(boolean z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerSetHeader(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void g() {
        H71xxLayoutTimersetHeaderBinding mDatabind = getMDatabind();
        this.f76776d.clear();
        this.f76776d = CollectionsKt.mutableListOf(mDatabind.L, mDatabind.Q, mDatabind.R, mDatabind.P, mDatabind.H, mDatabind.M, mDatabind.N);
        Ext4ViewKt.setViewsClick(new View[]{getMDatabind().f77338z, getMDatabind().A}, new View.OnClickListener() { // from class: com.govee.base_h71xx.base.view.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetHeader.i(this.f76792c, view);
            }
        });
        Ext4ViewKt.setViewsClick(new View[]{getMDatabind().B, getMDatabind().G}, new View.OnClickListener() { // from class: com.govee.base_h71xx.base.view.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetHeader.j(this.f76795c, view);
            }
        });
        LinearLayout timerShowingContainer = getMDatabind().f77335w;
        Intrinsics.checkNotNullExpressionValue(timerShowingContainer, "timerShowingContainer");
        Ext4ViewKt.clickDelay$default(timerShowingContainer, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.e2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetHeader.k(this.f76799c);
            }
        }, 1, null);
        Iterator<T> it2 = this.f76776d.iterator();
        while (it2.hasNext()) {
            ((TextView) it2.next()).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.view.f2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimerSetHeader.h(this.f76803c, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(TimerSetHeader timerSetHeader, View view) {
        if (timerSetHeader.f != null) {
            view.setSelected(!view.isSelected());
            timerSetHeader.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(TimerSetHeader timerSetHeader, View view) {
        TimerInfoV2 timerInfoV2 = timerSetHeader.f;
        if (timerInfoV2 != null) {
            timerInfoV2.setOpen(true);
            timerInfoV2.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), false, 16, null));
            timerSetHeader.p(timerInfoV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(TimerSetHeader timerSetHeader, View view) {
        TimerInfoV2 timerInfoV2 = timerSetHeader.f;
        if (timerInfoV2 != null) {
            timerInfoV2.setOpen(false);
            timerInfoV2.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), false, 16, null));
            timerSetHeader.p(timerInfoV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(final TimerSetHeader timerSetHeader) {
        final TimerInfoV2 timerInfoV2 = timerSetHeader.f;
        if (timerInfoV2 != null) {
            TimeDialogV2.showTimeDialogV2(timerSetHeader.getContext(), timerInfoV2.getHour(), timerInfoV2.getMin(), ResUtil.getString(R.string.heater_4_h7130_timer), new TimeDialogV2.DoneListener() { // from class: com.govee.base_h71xx.base.view.g2
                @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
                public final void onDone(int i2, int i3) {
                    TimerSetHeader.l(timerInfoV2, timerSetHeader, i2, i3);
                }
            });
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(TimerInfoV2 timerInfoV2, TimerSetHeader timerSetHeader, int i2, int i3) {
        timerInfoV2.setHour(i2);
        timerInfoV2.setMin(i3);
        timerSetHeader.getMDatabind().f77334v.setText(timerInfoV2.getDisplayTimeStr());
    }

    private final void m() {
        setMDatabind((H71xxLayoutTimersetHeaderBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), com.govee.base_h71xx.R.layout.h71xx_layout_timerset_header, this, true));
    }

    private final void n() {
        int[] iArr = new int[7];
        for (int i2 = 0; i2 < 7; i2++) {
            iArr[i2] = this.f76776d.get(i2).isSelected() ? 1 : 0;
        }
        TimerInfoV2 timerInfoV2 = this.f;
        if (timerInfoV2 != null) {
            timerInfoV2.setRepeat(NumUtil.getRepeat(iArr));
        }
    }

    private final void o() {
        TimerInfoV2 timerInfoV2 = this.f;
        if (timerInfoV2 != null) {
            boolean[] repeatResult = NumUtil.getRepeatResult(timerInfoV2.getRepeat());
            int length = repeatResult.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f76776d.get(i2).setSelected(repeatResult[i2]);
            }
        }
    }

    private final void p(TimerInfoV2 timerInfoV2) {
        H71xxLayoutTimersetHeaderBinding mDatabind = getMDatabind();
        if (timerInfoV2.getOpen()) {
            mDatabind.f77338z.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_icon_choose_type_choose));
            mDatabind.B.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_icon_choose_type_unchoose));
            ICallBack iCallBack = this.f76777g;
            if (iCallBack != null) {
                iCallBack.timerSwitch(true);
                return;
            }
            return;
        }
        mDatabind.B.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_icon_choose_type_choose));
        mDatabind.f77338z.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_icon_choose_type_unchoose));
        ICallBack iCallBack2 = this.f76777g;
        if (iCallBack2 != null) {
            iCallBack2.timerSwitch(false);
        }
    }

    public final void f(@Nullable TimerInfoV2 timerInfoV2, @NotNull ICallBack iCallBack) {
        Intrinsics.checkNotNullParameter(iCallBack, "iCallBack");
        g();
        this.f = timerInfoV2;
        this.f76777g = iCallBack;
        if (timerInfoV2 != null) {
            p(timerInfoV2);
            getMDatabind().f77334v.setText(timerInfoV2.getDisplayTimeStr());
            o();
        }
    }

    @NotNull
    public final H71xxLayoutTimersetHeaderBinding getMDatabind() {
        H71xxLayoutTimersetHeaderBinding h71xxLayoutTimersetHeaderBinding = this.f76775c;
        if (h71xxLayoutTimersetHeaderBinding != null) {
            return h71xxLayoutTimersetHeaderBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
        return null;
    }

    public final void setMDatabind(@NotNull H71xxLayoutTimersetHeaderBinding h71xxLayoutTimersetHeaderBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutTimersetHeaderBinding, "<set-?>");
        this.f76775c = h71xxLayoutTimersetHeaderBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerSetHeader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TimerSetHeader(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimerSetHeader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76776d = new ArrayList();
        if (isInEditMode()) {
            View.inflate(context, com.govee.base_h71xx.R.layout.h71xx_layout_timerset_header, this);
        } else {
            m();
        }
    }
}