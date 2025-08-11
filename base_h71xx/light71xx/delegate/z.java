package com.govee.base_h71xx.light71xx.delegate;

import com.govee.mvvm.base.viewmodel.BaseViewModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class z implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ DelegateStateMode f77543d;

    public /* synthetic */ z(DelegateStateMode delegateStateMode) {
        this = delegateStateMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateStateMode.V(vm, this, (BaseViewModel.LoadStatus) obj);
    }
}