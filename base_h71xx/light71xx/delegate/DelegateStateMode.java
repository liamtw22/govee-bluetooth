package com.govee.base_h71xx.light71xx.delegate;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxDelegateStateModeBinding;
import com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode;
import com.govee.base_h71xx.light71xx.delegate.adapter.LightStateChildItem;
import com.govee.base_h71xx.light71xx.delegate.adapter.LightStateModeAdapter;
import com.govee.base_h71xx.light71xx.delegate.bean.LightScene;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import com.govee.base_h71xx.light71xx.delegate.bean.LightStateUIType;
import com.govee.base_h71xx.light71xx.delegate.dialog.LightStateTabDialog;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDelegateStateMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateStateMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateStateMode\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,277:1\n63#2,4:278\n63#2,4:291\n63#2,4:298\n63#2,4:304\n63#2,4:308\n1869#3:282\n360#3,7:283\n1869#3:295\n295#3,2:296\n1870#3:302\n1870#3:303\n1#4:290\n*S KotlinDebug\n*F\n+ 1 DelegateStateMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateStateMode\n*L\n124#1:278,4\n136#1:291,4\n150#1:298,4\n215#1:304,4\n221#1:308,4\n128#1:282\n129#1:283,7\n143#1:295\n144#1:296,2\n143#1:302\n128#1:303\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateStateMode extends BaseViewDelegate {

    @NotNull
    private final Lazy A;

    @NotNull
    private final Lazy B;

    @NotNull
    private final Lazy G;
    private boolean H;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AppCompatActivity f77423w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final ViewGroup f77424x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final BleIotInfo f77425y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private IStateModeBehavior f77426z;

    public interface IStateModeBehavior {

        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void previewEffect$default(IStateModeBehavior iStateModeBehavior, LightState lightState, Function1 function1, int i2, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: previewEffect");
                }
                if ((i2 & 2) != 0) {
                    function1 = null;
                }
                iStateModeBehavior.previewEffect(lightState, function1);
            }
        }

        void closePreview(@Nullable Function1<? super Boolean, Unit> function1);

        @NotNull
        DelegateDiyMode.IDiyModeBehavior getIDiyModeBehavior();

        @NotNull
        DelegateSceneMode.ISceneModeBehavior getISceneModeBehavior();

        @NotNull
        List<MultiItemEntity> getStateGroupList();

        void previewEffect(@NotNull LightState lightState, @Nullable Function1<? super Boolean, Unit> function1);

        void saveEffect(@NotNull LightState lightState);

        @NotNull
        MutableLiveData<List<LightState>> stateLightListLiveData();
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77427a;

        static {
            int[] iArr = new int[BaseViewModel.LoadStatus.values().length];
            try {
                iArr[BaseViewModel.LoadStatus.success.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseViewModel.LoadStatus.fail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f77427a = iArr;
        }
    }

    public DelegateStateMode(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo, @NotNull IStateModeBehavior behavior) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.f77423w = ac;
        this.f77424x = container;
        this.f77425y = bleIotInfo;
        this.f77426z = behavior;
        this.A = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateStateMode.X(this.f77534c);
            }
        });
        this.B = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateStateMode.I(this.f77535c);
            }
        });
        this.G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateStateMode.H(this.f77540c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LightStateModeAdapter H(DelegateStateMode delegateStateMode) {
        return new LightStateModeAdapter(delegateStateMode.f77426z.getIDiyModeBehavior().getLightDiyModeList(), delegateStateMode.K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List I(DelegateStateMode delegateStateMode) {
        return delegateStateMode.f77426z.getStateGroupList();
    }

    private final LightStateModeAdapter J() {
        return (LightStateModeAdapter) this.G.getValue();
    }

    private final List<MultiItemEntity> K() {
        return (List) this.B.getValue();
    }

    private final Vector<CategoryV1> L() {
        return this.f77426z.getISceneModeBehavior().getVM(this.f77423w).s0();
    }

    private final void M() {
        this.f77426z.getISceneModeBehavior().getVM(this.f77423w).k0("v2", Boolean.TRUE, 0);
    }

    private final H71xxDelegateStateModeBinding N() {
        return (H71xxDelegateStateModeBinding) this.A.getValue();
    }

    private final void O() {
        H71xxDelegateStateModeBinding h71xxDelegateStateModeBindingN = N();
        h71xxDelegateStateModeBindingN.f77043c.setLayoutManager(new LinearLayoutManager(this.f77423w));
        J().setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.a0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                DelegateStateMode.P(this.f77430c, baseQuickAdapter, view, i2);
            }
        });
        h71xxDelegateStateModeBindingN.f77043c.setAdapter(J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(final DelegateStateMode delegateStateMode, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        MultiItemEntity multiItemEntity = (MultiItemEntity) CollectionsKt.getOrNull(delegateStateMode.K(), i2);
        if (multiItemEntity == null || !(multiItemEntity instanceof LightStateChildItem)) {
            return;
        }
        LightStateTabDialog lightStateTabDialog = new LightStateTabDialog(delegateStateMode.f77423w, delegateStateMode.f77425y, delegateStateMode.f77426z, (LightStateChildItem) multiItemEntity);
        lightStateTabDialog.t(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateStateMode.Q(this.f77439c);
            }
        });
        FragmentManager supportFragmentManager = delegateStateMode.f77423w.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        lightStateTabDialog.w(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(DelegateStateMode delegateStateMode) {
        delegateStateMode.W(1);
        return Unit.f141676a;
    }

    private final void R() {
        Ext4ViewKt.clickWithTrigger$default(N().f77044d, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateStateMode.S(this.f77533c, (TextView) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(DelegateStateMode delegateStateMode, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        BaseViewModel.showLoading$default(delegateStateMode.f77426z.getISceneModeBehavior().getVM(delegateStateMode.f77423w), delegateStateMode.f77423w, 0, 0L, 6, null);
        delegateStateMode.M();
        return Unit.f141676a;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void T() {
        this.f77426z.stateLightListLiveData().observe(this.f77423w, new DelegateStateMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateStateMode.U(this.f77541c, (List) obj);
            }
        }));
        final H71xxSceneDataVM vm = this.f77426z.getISceneModeBehavior().getVM(this.f77423w);
        vm.d().observe(this.f77423w, new DelegateStateMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateStateMode.V(vm, this, (BaseViewModel.LoadStatus) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(DelegateStateMode delegateStateMode, List list) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = delegateStateMode.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            Intrinsics.checkNotNull(list);
            LogInfra.Log.i(strE, "initObserver() 接收 stateBeanList = " + KtExtKt.toJson(list));
        }
        delegateStateMode.W(2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(H71xxSceneDataVM h71xxSceneDataVM, DelegateStateMode delegateStateMode, BaseViewModel.LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = h71xxSceneDataVM.g();
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "initObserver()  加载状态更新 loadStatus = " + KtExtKt.toJson(loadStatus) + " ");
        }
        int i2 = WhenMappings.f77427a[loadStatus.ordinal()];
        if (i2 == 1 || i2 == 2) {
            h71xxSceneDataVM.i();
            delegateStateMode.H = true;
            delegateStateMode.W(3);
        }
        return Unit.f141676a;
    }

    private final void W(int i2) {
        boolean z2;
        Object next;
        Vector<CategoryV1> vectorL = L();
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "refreshRetryUI() flag = " + i2 + "; isLoadSceneDataFinish = " + this.H + " ;  allSceneData() =  " + KtExtKt.toJson(vectorL));
        }
        J().d(this.H);
        List<LightState> value = this.f77426z.stateLightListLiveData().getValue();
        if (value != null) {
            z2 = false;
            for (LightState lightState : value) {
                Iterator<MultiItemEntity> it2 = K().iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    MultiItemEntity next2 = it2.next();
                    if ((next2 instanceof LightStateChildItem) && ((LightStateChildItem) next2).getStateInfo().getProtocolCode() == lightState.getRunState()) {
                        break;
                    } else {
                        i3++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i3);
                if (numValueOf.intValue() == -1) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    MultiItemEntity multiItemEntity = K().get(numValueOf.intValue());
                    if (multiItemEntity instanceof LightStateChildItem) {
                        ((LightStateChildItem) multiItemEntity).setLightStateBean(lightState);
                        SafeLog.Companion companion2 = SafeLog.Companion;
                        String strE2 = e();
                        Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.i(strE2, "initObserver() 更新stateBean");
                        }
                    }
                }
                if (lightState.getLightMode() == LightStateUIType.SCENE && this.H) {
                    LightScene lightScene = lightState.getLightScene();
                    Iterator<T> it3 = vectorL.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        List<CategoryV1.SceneV1> scenes = ((CategoryV1) it3.next()).scenes;
                        Intrinsics.checkNotNullExpressionValue(scenes, "scenes");
                        Iterator<T> it4 = scenes.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next = it4.next();
                                if (((CategoryV1.SceneV1) next).getSceneCode(0, this.f77425y.sku) == lightScene.getSceneCode()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        CategoryV1.SceneV1 sceneV1 = (CategoryV1.SceneV1) next;
                        if (sceneV1 != null) {
                            SafeLog.Companion companion3 = SafeLog.Companion;
                            String strE3 = e();
                            Intrinsics.checkNotNullExpressionValue(strE3, "<get-TAG>(...)");
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i(strE3, "refreshRetryUI() sceneCode = " + lightScene.getSceneCode() + " 设置场景灯效");
                            }
                            lightScene.setScene(sceneV1);
                        }
                    }
                    if (lightScene.getScene() == null) {
                        z2 = true;
                    }
                }
            }
        } else {
            z2 = false;
        }
        TextView tvRetry = N().f77044d;
        Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
        Ext4ViewKt.visibleByBoolean(tvRetry, this.H && z2);
        J().setList(K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxDelegateStateModeBinding X(DelegateStateMode delegateStateMode) {
        return H71xxDelegateStateModeBinding.bind(LayoutInflater.from(delegateStateMode.f77423w).inflate(R.layout.h71xx_delegate_state_mode, (ViewGroup) null));
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void m() {
        super.m();
        O();
        this.f77424x.addView(N().getRoot(), new LinearLayout.LayoutParams(-1, -1));
        R();
        T();
        M();
        this.f77426z.getISceneModeBehavior().getVM(this.f77423w).h0(Boolean.TRUE);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void n() {
        super.n();
        View root = N().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, false);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void o() {
        super.o();
        this.f77424x.removeView(N().getRoot());
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void p() {
        super.p();
        View root = N().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, true);
    }
}