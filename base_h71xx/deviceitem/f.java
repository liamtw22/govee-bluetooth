package com.govee.base_h71xx.deviceitem;

import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class f implements Function0 {

    /* renamed from: c */
    public final /* synthetic */ String f77370c;

    /* renamed from: d */
    public final /* synthetic */ String f77371d;

    public /* synthetic */ f(String str, String str2) {
        address = str;
        secretCode = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AbsModel4H7170.Y(address, secretCode);
    }
}