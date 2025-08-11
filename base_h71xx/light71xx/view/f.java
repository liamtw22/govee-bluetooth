package com.govee.base_h71xx.light71xx.view;

import com.govee.base2light.following.net.OneParamCallback;

/* loaded from: classes9.dex */
public final /* synthetic */ class f implements OneParamCallback {
    public /* synthetic */ f() {
    }

    @Override // com.govee.base2light.following.net.OneParamCallback
    public final void callback(Object obj) {
        DiyModeView.d(this.f77673a, ((Integer) obj).intValue());
    }
}