package com.govee.base_h71xx.sensorGms.view;

import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base2kt.ac.AbsAc;
import com.govee.base2kt.ext.Ext4ToastKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.databinding.H71xxActivityUnBindSensorBinding;
import com.govee.base_h71xx.sensorGms.SensorCons;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialog;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSensorUnBindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorUnBindActivity.kt\ncom/govee/base_h71xx/sensorGms/view/SensorUnBindActivity\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,108:1\n12#2,2:109\n*S KotlinDebug\n*F\n+ 1 SensorUnBindActivity.kt\ncom/govee/base_h71xx/sensorGms/view/SensorUnBindActivity\n*L\n80#1:109,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SensorUnBindActivity extends AbsAc<H71xxActivityUnBindSensorBinding> {

    @NotNull
    public static final Companion G = new Companion(null);

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f77891z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.h0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorUnBindActivity.D1(this.f77907c);
        }
    });

    @NotNull
    private final Lazy A = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.i0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorUnBindActivity.s1(this.f77909c);
        }
    });

    @NotNull
    private final Lazy B = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.j0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorUnBindActivity.r1(this.f77911c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull String device, @NotNull String bindSku, @NotNull String bindDeviceName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(bindSku, "bindSku");
            Intrinsics.checkNotNullParameter(bindDeviceName, "bindDeviceName");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_adjust_device", device);
            bundle.putString("intent_ac_adjust_sku", bindSku);
            bundle.putString("intent_ac_adjust_deviceName", bindDeviceName);
            Unit unit = Unit.f141676a;
            JumpUtil.jump(context, SensorUnBindActivity.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(SensorUnBindActivity sensorUnBindActivity) {
        sensorUnBindActivity.E1();
        LiveEventBus.get(SensorCons.f77832d, String.class).g(sensorUnBindActivity.v1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B1(SensorUnBindActivity sensorUnBindActivity, Boolean bool) {
        sensorUnBindActivity.w1();
        if (bool.booleanValue()) {
            sensorUnBindActivity.finish();
        } else {
            Ext4ToastKt.toast(sensorUnBindActivity, ResUtil.getString(R.string.h721214_iot_disconnect));
        }
    }

    private final void C1() {
        H71xxActivityUnBindSensorBinding h71xxActivityUnBindSensorBindingV0 = V0();
        SkuResource.showSkuIcon(h71xxActivityUnBindSensorBindingV0.f76960w, u1(), "", ModelMaker.getInstance().h(u1()));
        h71xxActivityUnBindSensorBindingV0.f76963z.setText(t1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D1(SensorUnBindActivity sensorUnBindActivity) {
        String stringExtra = sensorUnBindActivity.getIntent().getStringExtra("intent_ac_adjust_device");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r1(SensorUnBindActivity sensorUnBindActivity) {
        String stringExtra = sensorUnBindActivity.getIntent().getStringExtra("intent_ac_adjust_deviceName");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s1(SensorUnBindActivity sensorUnBindActivity) {
        String stringExtra = sensorUnBindActivity.getIntent().getStringExtra("intent_ac_adjust_sku");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String t1() {
        return (String) this.B.getValue();
    }

    private final String u1() {
        return (String) this.A.getValue();
    }

    private final String v1() {
        return (String) this.f77891z.getValue();
    }

    private final void x1() {
        H71xxActivityUnBindSensorBinding h71xxActivityUnBindSensorBindingV0 = V0();
        ImageView btnBack = h71xxActivityUnBindSensorBindingV0.f76958p;
        Intrinsics.checkNotNullExpressionValue(btnBack, "btnBack");
        Ext4ViewKt.clickDelay$default(btnBack, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorUnBindActivity.y1(this.f77899c);
            }
        }, 1, null);
        TextView btnDelete = h71xxActivityUnBindSensorBindingV0.f76959v;
        Intrinsics.checkNotNullExpressionValue(btnDelete, "btnDelete");
        Ext4ViewKt.clickDelay$default(btnDelete, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorUnBindActivity.z1(this.f77901c);
            }
        }, 1, null);
        LiveEventBus.get(SensorCons.f77833e).m(this, new Observer() { // from class: com.govee.base_h71xx.sensorGms.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorUnBindActivity.B1(this.f77903c, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y1(SensorUnBindActivity sensorUnBindActivity) {
        sensorUnBindActivity.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z1(final SensorUnBindActivity sensorUnBindActivity) {
        ConfirmDialog.showConfirmDialog(sensorUnBindActivity, ResUtil.getString(R.string.humidify_dialog_unbind_4_th), ResUtil.getString(R.string.no), ResUtil.getString(R.string.yes), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sensorGms.view.g0
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                SensorUnBindActivity.A1(this.f77905a);
            }
        });
        return Unit.f141676a;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int C0() {
        return com.govee.base_h71xx.R.id.top_flag;
    }

    public final void E1() {
        LoadingDialog.createDialog(this, 60000L, (LoadingDialog.AutoCloseListener) null).setEventKey("javaClass").show();
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int R0() {
        return com.govee.base_h71xx.R.id.ac_container;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int b1() {
        return com.govee.base_h71xx.R.layout.h71xx_activity_un_bind_sensor;
    }

    @Override // com.govee.base2kt.ac.AbsAc, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C1();
        x1();
    }

    public final void w1() {
        LoadingDialog.hideDialog("javaClass");
    }
}