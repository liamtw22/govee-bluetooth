package com.govee.base_h71xx.recommend;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Glide;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.databinding.H71xxFragmentAutoSceneRecommendBinding;
import com.govee.base_h71xx.recommend.RecommendFeedBackFragment;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.mvvm.BaseFragment;
import com.govee.mvvm.network.NetworkUtil;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSceneRecommendFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneRecommendFragment.kt\ncom/govee/base_h71xx/recommend/SceneRecommendFragment\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n18#2,4:269\n18#2,4:273\n18#2,4:277\n18#2,4:281\n18#2,4:286\n18#2,4:290\n1#3:285\n*S KotlinDebug\n*F\n+ 1 SceneRecommendFragment.kt\ncom/govee/base_h71xx/recommend/SceneRecommendFragment\n*L\n118#1:269,4\n188#1:273,4\n221#1:277,4\n226#1:281,4\n148#1:286,4\n171#1:290,4\n*E\n"})
/* loaded from: classes9.dex */
public final class SceneRecommendFragment extends BaseFragment<SceneRecommendViewModel, H71xxFragmentAutoSceneRecommendBinding> {

    @NotNull
    public static final Companion Q = new Companion(null);

    @NotNull
    private final Lazy G = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SceneRecommendFragment.F0(this.f77792c);
        }
    });

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.d0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SceneRecommendFragment.D0(this.f77794c);
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.e0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(SceneRecommendFragment.E0(this.f77796c));
        }
    });

    @NotNull
    private final Lazy M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.f0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SceneRecommendFragment.G0(this.f77798c);
        }
    });

    @NotNull
    private final Lazy N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SceneRecommendFragment.p0(this.f77822c);
        }
    });
    private int P;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SceneRecommendFragment newInstance$default(Companion companion, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            return companion.a(str, str2, z2);
        }

        @NotNull
        public final SceneRecommendFragment a(@NotNull String sku, @NotNull String device, boolean z2) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_key_sku", sku);
            bundle.putString("intent_ac_key_device", device);
            bundle.putBoolean("intent_ac_key_temp_unit", z2);
            SceneRecommendFragment sceneRecommendFragment = new SceneRecommendFragment();
            sceneRecommendFragment.setArguments(bundle);
            return sceneRecommendFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit A0(SceneRecommendFragment sceneRecommendFragment) {
        String strV0 = sceneRecommendFragment.v0();
        if (strV0 != null) {
            RecordUtilsKt.recordUseCount(strV0, ParamFixedValue.sj);
        }
        sceneRecommendFragment.w0().l(sceneRecommendFragment.v0());
        ((SceneRecommendViewModel) sceneRecommendFragment.y()).S(true);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit B0(SceneRecommendFragment sceneRecommendFragment) {
        String strV0 = sceneRecommendFragment.v0();
        if (strV0 != null) {
            RecordUtilsKt.recordUseCount(strV0, ParamFixedValue.sj);
        }
        sceneRecommendFragment.w0().l(sceneRecommendFragment.v0());
        ((SceneRecommendViewModel) sceneRecommendFragment.y()).S(true);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C0(SceneRecommendFragment sceneRecommendFragment) {
        SceneRecommendViewModel sceneRecommendViewModel = (SceneRecommendViewModel) sceneRecommendFragment.y();
        String strV0 = sceneRecommendFragment.v0();
        Intrinsics.checkNotNull(strV0);
        SceneRecommendViewModel.loadAutoScenes$default(sceneRecommendViewModel, strV0, false, 2, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D0(SceneRecommendFragment sceneRecommendFragment) {
        Bundle arguments = sceneRecommendFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("intent_ac_key_device");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E0(SceneRecommendFragment sceneRecommendFragment) {
        Bundle arguments = sceneRecommendFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("intent_ac_key_temp_unit");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String F0(SceneRecommendFragment sceneRecommendFragment) {
        Bundle arguments = sceneRecommendFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("intent_ac_key_sku");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SceneRecommendDialog G0(final SceneRecommendFragment sceneRecommendFragment) {
        FragmentActivity fragmentActivityRequireActivity = sceneRecommendFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentManager supportFragmentManager = sceneRecommendFragment.requireActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String string = ResUtil.getString(R.string.title_satisfied_scene_recommend);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new SceneRecommendDialog(fragmentActivityRequireActivity, supportFragmentManager, string, new Function0<Fragment>() { // from class: com.govee.base_h71xx.recommend.SceneRecommendFragment$recommendFeedBackDialog$2$1
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Fragment invoke() {
                RecommendFeedBackFragment.Companion companion = RecommendFeedBackFragment.N;
                String strV0 = this.f77775c.v0();
                Intrinsics.checkNotNull(strV0);
                return RecommendFeedBackFragment.Companion.newInstance$default(companion, strV0, 0, 2, null);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void H0() {
        AutoSceneRecommend autoSceneRecommend;
        List<AutoSceneRecommend.Scence> scences;
        AutoSceneRecommend autoSceneRecommend2;
        List<AutoSceneRecommend.Scence> scences2;
        SafeLog.Companion companion = SafeLog.Companion;
        String strZ = z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strZ, "-------------------onTabUnselected:" + this.P + " ");
        }
        ViewGroup.LayoutParams layoutParams = ((H71xxFragmentAutoSceneRecommendBinding) W()).f77120y.getLayoutParams();
        List<AutoSceneRecommend> value = ((SceneRecommendViewModel) y()).I().getValue();
        layoutParams.height = (((value == null || (autoSceneRecommend2 = value.get(this.P)) == null || (scences2 = autoSceneRecommend2.getScences()) == null) ? 0 : scences2.size()) * Ext4NumberKt.getDp4Int(65)) + Ext4NumberKt.getDp4Int(145);
        String strZ2 = z();
        Intrinsics.checkNotNullExpressionValue(strZ2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            List<AutoSceneRecommend> value2 = ((SceneRecommendViewModel) y()).I().getValue();
            Integer numValueOf = (value2 == null || (autoSceneRecommend = value2.get(this.P)) == null || (scences = autoSceneRecommend.getScences()) == null) ? null : Integer.valueOf(scences.size());
            LogInfra.Log.d(strZ2, "-------------------refreshScrollView size:" + numValueOf + " height: " + layoutParams.height);
        }
        ((H71xxFragmentAutoSceneRecommendBinding) W()).f77120y.setLayoutParams(layoutParams);
        ((H71xxFragmentAutoSceneRecommendBinding) W()).f77115g.scrollTo(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I0() {
        H71xxFragmentAutoSceneRecommendBinding h71xxFragmentAutoSceneRecommendBinding = (H71xxFragmentAutoSceneRecommendBinding) W();
        Group groupNetworkError = h71xxFragmentAutoSceneRecommendBinding.f77113c;
        Intrinsics.checkNotNullExpressionValue(groupNetworkError, "groupNetworkError");
        Ext4ViewKt.visible(groupNetworkError);
        ImageView ivFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77114d;
        Intrinsics.checkNotNullExpressionValue(ivFeedBack, "ivFeedBack");
        Ext4ViewKt.visible(ivFeedBack);
        TextView tvFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77118w;
        Intrinsics.checkNotNullExpressionValue(tvFeedBack, "tvFeedBack");
        Ext4ViewKt.visible(tvFeedBack);
        TabLayout tabLayout = h71xxFragmentAutoSceneRecommendBinding.f77117v;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        Ext4ViewKt.gone(tabLayout);
        ViewPager2 viewPager2 = h71xxFragmentAutoSceneRecommendBinding.f77120y;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "viewPager2");
        Ext4ViewKt.gone(viewPager2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(View view, boolean z2) {
        ImageView imageView = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.ivTabArrow);
        View viewFindViewById = view.findViewById(com.govee.base_h71xx.R.id.tabBg);
        Intrinsics.checkNotNull(viewFindViewById);
        Ext4ViewKt.visibleByBoolean(viewFindViewById, z2);
        Intrinsics.checkNotNull(imageView);
        Ext4ViewKt.invisibleByBoolean(imageView, !z2);
    }

    private final void K0(View view, AutoSceneRecommend autoSceneRecommend) {
        ImageView imageView = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.ivTabIcon);
        ((TextView) view.findViewById(com.govee.base_h71xx.R.id.tvTabTitle)).setText(autoSceneRecommend.getType());
        Glide.with(view).p(autoSceneRecommend.getUrl()).u1(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SceneRecommendPageAdapter p0(SceneRecommendFragment sceneRecommendFragment) {
        FragmentManager childFragmentManager = sceneRecommendFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Lifecycle lifecycle = sceneRecommendFragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return new SceneRecommendPageAdapter(childFragmentManager, lifecycle, new ArrayList(), sceneRecommendFragment.u0());
    }

    private final View q0() {
        View viewInflate = View.inflate(w(), com.govee.base_h71xx.R.layout.h71xx_tab_auto_scene_recommend, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r0(SceneRecommendFragment sceneRecommendFragment, List list) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strZ = sceneRecommendFragment.z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            Intrinsics.checkNotNull(list);
            LogInfra.Log.d(strZ, "autoScenesLD:" + KtExtKt.toJson(list));
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            sceneRecommendFragment.I0();
            return Unit.f141676a;
        }
        H71xxFragmentAutoSceneRecommendBinding h71xxFragmentAutoSceneRecommendBinding = (H71xxFragmentAutoSceneRecommendBinding) sceneRecommendFragment.W();
        TabLayout tabLayout = h71xxFragmentAutoSceneRecommendBinding.f77117v;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        Ext4ViewKt.visible(tabLayout);
        ViewPager2 viewPager2 = h71xxFragmentAutoSceneRecommendBinding.f77120y;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "viewPager2");
        Ext4ViewKt.visible(viewPager2);
        ImageView ivFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77114d;
        Intrinsics.checkNotNullExpressionValue(ivFeedBack, "ivFeedBack");
        Ext4ViewKt.visible(ivFeedBack);
        TextView tvFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77118w;
        Intrinsics.checkNotNullExpressionValue(tvFeedBack, "tvFeedBack");
        Ext4ViewKt.visible(tvFeedBack);
        Group groupNetworkError = h71xxFragmentAutoSceneRecommendBinding.f77113c;
        Intrinsics.checkNotNullExpressionValue(groupNetworkError, "groupNetworkError");
        Ext4ViewKt.gone(groupNetworkError);
        sceneRecommendFragment.s0().c(list);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SceneRecommendPageAdapter s0() {
        return (SceneRecommendPageAdapter) this.N.getValue();
    }

    private final String t0() {
        return (String) this.H.getValue();
    }

    private final boolean u0() {
        return ((Boolean) this.L.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String v0() {
        return (String) this.G.getValue();
    }

    private final SceneRecommendDialog w0() {
        return (SceneRecommendDialog) this.M.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x0() {
        H71xxFragmentAutoSceneRecommendBinding h71xxFragmentAutoSceneRecommendBinding = (H71xxFragmentAutoSceneRecommendBinding) W();
        h71xxFragmentAutoSceneRecommendBinding.f77120y.setAdapter(s0());
        h71xxFragmentAutoSceneRecommendBinding.f77120y.setOffscreenPageLimit(3);
        new TabLayoutMediator(h71xxFragmentAutoSceneRecommendBinding.f77117v, h71xxFragmentAutoSceneRecommendBinding.f77120y, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.govee.base_h71xx.recommend.a0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i2) {
                SceneRecommendFragment.y0(this.f77783a, tab, i2);
            }
        }).attach();
        SafeLog.Companion companion = SafeLog.Companion;
        String strZ = z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strZ, "-----mCurrentTabPos:" + this.P);
        }
        h71xxFragmentAutoSceneRecommendBinding.f77120y.setCurrentItem(this.P, false);
        h71xxFragmentAutoSceneRecommendBinding.f77117v.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.govee.base_h71xx.recommend.SceneRecommendFragment$initTabLayout$1$3
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                String strV0;
                if (tab != null) {
                    SceneRecommendFragment sceneRecommendFragment = this.f77774a;
                    if (!sceneRecommendFragment.s0().a().isEmpty() && sceneRecommendFragment.s0().a().size() > tab.getPosition() && (strV0 = sceneRecommendFragment.v0()) != null) {
                        RecordUtilsKt.recordUseCount(strV0, ParamFixedValue.tj + sceneRecommendFragment.s0().a().get(tab.getPosition()).getType());
                    }
                    sceneRecommendFragment.P = tab.getPosition();
                    View customView = tab.getCustomView();
                    if (customView != null) {
                        sceneRecommendFragment.J0(customView, true);
                    }
                    sceneRecommendFragment.H0();
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                if (tab != null) {
                    SceneRecommendFragment sceneRecommendFragment = this.f77774a;
                    View customView = tab.getCustomView();
                    if (customView != null) {
                        sceneRecommendFragment.J0(customView, false);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void y0(SceneRecommendFragment sceneRecommendFragment, TabLayout.Tab tab, int i2) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        List<AutoSceneRecommend> value = ((SceneRecommendViewModel) sceneRecommendFragment.y()).I().getValue();
        AutoSceneRecommend autoSceneRecommend = value != null ? value.get(i2) : null;
        SafeLog.Companion companion = SafeLog.Companion;
        String strZ = sceneRecommendFragment.z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strZ, "TabLayoutMediator: update");
        }
        View customView = tab.getCustomView();
        if (customView == null) {
            customView = sceneRecommendFragment.q0();
        }
        List<AutoSceneRecommend> value2 = ((SceneRecommendViewModel) sceneRecommendFragment.y()).I().getValue();
        int dp4Int = (value2 != null ? value2.size() : 0) > 3 ? Ext4NumberKt.getDp4Int(4.5f) : Ext4NumberKt.getDp4Int(20.0f);
        ((ConstraintLayout) customView.findViewById(com.govee.base_h71xx.R.id.cslTabRoot)).setPadding(dp4Int, 0, dp4Int, 0);
        sceneRecommendFragment.J0(customView, i2 == sceneRecommendFragment.P);
        tab.setCustomView(customView);
        if (autoSceneRecommend != null) {
            sceneRecommendFragment.K0(customView, autoSceneRecommend);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z0(SceneRecommendFragment sceneRecommendFragment) {
        SceneRecommendViewModel sceneRecommendViewModel = (SceneRecommendViewModel) sceneRecommendFragment.y();
        String strV0 = sceneRecommendFragment.v0();
        Intrinsics.checkNotNull(strV0);
        SceneRecommendViewModel.loadAutoScenes$default(sceneRecommendViewModel, strV0, false, 2, null);
        return Unit.f141676a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void A() {
        List<AutoSceneRecommend> value;
        super.A();
        SafeLog.Companion companion = SafeLog.Companion;
        String strZ = z();
        Intrinsics.checkNotNullExpressionValue(strZ, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strZ, "-------------------initData");
        }
        if (!NetworkUtil.isNetworkAvailable(requireContext()) && ((value = ((SceneRecommendViewModel) y()).I().getValue()) == null || value.isEmpty())) {
            I0();
            return;
        }
        H71xxFragmentAutoSceneRecommendBinding h71xxFragmentAutoSceneRecommendBinding = (H71xxFragmentAutoSceneRecommendBinding) W();
        TabLayout tabLayout = h71xxFragmentAutoSceneRecommendBinding.f77117v;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        Ext4ViewKt.visible(tabLayout);
        ViewPager2 viewPager2 = h71xxFragmentAutoSceneRecommendBinding.f77120y;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "viewPager2");
        Ext4ViewKt.visible(viewPager2);
        ImageView ivFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77114d;
        Intrinsics.checkNotNullExpressionValue(ivFeedBack, "ivFeedBack");
        Ext4ViewKt.gone(ivFeedBack);
        TextView tvFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77118w;
        Intrinsics.checkNotNullExpressionValue(tvFeedBack, "tvFeedBack");
        Ext4ViewKt.gone(tvFeedBack);
        Group groupNetworkError = h71xxFragmentAutoSceneRecommendBinding.f77113c;
        Intrinsics.checkNotNullExpressionValue(groupNetworkError, "groupNetworkError");
        Ext4ViewKt.gone(groupNetworkError);
        SceneRecommendViewModel sceneRecommendViewModel = (SceneRecommendViewModel) y();
        String strV0 = v0();
        Intrinsics.checkNotNull(strV0);
        List<AutoSceneRecommend> value2 = ((SceneRecommendViewModel) y()).I().getValue();
        sceneRecommendViewModel.M(strV0, value2 == null || value2.isEmpty());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void B(@Nullable Bundle bundle) {
        x0();
        ((SceneRecommendViewModel) y()).G(v0(), t0());
        H71xxFragmentAutoSceneRecommendBinding h71xxFragmentAutoSceneRecommendBinding = (H71xxFragmentAutoSceneRecommendBinding) W();
        TextView tvFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77118w;
        Intrinsics.checkNotNullExpressionValue(tvFeedBack, "tvFeedBack");
        Ext4ViewKt.clickDelay$default(tvFeedBack, 0L, new Function0() { // from class: com.govee.base_h71xx.recommend.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SceneRecommendFragment.A0(this.f77821c);
            }
        }, 1, null);
        ImageView ivFeedBack = h71xxFragmentAutoSceneRecommendBinding.f77114d;
        Intrinsics.checkNotNullExpressionValue(ivFeedBack, "ivFeedBack");
        Ext4ViewKt.clickDelay$default(ivFeedBack, 0L, new Function0() { // from class: com.govee.base_h71xx.recommend.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SceneRecommendFragment.B0(this.f77823c);
            }
        }, 1, null);
        ImageView ivNetworkError = h71xxFragmentAutoSceneRecommendBinding.f;
        Intrinsics.checkNotNullExpressionValue(ivNetworkError, "ivNetworkError");
        Ext4ViewKt.clickDelay$default(ivNetworkError, 0L, new Function0() { // from class: com.govee.base_h71xx.recommend.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SceneRecommendFragment.C0(this.f77824c);
            }
        }, 1, null);
        TextView tvNetworkError = h71xxFragmentAutoSceneRecommendBinding.f77119x;
        Intrinsics.checkNotNullExpressionValue(tvNetworkError, "tvNetworkError");
        Ext4ViewKt.clickDelay$default(tvNetworkError, 0L, new Function0() { // from class: com.govee.base_h71xx.recommend.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SceneRecommendFragment.z0(this.f77825c);
            }
        }, 1, null);
    }

    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmDbFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public int C() {
        return com.govee.base_h71xx.R.layout.h71xx_fragment_auto_scene_recommend;
    }

    @Override // com.govee.mvvm.base.fragment.BaseVmFragment
    protected boolean V() {
        return true;
    }

    @Override // com.govee.mvvm.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void r() {
        super.r();
        ((SceneRecommendViewModel) y()).I().observe(this, new SceneRecommendFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.recommend.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendFragment.r0(this.f77786c, (List) obj);
            }
        }));
    }
}