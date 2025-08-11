package com.govee.base_h71xx.light71xx.delegate;

import com.govee.mvvm.base.viewmodel.BaseViewModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ DelegateSceneMode f77524d;

    public /* synthetic */ p(DelegateSceneMode delegateSceneMode) {
        this = delegateSceneMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateSceneMode.Z(h71xxSceneDataVMU, this, (BaseViewModel.LoadStatus) obj);
    }
}