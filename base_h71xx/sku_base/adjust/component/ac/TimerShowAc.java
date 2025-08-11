package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.govee.base2home.BaseRPEventActivity;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.h5.WebActivity;
import com.govee.base2home.iot.share.ShareController;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.Constant;
import com.govee.base2light.ac.timer.UpdateTimeEvent;
import com.govee.base2light.pact.AbsDeviceInfo;
import com.govee.base2light.view.RhythmGuideView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.ac.TimerSetAc;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoEditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoUpdateEvent;
import com.govee.base_h71xx.utils.decoration.ItemDecoration;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerShowAc extends BaseRPEventActivity {

    @NotNull
    public static final Companion W = new Companion(null);
    public static final long X = 30000;

    @NotNull
    public static final String Y = "intent_ac_timer_info_list";
    private RecyclerView B;
    private TimerShowAdapter G;
    private View H;
    private ImageView L;
    private TextView M;
    private boolean N;

    @Nullable
    private String Q;

    @Nullable
    private String R;
    private int T;

    @Nullable
    private String V;

    @NotNull
    private List<TimerInfo> P = new ArrayList();

    @Nullable
    private Integer S = 0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull List<TimerInfo> timeInfoList, @NotNull AbsDeviceInfo info) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(info, "info");
            TimerInfo.TimeInfoListContainer timeInfoListContainer = new TimerInfo.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, (Class<?>) TimerShowAc.class);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", info.sku);
            intent.putExtra("intent_ac_key_device", info.device);
            Boolean boolIsSupportIot = info.isSupportIot();
            Intrinsics.checkNotNullExpressionValue(boolIsSupportIot, "isSupportIot(...)");
            intent.putExtra(Constant.f35613m, boolIsSupportIot.booleanValue());
            context.startActivity(intent);
        }

        @JvmStatic
        public final void b(@NotNull Context context, @NotNull List<TimerInfo> timeInfoList, @NotNull AbsDeviceInfo info, int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(info, "info");
            TimerInfo.TimeInfoListContainer timeInfoListContainer = new TimerInfo.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, (Class<?>) TimerShowAc.class);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", info.sku);
            intent.putExtra("intent_ac_key_device", info.device);
            intent.putExtra(Constant.f35612l0, i2);
            Boolean boolIsSupportIot = info.isSupportIot();
            Intrinsics.checkNotNullExpressionValue(boolIsSupportIot, "isSupportIot(...)");
            intent.putExtra(Constant.f35613m, boolIsSupportIot.booleanValue());
            context.startActivity(intent);
        }

        @JvmStatic
        public final void c(@NotNull Context context, @NotNull List<TimerInfo> timeInfoList, @NotNull AbsDeviceInfo info, int i2, @NotNull String title) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(title, "title");
            TimerInfo.TimeInfoListContainer timeInfoListContainer = new TimerInfo.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, (Class<?>) TimerShowAc.class);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", info.sku);
            intent.putExtra("intent_ac_key_device", info.device);
            intent.putExtra(Constant.f35612l0, i2);
            Boolean boolIsSupportIot = info.isSupportIot();
            Intrinsics.checkNotNullExpressionValue(boolIsSupportIot, "isSupportIot(...)");
            intent.putExtra(Constant.f35613m, boolIsSupportIot.booleanValue());
            intent.putExtra("intent_ac_key_title", title);
            context.startActivity(intent);
        }

        @JvmStatic
        public final void d(@NotNull Context context, @NotNull List<TimerInfo> timeInfoList, @NotNull String sku, @NotNull String device, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            TimerInfo.TimeInfoListContainer timeInfoListContainer = new TimerInfo.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, (Class<?>) TimerShowAc.class);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", sku);
            intent.putExtra("intent_ac_key_device", device);
            intent.putExtra(Constant.f35613m, z2);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    @SuppressLint({"InflateParams"})
    private final View K2() {
        return new RhythmGuideView(this);
    }

    private final void L2() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    private final void M2() {
        TimerInfo.TimeInfoListContainer timeInfoListContainer;
        List<TimerInfo> list;
        this.Q = getIntent().getStringExtra("intent_ac_key_sku");
        this.R = getIntent().getStringExtra("intent_ac_key_device");
        this.S = Integer.valueOf(getIntent().getIntExtra(Constant.f35612l0, 0));
        this.N = getIntent().getBooleanExtra(Constant.f35613m, false);
        this.V = getIntent().getStringExtra("intent_ac_key_title");
        String stringExtra = getIntent().getStringExtra("intent_ac_timer_info_list");
        if (stringExtra != null && (timeInfoListContainer = (TimerInfo.TimeInfoListContainer) JsonUtil.fromJson(stringExtra, TimerInfo.TimeInfoListContainer.class)) != null && (list = timeInfoListContainer.getList()) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                this.P.addAll(list);
            }
        }
        UpdateTimeEvent.sendUpdateTimeEvent();
    }

    private final void N2() {
        this.B = (RecyclerView) findViewById(R.id.rv_timer_list);
        this.G = new TimerShowAdapter();
        RecyclerView recyclerView = this.B;
        TimerShowAdapter timerShowAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.B;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.addItemDecoration(new ItemDecoration(this, 0, 0, 6, null));
        RecyclerView recyclerView3 = this.B;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        TimerShowAdapter timerShowAdapter2 = this.G;
        if (timerShowAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowAdapter2 = null;
        }
        recyclerView3.setAdapter(timerShowAdapter2);
        TimerShowAdapter timerShowAdapter3 = this.G;
        if (timerShowAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowAdapter3 = null;
        }
        timerShowAdapter3.d(new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimerShowAc.O2(this.f78188c, ((Integer) obj).intValue());
            }
        });
        TimerShowAdapter timerShowAdapter4 = this.G;
        if (timerShowAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
        } else {
            timerShowAdapter = timerShowAdapter4;
        }
        timerShowAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.t0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TimerShowAc.P2(this.f78190c, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(TimerShowAc timerShowAc, int i2) {
        timerShowAc.V2();
        timerShowAc.U2(i2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(TimerShowAc timerShowAc, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        if (i2 >= timerShowAc.P.size()) {
            return;
        }
        String string = timerShowAc.getString(com.govee.ui.R.string.heater_4_h7130_timer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = timerShowAc.V;
        if (str != null && str.length() > 0) {
            string = timerShowAc.V;
            Intrinsics.checkNotNull(string);
        } else if (timerShowAc.N) {
            string = timerShowAc.getString(com.govee.ui.R.string.bbq_set_timer);
        }
        timerShowAc.P.get(i2).setGroup(i2);
        TimerSetAc.P.a(timerShowAc, timerShowAc.P.get(i2), string, true);
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
    private final void Q2() {
        ImageView imageView;
        Ext4ViewKt.setClick(this, R.id.btn_back, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerShowAc.R2(this.f78183c, view);
            }
        });
        this.L = (ImageView) findViewById(R.id.btn_add);
        this.M = (TextView) findViewById(R.id.title);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? string = getString(com.govee.ui.R.string.heater_4_h7130_timer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        objectRef.element = string;
        String str = this.V;
        if (str != null && str.length() > 0) {
            ?? r12 = this.V;
            Intrinsics.checkNotNull(r12);
            objectRef.element = r12;
        } else if (this.N) {
            objectRef.element = getString(com.govee.ui.R.string.timer_title);
        }
        TextView textView = this.M;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(WebActivity.T);
            textView = null;
        }
        textView.setText((CharSequence) objectRef.element);
        ImageView imageView2 = this.L;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAdd");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.r0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerShowAc.S2(this.f78185c, objectRef);
            }
        }, 1, null);
        this.H = findViewById(R.id.empty_container);
        N2();
        T2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(TimerShowAc timerShowAc, View view) {
        timerShowAc.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    public static final Unit S2(TimerShowAc timerShowAc, Ref.ObjectRef objectRef) {
        if (timerShowAc.P.size() < 10) {
            objectRef.element = timerShowAc.getString(com.govee.ui.R.string.heater_4_h7130_timer);
            String str = timerShowAc.V;
            if (str != null && str.length() > 0) {
                ?? r0 = timerShowAc.V;
                Intrinsics.checkNotNull(r0);
                objectRef.element = r0;
            } else if (timerShowAc.N) {
                objectRef.element = timerShowAc.getString(com.govee.ui.R.string.bbq_set_timer);
            }
            TimerSetAc.Companion.actionActivity$default(TimerSetAc.P, timerShowAc, new TimerInfo(timerShowAc.P.size(), false, false, (byte) 0, 0, 0, (byte) 0, 126, null), (String) objectRef.element, false, 8, null);
        }
        return Unit.f141676a;
    }

    private final void T2() {
        TimerShowAdapter timerShowAdapter;
        TimerShowAdapter timerShowAdapter2 = this.G;
        TimerShowAdapter timerShowAdapter3 = null;
        if (timerShowAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowAdapter2 = null;
        }
        timerShowAdapter2.setList(this.P);
        View view = this.H;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyContainer");
            view = null;
        }
        Ext4ViewKt.visibleByBoolean(view, this.P.isEmpty());
        ImageView imageView = this.L;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAdd");
            imageView = null;
        }
        Ext4ViewKt.visibleByBoolean(imageView, this.P.size() < 10);
        if (this.N) {
            if (this.P.size() < 10) {
                TimerShowAdapter timerShowAdapter4 = this.G;
                if (timerShowAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
                } else {
                    timerShowAdapter3 = timerShowAdapter4;
                }
                timerShowAdapter3.removeAllFooterView();
            } else if (!ShareController.f32975a.i(this.Q, this.R)) {
                TimerShowAdapter timerShowAdapter5 = this.G;
                if (timerShowAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
                    timerShowAdapter = null;
                } else {
                    timerShowAdapter = timerShowAdapter5;
                }
                BaseQuickAdapter.setFooterView$default(timerShowAdapter, K2(), 0, 0, 4, null);
            }
        }
        this.T = this.P.size();
    }

    private final void U2(int i2) {
        if (this.P.size() <= i2 || i2 == -1) {
            return;
        }
        this.P.get(i2).setGroup(i2);
        TimerInfo timerInfoClone = this.P.get(i2).clone();
        timerInfoClone.setEnable(!timerInfoClone.getEnable());
        timerInfoClone.setEnableAndSwitch(TimerInfo.Companion.e(timerInfoClone.getEnable(), timerInfoClone.getOpen()));
        TimerInfoEditEvent.f78387b.a(timerInfoClone);
    }

    private final void V2() {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L).setEventKey(this.f26536c).show();
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull List<TimerInfo> list, @NotNull AbsDeviceInfo absDeviceInfo) {
        W.a(context, list, absDeviceInfo);
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_ac_new_show_timer_v5;
    }

    @Override // com.govee.base2home.BaseRPEventActivity, com.govee.base2home.BaseRPActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        M2();
        Q2();
    }

    @Override // com.govee.base2home.BaseRPEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        L2();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoUpdateEvent(@NotNull TimerInfoUpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onTimerInfoUpdateEvent() " + event.b());
        }
        if (event.a() != -1) {
            int iA = event.a();
            Integer num = this.S;
            if (num == null || iA != num.intValue()) {
                return;
            }
        }
        if (!event.c()) {
            L2();
            return;
        }
        if (event.e()) {
            L2();
        }
        this.P.clear();
        this.P.addAll(event.b());
        T2();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull List<TimerInfo> list, @NotNull AbsDeviceInfo absDeviceInfo, int i2) {
        W.b(context, list, absDeviceInfo, i2);
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull List<TimerInfo> list, @NotNull AbsDeviceInfo absDeviceInfo, int i2, @NotNull String str) {
        W.c(context, list, absDeviceInfo, i2, str);
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull List<TimerInfo> list, @NotNull String str, @NotNull String str2, boolean z2) {
        W.d(context, list, str, str2, z2);
    }
}