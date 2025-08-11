package com.govee.base_h71xx.recommend;

import androidx.fragment.app.Fragment;
import com.govee.base_h71xx.recommend.RecommendFeedBackFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SceneRecommendFragment$recommendFeedBackDialog$2$1 implements Function0<Fragment> {
    SceneRecommendFragment$recommendFeedBackDialog$2$1() {
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a */
    public Fragment invoke() {
        RecommendFeedBackFragment.Companion companion = RecommendFeedBackFragment.N;
        String strV0 = this.f77775c.v0();
        Intrinsics.checkNotNull(strV0);
        return RecommendFeedBackFragment.Companion.newInstance$default(companion, strV0, 0, 2, null);
    }
}