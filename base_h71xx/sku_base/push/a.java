package com.govee.base_h71xx.sku_base.push;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public final /* synthetic */ class a implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ String f79097d;
    public final /* synthetic */ String f;

    public /* synthetic */ a(String str, String str2) {
        str = str;
        str2 = str2;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CommPushH71xx.e(this.f79096c, str, str2, dialogInterface);
    }
}