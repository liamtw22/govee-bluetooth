package com.govee.base_h71xx.light71xx.delegate.dialog;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ LightStateTabDialog f77509d;

    public /* synthetic */ m(LightStateTabDialog lightStateTabDialog) {
        lightStateTabDialog = lightStateTabDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return LightStateTabDialog.T(h71xxDialogLightStateTabBinding, lightStateTabDialog, ((Boolean) obj).booleanValue());
    }
}