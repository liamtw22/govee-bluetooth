package com.govee.base_h71xx.deviceitem;

import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class e implements Function0 {

    /* renamed from: c */
    public final /* synthetic */ String f77368c;

    /* renamed from: d */
    public final /* synthetic */ String f77369d;

    public /* synthetic */ e(String str, String str2) {
        address = str;
        secretCode = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AbsModel4Cooker.l0(address, secretCode);
    }
}