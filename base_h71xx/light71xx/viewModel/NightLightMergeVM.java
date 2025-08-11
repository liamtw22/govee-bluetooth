package com.govee.base_h71xx.light71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.base.vm.BaseViewModel71xx;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NightLightMergeVM extends BaseViewModel71xx {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public static final Companion f77693y = new Companion(null);

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private NlCtrShareViewModel f77694g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private NlCtrShareVmNew f77695p;

    /* renamed from: v, reason: collision with root package name */
    private boolean f77696v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f77697w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f77698x = true;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ NightLightMergeVM buildNightLightSubVm$default(Companion companion, ComponentActivity componentActivity, boolean z2, boolean z5, BaseSkuSharedViewModel baseSkuSharedViewModel, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            if ((i2 & 4) != 0) {
                z5 = true;
            }
            return companion.a(componentActivity, z2, z5, baseSkuSharedViewModel);
        }

        public static /* synthetic */ NightLightMergeVM produceInstance$default(Companion companion, ComponentActivity componentActivity, boolean z2, boolean z5, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            if ((i2 & 4) != 0) {
                z5 = true;
            }
            return companion.b(componentActivity, z2, z5);
        }

        @NotNull
        public final NightLightMergeVM a(@NotNull ComponentActivity activity, boolean z2, boolean z5, @Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NightLightMergeVM nightLightMergeVM = (NightLightMergeVM) new ViewModelProvider(activity).get(NightLightMergeVM.class);
            nightLightMergeVM.G(true);
            nightLightMergeVM.C(z2);
            nightLightMergeVM.F(z5);
            nightLightMergeVM.E(NlCtrShareVmNew.V.a(baseSkuSharedViewModel, activity, z2, z5));
            return nightLightMergeVM;
        }

        @NotNull
        public final NightLightMergeVM b(@NotNull ComponentActivity activity, boolean z2, boolean z5) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NightLightMergeVM nightLightMergeVM = (NightLightMergeVM) new ViewModelProvider(activity).get(NightLightMergeVM.class);
            nightLightMergeVM.C(z2);
            nightLightMergeVM.F(z5);
            nightLightMergeVM.D(NlCtrShareViewModel.X.a(activity, z2, z5));
            return nightLightMergeVM;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void changeLightRgb$default(NightLightMergeVM nightLightMergeVM, int i2, int i3, Byte b3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            b3 = null;
        }
        nightLightMergeVM.k(i2, i3, b3);
    }

    public final boolean A() {
        return this.f77697w;
    }

    public final boolean B() {
        return this.f77698x;
    }

    public final void C(boolean z2) {
        this.f77697w = z2;
    }

    public final void D(@Nullable NlCtrShareViewModel nlCtrShareViewModel) {
        this.f77694g = nlCtrShareViewModel;
    }

    public final void E(@Nullable NlCtrShareVmNew nlCtrShareVmNew) {
        this.f77695p = nlCtrShareVmNew;
    }

    public final void F(boolean z2) {
        this.f77698x = z2;
    }

    public final void G(boolean z2) {
        this.f77696v = z2;
    }

    public final void i(int i2, int i3, int i5, @NotNull List<Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                nlCtrShareVmNew.V(i2, i3, i5, colors);
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.Q(i2, i3, i5, colors);
        }
    }

    public final void j(int i2) {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                nlCtrShareVmNew.X(i2);
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.R(i2);
        }
    }

    public final void k(int i2, int i3, @Nullable Byte b3) {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                nlCtrShareVmNew.Z(i2, i3, b3);
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.S(i2, i3);
        }
    }

    public final void l(@NotNull LightSubMode subModeType) {
        Intrinsics.checkNotNullParameter(subModeType, "subModeType");
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                NlCtrShareVmNew.changeMode$default(nlCtrShareVmNew, subModeType, false, 2, null);
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            NlCtrShareViewModel.changeMode$default(nlCtrShareViewModel, subModeType, false, 2, null);
        }
    }

    public final void m() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                nlCtrShareVmNew.b0();
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.U();
        }
    }

    public final void n(@NotNull SceneItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                nlCtrShareVmNew.d0(item);
                return;
            }
            return;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.V(item);
        }
    }

    @Nullable
    public final MutableLiveData<BrightnessOnOff> o() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return nlCtrShareVmNew.j0();
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return nlCtrShareViewModel.Z();
        }
        return null;
    }

    @Override // com.govee.base2home.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            nlCtrShareViewModel.onCleared();
        }
        NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
        if (nlCtrShareVmNew != null) {
            nlCtrShareVmNew.W();
        }
    }

    @Nullable
    public final MutableLiveData<ModeDiy> p() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return nlCtrShareVmNew.k0();
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return nlCtrShareViewModel.a0();
        }
        return null;
    }

    @Nullable
    public final Integer q() {
        BleIotInfo bleIotInfoW;
        if (!this.f77696v) {
            NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
            if (nlCtrShareViewModel != null) {
                return nlCtrShareViewModel.n();
            }
            return null;
        }
        NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
        if (nlCtrShareVmNew == null || (bleIotInfoW = nlCtrShareVmNew.w()) == null) {
            return null;
        }
        return Integer.valueOf(bleIotInfoW.goodsType);
    }

    public final boolean r() {
        Boolean boolValueOf = null;
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                boolValueOf = Boolean.valueOf(nlCtrShareVmNew.t0());
            }
        } else {
            NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
            if (nlCtrShareViewModel != null) {
                boolValueOf = Boolean.valueOf(nlCtrShareViewModel.j0());
            }
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Nullable
    public final MutableLiveData<LightModeInfo> s() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return nlCtrShareVmNew.m0();
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return nlCtrShareViewModel.c0();
        }
        return null;
    }

    @Nullable
    public final NlCtrShareViewModel t() {
        return this.f77694g;
    }

    @Nullable
    public final NlCtrShareVmNew u() {
        return this.f77695p;
    }

    @Nullable
    public final MutableLiveData<Boolean> v() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return nlCtrShareVmNew.n0();
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return nlCtrShareViewModel.e0();
        }
        return null;
    }

    @Nullable
    public final Integer w(@Nullable Integer num) {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return Integer.valueOf(nlCtrShareVmNew.r0(num));
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return Integer.valueOf(nlCtrShareViewModel.h0(num));
        }
        return null;
    }

    @Nullable
    public final String x() {
        BleIotInfo bleIotInfoW;
        if (!this.f77696v) {
            NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
            if (nlCtrShareViewModel != null) {
                return nlCtrShareViewModel.s();
            }
            return null;
        }
        NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
        if (nlCtrShareVmNew == null || (bleIotInfoW = nlCtrShareVmNew.w()) == null) {
            return null;
        }
        return bleIotInfoW.sku;
    }

    @Nullable
    public final ModelProvider y() {
        if (this.f77696v) {
            NlCtrShareVmNew nlCtrShareVmNew = this.f77695p;
            if (nlCtrShareVmNew != null) {
                return nlCtrShareVmNew.q0();
            }
            return null;
        }
        NlCtrShareViewModel nlCtrShareViewModel = this.f77694g;
        if (nlCtrShareViewModel != null) {
            return nlCtrShareViewModel.g0();
        }
        return null;
    }

    public final boolean z() {
        return this.f77696v;
    }
}