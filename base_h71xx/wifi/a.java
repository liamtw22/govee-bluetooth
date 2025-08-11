package com.govee.base_h71xx.wifi;

import com.govee.ui.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class a implements ConfirmDialog.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ String f79305b;

    /* renamed from: c */
    public final /* synthetic */ String f79306c;

    /* renamed from: d */
    public final /* synthetic */ boolean f79307d;

    public /* synthetic */ a(String str, String str2, boolean z2) {
        str = str;
        str2 = str2;
        z2 = z2;
    }

    @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
    public final void doDone() {
        BaseWifiConfigActivity.S2(this.f79304a, str, str2, z2);
    }
}