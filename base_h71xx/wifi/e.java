package com.govee.base_h71xx.wifi;

import com.govee.ui.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final /* synthetic */ class e implements ConfirmDialog.DoneListener {

    /* renamed from: b */
    public final /* synthetic */ String f79312b;

    /* renamed from: c */
    public final /* synthetic */ String f79313c;

    /* renamed from: d */
    public final /* synthetic */ boolean f79314d;

    public /* synthetic */ e(String str, String str2, boolean z2) {
        string = str;
        text = str2;
        z2 = z2;
    }

    @Override // com.govee.ui.dialog.ConfirmDialog.DoneListener
    public final void doDone() {
        BaseWifiConfigActivity.E3(this.f79311a, string, text, z2);
    }
}