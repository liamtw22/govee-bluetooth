package com.govee.base_h71xx.light71xx.delegate.dialog;

import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.angcyo.tablayout.DslTabLayoutConfig;
import com.govee.base2home.BaseDbFgDialog;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base2light.pact.newdetail.sameMode.SameModeInfo;
import com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBinding;
import com.govee.base_h71xx.light71xx.delegate.DelegateColorMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateStateMode;
import com.govee.base_h71xx.light71xx.delegate.adapter.LightStateChildItem;
import com.govee.base_h71xx.light71xx.delegate.bean.LightBasicInfo;
import com.govee.base_h71xx.light71xx.delegate.bean.LightColor;
import com.govee.base_h71xx.light71xx.delegate.bean.LightScene;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import com.govee.base_h71xx.light71xx.delegate.bean.LightStateUIType;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import com.govee.ui.R;
import com.govee.ui.dialog.LoadingDialogV4_2;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightStateTabDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,320:1\n295#2,2:321\n1878#2,3:323\n63#3,4:326\n63#3,4:330\n*S KotlinDebug\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog\n*L\n99#1:321,2\n311#1:323,3\n240#1:326,4\n251#1:330,4\n*E\n"})
/* loaded from: classes9.dex */
public final class LightStateTabDialog extends BaseDbFgDialog<H71xxDialogLightStateTabBinding> {

    @Nullable
    private BleIotInfo L;

    @Nullable
    private DelegateStateMode.IStateModeBehavior M;
    private int N;
    private DelegateColorMode P;
    private DelegateSceneMode Q;
    private DelegateDiyMode R;

    @NotNull
    private final List<BaseViewDelegate> S;

    @NotNull
    private final Lazy T;

    @NotNull
    private final Lazy V;
    private LightState W;

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77487a;

