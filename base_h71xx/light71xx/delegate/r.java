package com.govee.base_h71xx.light71xx.delegate;

import com.govee.base2light.ble.scenes.CategoryV1;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ DelegateSceneMode f77528d;

    public /* synthetic */ r(DelegateSceneMode delegateSceneMode) {
        this = delegateSceneMode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return DelegateSceneMode.b0(h71xxSceneDataVMU, this, (CategoryV1) obj);
    }
}