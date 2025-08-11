package com.govee.base_h71xx.light71xx.delegate;

import com.govee.base2light.ble.scenes.CategoryV1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes9.dex */
public final /* synthetic */ class k implements Function4 {
    public /* synthetic */ k() {
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return DelegateSceneMode.j0(this.f77518c, (CategoryV1.SceneV1) obj, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
    }
}