package com.govee.base_h71xx.deviceitem;

import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class i implements Function0 {

    /* renamed from: c */
    public final /* synthetic */ String f77373c;

    /* renamed from: d */
    public final /* synthetic */ String f77374d;

    public /* synthetic */ i(String str, String str2) {
        address = str;
        secretCode = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AbsModel4RunState.l0(address, secretCode);
    }
}