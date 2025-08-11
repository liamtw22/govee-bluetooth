package com.govee.base_h71xx.light71xx.delegate.dialog;

import android.widget.TextView;
import com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBinding;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ H71xxDialogLightStateTabBinding f77506d;

    public /* synthetic */ k(H71xxDialogLightStateTabBinding h71xxDialogLightStateTabBinding) {
        h71xxDialogLightStateTabBindingI = h71xxDialogLightStateTabBinding;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return LightStateTabDialog.S(this.f77505c, h71xxDialogLightStateTabBindingI, (TextView) obj);
    }
}