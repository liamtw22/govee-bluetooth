package com.govee.base_h71xx.light71xx.delegate;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class s implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ DelegateSceneMode f77530d;

    public /* synthetic */ s(DelegateSceneMode delegateSceneMode) {
        this = delegateSceneMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateSceneMode.c0(h71xxSceneDataVMU, this, (Integer) obj);
    }
}