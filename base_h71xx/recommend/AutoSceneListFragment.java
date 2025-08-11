package com.govee.base_h71xx.recommend;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxFragmentAutoSceneListBinding;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.mvvm.BaseFragment;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AutoSceneListFragment extends BaseFragment<SceneRecommendViewModel, H71xxFragmentAutoSceneListBinding> {

    @NotNull
    public static final Companion N = new Companion(null);

    @NotNull
    public static final String P = "intent_ac_key_recommned";

    @NotNull
    public static final String Q = "intent_ac_key_pos";

    @NotNull
    public static final String R = "intent_ac_key_temp_unit";

    @NotNull
    private final Lazy G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AutoSceneListFragment.o0(this.f77791c);
        }
    });

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(AutoSceneListFragment.p0(this.f77793c));
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AutoSceneListFragment.m0(this.f77795c));
        }
    });

    @NotNull
    private final Lazy M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AutoSceneListFragment.n0(this.f77797c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ AutoSceneListFragment newInstance$default(Companion companion, AutoSceneRecommend autoSceneRecommend, int i2, boolean z2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                z2 = true;
            }
            return companion.a(autoSceneRecommend, i2, z2);
        }

        @NotNull
        public final AutoSceneListFragment a(@NotNull AutoSceneRecommend autoSceneRecommend, int i2, boolean z2) {
            Intrinsics.checkNotNullParameter(autoSceneRecommend, "autoSceneRecommend");
            Bundle bundle = new Bundle();
            bundle.putSerializable(AutoSceneListFragment.P, autoSceneRecommend);
            bundle.putInt(AutoSceneListFragment.Q, i2);
            bundle.putBoolean("intent_ac_key_temp_unit", z2);
            AutoSceneListFragment autoSceneListFragment = new AutoSceneListFragment();
            autoSceneListFragment.setArguments(bundle);
            return autoSceneListFragment;
        }

        private Companion() {
        }
    }

    private final AutoSceneListAdapter i0() {
        return (AutoSceneListAdapter) this.M.getValue();
    }

    private final AutoSceneRecommend j0() {
        return (AutoSceneRecommend) this.G.getValue();
    }

    private final int k0() {
        return ((Number) this.H.getValue()).intValue();
    }

    private final boolean l0() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m0(AutoSceneListFragment autoSceneListFragment) {
        Bundle arguments = autoSceneListFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("intent_ac_key_temp_unit", true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AutoSceneListAdapter n0(AutoSceneListFragment autoSceneListFragment) {
        FragmentActivity fragmentActivityRequireActivity = autoSceneListFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new AutoSceneListAdapter(fragmentActivityRequireActivity, autoSceneListFragment.l0(), (SceneRecommendViewModel) autoSceneListFragment.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AutoSceneRecommend o0(AutoSceneListFragment autoSceneListFragment) {
        Bundle arguments = autoSceneListFragment.getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(P) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.govee.base_h71xx.recommend.bean.AutoSceneRecommend");
        return (AutoSceneRecommend) serializable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p0(AutoSceneListFragment autoSceneListFragment) {
        Bundle arguments = autoSceneListFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(Q, 0);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void B(@Nullable Bundle bundle) {
        ((H71xxFragmentAutoSceneListBinding) W()).f77109d.setAdapter(i0());
        i0().setList(j0().getScences());
    }

    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmDbFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public int C() {
        return R.layout.h71xx_fragment_auto_scene_list;
    }

    @Override // com.govee.mvvm.base.fragment.BaseVmFragment
    protected boolean V() {
        return true;
    }
}