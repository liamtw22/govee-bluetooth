package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.Constant;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxComponentAcShowTimeV3Binding;
import com.govee.base_h71xx.sku_base.adjust.component.ac.viewmodel.TimerShowViewModel;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2EditEvent;
import com.govee.base_h71xx.sku_base.adjust.notify_event.TimerInfoV2UpdateEvent;
import com.govee.base_h71xx.utils.decoration.ItemDecoration;
import com.govee.mvvm.BaseActivity;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JsonUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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

@SourceDebugExtension({"SMAP\nTimerShowV3Ac.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimerShowV3Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerShowV3Ac\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1878#2,3:194\n*S KotlinDebug\n*F\n+ 1 TimerShowV3Ac.kt\ncom/govee/base_h71xx/sku_base/adjust/component/ac/TimerShowV3Ac\n*L\n177#1:194,3\n*E\n"})
/* loaded from: classes9.dex */
public abstract class TimerShowV3Ac<VM extends TimerShowViewModel> extends BaseActivity<VM, H71xxComponentAcShowTimeV3Binding> {

    @NotNull
    public static final Companion H = new Companion(null);
    public static final long L = 30000;

    @NotNull
    public static final String M = "intent_ac_key_temp_unit";

    @Nullable
    private BaseQuickAdapter<TimerInfoV2, ?> G;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void actionActivity$default(Companion companion, Context context, Class cls, List list, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 16) != 0) {
                z2 = false;
            }
            companion.a(context, cls, list, str, z2);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull Class<?> cls, @NotNull List<TimerInfoV2> timeInfoList, @NotNull String sku, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "cls");
            Intrinsics.checkNotNullParameter(timeInfoList, "timeInfoList");
            Intrinsics.checkNotNullParameter(sku, "sku");
            TimerInfoV2.TimeInfoListContainer timeInfoListContainer = new TimerInfoV2.TimeInfoListContainer(timeInfoList);
            Intent intent = new Intent(context, cls);
            intent.putExtra("intent_ac_timer_info_list", JsonUtil.toJson(timeInfoListContainer));
            intent.putExtra("intent_ac_key_sku", sku);
            intent.putExtra(Constant.U, z2);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void actionActivity(@NotNull Context context, @NotNull Class<?> cls, @NotNull List<TimerInfoV2> list, @NotNull String str, boolean z2) {
        H.a(context, cls, list, str, z2);
    }

    private final void n2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p2() {
        ImageView btnBack = ((H71xxComponentAcShowTimeV3Binding) e2()).f76985p;
        Intrinsics.checkNotNullExpressionValue(btnBack, "btnBack");
        Ext4ViewKt.clickDelay$default(btnBack, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerShowV3Ac.q2(this.f78151c);
            }
        }, 1, null);
        ImageView btnAdd = ((H71xxComponentAcShowTimeV3Binding) e2()).f76984g;
        Intrinsics.checkNotNullExpressionValue(btnAdd, "btnAdd");
        Ext4ViewKt.clickDelay$default(btnAdd, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.c1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimerShowV3Ac.r2(this.f78154c);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q2(TimerShowV3Ac timerShowV3Ac) {
        timerShowV3Ac.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r2(TimerShowV3Ac timerShowV3Ac) {
        if (((TimerShowViewModel) timerShowV3Ac.R1()).v().size() >= 10) {
            return Unit.f141676a;
        }
        timerShowV3Ac.s2();
        return Unit.f141676a;
    }

    @Override // com.govee.mvvm.BaseActivity, com.govee.mvvm.base.activity.BaseVmActivity
    public void U1(@Nullable Bundle bundle) {
        g2();
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        o2();
        n2();
        p2();
    }

    @Override // com.govee.mvvm.base.activity.BaseVmActivity
    public int V1() {
        return R.layout.h71xx_component_ac_show_time_v3;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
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

    @Nullable
    public BaseQuickAdapter<TimerInfoV2, ?> k2() {
        return this.G;
    }

    public final void l2() {
        LoadingDialog.hideDialog(this.f26536c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m2(@NotNull RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        RecyclerView recyclerView = ((H71xxComponentAcShowTimeV3Binding) e2()).f76988x;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new ItemDecoration(this, 0, 0, 6, null));
        recyclerView.setAdapter(adapter);
    }

    public void o2() {
        TimerInfoV2.TimeInfoListContainer timeInfoListContainer;
        List<TimerInfoV2> list;
        Intent intent = getIntent();
        R1().A(String.valueOf(getIntent().getStringExtra("intent_ac_key_sku")));
        String stringExtra = intent.getStringExtra("intent_ac_timer_info_list");
        if (stringExtra != null && (timeInfoListContainer = (TimerInfoV2.TimeInfoListContainer) JsonUtil.fromJson(stringExtra, TimerInfoV2.TimeInfoListContainer.class)) != null && (list = timeInfoListContainer.getList()) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                R1().v().addAll(list);
            }
        }
        R1().y(intent.getBooleanExtra(Constant.U, false));
    }

    @Override // com.govee.mvvm.BaseActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        l2();
        h2();
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTimerInfoV2UpdateEvent(@NotNull TimerInfoV2UpdateEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        l2();
        if (event.c()) {
            R1().v().clear();
            int i2 = 0;
            for (Object obj : event.b()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((TimerInfoV2) obj).setGroup(i2);
                i2 = i3;
            }
            R1().v().addAll(event.b());
            t2();
        }
    }

    public abstract void s2();

    /* JADX WARN: Multi-variable type inference failed */
    protected final void t2() {
        BaseQuickAdapter<TimerInfoV2, ?> baseQuickAdapterK2 = k2();
        if (baseQuickAdapterK2 != null) {
            baseQuickAdapterK2.setList(R1().v());
        }
        RelativeLayout emptyContainer = ((H71xxComponentAcShowTimeV3Binding) e2()).f76986v;
        Intrinsics.checkNotNullExpressionValue(emptyContainer, "emptyContainer");
        Ext4ViewKt.visibleByBoolean(emptyContainer, R1().v().isEmpty());
        ImageView btnAdd = ((H71xxComponentAcShowTimeV3Binding) e2()).f76984g;
        Intrinsics.checkNotNullExpressionValue(btnAdd, "btnAdd");
        Ext4ViewKt.visibleByBoolean(btnAdd, R1().v().size() < 10);
    }

    protected final void u2(int i2) {
        w2();
        VM vmR1 = R1();
        vmR1.v().get(i2).setGroup(i2);
        TimerInfoV2 timerInfoV2DeepCopy = vmR1.v().get(i2).deepCopy();
        timerInfoV2DeepCopy.setEnable(!timerInfoV2DeepCopy.getEnable());
        timerInfoV2DeepCopy.setEnableAndSwitch(TimerInfoV2.Companion.transformEnableAndSwitch$default(TimerInfoV2.Companion, timerInfoV2DeepCopy.getEnable(), timerInfoV2DeepCopy.getOpen(), timerInfoV2DeepCopy.getNightLightSwitch(), timerInfoV2DeepCopy.getRewuSwitch(), false, 16, null));
        TimerInfoV2EditEvent.f78394b.a(timerInfoV2DeepCopy);
    }

    public void v2(@Nullable BaseQuickAdapter<TimerInfoV2, ?> baseQuickAdapter) {
        this.G = baseQuickAdapter;
    }

    public final void w2() {
        LoadingDialog.createDialog(this, com.ihoment.base2app.R.style.DialogDim, 30000L).setEventKey(this.f26536c).show();
    }
}