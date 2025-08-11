package com.govee.base_h71xx.light71xx.view;

import android.os.Bundle;
import android.util.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDetailBinding;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightMode;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.base_h71xx.light71xx.viewModel.NlCtrShareViewModel;
import com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.mvvm.ActivityShareVmMgr;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNightLightDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NightLightDetailFragment.kt\ncom/govee/base_h71xx/light71xx/view/NightLightDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,140:1\n1878#2,3:141\n1#3:144\n54#4,8:145\n*S KotlinDebug\n*F\n+ 1 NightLightDetailFragment.kt\ncom/govee/base_h71xx/light71xx/view/NightLightDetailFragment\n*L\n117#1:141,3\n133#1:145,8\n*E\n"})
/* loaded from: classes9.dex */
public final class NightLightDetailFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightDetailBinding> {

    @NotNull
    public static final Companion L = new Companion(null);

    @NotNull
    public static final String M = "intent_skuVmClass";

    @Nullable
    private LightSubMode A;

    @Nullable
    private Fragment B;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77638w = "NightLight";

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f77639x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NightLightDetailFragment.j0(this.f77676c);
        }
    });

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f77640y = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NightLightDetailFragment.k0(this.f77677c);
        }
    });

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f77641z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NightLightDetailFragment.h0(this.f77678c);
        }
    });

    @NotNull
    private final Lazy G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NightLightDetailFragment.l0(this.f77679c);
        }
    });

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NightLightDetailFragment.i0(this.f77680c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NightLightDetailFragment a(@Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel) {
            BleIotInfo bleIotInfoB;
            BleIotInfo bleIotInfoB2;
            NightLightDetailFragment nightLightDetailFragment = new NightLightDetailFragment();
            Bundle bundle = new Bundle();
            String str = null;
            bundle.putSerializable(NightLightDetailFragment.M, baseSkuSharedViewModel != null ? baseSkuSharedViewModel.getClass() : null);
            bundle.putSerializable("intent_ac_key_sku", (baseSkuSharedViewModel == null || (bleIotInfoB2 = baseSkuSharedViewModel.B()) == null) ? null : bleIotInfoB2.sku);
            if (baseSkuSharedViewModel != null && (bleIotInfoB = baseSkuSharedViewModel.B()) != null) {
                str = bleIotInfoB.device;
            }
            bundle.putSerializable("intent_ac_key_device", str);
            nightLightDetailFragment.setArguments(bundle);
            return nightLightDetailFragment;
        }

        private Companion() {
        }
    }

    private final void X(LightSubMode lightSubMode) {
        int i2 = 0;
        int i3 = 0;
        for (Object obj : e0()) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((LightMode) obj).i() == lightSubMode) {
                i2 = i3;
            }
            i3 = i5;
        }
        K().f.i(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(NightLightDetailFragment nightLightDetailFragment, BrightnessOnOff brightnessOnOff) {
        nightLightDetailFragment.K().f77137p.q(brightnessOnOff.d(), brightnessOnOff.f() == 1);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(NightLightDetailFragment nightLightDetailFragment, LightModeInfo lightModeInfo) {
        if (lightModeInfo.k() != nightLightDetailFragment.A) {
            nightLightDetailFragment.A = lightModeInfo.k();
            nightLightDetailFragment.m0(lightModeInfo.k());
            nightLightDetailFragment.X(lightModeInfo.k());
        }
        return Unit.f141676a;
    }

    private final String a0() {
        return (String) this.f77641z.getValue();
    }

    private final ArrayMap<LightSubMode, Fragment> b0() {
        return (ArrayMap) this.H.getValue();
    }

    private final String c0() {
        return (String) this.f77640y.getValue();
    }

    private final Class<BaseSkuSharedViewModel<?, ?>> d0() {
        return (Class) this.f77639x.getValue();
    }

    private final List<LightMode> e0() {
        return (List) this.G.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit f0(NightLightDetailFragment nightLightDetailFragment, LightSubMode subModeType, int i2) {
        Intrinsics.checkNotNullParameter(subModeType, "subModeType");
        ((NightLightMergeVM) nightLightDetailFragment.t()).l(subModeType);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit g0(NightLightDetailFragment nightLightDetailFragment, int i2) {
        ((NightLightMergeVM) nightLightDetailFragment.t()).j(i2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h0(NightLightDetailFragment nightLightDetailFragment) {
        String string;
        Bundle arguments = nightLightDetailFragment.getArguments();
        return (arguments == null || (string = arguments.getString("intent_ac_key_device")) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayMap i0(NightLightDetailFragment nightLightDetailFragment) {
        ModelProvider modelProviderY = ((NightLightMergeVM) nightLightDetailFragment.t()).y();
        if (modelProviderY != null) {
            return modelProviderY.D(nightLightDetailFragment.e0());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class j0(NightLightDetailFragment nightLightDetailFragment) {
        Bundle arguments = nightLightDetailFragment.getArguments();
        return (Class) (arguments != null ? arguments.getSerializable(M) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k0(NightLightDetailFragment nightLightDetailFragment) {
        String string;
        Bundle arguments = nightLightDetailFragment.getArguments();
        return (arguments == null || (string = arguments.getString("intent_ac_key_sku")) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List l0(NightLightDetailFragment nightLightDetailFragment) {
        ModelProvider modelProviderY = ((NightLightMergeVM) nightLightDetailFragment.t()).y();
        List<LightMode> listE = modelProviderY != null ? modelProviderY.E(((NightLightMergeVM) nightLightDetailFragment.t()).q()) : null;
        Intrinsics.checkNotNull(listE);
        return listE;
    }

    private final void m0(LightSubMode lightSubMode) {
        ArrayMap<LightSubMode, Fragment> arrayMapB0 = b0();
        if (arrayMapB0 != null) {
            if (arrayMapB0.isEmpty()) {
                arrayMapB0 = null;
            }
            if (arrayMapB0 != null) {
                Fragment fragment = arrayMapB0.get(lightSubMode);
                if (Intrinsics.areEqual(this.B, fragment)) {
                    return;
                }
                UtlisKt.logd(L(), "切换fragment:" + lightSubMode);
                if (fragment != null) {
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    this.B = fragment;
                    fragmentTransactionBeginTransaction.replace(R.id.fgContainer, fragment);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            }
        }
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    protected boolean J() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77638w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77638w = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void p() {
        super.p();
        MutableLiveData<BrightnessOnOff> mutableLiveDataO = ((NightLightMergeVM) t()).o();
        if (mutableLiveDataO != null) {
            mutableLiveDataO.observe(this, new NightLightDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NightLightDetailFragment.Y(this.f77681c, (BrightnessOnOff) obj);
                }
            }));
        }
        MutableLiveData<LightModeInfo> mutableLiveDataS = ((NightLightMergeVM) t()).s();
        if (mutableLiveDataS != null) {
            mutableLiveDataS.observe(this, new NightLightDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NightLightDetailFragment.Z(this.f77682c, (LightModeInfo) obj);
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        if (d0() != null) {
            ((NightLightMergeVM) t()).G(true);
            ActivityShareVmMgr activityShareVmMgr = ActivityShareVmMgr.f120348a;
            String strC0 = c0();
            String strA0 = a0();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Class<BaseSkuSharedViewModel<?, ?>> clsD0 = d0();
            Intrinsics.checkNotNull(clsD0);
            BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = (BaseSkuSharedViewModel) ActivityShareVmMgr.createAcSharedVmSafe$default(activityShareVmMgr, strC0, strA0, fragmentActivityRequireActivity, clsD0, false, 16, null);
            NightLightMergeVM nightLightMergeVM = (NightLightMergeVM) t();
            NlCtrShareVmNew.Companion companion = NlCtrShareVmNew.V;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            nightLightMergeVM.E(companion.a(baseSkuSharedViewModel, fragmentActivityRequireActivity2, ((NightLightMergeVM) t()).A(), ((NightLightMergeVM) t()).B()));
        } else {
            ((NightLightMergeVM) t()).G(false);
            NightLightMergeVM nightLightMergeVM2 = (NightLightMergeVM) t();
            NlCtrShareViewModel.Companion companion2 = NlCtrShareViewModel.X;
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            nightLightMergeVM2.D(companion2.a(fragmentActivityRequireActivity3, ((NightLightMergeVM) t()).A(), ((NightLightMergeVM) t()).B()));
        }
        K().f.h(e0(), 0);
        K().f.setOnChangeModeCallback(new Function2() { // from class: com.govee.base_h71xx.light71xx.view.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NightLightDetailFragment.f0(this.f77674c, (LightSubMode) obj, ((Integer) obj2).intValue());
            }
        });
        K().f77137p.q(0, true);
        K().f77137p.setOnSeekDestValueCallback(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NightLightDetailFragment.g0(this.f77675c, ((Integer) obj).intValue());
            }
        });
        LightSubMode lightSubMode = this.A;
        if (lightSubMode == null) {
            lightSubMode = LightSubMode.COLOR;
        }
        X(lightSubMode);
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return R.layout.h71xx_fragment_nightlight_detail;
    }
}