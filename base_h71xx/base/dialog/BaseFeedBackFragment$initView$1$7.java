package com.govee.base_h71xx.base.dialog;

import android.text.Editable;
import com.govee.base2home.util.EditTextWatcherImp;
import com.govee.base2light.ai4picture.SquareAiRefreshHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseFeedBackFragment$initView$1$7 extends EditTextWatcherImp {
    BaseFeedBackFragment$initView$1$7() {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s2) {
        Intrinsics.checkNotNullParameter(s2, "s");
        if (SquareAiRefreshHelper.f44714c.isDestroy()) {
            return;
        }
        this.f76318c.n0();
    }
}