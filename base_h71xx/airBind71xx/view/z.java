package com.govee.base_h71xx.airBind71xx.view;

import android.view.View;

/* loaded from: classes8.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f76096d;
    public final /* synthetic */ String f;

    public /* synthetic */ z(String str, String str2) {
        stringExtra = str;
        stringExtra4 = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AirUnBindAc.P1(this.f76095c, stringExtra, stringExtra4, view);
    }
}