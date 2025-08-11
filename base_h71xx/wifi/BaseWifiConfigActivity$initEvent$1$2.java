package com.govee.base_h71xx.wifi;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$initEvent$1$2 implements TextWatcher {
    BaseWifiConfigActivity$initEvent$1$2() {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s2) {
        Intrinsics.checkNotNullParameter(s2, "s");
        this.f79297c.Y3();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s2, int i2, int i3, int i5) {
        Intrinsics.checkNotNullParameter(s2, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s2, int i2, int i3, int i5) {
        Intrinsics.checkNotNullParameter(s2, "s");
    }
}