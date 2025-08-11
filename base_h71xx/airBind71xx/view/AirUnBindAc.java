package com.govee.base_h71xx.airBind71xx.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.AbsNetActivity;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base2light.Constant;
import com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr;
import com.govee.base_h71xx.airBind71xx.config.EventMsgResult;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirUnBindAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirUnBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirUnBindAc\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,130:1\n18#2,4:131\n18#2,4:135\n*S KotlinDebug\n*F\n+ 1 AirUnBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirUnBindAc\n*L\n64#1:131,4\n96#1:135,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirUnBindAc extends AbsNetActivity {

    @NotNull
    public static final Companion B = new Companion(null);

    @NotNull
    private String A;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private String f76065y = "";

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private String f76066z = "";

    @SourceDebugExtension({"SMAP\nAirUnBindAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirUnBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirUnBindAc$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void jump2UnbindThAc$default(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 32) != 0) {
                str5 = null;
            }
            companion.a(context, str, str2, str3, str4, str5);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String deviceSku, @Nullable String str4) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceSku, "deviceSku");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_key_sku", str);
            bundle.putString(Constant.M, deviceSku);
            bundle.putString("intent_ac_key_bleAddress", str2);
            bundle.putString("intent_ac_key_device_name", str3);
            bundle.putString(Constant.Q, str4);
            JumpUtil.jump(context, AirUnBindAc.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    public AirUnBindAc() {
        String string = ResUtil.getString(R.string.airquality_unbind_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.A = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O1(AirUnBindAc airUnBindAc, View view) {
        view.setEnabled(false);
        airUnBindAc.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P1(final AirUnBindAc airUnBindAc, final String str, final String str2, View view) {
        ConfirmDialog.showConfirmDialog(airUnBindAc, airUnBindAc.A, ResUtil.getString(R.string.no), ResUtil.getString(R.string.yes), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.airBind71xx.view.x
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                AirUnBindAc.Q1(this.f76091a, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q1(AirUnBindAc airUnBindAc, String str, String str2) {
        airUnBindAc.T1();
        AirBindEventMgr.f75958x.getInstance(str, str2).c(airUnBindAc.f76065y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R1(AirUnBindAc airUnBindAc, EventMsgResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zE = event.e();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = airUnBindAc.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onUnbindThResult() result = " + zE);
        }
        airUnBindAc.N1();
        if (zE) {
            airUnBindAc.finish();
        }
        airUnBindAc.z1(event.d());
        return Unit.f141676a;
    }

    @JvmStatic
    public static final void jump2UnbindThAc(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5) {
        B.a(context, str, str2, str3, str4, str5);
    }

    @NotNull
    public final String M1() {
        return this.f76065y;
    }

    public final void N1() {
        LoadingDialog.hideDialog("UNBIND_TH_AC");
    }

    public final void S1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f76065y = str;
    }

    public final void T1() {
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
        N1();
        super.finish();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        final String stringExtra = getIntent().getStringExtra("intent_ac_key_sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(Constant.M);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f76066z = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra(Constant.Q);
        if (stringExtra3 != null) {
            this.A = stringExtra3;
        }
        final String stringExtra4 = getIntent().getStringExtra("intent_ac_key_device_name");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f76065y = String.valueOf(getIntent().getStringExtra("intent_ac_key_bleAddress"));
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onCreate() sku = " + this.f76066z + " ; deviceName = " + stringExtra4 + " ; bleAddress = " + this.f76065y);
        }
        View viewFindViewById = findViewById(com.govee.base_h71xx.R.id.btn_back);
        ((TextView) findViewById(com.govee.base_h71xx.R.id.title)).setText(ResUtil.getString(R.string.airquality_unbind_title));
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirUnBindAc.O1(this.f76094c, view);
            }
        });
        findViewById(com.govee.base_h71xx.R.id.btn_delete).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirUnBindAc.P1(this.f76095c, stringExtra, stringExtra4, view);
            }
        });
        SkuResource.showSkuIcon((ImageView) findViewById(com.govee.base_h71xx.R.id.iv_icon), stringExtra, "", ModelMaker.getInstance().h(stringExtra));
        ((TextView) findViewById(com.govee.base_h71xx.R.id.tv_name)).setText(stringExtra4);
        AirBindEventMgr.f75958x.getInstance(stringExtra, stringExtra4).r(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirUnBindAc.R1(this.f76068c, (EventMsgResult) obj);
            }
        });
    }

    @Override // com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        N1();
        super.onDestroy();
    }
}