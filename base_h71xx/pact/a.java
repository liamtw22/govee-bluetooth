package com.govee.base_h71xx.pact;

import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: c */
    public final /* synthetic */ String f77756c;

    /* renamed from: d */
    public final /* synthetic */ String f77757d;

    public /* synthetic */ a(String str, String str2) {
        address = str;
        secretCode = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AbsDeviceModel4BleIotH71xx.L0(address, secretCode);
    }
}