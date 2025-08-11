package com.govee.base_h71xx.recommend;

import android.view.View;
import com.google.android.material.tabs.TabLayout;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base_h71xx.utils.RecordUtilsKt;

/* loaded from: classes9.dex */
public final class SceneRecommendFragment$initTabLayout$1$3 implements TabLayout.OnTabSelectedListener {
    SceneRecommendFragment$initTabLayout$1$3() {
    }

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
}