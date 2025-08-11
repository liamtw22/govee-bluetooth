package com.govee.base_h71xx.light71xx.delegate.dialog;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.databinding.H71xxDialogLightStateTabBinding;
import com.govee.base_h71xx.light71xx.delegate.DelegateStateMode;
import com.govee.base_h71xx.light71xx.delegate.adapter.LightStateChildItem;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ BleIotInfo f77500d;
    public final /* synthetic */ DelegateStateMode.IStateModeBehavior f;

    /* renamed from: g */
    public final /* synthetic */ LightStateChildItem f77501g;

    /* renamed from: p */
    public final /* synthetic */ AppCompatActivity f77502p;

    public /* synthetic */ h(BleIotInfo bleIotInfo, DelegateStateMode.IStateModeBehavior iStateModeBehavior, LightStateChildItem lightStateChildItem, AppCompatActivity appCompatActivity) {
        bleIotInfo = bleIotInfo;
        behavior = iStateModeBehavior;
        lightStateChildItem = lightStateChildItem;
        ac = appCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return LightStateTabDialog.I(this.f77499c, bleIotInfo, behavior, lightStateChildItem, ac, (H71xxDialogLightStateTabBinding) obj);
    }
}