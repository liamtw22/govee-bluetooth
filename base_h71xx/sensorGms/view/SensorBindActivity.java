package com.govee.base_h71xx.sensorGms.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2kt.ac.AbsAc;
import com.govee.base2kt.ext.Ext4ToastKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.ThermBindWhatDialog;
import com.govee.base_h71xx.databinding.H71xxActivitySensorBindBinding;
import com.govee.base_h71xx.sensorGms.SensorBindModel;
import com.govee.base_h71xx.sensorGms.SensorCons;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.ui.component.refresh.view.RefreshRecyclerView;
import com.govee.ui.dialog.ConfirmDialogV2;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"InflateParams"})
@SourceDebugExtension({"SMAP\nSensorBindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorBindActivity.kt\ncom/govee/base_h71xx/sensorGms/view/SensorBindActivity\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,254:1\n12#2,2:255\n12#2,2:261\n12#2,2:263\n63#3,4:257\n*S KotlinDebug\n*F\n+ 1 SensorBindActivity.kt\ncom/govee/base_h71xx/sensorGms/view/SensorBindActivity\n*L\n212#1:255,2\n228#1:261,2\n234#1:263,2\n167#1:257,4\n*E\n"})
/* loaded from: classes9.dex */
public final class SensorBindActivity extends AbsAc<H71xxActivitySensorBindBinding> {

    @NotNull
    public static final Companion R = new Companion(null);

    @NotNull
    public static final String S = "intent_ac_sensor_content";

    @NotNull
    public static final String T = "intent_ac_sensor_what_all";

    @NotNull
    public static final String V = "intent_ac_sensor_what_key";

