package com.govee.base_h71xx.light71xx.delegate.dialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.sameMode.SameModeInfo;
import com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode;
import com.govee.base_h71xx.light71xx.delegate.DelegateStateMode;
import com.govee.base_h71xx.light71xx.delegate.bean.LightBasicInfo;
import com.govee.base_h71xx.light71xx.delegate.bean.LightScene;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LightStateTabDialog$initDelegate$2 implements DelegateSceneMode.ISceneModeBehavior {

    /* renamed from: b */
    final /* synthetic */ BleIotInfo f77491b;

    LightStateTabDialog$initDelegate$2(BleIotInfo bleIotInfo) {
        bleIotInfo = bleIotInfo;
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
    public void applyScene(boolean z2, CategoryV1.SceneV1 scene) {
        LightState lightState;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int sceneCode = scene.getSceneCode(0, bleIotInfo.sku);
        LightStateTabDialog lightStateTabDialog = this.f77490a;
        LightState lightState2 = lightStateTabDialog.W;
        if (lightState2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("curLightState");
            lightState = null;
        } else {
            lightState = lightState2;
        }
        LightState lightStateCopy$default = LightState.copy$default(lightState, 0, null, null, null, null, 31, null);
        lightStateCopy$default.getLightScene().setSceneCode(sceneCode);
        lightStateCopy$default.getLightScene().setScene(scene);
        lightStateTabDialog.J(lightStateCopy$default);
        if (z2) {
            lightSceneLiveData().postValue(new LightScene(sceneCode, null, 2, null));
        }
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
    public MutableLiveData<LightBasicInfo> getLightBasicInfoLiveData() {
        return this.f77490a.L();
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
    public H71xxSceneDataVM getVM(AppCompatActivity ac) {
        DelegateSceneMode.ISceneModeBehavior iSceneModeBehavior;
        H71xxSceneDataVM vm;
        Intrinsics.checkNotNullParameter(ac, "ac");
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77490a.M;
        if (iStateModeBehavior != null && (iSceneModeBehavior = iStateModeBehavior.getISceneModeBehavior()) != null && (vm = iSceneModeBehavior.getVM(ac)) != null) {
            return vm;
        }
        H71xxSceneDataVM h71xxSceneDataVM = (H71xxSceneDataVM) new ViewModelProvider(ac).get(H71xxSceneDataVM.class);
        h71xxSceneDataVM.u1(SameModeInfo.CREATOR.c(bleIotInfo));
        return h71xxSceneDataVM;
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
    public boolean isShowNewRed() {
        return DelegateSceneMode.ISceneModeBehavior.DefaultImpls.isShowNewRed(this);
    }

    @Override // com.govee.base_h71xx.light71xx.delegate.DelegateSceneMode.ISceneModeBehavior
    public MutableLiveData<LightScene> lightSceneLiveData() {
        return this.f77490a.M();
    }
}