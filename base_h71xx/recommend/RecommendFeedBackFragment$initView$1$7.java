package com.govee.base_h71xx.recommend;

import android.text.Editable;
import com.govee.base2home.util.EditTextWatcherImp;
import com.govee.base2light.ai4picture.SquareAiRefreshHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecommendFeedBackFragment$initView$1$7 extends EditTextWatcherImp {
    RecommendFeedBackFragment$initView$1$7() {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s2) {
        Intrinsics.checkNotNullParameter(s2, "s");
        SquareAiRefreshHelper.f44714c.isDestroy();
    }
}