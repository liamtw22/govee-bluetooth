package com.govee.base_h71xx.sensorGms.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutHeaderHumidifierBinding;
import com.govee.base_h71xx.sensorGms.SensorCons;
import com.govee.base_h71xx.sensorGms.SensorSkuSubVM;
import com.govee.base_h71xx.sensorGms.bean.AbsSensorInfo;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.utils.TherCalcuUtils;
import com.ihoment.base2app.infra.SafeLog;
import com.liveeventbus.LiveEventBus;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class HumidifierHeaderInfoUI extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private H71xxLayoutHeaderHumidifierBinding f77880c;

    /* renamed from: d, reason: collision with root package name */
    private SensorSkuSubVM<?> f77881d;

    @NotNull
    private String f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function0<Boolean> f77882g;

    /* renamed from: p, reason: collision with root package name */
    private final String f77883p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HumidifierHeaderInfoUI(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(HumidifierHeaderInfoUI humidifierHeaderInfoUI, BindStatus bindStatus) {
        humidifierHeaderInfoUI.h();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(HumidifierHeaderInfoUI humidifierHeaderInfoUI, Boolean bool) {
        humidifierHeaderInfoUI.h();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(HumidifierHeaderInfoUI humidifierHeaderInfoUI, Boolean bool) {
        Group groupVpds = humidifierHeaderInfoUI.f77880c.f77262d;
        Intrinsics.checkNotNullExpressionValue(groupVpds, "groupVpds");
        Intrinsics.checkNotNull(bool);
        Ext4ViewKt.visibleByBoolean(groupVpds, bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        SensorSkuSubVM<?> sensorSkuSubVM = this.f77881d;
        SensorSkuSubVM<?> sensorSkuSubVM2 = null;
        if (sensorSkuSubVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
            sensorSkuSubVM = null;
        }
        AbsSensorInfo absSensorInfoL0 = sensorSkuSubVM.l0();
        H71xxLayoutHeaderHumidifierBinding h71xxLayoutHeaderHumidifierBinding = this.f77880c;
        int iD = absSensorInfoL0.a() ? absSensorInfoL0.d() : absSensorInfoL0.c();
        Group groupVpds = h71xxLayoutHeaderHumidifierBinding.f77262d;
        Intrinsics.checkNotNullExpressionValue(groupVpds, "groupVpds");
        Function0<Boolean> function0 = this.f77882g;
        Ext4ViewKt.visibleByBoolean(groupVpds, function0 != null ? function0.invoke().booleanValue() : false);
        if (iD == 16777215 && !absSensorInfoL0.e()) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f77883p;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            companion.i(TAG, "----------sensor info not valid");
            h71xxLayoutHeaderHumidifierBinding.f77265v.setText("- -");
            h71xxLayoutHeaderHumidifierBinding.f77267x.setText("- -");
            Group groupThUpdate = h71xxLayoutHeaderHumidifierBinding.f77261c;
            Intrinsics.checkNotNullExpressionValue(groupThUpdate, "groupThUpdate");
            Ext4ViewKt.gone(groupThUpdate);
            return;
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String TAG2 = this.f77883p;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        companion2.i(TAG2, "----------sensor info valid");
        Group groupThUpdate2 = h71xxLayoutHeaderHumidifierBinding.f77261c;
        Intrinsics.checkNotNullExpressionValue(groupThUpdate2, "groupThUpdate");
        Ext4ViewKt.visible(groupThUpdate2);
        SensorSkuSubVM<?> sensorSkuSubVM3 = this.f77881d;
        if (sensorSkuSubVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
            sensorSkuSubVM3 = null;
        }
        TherCalcuUtils therCalcuUtilsN0 = sensorSkuSubVM3.n0();
        TextView textView = h71xxLayoutHeaderHumidifierBinding.f77265v;
        SensorSkuSubVM<?> sensorSkuSubVM4 = this.f77881d;
        if (sensorSkuSubVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorSkuSubVM");
        } else {
            sensorSkuSubVM2 = sensorSkuSubVM4;
        }
        textView.setText(sensorSkuSubVM2.getMLocalTempUnit() ? therCalcuUtilsN0.k() : therCalcuUtilsN0.j());
        h71xxLayoutHeaderHumidifierBinding.f77267x.setText(therCalcuUtilsN0.q());
        h71xxLayoutHeaderHumidifierBinding.f77266w.setText(TimeFormatM.getInstance().r(System.currentTimeMillis() - (absSensorInfoL0.b() * 60000)));
    }

    public final void d(@NotNull FragmentActivity activity, @NotNull String sku, @NotNull SensorSkuSubVM<?> sensorSkuSubVM, @NotNull Function0<Boolean> vpdSwitch) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(sensorSkuSubVM, "sensorSkuSubVM");
        Intrinsics.checkNotNullParameter(vpdSwitch, "vpdSwitch");
        this.f77881d = sensorSkuSubVM;
        this.f = sku;
        this.f77882g = vpdSwitch;
        sensorSkuSubVM.f0().observe(activity, new HumidifierHeaderInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HumidifierHeaderInfoUI.e(this.f77904c, (BindStatus) obj);
            }
        }));
        sensorSkuSubVM.m0().observe(activity, new HumidifierHeaderInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HumidifierHeaderInfoUI.f(this.f77906c, (Boolean) obj);
            }
        }));
        sensorSkuSubVM.k0().observe(activity, new HumidifierHeaderInfoUI$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.HumidifierHeaderInfoUI$initSensorSkuSubVM$3
            public final void a(AbsSensorInfo absSensorInfo) {
                this.f77884c.h();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((AbsSensorInfo) obj);
                return Unit.f141676a;
            }
        }));
        LiveEventBus.get(SensorCons.f).m(activity, new Observer() { // from class: com.govee.base_h71xx.sensorGms.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HumidifierHeaderInfoUI.g(this.f77908c, (Boolean) obj);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HumidifierHeaderInfoUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ HumidifierHeaderInfoUI(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HumidifierHeaderInfoUI(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "";
        this.f77883p = HumidifierHeaderInfoUI.class.getSimpleName();
        this.f77880c = (H71xxLayoutHeaderHumidifierBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_header_humidifier, this, true);
    }
}