package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.ui.AbsEventActivity;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.Constant;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemTimerModeBinding;
import com.govee.base_h71xx.sku_base.adjust.component.TimerSupport;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteCallbackEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoDeleteEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2EditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2UpdateEvent;
import com.govee.base_h71xx.utils.UtlisKt;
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

@SourceDebugExtension({"SMAP\nTimerSetV2Ac.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerSetV2Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetV2Ac\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,493:1\n1869#2,2:494\n*S KotlinDebug\n*F\n+ 1 TimerSetV2Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerSetV2Ac\n*L\n165#1:494,2\n*E\n"})
/* loaded from: classes9.dex */
public final class TimerSetV2Ac extends AbsEventActivity {
    public static final long V0 = 30000;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public static final Companion f78130k0 = new Companion(null);
    private ImageView A;
    private TextView B;
    private ImageView G;
    private TextView H;
    private TextView L;
    private List<TextView> M;
    private View N;
    private RecyclerView P;
    private TextView Q;
    private ConstraintLayout R;
    private ImageView S;
    private TextView T;

    @Nullable
    private ModeAdapter V;
    private boolean X;
    private boolean Z;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private TimerInfoV2 f78131x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f78132y;

    /* renamed from: z, reason: collision with root package name */
    private TextView f78133z;

    @NotNull
    private String W = "";

    @NotNull
    private final List<Integer> Y = new ArrayList();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void actionActivity$default(Companion companion, Context context, TimerInfoV2 timerInfoV2, String str, String str2, Boolean bool, Boolean bool2, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                bool = Boolean.FALSE;
            }
            Boolean bool3 = bool;
            if ((i2 & 32) != 0) {
                bool2 = Boolean.FALSE;
            }
            companion.a(context, timerInfoV2, str, str2, bool3, bool2);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull TimerInfoV2 timeInfo, @NotNull String title, @NotNull String sku, @Nullable Boolean bool, @Nullable Boolean bool2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intent intent = new Intent(context, (Class<?>) TimerSetV2Ac.class);
            intent.putExtra("intent_ac_timer_info", JsonUtil.toJson(timeInfo));
            intent.putExtra("intent_ac_key_title", title);
            intent.putExtra("intent_ac_key_sku", sku);
            intent.putExtra("intent_ac_key_is_edit", bool);
            intent.putExtra(Constant.U, bool2);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public static final class ModeAdapter extends BaseQuickAdapter<Integer, BaseDataBindingHolder<H71xxItemTimerModeBinding>> {

        /* renamed from: a, reason: collision with root package name */
        private int f78134a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private String f78135b;

        public ModeAdapter() {
            super(R.layout.h71xx_item_timer_mode, null, 2, null);
            this.f78134a = -1;
        }

        protected void a(@NotNull BaseDataBindingHolder<H71xxItemTimerModeBinding> holder, int i2) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (-1 == getItemPosition(Integer.valueOf(i2))) {
                return;
            }
            UtlisKt.logd("AbsRhythmGearUI", "convert: " + JsonUtil.toJson(Integer.valueOf(i2)));
            H71xxItemTimerModeBinding h71xxItemTimerModeBinding = (H71xxItemTimerModeBinding) holder.getDataBinding();
            if (h71xxItemTimerModeBinding != null) {
                h71xxItemTimerModeBinding.f77218c.setText(TimerSupport.f78088a.k(this.f78135b, 0, i2));
                h71xxItemTimerModeBinding.f77218c.setSelected(holder.getLayoutPosition() == this.f78134a);
                h71xxItemTimerModeBinding.executePendingBindings();
            }
        }

        public final int b() {
            return this.f78134a;
        }

        @Nullable
        public final String c() {
            return this.f78135b;
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        public /* bridge */ /* synthetic */ void convert(BaseViewHolder baseViewHolder, Integer num) {
            a((BaseDataBindingHolder) baseViewHolder, num.intValue());
        }

        public final void d(int i2) {
            this.f78134a = i2;
        }

        public final void e(@Nullable String str) {
            this.f78135b = str;
        }
    }

