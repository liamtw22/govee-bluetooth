package com.govee.base_h71xx.light71xx.delegate;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.govee.base2home.custom.GridSpacingItemDecoration;
import com.govee.base2home.util.ClickUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ac.diy.v3.Util4Diy;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base2light.light.v1.AbsSpeedScenesFragment;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base2light.pact.newdetail.content.scene.AbsSceneAdapter;
import com.govee.base2light.pact.newdetail.content.scene.Adapter4Scene;
import com.govee.base2light.pact.newdetail.content.scene.Adapter4ScenePage;
import com.govee.base2light.pact.newdetail.content.scene.SceneDataVM;
import com.govee.base2light.pact.newdetail.content.scene.ScenesTypeAdapter;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxDelegateSceneModeBinding;
import com.govee.base_h71xx.light71xx.delegate.bean.LightBasicInfo;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUIType;
import com.govee.base_h71xx.light71xx.delegate.bean.LightScene;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.CaughtRunnable;
import com.ihoment.base2app.util.JsonUtil;
import com.ihoment.base2app.util.ThreadPoolUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDelegateSceneMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,578:1\n63#2,4:579\n63#2,4:583\n63#2,4:587\n63#2,4:591\n63#2,4:595\n63#2,4:599\n63#2,4:603\n63#2,4:607\n63#2,4:611\n70#2,4:615\n63#2,4:619\n63#2,4:623\n63#2,4:627\n63#2,4:631\n63#2,4:637\n63#2,4:641\n63#2,4:645\n63#2,4:649\n63#2,4:653\n63#2,4:657\n63#2,4:661\n63#2,4:665\n1869#3,2:635\n*S KotlinDebug\n*F\n+ 1 DelegateSceneMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateSceneMode\n*L\n117#1:579,4\n150#1:583,4\n221#1:587,4\n278#1:591,4\n282#1:595,4\n309#1:599,4\n339#1:603,4\n419#1:607,4\n446#1:611,4\n452#1:615,4\n474#1:619,4\n498#1:623,4\n504#1:627,4\n528#1:631,4\n545#1:637,4\n548#1:641,4\n154#1:645,4\n184#1:649,4\n190#1:653,4\n195#1:657,4\n200#1:661,4\n206#1:665,4\n529#1:635,2\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateSceneMode extends BaseViewDelegate {

    @NotNull
    private final Handler A;

    @NotNull
    private final Lazy B;

    @NotNull
    private final List<Integer> G;

    @NotNull
    private final Lazy H;
    private int L;

    @NotNull
    private final List<AbsSpeedScenesFragment.ScenesType> M;

    @Nullable
    private Adapter4ScenePage N;
    private int P;

    @NotNull
    private List<CategoryV1> Q;
    private int R;

    @NotNull
    private final CaughtRunnable S;
    private int T;

    @NotNull
    private final ArrayList<Integer> V;

    @NotNull
    private final Lazy W;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AppCompatActivity f77410w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final ViewGroup f77411x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private BleIotInfo f77412y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private ISceneModeBehavior f77413z;

    public interface ISceneModeBehavior {

        public static final class DefaultImpls {
            public static boolean isShowNewRed(@NotNull ISceneModeBehavior iSceneModeBehavior) {
                return true;
            }
        }

        void applyScene(boolean z2, @NotNull CategoryV1.SceneV1 sceneV1);

        @Nullable
        MutableLiveData<LightBasicInfo> getLightBasicInfoLiveData();

        @NotNull
        H71xxSceneDataVM getVM(@NotNull AppCompatActivity appCompatActivity);

        boolean isShowNewRed();

        @Nullable
        MutableLiveData<LightScene> lightSceneLiveData();
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77414a;

        static {
            int[] iArr = new int[BaseViewModel.LoadStatus.values().length];
            try {
                iArr[BaseViewModel.LoadStatus.loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseViewModel.LoadStatus.success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f77414a = iArr;
        }
    }

    public DelegateSceneMode(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo, @NotNull ISceneModeBehavior behavior) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.f77410w = ac;
        this.f77411x = container;
        this.f77412y = bleIotInfo;
        this.f77413z = behavior;
        this.A = new Handler(Looper.getMainLooper());
        this.B = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.m0(this.f77515c);
            }
        });
        this.G = new LinkedList();
        this.H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.n0();
            }
        });
        this.L = -1;
        this.M = new ArrayList();
        this.P = -1;
        this.Q = new ArrayList();
        this.R = -1;
        this.S = new CaughtRunnable() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode$freshSingleCategoryRun$1
            @Override // com.ihoment.base2app.util.CaughtRunnable
            @SuppressLint({"NotifyDataSetChanged"})
            protected void runSafe() {
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77415c.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "runSafe() ");
                }
                Adapter4ScenePage adapter4ScenePage = this.f77415c.N;
                if (adapter4ScenePage != null) {
                    adapter4ScenePage.r(this.f77415c.L);
                }
                this.f77415c.O();
            }
        };
        this.V = new ArrayList<>();
        this.W = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.N(this.f77519c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxDelegateSceneModeBinding N(DelegateSceneMode delegateSceneMode) {
        return H71xxDelegateSceneModeBinding.bind(LayoutInflater.from(delegateSceneMode.f77410w).inflate(R.layout.h71xx_delegate_scene_mode, (ViewGroup) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        this.V.clear();
        int iT = T();
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "calculateViewPagerSubHeight() oneLineH = " + iT);
        }
        Iterator<T> it2 = this.Q.iterator();
        while (it2.hasNext()) {
            List<CategoryV1.SceneV1> list = ((CategoryV1) it2.next()).scenes;
            if (list == null || list.isEmpty()) {
                this.V.add(Integer.valueOf(AppUtil.dp4WidthDef(240.0f)));
            } else {
                this.V.add(Integer.valueOf(((int) Math.ceil(r2.scenes.size() / 4.0f)) * iT));
            }
        }
        o0(this.L);
    }

    private final void P(int i2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "centerTab() pos = " + i2 + " ");
        }
        RecyclerView recyclerView = S().f77040x;
        int width = recyclerView.getWidth();
        if (width <= 0) {
            width = (AppUtil.getScreenWidth() * 270) / 375;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        Util4Diy.centerTab(i2, (LinearLayoutManager) layoutManager, width, recyclerView);
    }

    private final void Q() {
        CategoryV1.SceneV1 sceneV1;
        H71xxDelegateSceneModeBinding h71xxDelegateSceneModeBindingS = S();
        this.M.clear();
        int size = this.Q.size();
        for (int i2 = 0; i2 < size; i2++) {
            CategoryV1 categoryV1 = this.Q.get(i2);
            String str = categoryV1.categoryName;
            if (str == null) {
                str = "";
            }
            this.M.add(new AbsSpeedScenesFragment.ScenesType(str, this.f77413z.isShowNewRed() && SceneDataVM.showCategoryRedPoint$default(U(), categoryV1, false, 2, null)));
            List<CategoryV1.SceneV1> list = categoryV1.scenes;
            if (list != null) {
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    if (KtExtKt.inSize(list, Integer.valueOf(i3)) && (sceneV1 = list.get(i3)) != null) {
                        sceneV1.showNew = this.f77413z.isShowNewRed() && U().N1(sceneV1.sceneId, sceneV1.createTime, false);
                    }
                }
            }
        }
        RecyclerView rvType = h71xxDelegateSceneModeBindingS.f77040x;
        Intrinsics.checkNotNullExpressionValue(rvType, "rvType");
        Ext4ViewKt.visibleByBoolean(rvType, this.M.size() > 1);
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "changeItems()  viewpage设置数据  typeList.size = " + this.M.size() + " ; categoryList = " + this.Q.size());
        }
        Adapter4ScenePage adapter4ScenePage = this.N;
        if (adapter4ScenePage != null) {
            adapter4ScenePage.setList(this.Q);
        }
        V().setList(this.M);
        O();
    }

    private final void R(int i2) {
        CategoryV1.SceneV1 sceneV1;
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "chooseSubTab() 切换选中tab  position = " + i2);
        }
        int size = U().s0().size();
        if (i2 < 0 || i2 >= this.M.size() || i2 >= size) {
            String strE2 = e();
            Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(strE2, "chooseSubTab() 数据异常");
                return;
            }
            return;
        }
        S();
        if (!this.G.contains(Integer.valueOf(i2))) {
            this.G.add(Integer.valueOf(i2));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<CategoryV1> list = this.Q;
        if (i2 < list.size()) {
            if (this.f77413z.isShowNewRed()) {
                V().getItem(i2).c(false);
                SceneDataVM.updateLocalCategoryUpdateTime$default(U(), list.get(i2).categoryId, jCurrentTimeMillis, 0, 4, null);
            }
            V().d(i2);
            String strE3 = e();
            Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strE3, "chooseSubTab() " + JsonUtil.toJson(this.M));
            }
            V().setList(this.M);
            if (this.f77413z.isShowNewRed() && KtExtKt.inSize(list, Integer.valueOf(this.L))) {
                List<CategoryV1.SceneV1> list2 = list.get(this.L).scenes;
                int size2 = list2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Intrinsics.checkNotNull(list2);
                    if (KtExtKt.inSize(list2, Integer.valueOf(i3)) && (sceneV1 = list2.get(i3)) != null && sceneV1.showNew) {
                        U().R1(sceneV1.sceneId, jCurrentTimeMillis);
                        sceneV1.showNew = false;
                    }
                }
            }
        }
        P(i2);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strE4 = e();
        Intrinsics.checkNotNullExpressionValue(strE4, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE4, "chooseSubTab() currentItem = " + i2);
        }
    }

    private final H71xxDelegateSceneModeBinding S() {
        return (H71xxDelegateSceneModeBinding) this.W.getValue();
    }

    private final int T() {
        return AppUtil.dp4WidthDef(111.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final H71xxSceneDataVM U() {
        return (H71xxSceneDataVM) this.B.getValue();
    }

    private final ScenesTypeAdapter V() {
        return (ScenesTypeAdapter) this.H.getValue();
    }

    private final void W() {
        final H71xxDelegateSceneModeBinding h71xxDelegateSceneModeBindingS = S();
        TextView tvRetry = h71xxDelegateSceneModeBindingS.A;
        Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
        Ext4ViewKt.clickDelay$default(tvRetry, 0L, new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.X(h71xxDelegateSceneModeBindingS, this);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(H71xxDelegateSceneModeBinding h71xxDelegateSceneModeBinding, DelegateSceneMode delegateSceneMode) {
        ProgressBar pgbLoading = h71xxDelegateSceneModeBinding.f77039w;
        Intrinsics.checkNotNullExpressionValue(pgbLoading, "pgbLoading");
        Ext4ViewKt.visible(pgbLoading);
        NestedScrollView groupNetFail = h71xxDelegateSceneModeBinding.f77036g;
        Intrinsics.checkNotNullExpressionValue(groupNetFail, "groupNetFail");
        Ext4ViewKt.gone(groupNetFail);
        SceneDataVM.getNewScenes$default(delegateSceneMode.U(), null, null, null, 7, null);
        return Unit.f141676a;
    }

    private final void Y() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "initObserver() sceneDataVM = " + U());
        }
        final H71xxSceneDataVM h71xxSceneDataVMU = U();
        MutableLiveData<LightBasicInfo> lightBasicInfoLiveData = this.f77413z.getLightBasicInfoLiveData();
        if (lightBasicInfoLiveData != null) {
            lightBasicInfoLiveData.observe(this.f77410w, new DelegateSceneMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DelegateSceneMode.d0(this.f77521c, h71xxSceneDataVMU, (LightBasicInfo) obj);
                }
            }));
        }
        this.f77410w.getLifecycle().addObserver(new DelegateSceneMode$initObserver$2$2(this, h71xxSceneDataVMU));
        h71xxSceneDataVMU.d().observe(this.f77410w, new DelegateSceneMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateSceneMode.Z(h71xxSceneDataVMU, this, (BaseViewModel.LoadStatus) obj);
            }
        }));
        MutableLiveData<LightScene> mutableLiveDataLightSceneLiveData = this.f77413z.lightSceneLiveData();
        if (mutableLiveDataLightSceneLiveData != null) {
            mutableLiveDataLightSceneLiveData.observeForever(new DelegateSceneMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DelegateSceneMode.a0(this.f77525c, h71xxSceneDataVMU, (LightScene) obj);
                }
            }));
        }
        h71xxSceneDataVMU.q0().observe(this.f77410w, new DelegateSceneMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateSceneMode.b0(h71xxSceneDataVMU, this, (CategoryV1) obj);
            }
        }));
        h71xxSceneDataVMU.U().observe(this.f77410w, new DelegateSceneMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateSceneMode.c0(h71xxSceneDataVMU, this, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(H71xxSceneDataVM h71xxSceneDataVM, DelegateSceneMode delegateSceneMode, BaseViewModel.LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "initObserver()  加载状态更新 loadStatus = " + KtExtKt.toJson(loadStatus) + " ");
        }
        delegateSceneMode.l0(loadStatus);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(DelegateSceneMode delegateSceneMode, H71xxSceneDataVM h71xxSceneDataVM, LightScene lightScene) {
        CategoryV1.SceneV1 sceneV1J0 = delegateSceneMode.U().J0(lightScene.getSceneCode());
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "initObserver(). getCurApplySceneLiveData()   选中的场景 selectScene = " + (sceneV1J0 != null ? KtExtKt.toJson(sceneV1J0) : null) + " ");
        }
        if (sceneV1J0 == null) {
            q0(delegateSceneMode, 0, false, 2, null);
        } else {
            int i2 = sceneV1J0.sceneCategoryPos;
            if (i2 != delegateSceneMode.L) {
                q0(delegateSceneMode, i2, false, 2, null);
                String strG2 = h71xxSceneDataVM.g();
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strG2, "initObserver() getCurApplySceneLiveData()  切换viewpagerItem ");
                }
            }
        }
        delegateSceneMode.s0(lightScene.getSceneCode());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(H71xxSceneDataVM h71xxSceneDataVM, DelegateSceneMode delegateSceneMode, CategoryV1 categoryV1) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "initObserver()  刷新当前Category界面及场景速度 refreshSingleCategory  = " + categoryV1);
        }
        ThreadPoolUtil.runInUIThreadDelayed(delegateSceneMode.S, 0);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(H71xxSceneDataVM h71xxSceneDataVM, DelegateSceneMode delegateSceneMode, Integer num) {
        int iL0 = h71xxSceneDataVM.L0();
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "initObserver() 选中分组更新 curSelectCategoryId  = " + num + " ； position = " + iL0);
        }
        if (iL0 == 0) {
            return Unit.f141676a;
        }
        if (delegateSceneMode.P < 0) {
            q0(delegateSceneMode, iL0, false, 2, null);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(DelegateSceneMode delegateSceneMode, H71xxSceneDataVM h71xxSceneDataVM, LightBasicInfo lightBasicInfo) {
        if (!delegateSceneMode.d()) {
            return Unit.f141676a;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "切换模式  当前模式 curOpMode = " + lightBasicInfo);
        }
        return Unit.f141676a;
    }

    private final void e0() {
        H71xxDelegateSceneModeBinding h71xxDelegateSceneModeBindingS = S();
        V().setList(this.M);
        V().setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.n
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                DelegateSceneMode.f0(this.f77520c, baseQuickAdapter, view, i2);
            }
        });
        h71xxDelegateSceneModeBindingS.f77040x.setLayoutManager(new LinearLayoutManager(this.f77410w, 0, false));
        h71xxDelegateSceneModeBindingS.f77040x.setAdapter(V());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(DelegateSceneMode delegateSceneMode, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        delegateSceneMode.P = i2;
        q0(delegateSceneMode, i2, false, 2, null);
    }

    private final void g0() {
        RecyclerView recyclerView;
        ViewPager2 viewPager2 = S().B;
        String sku = this.f77412y.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = this.f77412y.device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        Adapter4ScenePage adapter4ScenePage = new Adapter4ScenePage(sku, device, false, null, this.Q, Integer.valueOf(this.R), new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.h0();
            }
        }, new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateSceneMode.i0();
            }
        }, 0, new Function4() { // from class: com.govee.base_h71xx.light71xx.delegate.k
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return DelegateSceneMode.j0(this.f77518c, (CategoryV1.SceneV1) obj, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            }
        }, 256, null);
        this.N = adapter4ScenePage;
        viewPager2.setAdapter(adapter4ScenePage);
        Adapter4ScenePage adapter4ScenePage2 = this.N;
        if (adapter4ScenePage2 != null) {
            adapter4ScenePage2.q(false);
        }
        Adapter4ScenePage adapter4ScenePage3 = this.N;
        if (adapter4ScenePage3 != null) {
            adapter4ScenePage3.p(false);
        }
        Adapter4ScenePage adapter4ScenePage4 = this.N;
        if (adapter4ScenePage4 != null) {
            adapter4ScenePage4.addChildClickViewIds(com.govee.base2light.R.id.tvRetry);
        }
        Adapter4ScenePage adapter4ScenePage5 = this.N;
        if (adapter4ScenePage5 != null) {
            adapter4ScenePage5.setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode$initViewPager$1$1$4
                @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
                public void onItemChildClick(BaseQuickAdapter<?, ?> adapter, View view, int i2) {
                    Intrinsics.checkNotNullParameter(adapter, "adapter");
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (view.getId() == com.govee.base2light.R.id.tvRetry) {
                        H71xxSceneDataVM h71xxSceneDataVMU = this.f77418a.U();
                        CategoryV1 categoryV1 = (CategoryV1) CollectionsKt.getOrNull(this.f77418a.U().s0(), i2);
                        if (categoryV1 == null) {
                            return;
                        }
                        SceneDataVM.findScenesList$default(h71xxSceneDataVMU, categoryV1, null, null, null, 14, null);
                    }
                }
            });
        }
        Adapter4ScenePage adapter4ScenePage6 = this.N;
        RecyclerView.ItemAnimator itemAnimator = (adapter4ScenePage6 == null || (recyclerView = adapter4ScenePage6.getRecyclerView()) == null) ? null : recyclerView.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        viewPager2.setOffscreenPageLimit(1);
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode$initViewPager$1$1$6
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(final int i2) {
                super.onPageSelected(i2);
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77419a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "viewPager onPageSelected() " + i2);
                }
                this.f77419a.A.removeCallbacksAndMessages(null);
                final DelegateSceneMode delegateSceneMode = this.f77419a;
                this.f77419a.A.post(new CaughtRunnable() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode$initViewPager$1$1$6$onPageSelected$pageRefreshRunnable$1
                    @Override // com.ihoment.base2app.util.CaughtRunnable
                    protected void runSafe() {
                        SafeLog.Companion companion2 = SafeLog.Companion;
                        String strE2 = delegateSceneMode.e();
                        Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.i(strE2, "viewPager pageRefreshRunnable() ");
                        }
                        delegateSceneMode.p0(i2, false);
                        int i3 = i2;
                        if (i3 != 0) {
                            delegateSceneMode.P = i3;
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbsSceneAdapter h0() {
        return new Adapter4Scene();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView.ItemDecoration i0() {
        return new GridSpacingItemDecoration(4, 0, AppUtil.dp4WidthDef(13.0f), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(DelegateSceneMode delegateSceneMode, CategoryV1.SceneV1 scene, boolean z2, int i2, int i3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (ClickUtil.f34855c.a()) {
            return Unit.f141676a;
        }
        scene.scenesType = delegateSceneMode.T;
        delegateSceneMode.f77413z.applyScene(true, scene);
        return Unit.f141676a;
    }

    private final void k0() {
        int i2;
        LightBasicInfo value;
        S();
        Q();
        CategoryV1.SceneV1 sceneV1J0 = U().J0(this.R);
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "loadSceneList() selectScenes = " + this.R + " ; curSelectScene = " + sceneV1J0);
        }
        MutableLiveData<LightBasicInfo> lightBasicInfoLiveData = this.f77413z.getLightBasicInfoLiveData();
        LightModeUIType lightModeUIType = (lightBasicInfoLiveData == null || (value = lightBasicInfoLiveData.getValue()) == null) ? null : value.getLightModeUIType();
        if ((lightModeUIType != null && lightModeUIType != LightModeUIType.SCENE) || this.T == 1) {
            String strE2 = e();
            Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strE2, "loadSceneList() 不是场景模式");
            }
            this.R = -1;
            q0(this, RangesKt.coerceAtLeast(0, this.L), false, 2, null);
        } else if (this.P >= 0) {
            int i3 = this.L;
            if (i3 > 0) {
                q0(this, i3, false, 2, null);
            }
        } else if (sceneV1J0 != null) {
            q0(this, sceneV1J0.sceneCategoryPos, false, 2, null);
            this.f77413z.applyScene(false, sceneV1J0);
        } else {
            int iL0 = U().L0();
            if (iL0 == 0 && (i2 = this.L) > -1) {
                q0(this, i2, false, 2, null);
                return;
            }
            q0(this, iL0, false, 2, null);
        }
        s0(this.R);
    }

    private final void l0(BaseViewModel.LoadStatus loadStatus) {
        Vector<CategoryV1> vectorS0 = U().s0();
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "refreshView() loadStatus = " + loadStatus + "  ; categoryV1s.size = " + vectorS0.size());
        }
        H71xxDelegateSceneModeBinding h71xxDelegateSceneModeBindingS = S();
        ProgressBar pgbLoading = h71xxDelegateSceneModeBindingS.f77039w;
        Intrinsics.checkNotNullExpressionValue(pgbLoading, "pgbLoading");
        Ext4ViewKt.gone(pgbLoading);
        NestedScrollView groupNetFail = h71xxDelegateSceneModeBindingS.f77036g;
        Intrinsics.checkNotNullExpressionValue(groupNetFail, "groupNetFail");
        Ext4ViewKt.gone(groupNetFail);
        boolean zIsEmpty = vectorS0.isEmpty();
        ViewPager2 viewPager = h71xxDelegateSceneModeBindingS.B;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        Ext4ViewKt.visibleByBoolean(viewPager, !zIsEmpty);
        TextView bottomFlag = h71xxDelegateSceneModeBindingS.f77034c;
        Intrinsics.checkNotNullExpressionValue(bottomFlag, "bottomFlag");
        Ext4ViewKt.visibleByBoolean(bottomFlag, !zIsEmpty);
        if (!zIsEmpty) {
            NestedScrollView groupEmpty = h71xxDelegateSceneModeBindingS.f;
            Intrinsics.checkNotNullExpressionValue(groupEmpty, "groupEmpty");
            Ext4ViewKt.gone(groupEmpty);
            this.Q.clear();
            this.Q.addAll(vectorS0);
            k0();
            return;
        }
        this.Q.clear();
        Adapter4ScenePage adapter4ScenePage = this.N;
        if (adapter4ScenePage != null) {
            adapter4ScenePage.setList(this.Q);
        }
        int i2 = WhenMappings.f77414a[loadStatus.ordinal()];
        if (i2 == 1) {
            ProgressBar pgbLoading2 = h71xxDelegateSceneModeBindingS.f77039w;
            Intrinsics.checkNotNullExpressionValue(pgbLoading2, "pgbLoading");
            Ext4ViewKt.visible(pgbLoading2);
            NestedScrollView groupEmpty2 = h71xxDelegateSceneModeBindingS.f;
            Intrinsics.checkNotNullExpressionValue(groupEmpty2, "groupEmpty");
            Ext4ViewKt.gone(groupEmpty2);
            return;
        }
        if (i2 != 2) {
            NestedScrollView groupEmpty3 = h71xxDelegateSceneModeBindingS.f;
            Intrinsics.checkNotNullExpressionValue(groupEmpty3, "groupEmpty");
            Ext4ViewKt.gone(groupEmpty3);
            NestedScrollView groupNetFail2 = h71xxDelegateSceneModeBindingS.f77036g;
            Intrinsics.checkNotNullExpressionValue(groupNetFail2, "groupNetFail");
            Ext4ViewKt.visible(groupNetFail2);
            return;
        }
        ProgressBar pgbLoading3 = h71xxDelegateSceneModeBindingS.f77039w;
        Intrinsics.checkNotNullExpressionValue(pgbLoading3, "pgbLoading");
        Ext4ViewKt.gone(pgbLoading3);
        NestedScrollView groupEmpty4 = h71xxDelegateSceneModeBindingS.f;
        Intrinsics.checkNotNullExpressionValue(groupEmpty4, "groupEmpty");
        Ext4ViewKt.visible(groupEmpty4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxSceneDataVM m0(DelegateSceneMode delegateSceneMode) {
        return delegateSceneMode.f77413z.getVM(delegateSceneMode.f77410w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScenesTypeAdapter n0() {
        return new ScenesTypeAdapter();
    }

    private final void o0(int i2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "setViewPagerHeight() pos = " + i2 + " ");
        }
        if (KtExtKt.inSize(this.V, Integer.valueOf(i2))) {
            ViewPager2 viewPager2 = S().B;
            String strE2 = e();
            Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(strE2, "setViewPagerHeight() " + i2);
            }
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.V.get(i2).intValue();
            }
            if (layoutParams != null) {
                layoutParams.width = -1;
            }
            viewPager2.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(final int i2, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "setViewPagerItem() 切换viewpagerItem  lastTypePos = " + this.L + " ;  position = " + i2 + " ; changeItem = " + z2);
        }
        final ViewPager2 viewPager2 = S().B;
        if (z2) {
            viewPager2.post(new Runnable() { // from class: com.govee.base_h71xx.light71xx.delegate.h
                @Override // java.lang.Runnable
                public final void run() {
                    DelegateSceneMode.r0(this.f77516c, i2, viewPager2);
                }
            });
        }
        if (this.L != i2) {
            R(i2);
        }
        Vector<CategoryV1> vectorS0 = U().s0();
        if (KtExtKt.inSize(vectorS0, Integer.valueOf(i2))) {
            CategoryV1 categoryV1 = vectorS0.get(i2);
            H71xxSceneDataVM h71xxSceneDataVMU = U();
            Intrinsics.checkNotNull(categoryV1);
            SceneDataVM.findScenesList$default(h71xxSceneDataVMU, categoryV1, null, null, null, 14, null);
        }
        this.L = i2;
        o0(i2);
        Adapter4ScenePage adapter4ScenePage = this.N;
        if (adapter4ScenePage != null) {
            adapter4ScenePage.r(this.L);
        }
    }

    static /* synthetic */ void q0(DelegateSceneMode delegateSceneMode, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        delegateSceneMode.p0(i2, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(DelegateSceneMode delegateSceneMode, int i2, ViewPager2 viewPager2) {
        delegateSceneMode.V().d(i2);
        viewPager2.setCurrentItem(i2);
        viewPager2.requestTransform();
    }

    private final void s0(int i2) {
        this.R = i2;
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "updateSelectedScenes()  更新选择场景ID  selectedScenes = " + i2 + " ； lastTypePos = " + this.L);
        }
        Adapter4ScenePage adapter4ScenePage = this.N;
        if (adapter4ScenePage != null) {
            adapter4ScenePage.o(i2);
        }
        Adapter4ScenePage adapter4ScenePage2 = this.N;
        if (adapter4ScenePage2 != null) {
            adapter4ScenePage2.r(this.L);
        }
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void m() {
        LightScene value;
        super.m();
        MutableLiveData<LightScene> mutableLiveDataLightSceneLiveData = this.f77413z.lightSceneLiveData();
        this.R = (mutableLiveDataLightSceneLiveData == null || (value = mutableLiveDataLightSceneLiveData.getValue()) == null) ? -1 : value.getSceneCode();
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "onBind() selectScenes = " + this.R);
        }
        this.f77411x.addView(S().getRoot());
        g0();
        e0();
        W();
        Y();
        U().S0(Integer.valueOf(this.R));
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void n() {
        super.n();
        S().getRoot().setVisibility(8);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void p() {
        super.p();
        S().getRoot().setVisibility(0);
    }
}