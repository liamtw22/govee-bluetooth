package com.govee.base_h71xx.airBind71xx.viewModel;

import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final /* synthetic */ class n implements Function2 {

    /* renamed from: d */
    public final /* synthetic */ String f76129d;

    public /* synthetic */ n(String str) {
        cmdJsonStr = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return AirBindCtrShareVm$mIPlugOpCallbackAdapter$1.d(airBindCtrShareVm, cmdJsonStr, ((Boolean) obj).booleanValue(), (byte[]) obj2);
    }
}