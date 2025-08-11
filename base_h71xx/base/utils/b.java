package com.govee.base_h71xx.base.utils;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ Observer f76586d;

    public /* synthetic */ b(Observer observer) {
        observer = observer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SingleLiveData.c(this.f76585c, observer, obj);
    }
}