package com.govee.base_h71xx.sensorGms.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutHeaderStatusBinding;
import com.govee.base_h71xx.sensorGms.SensorCons;
import com.govee.base_h71xx.sensorGms.SensorSkuSubVM;
import com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.utils.TherCalcuUtils;
import com.liveeventbus.LiveEventBus;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class HeaderSensorInfoUI extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    private H71xxLayoutHeaderStatusBinding f77875c;

    /* renamed from: d, reason: collision with root package name */
    private SensorSkuSubVM<?> f77876d;

    @NotNull
    private String f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function0<Boolean> f77877g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeaderSensorInfoUI(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(HeaderSensorInfoUI headerSensorInfoUI, BindStatus bindStatus) {
        headerSensorInfoUI.i();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(HeaderSensorInfoUI headerSensorInfoUI, Boolean bool) {
        headerSensorInfoUI.i();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(HeaderSensorInfoUI headerSensorInfoUI, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        headerSensorInfoUI.j(bool.booleanValue());
    }

    private final void h() {
        if (isInEditMode()) {
            View.inflate(getContext(), R.layout.h71xx_layout_header_status, this);
        }
        this.f77875c = (H71xxLayoutHeaderStatusBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.h71xx_layout_header_status, this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        SensorSkuSubVM<?> sensorSkuSubVM = this.f77876d;
        SensorSkuSubVM<?> sensorSkuSubVM2 = null;
        if (sensorSkuSubVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
            sensorSkuSubVM = null;
        }
        AbsSensorInfo absSensorInfoL0 = sensorSkuSubVM.l0();
        H71xxLayoutHeaderStatusBinding h71xxLayoutHeaderStatusBinding = this.f77875c;
        if (h71xxLayoutHeaderStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
            h71xxLayoutHeaderStatusBinding = null;
        }
        int iD = absSensorInfoL0.a() ? absSensorInfoL0.d() : absSensorInfoL0.c();
        Function0<Boolean> function0 = this.f77877g;
        j(function0 != null ? function0.invoke().booleanValue() : false);
        if (iD == 16777215 || !absSensorInfoL0.e()) {
            h71xxLayoutHeaderStatusBinding.f77278z.setText("- -");
            h71xxLayoutHeaderStatusBinding.B.setText("- -");
            h71xxLayoutHeaderStatusBinding.A.setText("- -");
            h71xxLayoutHeaderStatusBinding.H.setText("- -");
            Group groupThUpdate = h71xxLayoutHeaderStatusBinding.f77271d;
            Intrinsics.checkNotNullExpressionValue(groupThUpdate, "groupThUpdate");
            Ext4ViewKt.gone(groupThUpdate);
            return;
        }
        Group groupThUpdate2 = h71xxLayoutHeaderStatusBinding.f77271d;
        Intrinsics.checkNotNullExpressionValue(groupThUpdate2, "groupThUpdate");
        Ext4ViewKt.visible(groupThUpdate2);
        SensorSkuSubVM<?> sensorSkuSubVM3 = this.f77876d;
        if (sensorSkuSubVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
            sensorSkuSubVM3 = null;
        }
        TherCalcuUtils therCalcuUtilsN0 = sensorSkuSubVM3.n0();
        h71xxLayoutHeaderStatusBinding.f77278z.setText(therCalcuUtilsN0.g() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        TextView textView = h71xxLayoutHeaderStatusBinding.B;
        SensorSkuSubVM<?> sensorSkuSubVM4 = this.f77876d;
        if (sensorSkuSubVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
            sensorSkuSubVM4 = null;
        }
        textView.setText(sensorSkuSubVM4.getMLocalTempUnit() ? therCalcuUtilsN0.e() : therCalcuUtilsN0.c());
        TextView textView2 = h71xxLayoutHeaderStatusBinding.A;
        SensorSkuSubVM<?> sensorSkuSubVM5 = this.f77876d;
        if (sensorSkuSubVM5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
        } else {
            sensorSkuSubVM2 = sensorSkuSubVM5;
        }
        textView2.setText(sensorSkuSubVM2.getMLocalTempUnit() ? therCalcuUtilsN0.k() : therCalcuUtilsN0.j());
        h71xxLayoutHeaderStatusBinding.H.setText(therCalcuUtilsN0.q());
        h71xxLayoutHeaderStatusBinding.G.setText(TimeFormatM.getInstance().r(System.currentTimeMillis() - (absSensorInfoL0.b() * 60000)));
    }

    private final void j(boolean z2) {
        H71xxLayoutHeaderStatusBinding h71xxLayoutHeaderStatusBinding = this.f77875c;
        if (h71xxLayoutHeaderStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
            h71xxLayoutHeaderStatusBinding = null;
        }
        Group groupVpds = h71xxLayoutHeaderStatusBinding.f77272g;
        Intrinsics.checkNotNullExpressionValue(groupVpds, "groupVpds");
        Ext4ViewKt.visibleByBoolean(groupVpds, z2);
    }

    public final void d(@NotNull FragmentActivity activity, @NotNull String sku, @NotNull SensorSkuSubVM<?> sensorSkuSubVM, @NotNull Function0<Boolean> vpdSwitch) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(sensorSkuSubVM, "sensorSkuSubVM");
        Intrinsics.checkNotNullParameter(vpdSwitch, "vpdSwitch");
        this.f77876d = sensorSkuSubVM;
        this.f = sku;
        this.f77877g = vpdSwitch;
        sensorSkuSubVM.f0().observe(activity, new HeaderSensorInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeaderSensorInfoUI.e(this.f77898c, (BindStatus) obj);
            }
        }));
        sensorSkuSubVM.m0().observe(activity, new HeaderSensorInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeaderSensorInfoUI.f(this.f77900c, (Boolean) obj);
            }
        }));
        sensorSkuSubVM.k0().observe(activity, new HeaderSensorInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.HeaderSensorInfoUI$initSensorSkuSubVM$3
            public final void a(AbsSensorInfo absSensorInfo) {
                this.f77878c.i();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((AbsSensorInfo) obj);
                return Unit.f141676a;
            }
        }));
        LiveEventBus.get(SensorCons.f).m(activity, new Observer() { // from class: com.govee.base_h71xx.sensorGms.view.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HeaderSensorInfoUI.g(this.f77902c, (Boolean) obj);
            }
        });
    }

    public final void setTemHumVisible(boolean z2) {
        H71xxLayoutHeaderStatusBinding h71xxLayoutHeaderStatusBinding = this.f77875c;
        H71xxLayoutHeaderStatusBinding h71xxLayoutHeaderStatusBinding2 = null;
        if (h71xxLayoutHeaderStatusBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
            h71xxLayoutHeaderStatusBinding = null;
        }
        Group groupThermometer = h71xxLayoutHeaderStatusBinding.f;
        Intrinsics.checkNotNullExpressionValue(groupThermometer, "groupThermometer");
        Ext4ViewKt.visibleByBoolean(groupThermometer, z2);
        H71xxLayoutHeaderStatusBinding h71xxLayoutHeaderStatusBinding3 = this.f77875c;
        if (h71xxLayoutHeaderStatusBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
        } else {
            h71xxLayoutHeaderStatusBinding2 = h71xxLayoutHeaderStatusBinding3;
        }
        Group groupHum = h71xxLayoutHeaderStatusBinding2.f77270c;
        Intrinsics.checkNotNullExpressionValue(groupHum, "groupHum");
        Ext4ViewKt.visibleByBoolean(groupHum, z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeaderSensorInfoUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HeaderSensorInfoUI(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HeaderSensorInfoUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "";
        h();
    }
}