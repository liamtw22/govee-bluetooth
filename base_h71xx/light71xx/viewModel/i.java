package com.govee.base_h71xx.light71xx.viewModel;

import kotlin.jvm.functions.Function2;

/* loaded from: classes9.dex */
public final /* synthetic */ class i implements Function2 {

    /* renamed from: d */
    public final /* synthetic */ NlCtrShareViewModel f77709d;

    public /* synthetic */ i(NlCtrShareViewModel nlCtrShareViewModel) {
        nlCtrShareViewModel = nlCtrShareViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return NlCtrShareViewModel$mIPlugOpCallbackAdapter$1.h(cmdPtReal, nlCtrShareViewModel, ((Boolean) obj).booleanValue(), (byte[]) obj2);
    }
}