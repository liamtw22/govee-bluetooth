package com.govee.base_h71xx.sensorGms.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import com.govee.base2home.main.about.SpanTextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.databinding.H71xxLayoutBindSensorBinding;
import com.govee.base_h71xx.temp71xx.model.BindStatus;
import com.govee.base_h71xx.temp71xx.viewModel.ThermBindHelper;
import com.govee.ui.R;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBindSensorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindSensorView.kt\ncom/govee/base_h71xx/sensorGms/view/BindSensorView\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,205:1\n70#2,4:206\n18#2,4:210\n18#2,4:214\n32#2,4:218\n*S KotlinDebug\n*F\n+ 1 BindSensorView.kt\ncom/govee/base_h71xx/sensorGms/view/BindSensorView\n*L\n139#1:206,4\n152#1:210,4\n158#1:214,4\n169#1:218,4\n*E\n"})
/* loaded from: classes9.dex */
public final class BindSensorView extends ConstraintLayout implements ISensorViewUpdate {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private H71xxLayoutBindSensorBinding f77870c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f77871d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f77872g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private ISensorViewCallBack f77873p;

    public interface ISensorViewCallBack {
        @NotNull
        String disconnectText();

        void onUnitsChange(boolean z2);

        void sensorClick();
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77874a;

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
            f77874a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindSensorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void d() {
        ArrayList arrayList = new ArrayList();
        SpanTextView.TextSpanModel textSpanModel = new SpanTextView.TextSpanModel();
        textSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect));
        textSpanModel.d(ResUtil.getColor(R.color.font_style_44_2_textColor));
        arrayList.add(textSpanModel);
        SpanTextView.ClickSpanModel clickSpanModel = new SpanTextView.ClickSpanModel();
        clickSpanModel.c(ResUtil.getString(R.string.humidity_4_h7141_disconnect_reason));
        clickSpanModel.d(ResUtil.getColor(R.color.font_style_44_4_textColor));
        arrayList.add(clickSpanModel);
        this.f77870c.B.f(arrayList, new SpanTextView.SpanClickListener() { // from class: com.govee.base_h71xx.sensorGms.view.a
            @Override // com.govee.base2home.main.about.SpanTextView.SpanClickListener
            public final void OnClickListener(int i2) {
                BindSensorView.e(this.f77892a, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(BindSensorView bindSensorView, int i2) {
        bindSensorView.k();
    }

    private final void f() {
        Ext4ViewKt.clickDelay$default(this, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindSensorView.g(this.f77894c);
            }
        }, 1, null);
        ImageView ivTemperatureUnits = this.f77870c.f77234z;
        Intrinsics.checkNotNullExpressionValue(ivTemperatureUnits, "ivTemperatureUnits");
        Ext4ViewKt.clickDelay$default(ivTemperatureUnits, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BindSensorView.h(this.f77896c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(BindSensorView bindSensorView) {
        ISensorViewCallBack iSensorViewCallBack = bindSensorView.f77873p;
        if (iSensorViewCallBack != null) {
            iSensorViewCallBack.sensorClick();
        }
        return Unit.f141676a;
    }

    private final float getClickEnableAlpha() {
        return this.f77872g ? 1.0f : 0.3f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(BindSensorView bindSensorView) {
        ISensorViewCallBack iSensorViewCallBack = bindSensorView.f77873p;
        if (iSensorViewCallBack != null) {
            iSensorViewCallBack.onUnitsChange(!bindSensorView.f);
        }
        return Unit.f141676a;
    }

    private final void i() {
        d();
    }

    private final void j() {
        H71xxLayoutBindSensorBinding h71xxLayoutBindSensorBinding = this.f77870c;
        h71xxLayoutBindSensorBinding.f77232x.setAlpha(getClickEnableAlpha());
        h71xxLayoutBindSensorBinding.G.setAlpha(getClickEnableAlpha());
        h71xxLayoutBindSensorBinding.f77231w.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
        ConstraintLayout disConnectConnecting = h71xxLayoutBindSensorBinding.f77229p;
        Intrinsics.checkNotNullExpressionValue(disConnectConnecting, "disConnectConnecting");
        Ext4ViewKt.visible(disConnectConnecting);
        ConstraintLayout disConnectReason = h71xxLayoutBindSensorBinding.f77230v;
        Intrinsics.checkNotNullExpressionValue(disConnectReason, "disConnectReason");
        Ext4ViewKt.gone(disConnectReason);
        ConstraintLayout bindDisConnectContainer = h71xxLayoutBindSensorBinding.f77227d;
        Intrinsics.checkNotNullExpressionValue(bindDisConnectContainer, "bindDisConnectContainer");
        Ext4ViewKt.visible(bindDisConnectContainer);
        ConstraintLayout bindConnectContainer = h71xxLayoutBindSensorBinding.f77226c;
        Intrinsics.checkNotNullExpressionValue(bindConnectContainer, "bindConnectContainer");
        Ext4ViewKt.gone(bindConnectContainer);
    }

    private final void k() {
        String strDisconnectText;
        DefScrollHintDialog defScrollHintDialogT = DefScrollHintDialog.createDialog(getContext(), true).x0(R.string.humidity_4_h7141_dialog_disconnect).m0(R.string.hint_done_got_it).T(DefScrollHintDialog.f);
        ISensorViewCallBack iSensorViewCallBack = this.f77873p;
        if (iSensorViewCallBack == null || (strDisconnectText = iSensorViewCallBack.disconnectText()) == null) {
            strDisconnectText = "";
        }
        defScrollHintDialogT.f0(strDisconnectText).show();
    }

    public final void setSensorViewCallBack(@NotNull ISensorViewCallBack sensorViewCallBack) {
        Intrinsics.checkNotNullParameter(sensorViewCallBack, "sensorViewCallBack");
        this.f77873p = sensorViewCallBack;
    }

    @Override // com.govee.base_h71xx.sensorGms.view.ISensorViewUpdate
    public void updateBindDeviceName(@Nullable String str) {
        TextView textView = this.f77870c.G;
        if (str == null) {
            str = getContext().getString(R.string.humidity_4_h7141_bind_thermometer);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        textView.setText(str);
    }

    @Override // com.govee.base_h71xx.sensorGms.view.ISensorViewUpdate
    public void updateBindStatus(@NotNull BindStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        H71xxLayoutBindSensorBinding h71xxLayoutBindSensorBinding = this.f77870c;
        int i2 = WhenMappings.f77874a[status.ordinal()];
        if (i2 == 1) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(ThermBindHelper.f79242g, "ui刷新------未绑定设备");
            }
            h71xxLayoutBindSensorBinding.f77232x.setAlpha(getClickEnableAlpha());
            h71xxLayoutBindSensorBinding.G.setAlpha(getClickEnableAlpha());
            h71xxLayoutBindSensorBinding.G.setText(getContext().getString(R.string.humidity_4_h7141_bind_thermometer));
            h71xxLayoutBindSensorBinding.f77231w.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
            ConstraintLayout bindDisConnectContainer = h71xxLayoutBindSensorBinding.f77227d;
            Intrinsics.checkNotNullExpressionValue(bindDisConnectContainer, "bindDisConnectContainer");
            Ext4ViewKt.gone(bindDisConnectContainer);
            ConstraintLayout bindConnectContainer = h71xxLayoutBindSensorBinding.f77226c;
            Intrinsics.checkNotNullExpressionValue(bindConnectContainer, "bindConnectContainer");
            Ext4ViewKt.gone(bindConnectContainer);
            return;
        }
        if (i2 == 2) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(ThermBindHelper.f79242g, "ui刷新------绑定中loading");
            }
            h71xxLayoutBindSensorBinding.G.setAlpha(getClickEnableAlpha());
            j();
            return;
        }
        if (i2 == 3) {
            SafeLog.Companion companion3 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(ThermBindHelper.f79242g, "ui刷新------已绑定");
            }
            h71xxLayoutBindSensorBinding.f77232x.setAlpha(getClickEnableAlpha());
            h71xxLayoutBindSensorBinding.G.setAlpha(getClickEnableAlpha());
            h71xxLayoutBindSensorBinding.f77231w.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_link));
            ConstraintLayout bindDisConnectContainer2 = h71xxLayoutBindSensorBinding.f77227d;
            Intrinsics.checkNotNullExpressionValue(bindDisConnectContainer2, "bindDisConnectContainer");
            Ext4ViewKt.gone(bindDisConnectContainer2);
            ConstraintLayout bindConnectContainer2 = h71xxLayoutBindSensorBinding.f77226c;
            Intrinsics.checkNotNullExpressionValue(bindConnectContainer2, "bindConnectContainer");
            Ext4ViewKt.visibleByBoolean(bindConnectContainer2, this.f77871d);
            return;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        SafeLog.Companion companion4 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(ThermBindHelper.f79242g, "绑定温度计失败");
        }
        h71xxLayoutBindSensorBinding.f77232x.setAlpha(getClickEnableAlpha());
        h71xxLayoutBindSensorBinding.G.setAlpha(0.3f);
        h71xxLayoutBindSensorBinding.f77231w.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_update_list_arrow));
        ConstraintLayout bindDisConnectContainer3 = h71xxLayoutBindSensorBinding.f77227d;
        Intrinsics.checkNotNullExpressionValue(bindDisConnectContainer3, "bindDisConnectContainer");
        Ext4ViewKt.visibleByBoolean(bindDisConnectContainer3, true);
        ConstraintLayout bindConnectContainer3 = h71xxLayoutBindSensorBinding.f77226c;
        Intrinsics.checkNotNullExpressionValue(bindConnectContainer3, "bindConnectContainer");
        Ext4ViewKt.gone(bindConnectContainer3);
        ConstraintLayout disConnectConnecting = h71xxLayoutBindSensorBinding.f77229p;
        Intrinsics.checkNotNullExpressionValue(disConnectConnecting, "disConnectConnecting");
        Ext4ViewKt.gone(disConnectConnecting);
        ConstraintLayout disConnectReason = h71xxLayoutBindSensorBinding.f77230v;
        Intrinsics.checkNotNullExpressionValue(disConnectReason, "disConnectReason");
        Ext4ViewKt.visible(disConnectReason);
    }

    @Override // com.govee.base_h71xx.sensorGms.view.ISensorViewUpdate
    public void updateTempUnit(boolean z2) {
        this.f = z2;
        this.f77870c.f77234z.setSelected(z2);
    }

    @Override // com.govee.base_h71xx.sensorGms.view.ISensorViewUpdate
    public void updateTempUnitVisible(boolean z2) {
        this.f77871d = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindSensorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BindSensorView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BindSensorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = true;
        this.f77872g = true;
        if (isInEditMode()) {
            View.inflate(context, com.govee.base_h71xx.R.layout.h71xx_layout_bind_sensor, this);
        }
        this.f77870c = (H71xxLayoutBindSensorBinding) DataBindingUtil.inflate(LayoutInflater.from(context), com.govee.base_h71xx.R.layout.h71xx_layout_bind_sensor, this, true);
        i();
        f();
    }
}