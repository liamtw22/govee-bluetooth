package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.AbsNetActivity;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport;
import com.govee.base_h71xx.sku_base.adjust.notify_event.ThermometerEvent;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerUnbindAc extends AbsNetActivity {

    @NotNull
    public static final Companion A = new Companion(null);

    @NotNull
    private static final String B = "intent_ac_key_sku";

    @NotNull
    private static final String G = "intent_ac_key_device_sku";

    @NotNull
    private static final String H = "intent_ac_key_bleAddress";

    @NotNull
    private static final String L = "intent_ac_key_deviceName";

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private String f78125y = "";

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private String f78126z = "";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String deviceSku) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceSku, "deviceSku");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_key_sku", str);
            bundle.putString("intent_ac_key_device_sku", deviceSku);
            bundle.putString("intent_ac_key_bleAddress", str2);
            bundle.putString("intent_ac_key_deviceName", str3);
            JumpUtil.jump(context, ThermometerUnbindAc.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(ThermometerUnbindAc thermometerUnbindAc, View view) {
        view.setEnabled(false);
        thermometerUnbindAc.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(final ThermometerUnbindAc thermometerUnbindAc, View view) {
        ConfirmDialog.showConfirmDialog(thermometerUnbindAc, ThermometerSupport.f78087a.e(thermometerUnbindAc.f78126z), ResUtil.getString(R.string.no), ResUtil.getString(R.string.yes), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.l
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                ThermometerUnbindAc.P1(this.f78172a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(ThermometerUnbindAc thermometerUnbindAc) {
        thermometerUnbindAc.R1();
        ThermometerEvent.f78368a.f(thermometerUnbindAc.f78125y);
    }

    @JvmStatic
    public static final void jump2UnbindThAc(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4) {
        A.a(context, str, str2, str3, str4);
    }

    @NotNull
    public final String L1() {
        return this.f78125y;
    }

    public final void M1() {
        LoadingDialog.hideDialog("UNBIND_TH_AC");
    }

    public final void Q1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78125y = str;
    }

    public final void R1() {
        LoadingDialog.createDialog(this, 60000L, (LoadingDialog.AutoCloseListener) null).setEventKey("UNBIND_TH_AC").show();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return com.govee.base_h71xx.R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return com.govee.base_h71xx.R.layout.h71xx_activity_thermometer_unbind;
    }

    @Override // android.app.Activity
    public void finish() {
        M1();
        super.finish();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        String stringExtra = getIntent().getStringExtra("intent_ac_key_sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("intent_ac_key_device_sku");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f78126z = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("intent_ac_key_deviceName");
        this.f78125y = String.valueOf(getIntent().getStringExtra("intent_ac_key_bleAddress"));
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onCreate() sku = " + this.f78126z + " ; deviceName = " + stringExtra3 + " ; bleAddress = " + this.f78125y);
        }
        findViewById(com.govee.base_h71xx.R.id.btn_back).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerUnbindAc.N1(this.f78168c, view);
            }
        });
        findViewById(com.govee.base_h71xx.R.id.btn_delete).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerUnbindAc.O1(this.f78170c, view);
            }
        });
        SkuResource.showSkuIcon((ImageView) findViewById(com.govee.base_h71xx.R.id.iv_icon), stringExtra, "", ModelMaker.getInstance().h(stringExtra));
        ((TextView) findViewById(com.govee.base_h71xx.R.id.tv_name)).setText(stringExtra3);
    }

    @Override // com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        M1();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onUnbindThResult(@NotNull ThermometerEvent.EventUnbindThResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zB = event.b();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onUnbindThResult() result = " + zB);
        }
        M1();
        if (zB) {
            finish();
        }
        z1(event.a());
    }
}