    private final void V1() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void W1() {
        ModeAdapter modeAdapter = this.V;
        if (modeAdapter != null) {
            modeAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.a0
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    TimerSetV2Ac.X1(this.f78146c, baseQuickAdapter, view, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X1(TimerSetV2Ac timerSetV2Ac, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            if (timerSetV2Ac.Y.get(i2).intValue() <= 20) {
                timerInfoV2.setMode(1);
                timerInfoV2.setModeValue(timerSetV2Ac.Y.get(i2).intValue());
            } else {
                timerInfoV2.setMode(timerSetV2Ac.Y.get(i2).intValue() / 1000);
                timerInfoV2.setModeValue(timerSetV2Ac.Y.get(i2).intValue() % 1000);
            }
        }
        ModeAdapter modeAdapter = timerSetV2Ac.V;
        if (modeAdapter != null) {
            modeAdapter.d(i2);
        }
        ModeAdapter modeAdapter2 = timerSetV2Ac.V;
        if (modeAdapter2 != null) {
            modeAdapter2.notifyDataSetChanged();
        }
    }

    private final void Y1() {
        TextView textView;
        ConstraintLayout constraintLayout;
        ImageView imageView = (ImageView) findViewById(R.id.btn_back);
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetV2Ac.d2(this.f78153c);
                }
            }, 1, null);
        }
        ImageView imageView2 = (ImageView) findViewById(R.id.btn_sure);
        if (imageView2 != null) {
            Ext4ViewKt.clickDelay$default(imageView2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetV2Ac.e2(this.f78156c);
                }
            }, 1, null);
        }
        TextView textView2 = this.T;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            textView = null;
        } else {
            textView = textView2;
        }
        Ext4ViewKt.clickDelay$default(textView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetV2Ac.Z1(this.f78158c);
            }
        }, 1, null);
        ConstraintLayout constraintLayout2 = this.R;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootNightLight");
            constraintLayout = null;
        } else {
            constraintLayout = constraintLayout2;
        }
        Ext4ViewKt.clickDelay$default(constraintLayout, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerSetV2Ac.c2(this.f78160c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z1(final TimerSetV2Ac timerSetV2Ac) {
        ConfirmDialog.showConfirmDialog(timerSetV2Ac, ResUtil.getString(com.govee.ui.R.string.confirm_remove_scheduling), ResUtil.getString(com.govee.ui.R.string.cancel), ResUtil.getString(com.govee.ui.R.string.confirm), new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.b0
            @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
            public final void doDone() {
                TimerSetV2Ac.a2(this.f78150a);
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(final TimerSetV2Ac timerSetV2Ac) {
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            timerSetV2Ac.f78132y = true;
            timerSetV2Ac.r2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.y
                @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
                public final void autoClose() {
                    TimerSetV2Ac.b2(this.f78212a);
                }
            });
            TimerInfoDeleteEvent.f78385b.a(timerInfoV2.getGroup());
        }
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull TimerInfoV2 timerInfoV2, @NotNull String str, @NotNull String str2, @Nullable Boolean bool, @Nullable Boolean bool2) {
        f78130k0.a(context, timerInfoV2, str, str2, bool, bool2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b2(TimerSetV2Ac timerSetV2Ac) {
        timerSetV2Ac.q2(com.govee.ui.R.string.b2light_save_fail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c2(TimerSetV2Ac timerSetV2Ac) {
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        ImageView imageView = null;
        if (timerInfoV2 != null) {
            ImageView imageView2 = timerSetV2Ac.S;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivNightLightSwitch");
                imageView2 = null;
            }
            timerInfoV2.setNightLightSwitch(!imageView2.isSelected());
        }
        ImageView imageView3 = timerSetV2Ac.S;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNightLightSwitch");
        } else {
            imageView = imageView3;
        }
        TimerInfoV2 timerInfoV22 = timerSetV2Ac.f78131x;
        imageView.setSelected(timerInfoV22 != null && timerInfoV22.getNightLightSwitch());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d2(TimerSetV2Ac timerSetV2Ac) {
        timerSetV2Ac.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e2(final TimerSetV2Ac timerSetV2Ac) {
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            timerSetV2Ac.f78132y = true;
            timerInfoV2.setEnable(true);
            timerInfoV2.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), false, 16, null));
            if (!timerInfoV2.getOpen() && TimerSupport.f78088a.o(timerSetV2Ac.W)) {
                timerInfoV2.setMode(1);
                timerInfoV2.setModeValue(1);
            }
            timerInfoV2.setEdit(timerSetV2Ac.Z);
            timerSetV2Ac.r2(new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.z
                @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
                public final void autoClose() {
                    TimerSetV2Ac.f2(this.f78214a);
                }
            });
            TimerInfoV2EditEvent.f78394b.a(timerInfoV2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(TimerSetV2Ac timerSetV2Ac) {
        timerSetV2Ac.q2(com.govee.ui.R.string.b2light_save_fail);
    }

    private final void g2() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("intent_ac_timer_info");
        if (stringExtra != null) {
            this.f78131x = (TimerInfoV2) JsonUtil.fromJson(stringExtra, TimerInfoV2.class);
        }
        String stringExtra2 = intent.getStringExtra("intent_ac_key_sku");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.W = stringExtra2;
        boolean z2 = false;
        this.X = getIntent().getBooleanExtra(Constant.U, false);
        TextView textView = this.f78133z;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            textView = null;
        }
        String stringExtra3 = intent.getStringExtra("intent_ac_key_title");
        textView.setText(stringExtra3 != null ? stringExtra3 : "");
        TextView textView2 = this.B;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchLabelTv");
            textView2 = null;
        }
        textView2.setText(getString(com.govee.ui.R.string.timer_status_cmd_des_open));
        TextView textView3 = this.H;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchLabelTv");
            textView3 = null;
        }
        textView3.setText(getString(com.govee.ui.R.string.timer_status_cmd_des_close));
        this.Z = intent.getBooleanExtra("intent_ac_key_is_edit", false);
        TextView textView4 = this.T;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDelete");
            textView4 = null;
        }
        Ext4ViewKt.visibleByBoolean(textView4, this.Z);
        w2();
        ConstraintLayout constraintLayout = this.R;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootNightLight");
            constraintLayout = null;
        }
        Ext4ViewKt.visibleByBoolean(constraintLayout, TimerSupport.f78088a.n(this.W) == 1);
        ImageView imageView2 = this.S;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivNightLightSwitch");
        } else {
            imageView = imageView2;
        }
        TimerInfoV2 timerInfoV2 = this.f78131x;
        if (timerInfoV2 != null && timerInfoV2.getNightLightSwitch()) {
            z2 = true;
        }
        imageView.setSelected(z2);
    }

    private final void h2() {
        Y1();
        k2();
        List<TextView> list = this.M;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repeatViews");
            list = null;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            ((TextView) it2.next()).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimerSetV2Ac.i2(this.f78169c, view);
                }
            });
        }
        W1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(TimerSetV2Ac timerSetV2Ac, View view) {
        if (timerSetV2Ac.f78131x != null) {
            view.setSelected(!view.isSelected());
            timerSetV2Ac.t2();
        }
    }

    private final void j2() {
        this.N = findViewById(R.id.mode_container);
        this.P = (RecyclerView) findViewById(R.id.rvMode);
        this.V = new ModeAdapter();
        RecyclerView recyclerView = this.P;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMode");
            recyclerView = null;
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this) { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.TimerSetV2Ac$initRvMode$1
            {
                super(this, 0);
            }

            @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        RecyclerView recyclerView3 = this.P;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMode");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(this.V);
    }

    private final void k2() {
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
        Ext4ViewKt.setViewsClick(new View[]{imageView, textView2}, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetV2Ac.l2(this.f78163c, view);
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
        Ext4ViewKt.setViewsClick(new View[]{imageView2, textView}, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerSetV2Ac.m2(this.f78165c, view);
            }
        });
        View viewFindViewById = findViewById(R.id.timer_showing_container);
        if (viewFindViewById != null) {
            Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.i0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TimerSetV2Ac.n2(this.f78167c);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l2(TimerSetV2Ac timerSetV2Ac, View view) {
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            timerInfoV2.setOpen(true);
            timerInfoV2.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), false, 16, null));
            timerSetV2Ac.v2(timerInfoV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(TimerSetV2Ac timerSetV2Ac, View view) {
        TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            timerInfoV2.setOpen(false);
            timerInfoV2.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2.getEnable(), timerInfoV2.getOpen(), timerInfoV2.getNightLightSwitch(), timerInfoV2.getRewuSwitch(), false, 16, null));
            timerSetV2Ac.v2(timerInfoV2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n2(final TimerSetV2Ac timerSetV2Ac) {
        final TimerInfoV2 timerInfoV2 = timerSetV2Ac.f78131x;
        if (timerInfoV2 != null) {
            TimeDialogV2.showTimeDialogV2(timerSetV2Ac, timerInfoV2.getHour(), timerInfoV2.getMin(), timerSetV2Ac.getString(com.govee.ui.R.string.heater_4_h7130_timer), new TimeDialogV2.DoneListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.x
                @Override // com.govee.ui.dialog.TimeDialogV2.DoneListener
                public final void onDone(int i2, int i3) {
                    TimerSetV2Ac.o2(timerInfoV2, timerSetV2Ac, i2, i3);
                }
            });
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o2(TimerInfoV2 timerInfoV2, TimerSetV2Ac timerSetV2Ac, int i2, int i3) {
        timerInfoV2.setHour(i2);
        timerInfoV2.setMin(i3);
        TextView textView = timerSetV2Ac.L;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeTv");
            textView = null;
        }
        textView.setText(timerInfoV2.getDisplayTimeStr());
    }

    private final void p2() {
        this.f78133z = (TextView) findViewById(R.id.title);
        this.A = (ImageView) findViewById(R.id.type_1_choose);
        this.B = (TextView) findViewById(R.id.type_1_showing);
        this.G = (ImageView) findViewById(R.id.type_2_choose);
        this.H = (TextView) findViewById(R.id.type_2_showing);
        this.L = (TextView) findViewById(R.id.timer_showing);
        this.Q = (TextView) findViewById(R.id.mode_remind);
        this.R = (ConstraintLayout) findViewById(R.id.nightlight_container);
        this.S = (ImageView) findViewById(R.id.iv_nightlight_switch);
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
        this.T = (TextView) findViewById(R.id.tv_delete);
        j2();
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
    }

    private final void q2(int i2) {
        if (this.f78132y) {
            this.f78132y = false;
            y1(i2);
        }
    }

    private final void r2(LoadingDialog.AutoCloseListener autoCloseListener) {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L, autoCloseListener).setEventKey(this.f26536c).show();
    }

    private final void s2() {
        ModeAdapter modeAdapter;
        TimerInfoV2 timerInfoV2 = this.f78131x;
        if (timerInfoV2 != null) {
            TimerSupport timerSupport = TimerSupport.f78088a;
            Integer[] supportMode$default = TimerSupport.getSupportMode$default(timerSupport, this.W, this.X, null, 4, null);
            int modeValue = (!timerSupport.p(this.W) || timerInfoV2.getMode() > 1) ? timerInfoV2.getModeValue() + (timerInfoV2.getMode() * 1000) : timerInfoV2.getModeValue();
            int length = supportMode$default.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (supportMode$default[i2].intValue() == modeValue && (modeAdapter = this.V) != null) {
                    modeAdapter.d(i2);
                }
                this.Y.add(supportMode$default[i2]);
            }
            ModeAdapter modeAdapter2 = this.V;
            if (modeAdapter2 != null) {
                modeAdapter2.e(this.W);
            }
            ModeAdapter modeAdapter3 = this.V;
            if (modeAdapter3 != null) {
                modeAdapter3.setList(this.Y);
            }
        }
    }

    private final void t2() {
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
        TimerInfoV2 timerInfoV2 = this.f78131x;
        if (timerInfoV2 != null) {
            timerInfoV2.setRepeat(NumUtil.getRepeat(iArr));
        }
        if (LogInfra.openLog()) {
            String str = this.f26536c;
            TimerInfoV2 timerInfoV22 = this.f78131x;
            LogInfra.Log.i(str, "repeat = " + (timerInfoV22 != null ? Integer.valueOf(timerInfoV22.getRepeat()) : null));
        }
    }

    private final void u2() {
        TimerInfoV2 timerInfoV2 = this.f78131x;
        if (timerInfoV2 != null) {
            boolean[] repeatResult = NumUtil.getRepeatResult(timerInfoV2.getRepeat());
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

    private final void v2(TimerInfoV2 timerInfoV2) {
        View view = null;
        if (timerInfoV2.getOpen()) {
            ImageView imageView = this.A;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchIv");
                imageView = null;
            }
            imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_choose));
            ImageView imageView2 = this.G;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchIv");
                imageView2 = null;
            }
            imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
            View view2 = this.N;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modeContainer");
            } else {
                view = view2;
            }
            Ext4ViewKt.visible(view);
            return;
        }
        ImageView imageView3 = this.G;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOffSwitchIv");
            imageView3 = null;
        }
        imageView3.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_choose));
        ImageView imageView4 = this.A;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeOnSwitchIv");
            imageView4 = null;
        }
        imageView4.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
        View view3 = this.N;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modeContainer");
        } else {
            view = view3;
        }
        Ext4ViewKt.gone(view);
    }

    private final void w2() {
        TimerInfoV2 timerInfoV2 = this.f78131x;
        if (timerInfoV2 != null) {
            v2(timerInfoV2);
            String strH = TimerSupport.f78088a.h(this.W, this.X);
            TextView textView = null;
            if (strH != null) {
                TextView textView2 = this.Q;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvModeRemind");
                    textView2 = null;
                }
                Ext4ViewKt.visible(textView2);
                TextView textView3 = this.Q;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvModeRemind");
                    textView3 = null;
                }
                textView3.setText(strH);
            } else {
                TextView textView4 = this.Q;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvModeRemind");
                    textView4 = null;
                }
                Ext4ViewKt.gone(textView4);
            }
            TextView textView5 = this.L;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeTv");
            } else {
                textView = textView5;
            }
            textView.setText(timerInfoV2.getDisplayTimeStr());
            u2();
            s2();
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_component_ac_set_time_v2_layout;
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        p2();
        h2();
        g2();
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
            V1();
            q2(com.govee.ui.R.string.b2light_set_switch_fail);
        } else if (this.f78132y) {
            V1();
            this.f78132y = false;
            finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoV2UpdateEvent(@NotNull TimerInfoV2UpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onTimerInfoUpdateEvent() isSuc = " + event.c());
        }
        if (!event.c()) {
            V1();
            if (event.d()) {
                q2(com.govee.ui.R.string.b2light_save_fail);
            }
            this.f78132y = false;
            return;
        }
        if (event.e() && this.f78132y) {
            V1();
            this.f78132y = false;
            finish();
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}