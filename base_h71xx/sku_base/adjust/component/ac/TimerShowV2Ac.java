package com.govee.base_h71xx.sku_base.adjust.component.ac;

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
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.Constant;
import com.govee.base2light.ac.timer.UpdateTimeEvent;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.TimerSupport;
import com.govee.base_h71xx.sku_base.adjust.component.ac.TimerSetV2Ac;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2EditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2UpdateEvent;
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
public final class TimerShowV2Ac extends BaseRPEventActivity {

    @NotNull
    public static final Companion T = new Companion(null);
    public static final long V = 30000;
    private RecyclerView B;
    private TimerShowV2Adapter G;
    private View H;
    private ImageView L;
    private TextView M;

    @Nullable
    private String P;
    private boolean R;
    private int S;

    @NotNull
    private List<TimerInfoV2> N = new ArrayList();

    @Nullable
    private Integer Q = 0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void actionActivity$default(Companion companion, Context context, List list, String str, Boolean bool, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                bool = Boolean.FALSE;
            }
            companion.a(context, list, str, bool);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull List<TimerInfoV2> timeInfoList, @NotNull String sku, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(sku, "sku");
            TimerInfoV2.TimeInfoListContainer timeInfoListContainer = new TimerInfoV2.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, (Class<?>) TimerShowV2Ac.class);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", sku);
            intent.putExtra(Constant.U, bool);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void K2() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    private final void L2() {
        TimerInfoV2.TimeInfoListContainer timeInfoListContainer;
        List<TimerInfoV2> list;
        this.P = getIntent().getStringExtra("intent_ac_key_sku");
        this.Q = Integer.valueOf(getIntent().getIntExtra(Constant.f35612l0, 0));
        this.R = getIntent().getBooleanExtra(Constant.U, false);
        String stringExtra = getIntent().getStringExtra("intent_ac_timer_info_list");
        if (stringExtra != null && (timeInfoListContainer = (TimerInfoV2.TimeInfoListContainer) JsonUtil.fromJson(stringExtra, TimerInfoV2.TimeInfoListContainer.class)) != null && (list = timeInfoListContainer.getList()) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                this.N.addAll(list);
            }
        }
        UpdateTimeEvent.sendUpdateTimeEvent();
    }

    private final void M2() {
        this.B = (RecyclerView) findViewById(R.id.rv_timer_list);
        TimerShowV2Adapter timerShowV2Adapter = null;
        TimerShowV2Adapter timerShowV2Adapter2 = new TimerShowV2Adapter(null, 1, null);
        this.G = timerShowV2Adapter2;
        timerShowV2Adapter2.f(this.P);
        RecyclerView recyclerView = this.B;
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
        TimerShowV2Adapter timerShowV2Adapter3 = this.G;
        if (timerShowV2Adapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowV2Adapter3 = null;
        }
        recyclerView3.setAdapter(timerShowV2Adapter3);
        TimerShowV2Adapter timerShowV2Adapter4 = this.G;
        if (timerShowV2Adapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowV2Adapter4 = null;
        }
        timerShowV2Adapter4.e(new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimerShowV2Ac.N2(this.f78213c, ((Integer) obj).intValue());
            }
        });
        TimerShowV2Adapter timerShowV2Adapter5 = this.G;
        if (timerShowV2Adapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
        } else {
            timerShowV2Adapter = timerShowV2Adapter5;
        }
        timerShowV2Adapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.z0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TimerShowV2Ac.O2(this.f78215c, baseQuickAdapter, view, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(TimerShowV2Ac timerShowV2Ac, int i2) {
        timerShowV2Ac.U2();
        timerShowV2Ac.T2(i2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(TimerShowV2Ac timerShowV2Ac, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        if (i2 >= timerShowV2Ac.N.size()) {
            return;
        }
        String string = timerShowV2Ac.getString(com.govee.ui.R.string.heater_4_h7130_timer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        timerShowV2Ac.N.get(i2).setGroup(i2);
        TimerSetV2Ac.Companion companion = TimerSetV2Ac.f78130k0;
        TimerInfoV2 timerInfoV2 = timerShowV2Ac.N.get(i2);
        String str = timerShowV2Ac.P;
        Intrinsics.checkNotNull(str);
        companion.a(timerShowV2Ac, timerInfoV2, string, str, Boolean.TRUE, Boolean.valueOf(timerShowV2Ac.R));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
    private final void P2() {
        ImageView imageView;
        Ext4ViewKt.setClick(this, R.id.btn_back, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerShowV2Ac.Q2(this.f78207c, view);
            }
        });
        this.L = (ImageView) findViewById(R.id.btn_add);
        this.M = (TextView) findViewById(R.id.title);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? string = getString(com.govee.ui.R.string.heater_4_h7130_timer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        objectRef.element = string;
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
        Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.x0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerShowV2Ac.R2(this.f78210c, objectRef);
            }
        }, 1, null);
        this.H = findViewById(R.id.empty_container);
        M2();
        S2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(TimerShowV2Ac timerShowV2Ac, View view) {
        timerShowV2Ac.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public static final Unit R2(TimerShowV2Ac timerShowV2Ac, Ref.ObjectRef objectRef) {
        if (timerShowV2Ac.N.size() < 10) {
            objectRef.element = timerShowV2Ac.getString(com.govee.ui.R.string.heater_4_h7130_timer);
            TimerSetV2Ac.Companion companion = TimerSetV2Ac.f78130k0;
            int size = timerShowV2Ac.N.size();
            TimerSupport timerSupport = TimerSupport.f78088a;
            String str = timerShowV2Ac.P;
            if (str == null) {
                str = "";
            }
            int iA = timerSupport.a(str);
            String str2 = timerShowV2Ac.P;
            TimerInfoV2 timerInfoV2 = new TimerInfoV2(size, false, false, (byte) 0, 0, 0, (byte) 0, iA, timerSupport.b(str2 != null ? str2 : ""), 126, null);
            String str3 = (String) objectRef.element;
            String str4 = timerShowV2Ac.P;
            Intrinsics.checkNotNull(str4);
            TimerSetV2Ac.Companion.actionActivity$default(companion, timerShowV2Ac, timerInfoV2, str3, str4, null, Boolean.valueOf(timerShowV2Ac.R), 16, null);
        }
        return Unit.f141676a;
    }

    private final void S2() {
        TimerShowV2Adapter timerShowV2Adapter = this.G;
        ImageView imageView = null;
        if (timerShowV2Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showAdapter");
            timerShowV2Adapter = null;
        }
        timerShowV2Adapter.setList(this.N);
        View view = this.H;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyContainer");
            view = null;
        }
        Ext4ViewKt.visibleByBoolean(view, this.N.isEmpty());
        ImageView imageView2 = this.L;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAdd");
        } else {
            imageView = imageView2;
        }
        Ext4ViewKt.visibleByBoolean(imageView, this.N.size() < 10);
        this.S = this.N.size();
    }

    private final void T2(int i2) {
        if (this.N.size() <= i2 || i2 == -1) {
            return;
        }
        this.N.get(i2).setGroup(i2);
        TimerInfoV2 timerInfoV2DeepCopy = this.N.get(i2).deepCopy();
        timerInfoV2DeepCopy.setEnable(!timerInfoV2DeepCopy.getEnable());
        timerInfoV2DeepCopy.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2DeepCopy.getEnable(), timerInfoV2DeepCopy.getOpen(), timerInfoV2DeepCopy.getNightLightSwitch(), timerInfoV2DeepCopy.getRewuSwitch(), false, 16, null));
        TimerInfoV2EditEvent.f78394b.a(timerInfoV2DeepCopy);
    }

    private final void U2() {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L).setEventKey(this.f26536c).show();
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull List<TimerInfoV2> list, @NotNull String str, @Nullable Boolean bool) {
        T.a(context, list, str, bool);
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
        L2();
        P2();
    }

    @Override // com.govee.base2home.BaseRPEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        K2();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoV2UpdateEvent(@NotNull TimerInfoV2UpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onTimerInfoV2UpdateEvent() " + event.b());
        }
        if (event.a() != -1) {
            int iA = event.a();
            Integer num = this.Q;
            if (num == null || iA != num.intValue()) {
                return;
            }
        }
        if (!event.c()) {
            K2();
            return;
        }
        if (event.e()) {
            K2();
        }
        this.N.clear();
        this.N.addAll(event.b());
        S2();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}