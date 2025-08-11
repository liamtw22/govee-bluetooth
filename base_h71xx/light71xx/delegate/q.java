package com.govee.base_h71xx.light71xx.delegate;

import com.govee.base_h71xx.light71xx.delegate.bean.LightScene;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class q implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ H71xxSceneDataVM f77526d;

    public /* synthetic */ q(H71xxSceneDataVM h71xxSceneDataVM) {
        h71xxSceneDataVMU = h71xxSceneDataVM;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateSceneMode.a0(this.f77525c, h71xxSceneDataVMU, (LightScene) obj);
    }
}