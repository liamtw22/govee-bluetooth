package com.govee.base_h71xx.light71xx.effect;

import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.ui.AbsEffectUI;
import com.govee.base_h71xx.databinding.H71xxDialogNightlightRhythmBinding;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ AbsEffectUI f77560d;
    public final /* synthetic */ DeviceModel f;

    /* renamed from: g */
    public final /* synthetic */ RhyRule f77561g;

    /* renamed from: p */
    public final /* synthetic */ boolean f77562p;

    /* renamed from: v */
    public final /* synthetic */ List f77563v;

    public /* synthetic */ k(AbsEffectUI absEffectUI, DeviceModel deviceModel, RhyRule rhyRule, boolean z2, List list) {
        effectUI = absEffectUI;
        deviceModel = deviceModel;
        rhyRule = rhyRule;
        z2 = z2;
        list = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return RhythmNightlightDialog.p(this.f77559c, effectUI, deviceModel, rhyRule, z2, list, (H71xxDialogNightlightRhythmBinding) obj);
    }
}