package com.govee.base_h71xx.light71xx.view;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.ui.AbsEffectUI;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightRhythmBinding;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class CoustomRhythmFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightRhythmBinding> {

    @NotNull
    public static final Companion G = new Companion(null);

    @Nullable
    private List<? extends Class<?>> B;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private AbsEffectUI f77629x;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private RhyRule f77631z;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77628w = "RhythmNightLight";

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f77630y = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CoustomRhythmFragment.T(this.f77667c);
        }
    });

    @NotNull
    private final Lazy A = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(CoustomRhythmFragment.b0(this.f77669c));
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CoustomRhythmFragment newInstance$default(Companion companion, AbsEffectUI absEffectUI, DeviceModel deviceModel, RhyRule rhyRule, boolean z2, List list, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z2 = false;
            }
            boolean z5 = z2;
            if ((i2 & 16) != 0) {
                list = null;
            }
            return companion.a(absEffectUI, deviceModel, rhyRule, z5, list);
        }

        @NotNull
        public final CoustomRhythmFragment a(@NotNull AbsEffectUI effectUI, @NotNull DeviceModel deviceModel, @NotNull RhyRule rhyRule, boolean z2, @Nullable List<? extends Class<?>> list) {
            Intrinsics.checkNotNullParameter(effectUI, "effectUI");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            Intrinsics.checkNotNullParameter(rhyRule, "rhyRule");
            Bundle bundle = new Bundle();
            CoustomRhythmFragment coustomRhythmFragment = new CoustomRhythmFragment();
            bundle.putSerializable("DeviceModel", deviceModel);
            bundle.putSerializable("RhyRule", rhyRule);
            bundle.putBoolean("isTrigger", z2);
            coustomRhythmFragment.setArguments(bundle);
            coustomRhythmFragment.d0(list);
            coustomRhythmFragment.c0(effectUI);
            return coustomRhythmFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceModel T(CoustomRhythmFragment coustomRhythmFragment) {
        Bundle arguments = coustomRhythmFragment.getArguments();
        return (DeviceModel) (arguments != null ? arguments.getSerializable("DeviceModel") : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(boolean z2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(boolean z2) {
    }

    private final boolean a0() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b0(CoustomRhythmFragment coustomRhythmFragment) {
        Bundle arguments = coustomRhythmFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isTrigger");
        }
        return false;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77628w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77628w = str;
    }

    @Nullable
    public final RhyRule S() {
        if (this.f77629x == null) {
            return null;
        }
        RhyRule rhyRule = new RhyRule();
        this.f77631z = rhyRule;
        AbsEffectUI absEffectUI = this.f77629x;
        if (absEffectUI != null) {
            return absEffectUI.i(rhyRule);
        }
        return null;
    }

    @Nullable
    public final DeviceModel U() {
        return (DeviceModel) this.f77630y.getValue();
    }

    @Nullable
    public final AbsEffectUI V() {
        return this.f77629x;
    }

    @Nullable
    public final List<Class<?>> W() {
        return this.B;
    }

    @Nullable
    public final RhyRule X() {
        return this.f77631z;
    }

    public final void c0(@Nullable AbsEffectUI absEffectUI) {
        this.f77629x = absEffectUI;
    }

    public final void d0(@Nullable List<? extends Class<?>> list) {
        this.B = list;
    }

    public final void e0(@Nullable RhyRule rhyRule) {
        this.f77631z = rhyRule;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        AbsEffectUI absEffectUI;
        AbsEffectUI absEffectUI2;
        Bundle arguments = getArguments();
        this.f77631z = (RhyRule) (arguments != null ? arguments.getSerializable("RhyRule") : null);
        List<? extends Class<?>> list = this.B;
        if (list != null && (absEffectUI2 = this.f77629x) != 0) {
            absEffectUI2.t(list);
        }
        if (K().f77147c.getChildCount() <= 0) {
            if (a0() && (absEffectUI = this.f77629x) != null && absEffectUI.s()) {
                AbsEffectUI absEffectUI3 = this.f77629x;
                if (absEffectUI3 != null) {
                    FragmentActivity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    absEffectUI3.q((AppCompatActivity) activity, K().f77147c, U(), this.f77631z, new AbsEffectUI.OnConfirmListener() { // from class: com.govee.base_h71xx.light71xx.view.c
                        @Override // com.govee.base2light.rhythm.ui.AbsEffectUI.OnConfirmListener
                        public final void onShowConfirm(boolean z2) {
                            CoustomRhythmFragment.Y(z2);
                        }
                    });
                }
            } else {
                AbsEffectUI absEffectUI4 = this.f77629x;
                if (absEffectUI4 != null) {
                    FragmentActivity activity2 = getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    absEffectUI4.m((AppCompatActivity) activity2, K().f77147c, U(), this.f77631z, new AbsEffectUI.OnConfirmListener() { // from class: com.govee.base_h71xx.light71xx.view.d
                        @Override // com.govee.base2light.rhythm.ui.AbsEffectUI.OnConfirmListener
                        public final void onShowConfirm(boolean z2) {
                            CoustomRhythmFragment.Z(z2);
                        }
                    });
                }
            }
        }
        AbsEffectUI absEffectUI5 = this.f77629x;
        if (absEffectUI5 != null) {
            absEffectUI5.w();
        }
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return R.layout.h71xx_fragment_nightlight_rhythm;
    }
}