        static {
            int[] iArr = new int[LightStateUIType.values().length];
            try {
                iArr[LightStateUIType.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightStateUIType.SCENE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightStateUIType.DIY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77487a = iArr;
        }
    }

    public LightStateTabDialog() {
        this.N = 3;
        this.S = new ArrayList();
        this.T = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LightStateTabDialog.Y();
            }
        });
        this.V = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LightStateTabDialog.X();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(WindowManager.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "<this>");
        layoutParams.gravity = 80;
        layoutParams.width = -1;
        layoutParams.height = -1;
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(LightStateTabDialog lightStateTabDialog, BleIotInfo bleIotInfo, DelegateStateMode.IStateModeBehavior iStateModeBehavior, LightStateChildItem lightStateChildItem, AppCompatActivity appCompatActivity, H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBinding) {
        Intrinsics.checkNotNullParameter(h71xxDialogLightStateTabBinding, "<this>");
        lightStateTabDialog.L = bleIotInfo;
        lightStateTabDialog.M = iStateModeBehavior;
        h71xxDialogLightStateTabBinding.A.setText(lightStateChildItem.getStateInfo().getStateName());
        lightStateTabDialog.W = lightStateChildItem.getLightStateBean();
        lightStateTabDialog.O(appCompatActivity, bleIotInfo);
        lightStateTabDialog.W();
        lightStateTabDialog.P();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(LightState lightState) {
        this.W = lightState;
        H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBindingI = i();
        int i2 = WhenMappings.f77487a[lightState.getLightMode().ordinal()];
        if (i2 == 1) {
            Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77066w, true, 0.0f, 4, (Object) null);
            Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77065v, true, 0.0f, 4, (Object) null);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77066w, false, 0.0f, 4, (Object) null);
                Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77065v, false, 0.0f, 4, (Object) null);
                return;
            } else {
                Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77066w, true, 0.0f, 4, (Object) null);
                Ext4ViewKt.setAlphaClickByBoolean$default((View) h71xxDialogLightStateTabBindingI.f77065v, true, 0.0f, 4, (Object) null);
                return;
            }
        }
        TextView textView = h71xxDialogLightStateTabBindingI.f77066w;
        LightState lightState2 = this.W;
        if (lightState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState2 = null;
        }
        Ext4ViewKt.setAlphaClickByBoolean$default(textView, lightState2.getLightScene().getScene() != null, 0.0f, 4, (Object) null);
        TextView textView2 = h71xxDialogLightStateTabBindingI.f77065v;
        LightState lightState3 = this.W;
        if (lightState3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState3 = null;
        }
        Ext4ViewKt.setAlphaClickByBoolean$default(textView2, lightState3.getLightScene().getScene() != null, 0.0f, 4, (Object) null);
    }

    private final void K(int i2) {
        int i3 = 0;
        for (Object obj : this.S) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BaseViewDelegate baseViewDelegate = (BaseViewDelegate) obj;
            if (i2 == i3) {
                baseViewDelegate.y();
            } else {
                baseViewDelegate.k();
            }
            i3 = i5;
        }
        MutableLiveData<LightBasicInfo> mutableLiveDataL = L();
        LightStateUIType.Companion companion = LightStateUIType.Companion;
        LightState lightState = this.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        mutableLiveDataL.postValue(new LightBasicInfo(false, 0, companion.a(lightState.getLightMode()), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<LightBasicInfo> L() {
        return (MutableLiveData) this.V.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<LightScene> M() {
        return (MutableLiveData) this.T.getValue();
    }

    private final LightStateUIType N(int i2) {
        return i2 != 0 ? i2 != 1 ? i2 != 2 ? LightStateUIType.UN_KNOWN : LightStateUIType.DIY : LightStateUIType.SCENE : LightStateUIType.COLOR;
    }

    private final void O(AppCompatActivity appCompatActivity, final BleIotInfo bleIotInfo) {
        this.S.clear();
        FrameLayout frameLayout = i().f77061c;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "frameLayout");
        DelegateColorMode delegateColorMode = new DelegateColorMode(appCompatActivity, frameLayout, bleIotInfo, new DelegateColorMode.IColorModeBehavior() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.LightStateTabDialog$initDelegate$1

            /* renamed from: a, reason: collision with root package name */
            private final MutableLiveData<LightColor> f77488a;

            {
                LightState lightState = this.f77489b.W;
                if (lightState == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curLightState");
                    lightState = null;
                }
                this.f77488a = new MutableLiveData<>(lightState.getLightColor());
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateColorMode.IColorModeBehavior
            public void changeLightColor(LightColor lightColor) {
                LightState lightState;
                Intrinsics.checkNotNullParameter(lightColor, "lightColor");
                LightStateTabDialog lightStateTabDialog = this.f77489b;
                LightState lightState2 = lightStateTabDialog.W;
                DelegateColorMode delegateColorMode2 = null;
                if (lightState2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curLightState");
                    lightState = null;
                } else {
                    lightState = lightState2;
                }
                LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
                lightStateCopy$default.setLightColor(lightColor);
                lightStateTabDialog.J(lightStateCopy$default);
                DelegateColorMode delegateColorMode3 = this.f77489b.P;
                if (delegateColorMode3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegateColor");
                } else {
                    delegateColorMode2 = delegateColorMode3;
                }
                delegateColorMode2.G(lightColor.getColor());
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateColorMode.IColorModeBehavior
            public MutableLiveData<LightColor> getLightColorLiveData() {
                return this.f77488a;
            }
        });
        this.P = delegateColorMode;
        delegateColorMode.a();
        List<BaseViewDelegate> list = this.S;
        DelegateColorMode delegateColorMode2 = this.P;
        DelegateDiyMode delegateDiyMode = null;
        if (delegateColorMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegateColor");
            delegateColorMode2 = null;
        }
        list.add(delegateColorMode2);
        FrameLayout frameLayout2 = i().f77061c;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "frameLayout");
        DelegateSceneMode delegateSceneMode = new DelegateSceneMode(appCompatActivity, frameLayout2, bleIotInfo, new DelegateSceneMode.ISceneModeBehavior() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.LightStateTabDialog$initDelegate$2
            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
            public void applyScene(boolean z2, CategoryV1.SceneV1 scene) {
                LightState lightState;
                Intrinsics.checkNotNullParameter(scene, "scene");
                int sceneCode = scene.getSceneCode(0, bleIotInfo.sku);
                LightStateTabDialog lightStateTabDialog = this.f77490a;
                LightState lightState2 = lightStateTabDialog.W;
                if (lightState2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("curLightState");
                    lightState = null;
                } else {
                    lightState = lightState2;
                }
                LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
                lightStateCopy$default.getLightScene().setSceneCode(sceneCode);
                lightStateCopy$default.getLightScene().setScene(scene);
                lightStateTabDialog.J(lightStateCopy$default);
                if (z2) {
                    lightSceneLiveData().postValue(new LightScene(sceneCode, null, 2, null));
                }
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
            public MutableLiveData<LightBasicInfo> getLightBasicInfoLiveData() {
                return this.f77490a.L();
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
            public H71xxSceneDataVM getVM(AppCompatActivity ac) {
                DelegateSceneMode.ISceneModeBehavior iSceneModeBehavior;
                H71xxSceneDataVM vm;
                Intrinsics.checkNotNullParameter(ac, "ac");
                DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77490a.M;
                if (iStateModeBehavior != null && (iSceneModeBehavior = iStateModeBehavior.getISceneModeBehavior()) != null && (vm = iSceneModeBehavior.getVM(ac)) != null) {
                    return vm;
                }
                H71xxSceneDataVM h71xxSceneDataVM = (H71xxSceneDataVM) new ViewModelProvider(ac).get(H71xxSceneDataVM.class);
                h71xxSceneDataVM.u1(SameModeInfo.CREATOR.c(bleIotInfo));
                return h71xxSceneDataVM;
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
            public boolean isShowNewRed() {
                return DelegateSceneMode.ISceneModeBehavior.DefaultImpls.isShowNewRed(this);
            }

            @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
            public MutableLiveData<LightScene> lightSceneLiveData() {
                return this.f77490a.M();
            }
        });
        this.Q = delegateSceneMode;
        delegateSceneMode.a();
        List<BaseViewDelegate> list2 = this.S;
        DelegateSceneMode delegateSceneMode2 = this.Q;
        if (delegateSceneMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegateScene");
            delegateSceneMode2 = null;
        }
        list2.add(delegateSceneMode2);
        FrameLayout frameLayout3 = i().f77061c;
        Intrinsics.checkNotNullExpressionValue(frameLayout3, "frameLayout");
        DelegateDiyMode delegateDiyMode2 = new DelegateDiyMode(appCompatActivity, frameLayout3, bleIotInfo, new LightStateTabDialog$initDelegate$3(this, bleIotInfo));
        this.R = delegateDiyMode2;
        delegateDiyMode2.a();
        List<BaseViewDelegate> list3 = this.S;
        DelegateDiyMode delegateDiyMode3 = this.R;
        if (delegateDiyMode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegateDiy");
        } else {
            delegateDiyMode = delegateDiyMode3;
        }
        list3.add(delegateDiyMode);
    }

    private final void P() {
        final H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBindingI = i();
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogLightStateTabBindingI.f, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.V(this.f77503c, (ImageView) obj);
            }
        }, 1, null);
        h71xxDialogLightStateTabBindingI.f77064p.g(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.Q(this.f77504c, (DslTabLayoutConfig) obj);
            }
        });
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogLightStateTabBindingI.f77066w, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.S(this.f77505c, h71xxDialogLightStateTabBindingI, (TextView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogLightStateTabBindingI.f77065v, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.U(this.f77507c, (TextView) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(final LightStateTabDialog lightStateTabDialog, DslTabLayoutConfig configTabLayoutConfig) {
        Intrinsics.checkNotNullParameter(configTabLayoutConfig, "$this$configTabLayoutConfig");
        configTabLayoutConfig.k(new Function4() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.f
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return LightStateTabDialog.R(this.f77498c, ((Integer) obj).intValue(), (List) obj2, ((Boolean) obj3).booleanValue(), ((Boolean) obj4).booleanValue());
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(LightStateTabDialog lightStateTabDialog, int i2, List selectIndexList, boolean z2, boolean z5) {
        Intrinsics.checkNotNullParameter(selectIndexList, "selectIndexList");
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("LightStateTabDialog", "initListener() selectIndexList = " + selectIndexList);
        }
        int iIntValue = ((Number) CollectionsKt.first(selectIndexList)).intValue();
        LightState lightState = lightStateTabDialog.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.setLightMode(lightStateTabDialog.N(((Number) CollectionsKt.first(selectIndexList)).intValue()));
        lightStateTabDialog.J(lightStateCopy$default);
        lightStateTabDialog.K(iIntValue);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(final LightStateTabDialog lightStateTabDialog, final H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBinding, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = lightStateTabDialog.M;
        if (iStateModeBehavior != null) {
            LightState lightState = lightStateTabDialog.W;
            if (lightState == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curLightState");
                lightState = null;
            }
            iStateModeBehavior.previewEffect(lightState, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LightStateTabDialog.T(h71xxDialogLightStateTabBinding, lightStateTabDialog, ((Boolean) obj).booleanValue());
                }
            });
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBinding, LightStateTabDialog lightStateTabDialog, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("LightStateTabDialog", "initListener() isSuccess = " + z2);
        }
        if (z2) {
            String str = h71xxDialogLightStateTabBinding.getClass().getSimpleName() + "previewLoading";
            LoadingDialogV4_2.createLoadingDialog(lightStateTabDialog.getContext(), lightStateTabDialog.getString(R.string.tv_preview_ing), 10000L, new LightStateTabDialog$initListener$1$3$1$2(lightStateTabDialog, str)).setEventKey(str).show();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(LightStateTabDialog lightStateTabDialog, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = lightStateTabDialog.M;
        if (iStateModeBehavior != null) {
            LightState lightState = lightStateTabDialog.W;
            if (lightState == null) {
                Intrinsics.throwUninitializedPropertyAccessException("curLightState");
                lightState = null;
            }
            iStateModeBehavior.saveEffect(lightState);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(LightStateTabDialog lightStateTabDialog, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        lightStateTabDialog.dismiss();
        return Unit.f141676a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void W() {
        /*
            r12 = this;
            androidx.databinding.ViewDataBinding r0 = r12.i()
            com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBinding r0 = (com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBinding) r0
            androidx.lifecycle.MutableLiveData r1 = r12.M()
            com.govee.base_h71xx.light71xx.delegate.bean.LightScene r2 = new com.govee.base_h71xx.light71xx.delegate.bean.LightScene
            com.govee.base_h71xx.light71xx.delegate.bean.LightState r3 = r12.W
            java.lang.String r4 = "curLightState"
            r5 = 0
            if (r3 != 0) goto L17
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r3 = r5
        L17:
            com.govee.base_h71xx.light71xx.delegate.bean.LightScene r3 = r3.getLightScene()
            int r3 = r3.getSceneCode()
            r6 = 2
            r2.<init>(r3, r5, r6, r5)
            r1.postValue(r2)
            com.govee.base_h71xx.light71xx.delegate.bean.LightState r1 = r12.W
            if (r1 != 0) goto L2e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r5
        L2e:
            com.govee.base_h71xx.light71xx.delegate.bean.LightStateUIType r1 = r1.getLightMode()
            int r7 = r12.Z(r1)
            com.angcyo.tablayout.DslTabLayout r6 = r0.f77064p
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            com.angcyo.tablayout.DslTabLayout.setCurrentItem$default(r6, r7, r8, r9, r10, r11)
            r12.K(r7)
            com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode r0 = r12.R
            if (r0 != 0) goto L4c
            java.lang.String r0 = "delegateDiy"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r5
        L4c:
            com.govee.base_h71xx.light71xx.delegate.DelegateStateMode$IStateModeBehavior r1 = r12.M
            if (r1 == 0) goto L8b
            com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode$IDiyModeBehavior r1 = r1.getIDiyModeBehavior()
            if (r1 == 0) goto L8b
            java.util.List r1 = r1.getLightDiyModeList()
            if (r1 == 0) goto L8b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L86
            java.lang.Object r2 = r1.next()
            r3 = r2
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI r3 = (com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI) r3
            int r3 = r3.e()
            com.govee.base_h71xx.light71xx.delegate.bean.LightState r6 = r12.W
            if (r6 != 0) goto L7b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r6 = r5
        L7b:
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiy r6 = r6.getLightDiy()
            int r6 = r6.getDiyMode()
            if (r3 != r6) goto L62
            goto L87
        L86:
            r2 = r5
        L87:
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI r2 = (com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI) r2
            if (r2 != 0) goto La4
        L8b:
            com.govee.base_h71xx.light71xx.delegate.DelegateStateMode$IStateModeBehavior r1 = r12.M
            if (r1 == 0) goto La3
            com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode$IDiyModeBehavior r1 = r1.getIDiyModeBehavior()
            if (r1 == 0) goto La3
            java.util.List r1 = r1.getLightDiyModeList()
            if (r1 == 0) goto La3
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            r2 = r1
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI r2 = (com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI) r2
            goto La4
        La3:
            r2 = r5
        La4:
            if (r2 == 0) goto Lb3
            int r1 = r12.N
            java.lang.String r3 = r2.f()
            java.lang.String r2 = r2.g()
            r0.N(r1, r3, r2)
        Lb3:
            com.govee.base_h71xx.light71xx.delegate.bean.LightState r1 = r12.W
            if (r1 != 0) goto Lbb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r5
        Lbb:
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiy r1 = r1.getLightDiy()
            int r1 = r1.getSpeed()
            r0.O(r1)
            com.govee.base_h71xx.light71xx.delegate.bean.LightState r1 = r12.W
            if (r1 != 0) goto Lce
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto Lcf
        Lce:
            r5 = r1
        Lcf:
            com.govee.base_h71xx.light71xx.delegate.bean.LightDiy r1 = r5.getLightDiy()
            java.util.List r1 = r1.getDiyColorList()
            r0.M(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.light71xx.delegate.dialog.LightStateTabDialog.W():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData X() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData Y() {
        return new MutableLiveData();
    }

    private final int Z(LightStateUIType lightStateUIType) {
        int i2 = WhenMappings.f77487a[lightStateUIType.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? -1 : 2;
        }
        return 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStateTabDialog(@NotNull final AppCompatActivity ac, @NotNull final BleIotInfo bleIotInfo, @NotNull final DelegateStateMode.IStateModeBehavior behavior, @NotNull final LightStateChildItem lightStateChildItem) {
        super(com.govee.base_h71xx.R.layout.h71xx_dialog_light_state_tab, true, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.H((WindowManager.LayoutParams) obj);
            }
        }, null, 8, null);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(lightStateChildItem, "lightStateChildItem");
        this.N = 3;
        this.S = new ArrayList();
        this.T = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LightStateTabDialog.Y();
            }
        });
        this.V = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LightStateTabDialog.X();
            }
        });
        s(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog.I(this.f77499c, bleIotInfo, behavior, lightStateChildItem, ac, (H71xxDialogLightStateTabBinding) obj);
            }
        });
    }
}