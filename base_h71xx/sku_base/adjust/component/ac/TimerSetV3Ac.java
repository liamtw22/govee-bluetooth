package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.Constant;
import com.govee.base_h71xx.base.view.TimerSetHeader;
import com.govee.base_h71xx.databinding.H71xxComponentAcSetTimeV3LayoutBinding;
import com.govee.base_h71xx.sku_base.adjust.component.ac.viewmodel.TimerSetViewModel;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteCallbackEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2EditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2UpdateEvent;
import com.govee.mvvm.BaseActivity;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JsonUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerSetV3Ac.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerSetV3Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetV3Ac\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1869#2,2:249\n*S KotlinDebug\n*F\n+ 1 TimerSetV3Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetV3Ac\n*L\n145#1:249,2\n*E\n"})
/* loaded from: classes9.dex */
public class TimerSetV3Ac<VM extends TimerSetViewModel> extends BaseActivity<VM, H71xxComponentAcSetTimeV3LayoutBinding> {

    @NotNull
    public static final Companion H = new Companion(null);
    public static final long L = 30000;

    @NotNull
    private List<View> G = new ArrayList();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void actionActivity$default(Companion companion, Context context, Class cls, TimerInfoV2 timerInfoV2, String str, String str2, boolean z2, boolean z5, int i2, Object obj) {
            if ((i2 & 32) != 0) {
                z2 = false;
            }
            if ((i2 & 64) != 0) {
                z5 = false;
            }
            companion.a(context, cls, timerInfoV2, str, str2, z2, z5);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull Class<?> cls, @NotNull TimerInfoV2 timeInfo, @NotNull String title, @NotNull String sku, boolean z2, boolean z5) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "cls");
            Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intent intent = new Intent(context, cls);
            intent.putExtra("intent_ac_timer_info", JsonUtil.toJson(timeInfo));
            intent.putExtra("intent_ac_key_title", title);
            intent.putExtra("intent_ac_key_sku", sku);
            intent.putExtra("intent_ac_key_is_edit", z2);
            intent.putExtra(Constant.U, z5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(TimerSetV3Ac timerSetV3Ac) {
        timerSetV3Ac.q2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(TimerSetV3Ac timerSetV3Ac) {
        timerSetV3Ac.y1(R.string.b2light_save_fail);
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull Class<?> cls, @NotNull TimerInfoV2 timerInfoV2, @NotNull String str, @NotNull String str2, boolean z2, boolean z5) {
        H.a(context, cls, timerInfoV2, str, str2, z2, z5);
    }

    public static /* synthetic */ void addFunctionView$default(TimerSetV3Ac timerSetV3Ac, View view, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFunctionView");
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        timerSetV3Ac.o2(view, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(TimerSetV3Ac timerSetV3Ac) {
        timerSetV3Ac.y1(R.string.b2light_save_fail);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void u2() {
        ((H71xxComponentAcSetTimeV3LayoutBinding) e2()).f76979x.f(R1().t(), new TimerSetHeader.ICallBack(this) { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.TimerSetV3Ac$initData$1

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ TimerSetV3Ac<VM> f78136a;

            {
                this.f78136a = this;
            }

            @Override // com.govee.base_h71xx.base.view.TimerSetHeader.ICallBack
            public void timerSwitch(boolean z2) {
                this.f78136a.p2();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void w2() {
        H71xxComponentAcSetTimeV3LayoutBinding h71xxComponentAcSetTimeV3LayoutBinding = (H71xxComponentAcSetTimeV3LayoutBinding) e2();
        ImageView btnBack = h71xxComponentAcSetTimeV3LayoutBinding.f76976p;
        Intrinsics.checkNotNullExpressionValue(btnBack, "btnBack");
        Ext4ViewKt.clickDelay$default(btnBack, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.n0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetV3Ac.x2(this.f78177c);
            }
        }, 1, null);
        ImageView btnSure = h71xxComponentAcSetTimeV3LayoutBinding.f76977v;
        Intrinsics.checkNotNullExpressionValue(btnSure, "btnSure");
        Ext4ViewKt.clickDelay$default(btnSure, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetV3Ac.y2(this.f78179c);
            }
        }, 1, null);
        TextView tvDelete = h71xxComponentAcSetTimeV3LayoutBinding.A;
        Intrinsics.checkNotNullExpressionValue(tvDelete, "tvDelete");
        Ext4ViewKt.clickDelay$default(tvDelete, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetV3Ac.z2(this.f78181c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x2(TimerSetV3Ac timerSetV3Ac) {
        timerSetV3Ac.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(TimerSetV3Ac timerSetV3Ac) {
        timerSetV3Ac.B2();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z2(final TimerSetV3Ac timerSetV3Ac) {
        ConfirmDialog.showConfirmDialog(timerSetV3Ac, ResUtil.getString(R.string.confirm_remove_scheduling), ResUtil.getString(R.string.cancel), ResUtil.getString(R.string.confirm), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.k0
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                TimerSetV3Ac.A2(this.f78171a);
            }
        });
        return Unit.f141676a;
    }

    public void B2() {
        TimerInfoV2 timerInfoV2T = R1().t();
        timerInfoV2T.setEnable(true);
        timerInfoV2T.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2T.getEnable(), timerInfoV2T.getOpen(), timerInfoV2T.getNightLightSwitch(), timerInfoV2T.getRewuSwitch(), false, 16, null));
        F2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.l0
            @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
            public final void autoClose() {
                TimerSetV3Ac.C2(this.f78173a);
            }
        });
        TimerInfoV2EditEvent.f78394b.a(timerInfoV2T);
    }

    public final void D2(@NotNull List<View> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.G = list;
    }

    public final void E2() {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L).setEventKey(this.f26536c).show();
    }

    public final void F2(@NotNull LoadingDialog.AutoCloseListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L, listener).setEventKey(this.f26536c).show();
    }

    @Override // com.govee.mvvm.BaseActivity, com.govee.mvvm.base.activity.BaseVmActivity
    public void U1(@Nullable Bundle bundle) {
        g2();
        K0(com.govee.base_h71xx.R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        v2();
        u2();
        w2();
    }

    @Override // com.govee.mvvm.base.activity.BaseVmActivity
    public int V1() {
        return com.govee.base_h71xx.R.layout.h71xx_component_ac_set_time_v3_layout;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return com.govee.base_h71xx.R.id.ac_container;
    }

    @Override // com.govee.mvvm.BaseActivity
    protected void g2() {
        if (EventBus.getDefault().l(this)) {
            return;
        }
        EventBus.getDefault().s(this);
    }

    @Override // com.govee.mvvm.BaseActivity
    protected void h2() {
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o2(@NotNull View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((H71xxComponentAcSetTimeV3LayoutBinding) e2()).f76978w.addView(view);
        if (z2) {
            this.G.add(view);
        }
    }

    @Override // com.govee.mvvm.BaseActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        t2();
        h2();
        super.onDestroy();
        this.G.clear();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoDeleteCallbackEvent(@NotNull TimerInfoDeleteCallbackEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        t2();
        if (event.b()) {
            finish();
        } else {
            y1(R.string.b2light_set_switch_fail);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoV2UpdateEvent(@NotNull TimerInfoV2UpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        t2();
        if (event.c()) {
            if (event.e()) {
                finish();
            }
        } else if (event.d()) {
            y1(R.string.b2light_save_fail);
        }
    }

    public final void p2() {
        Iterator<T> it2 = this.G.iterator();
        while (it2.hasNext()) {
            Ext4ViewKt.visibleByBoolean((View) it2.next(), R1().t().getOpen());
        }
    }

    public void q2() {
        TimerInfoV2 timerInfoV2T = R1().t();
        F2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.m0
            @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
            public final void autoClose() {
                TimerSetV3Ac.r2(this.f78175a);
            }
        });
        TimerInfoDeleteEvent.f78385b.a(timerInfoV2T.getGroup());
    }

    @NotNull
    public final List<View> s2() {
        return this.G;
    }

    public final void t2() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void v2() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("intent_ac_timer_info");
        if (stringExtra != null) {
            R1().x((TimerInfoV2) JsonUtil.fromJson(stringExtra, TimerInfoV2.class));
        }
        String stringExtra2 = intent.getStringExtra("intent_ac_key_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        VM vmR1 = R1();
        String stringExtra3 = intent.getStringExtra("intent_ac_key_sku");
        vmR1.A(stringExtra3 != null ? stringExtra3 : "");
        R1().y(intent.getBooleanExtra("intent_ac_key_is_edit", false));
        R1().z(intent.getBooleanExtra(Constant.U, false));
        ((H71xxComponentAcSetTimeV3LayoutBinding) e2()).f76980y.setText(stringExtra2);
        TextView tvDelete = ((H71xxComponentAcSetTimeV3LayoutBinding) e2()).A;
        Intrinsics.checkNotNullExpressionValue(tvDelete, "tvDelete");
        Ext4ViewKt.visibleByBoolean(tvDelete, R1().w());
    }
}