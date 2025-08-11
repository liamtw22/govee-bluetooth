package com.govee.base_h71xx.light71xx.effect;

import android.widget.ImageView;
import com.govee.base2light.rhythm.RhyRule;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ RhyRule f77565d;

    public /* synthetic */ l(RhyRule rhyRule) {
        rhyRule = rhyRule;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return RhythmNightlightDialog.q(this.f77564c, rhyRule, (ImageView) obj);
    }
}