    @NotNull
    public static final String W = "intent_ac_show_tip_dialog";

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f77886z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.x
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.q2(this.f77926c);
        }
    });

    @NotNull
    private final Lazy A = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.y
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.g2();
        }
    });

    @NotNull
    private final Lazy B = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.z
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.f2(this.f77927c);
        }
    });

    @NotNull
    private final Lazy G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.a0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.e2(this.f77893c);
        }
    });

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.b0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(SensorBindActivity.O1(this.f77895c));
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SensorBindActivity.o2(this.f77897c));
        }
    });

    @NotNull
    private final Lazy M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.h2(this.f77912c);
        }
    });

    @NotNull
    private final Lazy N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.i2(this.f77913c);
        }
    });

    @NotNull
    private final Lazy P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.j2(this.f77914c);
        }
    });

    @NotNull
    private final Lazy Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindActivity.Q1(this.f77915c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void jump$default(Companion companion, Context context, String str, String str2, int i2, String str3, String str4, String str5, boolean z2, int i3, Object obj) {
            if ((i3 & 32) != 0) {
                str4 = "";
            }
            if ((i3 & 64) != 0) {
                str5 = "";
            }
            if ((i3 & 128) != 0) {
                z2 = false;
            }
            companion.a(context, str, str2, i2, str3, str4, str5, z2);
        }

        public final void a(@NotNull Context context, @NotNull String sku, @NotNull String device, int i2, @NotNull String senSorContent, @NotNull String senSorWhatAll, @NotNull String senSorWhatKey, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(senSorContent, "senSorContent");
            Intrinsics.checkNotNullParameter(senSorWhatAll, "senSorWhatAll");
            Intrinsics.checkNotNullParameter(senSorWhatKey, "senSorWhatKey");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_adjust_sku", sku);
            bundle.putString("intent_ac_adjust_device", device);
            bundle.putInt("intent_ac_adjust_goodsType", i2);
            bundle.putString(SensorBindActivity.S, senSorContent);
            bundle.putString(SensorBindActivity.T, senSorWhatAll);
            bundle.putString(SensorBindActivity.V, senSorWhatKey);
            bundle.putBoolean(SensorBindActivity.W, z2);
            Unit unit = Unit.f141676a;
            JumpUtil.jump(context, SensorBindActivity.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    public static final class DeviceSensorBindExt {

        /* renamed from: a, reason: collision with root package name */
        private final byte f77887a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        private final ResponseSupportDevice.Device f77888b;

        public DeviceSensorBindExt(byte b3, @NotNull ResponseSupportDevice.Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            this.f77887a = b3;
            this.f77888b = device;
        }

        public static /* synthetic */ DeviceSensorBindExt copy$default(DeviceSensorBindExt deviceSensorBindExt, byte b3, ResponseSupportDevice.Device device, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                b3 = deviceSensorBindExt.f77887a;
            }
            if ((i2 & 2) != 0) {
                device = deviceSensorBindExt.f77888b;
            }
            return deviceSensorBindExt.c(b3, device);
        }

        public final byte a() {
            return this.f77887a;
        }

        @NotNull
        public final ResponseSupportDevice.Device b() {
            return this.f77888b;
        }

        @NotNull
        public final DeviceSensorBindExt c(byte b3, @NotNull ResponseSupportDevice.Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return new DeviceSensorBindExt(b3, device);
        }

        @NotNull
        public final ResponseSupportDevice.Device d() {
            return this.f77888b;
        }

        public final byte e() {
            return this.f77887a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeviceSensorBindExt)) {
                return false;
            }
            DeviceSensorBindExt deviceSensorBindExt = (DeviceSensorBindExt) obj;
            return this.f77887a == deviceSensorBindExt.f77887a && Intrinsics.areEqual(this.f77888b, deviceSensorBindExt.f77888b);
        }

        public int hashCode() {
            return (Byte.hashCode(this.f77887a) * 31) + this.f77888b.hashCode();
        }

        @NotNull
        public String toString() {
            byte b3 = this.f77887a;
            return "DeviceSensorBindExt(ext7149=" + ((int) b3) + ", device=" + this.f77888b + ")";
        }
    }

    private final int E1() {
        return ((Number) this.H.getValue()).intValue();
    }

    private final View F1() {
        return (View) this.Q.getValue();
    }

    private final String G1() {
        return (String) this.G.getValue();
    }

    private final String H1() {
        return (String) this.B.getValue();
    }

    private final SensorBindAdapter I1() {
        return (SensorBindAdapter) this.A.getValue();
    }

    private final String J1() {
        return (String) this.M.getValue();
    }

    private final String K1() {
        return (String) this.N.getValue();
    }

    private final String L1() {
        return (String) this.P.getValue();
    }

    private final boolean M1() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    private final SensorBindModel N1() {
        return (SensorBindModel) this.f77886z.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int O1(SensorBindActivity sensorBindActivity) {
        return sensorBindActivity.getIntent().getIntExtra("intent_ac_adjust_goodsType", -1);
    }

    private final void P1() {
        if (M1() && E1() == 258) {
            k2();
            return;
        }
        ResponseSupportDevice.Device deviceB = I1().b();
        if (deviceB != null) {
            n2();
            LiveEventBus.get(SensorCons.f77830b, ResponseSupportDevice.Device.class).g(deviceB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Q1(SensorBindActivity sensorBindActivity) {
        return sensorBindActivity.getLayoutInflater().inflate(R.layout.h71xx_layout_bind_sensor_header, (ViewGroup) null);
    }

    private final void S1() {
        View viewFindViewById = F1().findViewById(R.id.ivAbout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorBindActivity.T1(this.f77918c);
            }
        }, 1, null);
        final SensorBindAdapter sensorBindAdapterI1 = I1();
        sensorBindAdapterI1.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.sensorGms.view.r
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                SensorBindActivity.U1(sensorBindAdapterI1, this, baseQuickAdapter, view, i2);
            }
        });
        RefreshRecyclerView.initAdapter$default(V0().f76951w, I1(), new LinearLayoutManager(this), new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorBindActivity.V1(this.f77921c);
            }
        }, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T1(SensorBindActivity sensorBindActivity) {
        sensorBindActivity.p2();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(SensorBindAdapter sensorBindAdapter, SensorBindActivity sensorBindActivity, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        ResponseSupportDevice.Device device = (ResponseSupportDevice.Device) CollectionsKt.getOrNull(sensorBindAdapter.getData(), i2);
        if (device != null) {
            sensorBindAdapter.c(device);
            Ext4ViewKt.setAlphaClickByBoolean$default((View) sensorBindActivity.V0().f76949p, true, 0.0f, 4, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V1(SensorBindActivity sensorBindActivity) {
        sensorBindActivity.W1();
        return Unit.f141676a;
    }

    private final void W1() {
        TextView textView;
        RefreshRecyclerView refreshRecyclerView;
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV0 = V0();
        if (h71xxActivitySensorBindBindingV0 != null && (refreshRecyclerView = h71xxActivitySensorBindBindingV0.f76951w) != null) {
            refreshRecyclerView.u();
        }
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV02 = V0();
        if (h71xxActivitySensorBindBindingV02 != null && (textView = h71xxActivitySensorBindBindingV02.f76954z) != null) {
            Ext4ViewKt.gone(textView);
        }
        N1().C(H1(), G1());
        N1().z(H1(), G1());
    }

    private final void X1() {
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV0 = V0();
        ImageView ivWhat = h71xxActivitySensorBindBindingV0.f76950v;
        Intrinsics.checkNotNullExpressionValue(ivWhat, "ivWhat");
        Ext4ViewKt.visibleByBoolean(ivWhat, K1().length() > 0);
        ImageView ivWhat2 = h71xxActivitySensorBindBindingV0.f76950v;
        Intrinsics.checkNotNullExpressionValue(ivWhat2, "ivWhat");
        Ext4ViewKt.clickDelay$default(ivWhat2, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SensorBindActivity.Y1(this.f77922c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1(SensorBindActivity sensorBindActivity) {
        new ThermBindWhatDialog.Builder(sensorBindActivity, sensorBindActivity.K1(), sensorBindActivity.L1()).b().show();
        return Unit.f141676a;
    }

    private final void Z1() {
        ((TextView) F1().findViewById(R.id.tvSensorContent)).setText(J1());
        N1().y().observe(this, new SensorBindActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sensorGms.view.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorBindActivity.a2(this.f77910c, (List) obj);
            }
        }));
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV0 = V0();
        if (h71xxActivitySensorBindBindingV0 != null) {
            ImageView btnBack = h71xxActivitySensorBindBindingV0.f76948g;
            Intrinsics.checkNotNullExpressionValue(btnBack, "btnBack");
            Ext4ViewKt.clickDelay$default(btnBack, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SensorBindActivity.b2(this.f77923c);
                }
            }, 1, null);
            ImageView btnOk = h71xxActivitySensorBindBindingV0.f76949p;
            Intrinsics.checkNotNullExpressionValue(btnOk, "btnOk");
            Ext4ViewKt.clickDelay$default(btnOk, 0L, new Function0() { // from class: com.govee.base_h71xx.sensorGms.view.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SensorBindActivity.c2(this.f77924c);
                }
            }, 1, null);
        }
        LiveEventBus.get(SensorCons.f77831c).m(this, new Observer() { // from class: com.govee.base_h71xx.sensorGms.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorBindActivity.d2(this.f77925c, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a2(SensorBindActivity sensorBindActivity, List list) {
        RefreshRecyclerView refreshRecyclerView;
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV0;
        TextView textView;
        boolean z2 = false;
        boolean z5 = list != null;
        SafeLog.Companion companion = SafeLog.Companion;
        String strU0 = sensorBindActivity.U0();
        Intrinsics.checkNotNullExpressionValue(strU0, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strU0, "initObserver()  supportDeviceList isSuccess = " + z5 + " ; it = " + list);
        }
        if (z5) {
            SensorBindAdapter sensorBindAdapterI1 = sensorBindActivity.I1();
            View viewF1 = sensorBindActivity.F1();
            Intrinsics.checkNotNullExpressionValue(viewF1, "<get-headerView>(...)");
            sensorBindAdapterI1.removeHeaderView(viewF1);
            SensorBindAdapter sensorBindAdapterI12 = sensorBindActivity.I1();
            View viewF12 = sensorBindActivity.F1();
            Intrinsics.checkNotNullExpressionValue(viewF12, "<get-headerView>(...)");
            BaseQuickAdapter.addHeaderView$default(sensorBindAdapterI12, viewF12, 0, 0, 6, null);
            sensorBindActivity.I1().setList(list);
        }
        if (list != null && (h71xxActivitySensorBindBindingV0 = sensorBindActivity.V0()) != null && (textView = h71xxActivitySensorBindBindingV0.f76954z) != null) {
            Ext4ViewKt.visibleByBoolean(textView, list.isEmpty());
        }
        H71xxActivitySensorBindBinding h71xxActivitySensorBindBindingV02 = sensorBindActivity.V0();
        if (h71xxActivitySensorBindBindingV02 != null && (refreshRecyclerView = h71xxActivitySensorBindBindingV02.f76951w) != null) {
            if (list != null && (!list.isEmpty())) {
                z2 = true;
            }
            refreshRecyclerView.l(z5, z2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b2(SensorBindActivity sensorBindActivity) {
        sensorBindActivity.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c2(SensorBindActivity sensorBindActivity) {
        sensorBindActivity.P1();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d2(SensorBindActivity sensorBindActivity, Boolean bool) {
        sensorBindActivity.R1();
        if (bool.booleanValue()) {
            sensorBindActivity.finish();
        } else {
            Ext4ToastKt.toast(sensorBindActivity, ResUtil.getString(com.govee.ui.R.string.h721214_iot_disconnect));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e2(SensorBindActivity sensorBindActivity) {
        String stringExtra = sensorBindActivity.getIntent().getStringExtra("intent_ac_adjust_device");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f2(SensorBindActivity sensorBindActivity) {
        String stringExtra = sensorBindActivity.getIntent().getStringExtra("intent_ac_adjust_sku");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SensorBindAdapter g2() {
        return new SensorBindAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h2(SensorBindActivity sensorBindActivity) {
        String stringExtra = sensorBindActivity.getIntent().getStringExtra(S);
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i2(SensorBindActivity sensorBindActivity) {
        String stringExtra = sensorBindActivity.getIntent().getStringExtra(T);
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j2(SensorBindActivity sensorBindActivity) {
        String stringExtra = sensorBindActivity.getIntent().getStringExtra(V);
        return stringExtra == null ? "" : stringExtra;
    }

    private final void k2() {
        ConfirmDialogV2 confirmDialogV2CreateConfirmDialog = ConfirmDialogV2.createConfirmDialog(this, ResUtil.getString(com.govee.ui.R.string.b2light_hint_title), ResUtil.getString(com.govee.ui.R.string.h7149_bind_device_running_tip), ResUtil.getString(com.govee.ui.R.string.h7149_stop_running), ResUtil.getString(com.govee.ui.R.string.h7149_go_on_running));
        confirmDialogV2CreateConfirmDialog.x0(true);
        confirmDialogV2CreateConfirmDialog.t0(new ConfirmDialogV2.DoneListener() { // from class: com.govee.base_h71xx.sensorGms.view.o
            @Override // com.govee.ui.dialog.ConfirmDialogV2.DoneListener
            public final void doDone() {
                SensorBindActivity.l2(this.f77916a);
            }
        });
        confirmDialogV2CreateConfirmDialog.W(new ConfirmDialogV2.CancelListener() { // from class: com.govee.base_h71xx.sensorGms.view.p
            @Override // com.govee.ui.dialog.ConfirmDialogV2.CancelListener
            public final void doCancel() {
                SensorBindActivity.m2(this.f77917a);
            }
        });
        confirmDialogV2CreateConfirmDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(SensorBindActivity sensorBindActivity) {
        ResponseSupportDevice.Device deviceB = sensorBindActivity.I1().b();
        if (deviceB != null) {
            sensorBindActivity.n2();
            LiveEventBus.get(SensorCons.f77834g, DeviceSensorBindExt.class).g(new DeviceSensorBindExt((byte) 1, deviceB));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(SensorBindActivity sensorBindActivity) {
        ResponseSupportDevice.Device deviceB = sensorBindActivity.I1().b();
        if (deviceB != null) {
            sensorBindActivity.n2();
            LiveEventBus.get(SensorCons.f77834g, DeviceSensorBindExt.class).g(new DeviceSensorBindExt((byte) 2, deviceB));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o2(SensorBindActivity sensorBindActivity) {
        return sensorBindActivity.getIntent().getBooleanExtra(W, false);
    }

    private final void p2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(U0(), "toShowHintDialog()");
        }
        DefScrollHintDialog.createDialog(this, true).x0(com.govee.ui.R.string.app_group_support_label).m0(com.govee.ui.R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(StringsKt.trimIndent("\n            " + N1().F() + "\n            \n            " + ResUtil.getString(com.govee.ui.R.string.humidify_4_h7141_dialog_bind_thermometer_hint) + "\n            ")).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SensorBindModel q2(SensorBindActivity sensorBindActivity) {
        return (SensorBindModel) new ViewModelProvider(sensorBindActivity).get(SensorBindModel.class);
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int C0() {
        return R.id.top_flag;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int R0() {
        return R.id.ac_container;
    }

    public final void R1() {
        LoadingDialog.hideDialog("javaClass");
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int b1() {
        return R.layout.h71xx_activity_sensor_bind;
    }

    public final void n2() {
        LoadingDialog.createDialog(this, 60000L, (LoadingDialog.AutoCloseListener) null).setEventKey("javaClass").show();
    }

    @Override // com.govee.base2kt.ac.AbsAc, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Ext4ViewKt.setAlphaClickByBoolean$default((View) V0().f76949p, false, 0.0f, 4, (Object) null);
        S1();
        Z1();
        X1();
        W1();
    }
}