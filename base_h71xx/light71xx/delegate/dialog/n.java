package com.govee.base_h71xx.light71xx.delegate.dialog;

import com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ List f77511d;

    public /* synthetic */ n(List list) {
        lightDiyModeList = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return LightStateTabDialog$initDelegate$3.b(lightStateTabDialog, lightDiyModeList, (LightDiyModeUI) obj);
    }
}