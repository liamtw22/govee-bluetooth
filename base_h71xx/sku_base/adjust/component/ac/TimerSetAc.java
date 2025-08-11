package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.ui.AbsEventActivity;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteCallbackEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoEditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoUpdateEvent;
import com.govee.ui.dialog.ConfirmDialog;
import com.govee.ui.dialog.TimeDialogV2;
import com.ihoment.base2app.infra.LogInfra;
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
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nTimerSetAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerSetAc.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetAc\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,373:1\n1869#2,2:374\n*S KotlinDebug\n*F\n+ 1 TimerSetAc.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetAc\n*L\n114#1:374,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerSetAc extends AbsEventActivity {

    @NotNull
    public static final Companion P = new Companion(null);
    public static final long Q = 30000;

    @NotNull
    public static final String R = "intent_ac_timer_info";

    @NotNull
    public static final String S = "intent_ac_key_title";

    @NotNull
    public static final String T = "intent_ac_key_is_edit";
    private ImageView A;
    private TextView B;
    private ImageView G;
    private TextView H;
    private TextView L;
    private List<TextView> M;
    private TextView N;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private TimerInfo f78127x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f78128y;

    /* renamed from: z, reason: collision with root package name */
    private TextView f78129z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void actionActivity$default(Companion companion, Context context, TimerInfo timerInfo, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z2 = false;
            }
            companion.a(context, timerInfo, str, z2);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull TimerInfo timeInfo, @NotNull String title, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
            Intrinsics.checkNotNullParameter(title, "title");
            Intent intent = new Intent(context, (Class<?>) TimerSetAc.class);
            intent.putExtra("intent_ac_timer_info", JsonUtil.toJson(timeInfo));
            intent.putExtra("intent_ac_key_title", title);
            intent.putExtra("intent_ac_key_is_edit", z2);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void T1() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    private final void U1() {
        ImageView imageView = (ImageView) findViewById(R.id.btn_back);
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetAc.Y1(this.f78195c);
                }
            }, 1, null);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.btn_sure);
        if (imageView2 != null) {
            Ext4ViewKt.clickDelay$default(imageView2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetAc.Z1(this.f78206c);
                }
            }, 1, null);
        }
        TextView textView = this.N;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            textView = null;
        }
        Ext4ViewKt.clickDelay$default(textView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetAc.V1(this.f78176c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V1(final TimerSetAc timerSetAc) {
        ConfirmDialog.showConfirmDialog(timerSetAc, ResUtil.getString(com.govee.ui.R.string.confirm_remove_scheduling), ResUtil.getString(com.govee.ui.R.string.cancel), ResUtil.getString(com.govee.ui.R.string.confirm), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.q
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                TimerSetAc.W1(this.f78182a);
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W1(final TimerSetAc timerSetAc) {
        TimerInfo timerInfo = timerSetAc.f78127x;
        if (timerInfo != null) {
            timerSetAc.f78128y = true;
            timerSetAc.l2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.t
                @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
                public final void autoClose() {
                    TimerSetAc.X1(this.f78189a);
                }
            });
            TimerInfoDeleteEvent.f78385b.a(timerInfo.getGroup());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X1(TimerSetAc timerSetAc) {
        timerSetAc.k2(com.govee.ui.R.string.b2light_save_fail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1(TimerSetAc timerSetAc) {
        timerSetAc.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z1(final TimerSetAc timerSetAc) {
        TimerInfo timerInfo = timerSetAc.f78127x;
        if (timerInfo != null) {
            timerSetAc.f78128y = true;
            timerInfo.setEnable(true);
            timerInfo.setEnableAndSwitch(TimerInfo.Companion.e(timerInfo.getEnable(), timerInfo.getOpen()));
            timerSetAc.l2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.s
                @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
                public final void autoClose() {
                    TimerSetAc.a2(this.f78187a);
                }
            });
            TimerInfoEditEvent.f78387b.a(timerInfo);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(TimerSetAc timerSetAc) {
        timerSetAc.k2(com.govee.ui.R.string.b2light_save_fail);
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull TimerInfo timerInfo, @NotNull String str, boolean z2) {
        P.a(context, timerInfo, str, z2);
    }

    private final void b2() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("intent_ac_timer_info");
        if (stringExtra != null) {
            this.f78127x = (TimerInfo) JsonUtil.fromJson(stringExtra, TimerInfo.class);
        }
        TextView textView = this.f78129z;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        String stringExtra2 = intent.getStringExtra("intent_ac_key_title");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        textView.setText(stringExtra2);
        TextView textView3 = this.B;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchLabelTv");
            textView3 = null;
        }
        textView3.setText(getString(com.govee.ui.R.string.timer_status_cmd_des_open));
        TextView textView4 = this.H;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchLabelTv");
            textView4 = null;
        }
        textView4.setText(getString(com.govee.ui.R.string.timer_status_cmd_des_close));
        if (intent.getBooleanExtra("intent_ac_key_is_edit", false)) {
            TextView textView5 = this.N;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            } else {
                textView2 = textView5;
            }
            Ext4ViewKt.visible(textView2);
        } else {
            TextView textView6 = this.N;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            } else {
                textView2 = textView6;
            }
            Ext4ViewKt.gone(textView2);
        }
        p2();
    }

    private final void c2() {
        U1();
        e2();
        List<TextView> list = this.M;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list = null;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ((TextView) it2.next()).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimerSetAc.d2(this.f78184c, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d2(TimerSetAc timerSetAc, View view) {
        if (timerSetAc.f78127x != null) {
            view.setSelected(!view.isSelected());
            timerSetAc.m2();
        }
    }

    private final void e2() {
        ImageView imageView = this.A;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchIv");
            imageView = null;
        }
        TextView textView2 = this.B;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchLabelTv");
            textView2 = null;
        }
        Ext4ViewKt.setViewsClick(new View[]{imageView, textView2}, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetAc.f2(this.f78174c, view);
            }
        });
        ImageView imageView2 = this.G;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchIv");
            imageView2 = null;
        }
        TextView textView3 = this.H;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchLabelTv");
        } else {
            textView = textView3;
        }
        Ext4ViewKt.setViewsClick(new View[]{imageView2, textView}, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetAc.g2(this.f78178c, view);
            }
        });
        View viewFindViewById = findViewById(R.id.timer_showing_container);
        if (viewFindViewById != null) {
            Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetAc.h2(this.f78180c);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(TimerSetAc timerSetAc, View view) {
        TimerInfo timerInfo = timerSetAc.f78127x;
        if (timerInfo != null) {
            timerInfo.setOpen(true);
            timerInfo.setEnableAndSwitch(TimerInfo.Companion.e(timerInfo.getEnable(), timerInfo.getOpen()));
            timerSetAc.o2(timerInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(TimerSetAc timerSetAc, View view) {
        TimerInfo timerInfo = timerSetAc.f78127x;
        if (timerInfo != null) {
            timerInfo.setOpen(false);
            timerInfo.setEnableAndSwitch(TimerInfo.Companion.e(timerInfo.getEnable(), timerInfo.getOpen()));
            timerSetAc.o2(timerInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h2(final TimerSetAc timerSetAc) {
        final TimerInfo timerInfo = timerSetAc.f78127x;
        if (timerInfo != null) {
            TimeDialogV2.showTimeDialogV2(timerSetAc, timerInfo.getHour(), timerInfo.getMin(), timerSetAc.getString(com.govee.ui.R.string.heater_4_h7130_timer), new TimeDialogV2.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.u
                @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
                public final void onDone(int i2, int i3) {
                    TimerSetAc.i2(timerInfo, timerSetAc, i2, i3);
                }
            });
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(TimerInfo timerInfo, TimerSetAc timerSetAc, int i2, int i3) {
        timerInfo.setHour(i2);
        timerInfo.setMin(i3);
        TextView textView = timerSetAc.L;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTv");
            textView = null;
        }
        textView.setText(timerInfo.getDisplayTimeStr());
    }

    private final void j2() {
        this.f78129z = (TextView) findViewById(R.id.title);
        this.A = (ImageView) findViewById(R.id.type_1_choose);
        this.B = (TextView) findViewById(R.id.type_1_showing);
        this.G = (ImageView) findViewById(R.id.type_2_choose);
        this.H = (TextView) findViewById(R.id.type_2_showing);
        this.L = (TextView) findViewById(R.id.timer_showing);
        ArrayList arrayList = new ArrayList();
        this.M = arrayList;
        View viewFindViewById = findViewById(R.id.week_mon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        arrayList.add(viewFindViewById);
        List list = this.M;
        List list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list = null;
        }
        View viewFindViewById2 = findViewById(R.id.week_tue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        list.add(viewFindViewById2);
        List list3 = this.M;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list3 = null;
        }
        View viewFindViewById3 = findViewById(R.id.week_wed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        list3.add(viewFindViewById3);
        List list4 = this.M;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list4 = null;
        }
        View viewFindViewById4 = findViewById(R.id.week_thu);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        list4.add(viewFindViewById4);
        List list5 = this.M;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list5 = null;
        }
        View viewFindViewById5 = findViewById(R.id.week_fri);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        list5.add(viewFindViewById5);
        List list6 = this.M;
        if (list6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list6 = null;
        }
        View viewFindViewById6 = findViewById(R.id.week_sat);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        list6.add(viewFindViewById6);
        List<TextView> list7 = this.M;
        if (list7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
        } else {
            list2 = list7;
        }
        View viewFindViewById7 = findViewById(R.id.week_sun);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        list2.add(viewFindViewById7);
        this.N = (TextView) findViewById(R.id.tv_delete);
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        c2();
    }

    private final void k2(int i2) {
        if (this.f78128y) {
            this.f78128y = false;
            y1(i2);
        }
    }

    private final void l2(LoadingDialog.AutoCloseListener autoCloseListener) {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L, autoCloseListener).setEventKey(this.f26536c).show();
    }

    private final void m2() {
        int[] iArr = new int[7];
        int i2 = 0;
        while (true) {
            List<TextView> list = null;
            if (i2 >= 7) {
                break;
            }
            List<TextView> list2 = this.M;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            } else {
                list = list2;
            }
            iArr[i2] = list.get(i2).isSelected() ? 1 : 0;
            i2++;
        }
        TimerInfo timerInfo = this.f78127x;
        if (timerInfo != null) {
            timerInfo.setRepeat(NumUtil.getRepeat(iArr));
        }
        if (LogInfra.openLog()) {
            String str = this.f26536c;
            TimerInfo timerInfo2 = this.f78127x;
            LogInfra.Log.i(str, "repeat = " + (timerInfo2 != null ? Integer.valueOf(timerInfo2.getRepeat()) : null));
        }
    }

    private final void n2() {
        TimerInfo timerInfo = this.f78127x;
        if (timerInfo != null) {
            boolean[] repeatResult = NumUtil.getRepeatResult(timerInfo.getRepeat());
            int length = repeatResult.length;
            for (int i2 = 0; i2 < length; i2++) {
                List<TextView> list = this.M;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
                    list = null;
                }
                list.get(i2).setSelected(repeatResult[i2]);
            }
        }
    }

    private final void o2(TimerInfo timerInfo) {
        ImageView imageView = null;
        if (timerInfo.getOpen()) {
            ImageView imageView2 = this.A;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchIv");
                imageView2 = null;
            }
            imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_choose));
            ImageView imageView3 = this.G;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchIv");
            } else {
                imageView = imageView3;
            }
            imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
            return;
        }
        ImageView imageView4 = this.G;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchIv");
            imageView4 = null;
        }
        imageView4.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_choose));
        ImageView imageView5 = this.A;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchIv");
        } else {
            imageView = imageView5;
        }
        imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
    }

    private final void p2() {
        TimerInfo timerInfo = this.f78127x;
        if (timerInfo != null) {
            o2(timerInfo);
            TextView textView = this.L;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeTv");
                textView = null;
            }
            textView.setText(timerInfo.getDisplayTimeStr());
            n2();
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_component_ac_set_time_layout;
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        j2();
        b2();
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        TimeDialogV2.hideDialog("");
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoDeleteCallbackEvent(@NotNull TimerInfoDeleteCallbackEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onTimerInfoDeleteCallbackEvent() isSuc = " + event.b());
        }
        if (!event.b()) {
            T1();
            k2(com.govee.ui.R.string.b2light_set_switch_fail);
        } else if (this.f78128y) {
            T1();
            this.f78128y = false;
            finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoUpdateEvent(@NotNull TimerInfoUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onTimerInfoUpdateEvent() isSuc = " + event.c());
        }
        if (!event.c()) {
            T1();
            if (event.d()) {
                k2(com.govee.ui.R.string.b2light_save_fail);
            }
            this.f78128y = false;
            return;
        }
        if (event.e() && this.f78128y) {
            T1();
            this.f78128y = false;
            finish();
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}