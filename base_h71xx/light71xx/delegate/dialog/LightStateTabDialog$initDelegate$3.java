package com.govee.base_h71xx.light71xx.delegate.dialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateStateMode;
import com.govee.base_h71xx.light71xx.delegate.bean.DiyConfiguration;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiy;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nLightStateTabDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog$initDelegate$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,320:1\n295#2,2:321\n*S KotlinDebug\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog$initDelegate$3\n*L\n192#1:321,2\n*E\n"})
/* loaded from: classes9.dex */
public final class LightStateTabDialog$initDelegate$3 implements DelegateDiyMode.IDiyModeBehavior {

    /* renamed from: a, reason: collision with root package name */
    private final MutableLiveData<LightDiy> f77492a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ LightStateTabDialog f77493b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ BleIotInfo f77494c;

    LightStateTabDialog$initDelegate$3(LightStateTabDialog lightStateTabDialog, BleIotInfo bleIotInfo) {
        this.f77493b = lightStateTabDialog;
        this.f77494c = bleIotInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(LightStateTabDialog lightStateTabDialog, List list, LightDiyModeUI applyEffect) {
        LightState lightState;
        Object next;
        DelegateDiyMode.IDiyModeBehavior iDiyModeBehavior;
        List<LightDiyModeUI> lightDiyModeList;
        Intrinsics.checkNotNullParameter(applyEffect, "applyEffect");
        LightState lightState2 = lightStateTabDialog.W;
        DelegateDiyMode delegateDiyMode = null;
        if (lightState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        } else {
            lightState = lightState2;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.getLightDiy().setDiyMode(applyEffect.e());
        lightStateTabDialog.J(lightStateCopy$default);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((LightDiyModeUI) next).e() == applyEffect.e()) {
                break;
            }
        }
        LightDiyModeUI lightDiyModeUI = (LightDiyModeUI) next;
        if (lightDiyModeUI == null) {
            DelegateStateMode.IStateModeBehavior iStateModeBehavior = lightStateTabDialog.M;
            lightDiyModeUI = (iStateModeBehavior == null || (iDiyModeBehavior = iStateModeBehavior.getIDiyModeBehavior()) == null || (lightDiyModeList = iDiyModeBehavior.getLightDiyModeList()) == null) ? null : (LightDiyModeUI) CollectionsKt.firstOrNull((List) lightDiyModeList);
        }
        if (lightDiyModeUI != null) {
            DelegateDiyMode delegateDiyMode2 = lightStateTabDialog.R;
            if (delegateDiyMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegateDiy");
            } else {
                delegateDiyMode = delegateDiyMode2;
            }
            delegateDiyMode.N(lightStateTabDialog.N, lightDiyModeUI.f(), lightDiyModeUI.g());
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public void colorChange(int[] colorArray) {
        Intrinsics.checkNotNullParameter(colorArray, "colorArray");
        LightStateTabDialog lightStateTabDialog = this.f77493b;
        LightState lightState = lightStateTabDialog.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.getLightDiy().setDiyColorList(ArraysKt.toMutableList(colorArray));
        lightStateTabDialog.J(lightStateCopy$default);
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public void diyModeDialog(AppCompatActivity ac) {
        DelegateDiyMode.IDiyModeBehavior iDiyModeBehavior;
        final List<LightDiyModeUI> lightDiyModeList;
        Intrinsics.checkNotNullParameter(ac, "ac");
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77493b.M;
        if (iStateModeBehavior == null || (iDiyModeBehavior = iStateModeBehavior.getIDiyModeBehavior()) == null || (lightDiyModeList = iDiyModeBehavior.getLightDiyModeList()) == null) {
            return;
        }
        BleIotInfo bleIotInfo = this.f77494c;
        final LightStateTabDialog lightStateTabDialog = this.f77493b;
        String str = bleIotInfo.sku;
        LightState lightState = lightStateTabDialog.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        new DiyModeEffectDialog(ac, str, lightDiyModeList, lightState.getLightDiy().getDiyMode(), new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LightStateTabDialog$initDelegate$3.b(lightStateTabDialog, lightDiyModeList, (LightDiyModeUI) obj);
            }
        }).show();
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public DiyConfiguration getConfiguration() {
        return new DiyConfiguration(this.f77493b.N, 0, 0, false, null, 30, null);
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public MutableLiveData<LightDiy> getLightDiyLiveData() {
        return this.f77492a;
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public List<LightDiyModeUI> getLightDiyModeList() {
        DelegateDiyMode.IDiyModeBehavior iDiyModeBehavior;
        List<LightDiyModeUI> lightDiyModeList;
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77493b.M;
        return (iStateModeBehavior == null || (iDiyModeBehavior = iStateModeBehavior.getIDiyModeBehavior()) == null || (lightDiyModeList = iDiyModeBehavior.getLightDiyModeList()) == null) ? new ArrayList() : lightDiyModeList;
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateDiyMode.IDiyModeBehavior
    public void speedChange(int i2) {
        LightStateTabDialog lightStateTabDialog = this.f77493b;
        LightState lightState = lightStateTabDialog.W;
        if (lightState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.getLightDiy().setSpeed(i2);
        lightStateTabDialog.J(lightStateCopy$default);
    }
}