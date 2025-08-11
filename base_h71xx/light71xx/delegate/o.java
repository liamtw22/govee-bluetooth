package com.govee.base_h71xx.light71xx.delegate;

import com.govee.base_h71xx.light71xx.delegate.bean.LightBasicInfo;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class o implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ H71xxSceneDataVM f77522d;

    public /* synthetic */ o(H71xxSceneDataVM h71xxSceneDataVM) {
        h71xxSceneDataVMU = h71xxSceneDataVM;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateSceneMode.d0(this.f77521c, h71xxSceneDataVMU, (LightBasicInfo) obj);
    }
}