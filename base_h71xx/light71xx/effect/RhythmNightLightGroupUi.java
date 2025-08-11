package com.govee.base_h71xx.light71xx.effect;

import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.event.EventSelectedChanged;
import com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base2light.rhythm.ui.NightLightRhythmEffectUI;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.data.SkuCons;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class RhythmNightLightGroupUi extends AbsRhythmRelationGroupUI {

    @NotNull
    private final AppCompatActivity S;

    @NotNull
    private final DeviceModel T;

    @Nullable
    private RhyRule V;
    private boolean V0;

    @NotNull
    private final AbsRhythmUI.OnSelectChangeListener W;

    @NotNull
    private String X;

    @Nullable
    private RhythmNightSwitchUI Y;

    @Nullable
    private RhythmNightlightDialog Z;

    /* renamed from: k0, reason: collision with root package name */
    @Nullable
    private NightLightRhythmEffectUI f77544k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RhythmNightLightGroupUi(@NotNull AppCompatActivity activity, @NotNull DeviceModel deviceM, @Nullable RhyRule rhyRule, @NotNull AbsRhythmUI.OnSelectChangeListener listener) {
        super(activity, deviceM, listener, 0, 8, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceM, "deviceM");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.S = activity;
        this.T = deviceM;
        this.V = rhyRule;
        this.W = listener;
        this.X = "RhythmNightLight";
    }

    private final void X(RhyRule rhyRule) {
        RhyRule rhyRule2 = this.V;
        if (rhyRule2 != null) {
            rhyRule.copyFrom(rhyRule2, 1);
            if (!e0()) {
                rhyRule.copyFrom(rhyRule2, 2);
            }
            rhyRule.copyFrom(rhyRule2, 3);
            if (e0()) {
                return;
            }
            rhyRule.copyFrom(rhyRule2, 4);
        }
    }

    private final RhythmNightlightDialog a0() {
        if (this.Z == null) {
            this.Z = new RhythmNightlightDialog(this.S, new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RhythmNightLightGroupUi.b0(this.f77553c, (RhyRule) obj);
                }
            });
        }
        RhythmNightlightDialog rhythmNightlightDialog = this.Z;
        if (rhythmNightlightDialog != null) {
            rhythmNightlightDialog.n(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RhythmNightLightGroupUi.c0(this.f77554c);
                }
            });
        }
        return this.Z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(RhythmNightLightGroupUi rhythmNightLightGroupUi, RhyRule it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        rhythmNightLightGroupUi.V = it2;
        RhythmNightSwitchUI rhythmNightSwitchUI = rhythmNightLightGroupUi.Y;
        if (rhythmNightSwitchUI != null) {
            rhythmNightSwitchUI.a0(it2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(RhythmNightLightGroupUi rhythmNightLightGroupUi) {
        rhythmNightLightGroupUi.f77544k0 = null;
        return Unit.f141676a;
    }

    private final boolean e0() {
        return Intrinsics.areEqual(this.T.getSku(), SkuCons.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(RhythmNightLightGroupUi rhythmNightLightGroupUi, boolean z2) {
        boolean z5 = true;
        if (!rhythmNightLightGroupUi.V0) {
            RhythmNightSwitchUI rhythmNightSwitchUI = rhythmNightLightGroupUi.Y;
            if (!(rhythmNightSwitchUI != null ? rhythmNightSwitchUI.s() : true)) {
                z5 = false;
            }
        }
        EventSelectedChanged.sendEvent(z5);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(RhythmNightLightGroupUi rhythmNightLightGroupUi, RhythmNightSwitchUI rhythmNightSwitchUI) {
        NightLightRhythmEffectUI nightLightRhythmEffectUI = new NightLightRhythmEffectUI();
        nightLightRhythmEffectUI.x(new NlRhythmBrightnessUI(rhythmNightLightGroupUi.S, rhythmNightLightGroupUi.T, nightLightRhythmEffectUI));
        if (!rhythmNightSwitchUI.U()) {
            nightLightRhythmEffectUI.x(new NlRhythmColorUI(rhythmNightLightGroupUi.S, rhythmNightLightGroupUi.T, nightLightRhythmEffectUI));
        }
        ModelProvider modelProvider = new ModelProvider();
        String sku = rhythmNightLightGroupUi.T.getSku();
        Intrinsics.checkNotNullExpressionValue(sku, "getSku(...)");
        NlRhythmSceneUI nlRhythmSceneUI = new NlRhythmSceneUI(rhythmNightLightGroupUi.S, rhythmNightLightGroupUi.T, modelProvider.H(sku), nightLightRhythmEffectUI);
        nlRhythmSceneUI.a0(false, -1);
        nightLightRhythmEffectUI.x(nlRhythmSceneUI);
        if (!rhythmNightSwitchUI.U()) {
            nightLightRhythmEffectUI.x(new NlRhythmDiyUI(rhythmNightLightGroupUi.S, rhythmNightLightGroupUi.T, nightLightRhythmEffectUI));
        }
        rhythmNightLightGroupUi.f77544k0 = nightLightRhythmEffectUI;
        if (rhythmNightLightGroupUi.V == null) {
            rhythmNightLightGroupUi.V = new RhyRule();
        }
        NightLightRhythmEffectUI nightLightRhythmEffectUI2 = rhythmNightLightGroupUi.f77544k0;
        if (nightLightRhythmEffectUI2 != null) {
            nightLightRhythmEffectUI2.y(rhythmNightLightGroupUi.V);
        }
        RhythmNightlightDialog rhythmNightlightDialogA0 = rhythmNightLightGroupUi.a0();
        if (rhythmNightlightDialogA0 != null) {
            AppCompatActivity appCompatActivity = rhythmNightLightGroupUi.S;
            NightLightRhythmEffectUI nightLightRhythmEffectUI3 = rhythmNightLightGroupUi.f77544k0;
            Intrinsics.checkNotNull(nightLightRhythmEffectUI3);
            DeviceModel deviceModel = rhythmNightLightGroupUi.T;
            RhyRule rhyRule = rhythmNightLightGroupUi.V;
            Intrinsics.checkNotNull(rhyRule);
            RhythmNightlightDialog.show$default(rhythmNightlightDialogA0, appCompatActivity, nightLightRhythmEffectUI3, deviceModel, rhyRule, false, rhythmNightLightGroupUi.G(), 16, null);
        }
        return Unit.f141676a;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI
    @NotNull
    public String K() {
        return this.X;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI
    public void M(@NotNull AbsRhythmUI.OnSelectChangeListener selectChangeListener) {
        Intrinsics.checkNotNullParameter(selectChangeListener, "selectChangeListener");
        AppCompatActivity appCompatActivityD = D();
        if (appCompatActivityD != null) {
            DeviceModel deviceModelF = F();
            Intrinsics.checkNotNull(deviceModelF);
            final RhythmNightSwitchUI rhythmNightSwitchUI = new RhythmNightSwitchUI(appCompatActivityD, deviceModelF, this);
            rhythmNightSwitchUI.Y(new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RhythmNightLightGroupUi.f0(this.f77550c, ((Boolean) obj).booleanValue());
                }
            });
            rhythmNightSwitchUI.X(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RhythmNightLightGroupUi.g0(this.f77551c, rhythmNightSwitchUI);
                }
            });
            H().add(rhythmNightSwitchUI);
            this.Y = rhythmNightSwitchUI;
            RhyRule rhyRule = this.V;
            if (rhyRule != null) {
                rhythmNightSwitchUI.a0(rhyRule);
            }
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI
    public void Q(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.X = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(boolean r1) {
        /*
            r0 = this;
            r0.V0 = r1
            if (r1 != 0) goto L1b
            com.govee.base_h71xx.light71xx.effect.RhythmNightSwitchUI r1 = r0.Y
            if (r1 == 0) goto L11
            boolean r1 = r1.s()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L12
        L11:
            r1 = 0
        L12:
            boolean r1 = com.ihoment.base2app.ext.ExtKt.isFalse(r1)
            if (r1 != 0) goto L19
            goto L1b
        L19:
            r1 = 0
            goto L1c
        L1b:
            r1 = 1
        L1c:
            com.govee.base2light.rhythm.event.EventSelectedChanged.sendEvent(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.light71xx.effect.RhythmNightLightGroupUi.W(boolean):void");
    }

    @NotNull
    public final AppCompatActivity Y() {
        return this.S;
    }

    @NotNull
    public final AbsRhythmUI.OnSelectChangeListener Z() {
        return this.W;
    }

    public final boolean d0() {
        return this.V0;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI, com.govee.base2light.rhythm.ui.AbsRhythmUI, com.govee.ui.component.AbsUI
    public void f() {
        super.f();
        RhythmNightlightDialog rhythmNightlightDialog = this.Z;
        if (rhythmNightlightDialog == null || rhythmNightlightDialog == null) {
            return;
        }
        rhythmNightlightDialog.h();
    }

    public final void h0(boolean z2) {
        this.V0 = z2;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI, com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void l(@Nullable RhyRule rhyRule) {
        super.l(rhyRule);
        if (rhyRule != null) {
            this.V = rhyRule;
            RhythmNightSwitchUI rhythmNightSwitchUI = this.Y;
            if (rhythmNightSwitchUI != null) {
                rhythmNightSwitchUI.a0(rhyRule);
            }
            NightLightRhythmEffectUI nightLightRhythmEffectUI = this.f77544k0;
            if (nightLightRhythmEffectUI != null) {
                nightLightRhythmEffectUI.y(this.V);
            }
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI, com.govee.base2light.rhythm.ui.AbsRhythmUI.OnSelectChangeListener
    public void onStateChange(@NotNull AbsRhythmUI ui, int i2) {
        RhythmNightlightDialog rhythmNightlightDialogA0;
        Intrinsics.checkNotNullParameter(ui, "ui");
        super.onStateChange(ui, i2);
        if (i2 == 101 || (rhythmNightlightDialogA0 = a0()) == null) {
            return;
        }
        rhythmNightlightDialogA0.h();
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmRelationGroupUI, com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void r(@NotNull RhyRule rhyRule) {
        Intrinsics.checkNotNullParameter(rhyRule, "rhyRule");
        super.r(rhyRule);
        boolean z2 = false;
        boolean z5 = rhyRule.containsEmptyJsonRule(11) && rhyRule.getCommonSwitchValue(11) == 1;
        if (rhyRule.containsEmptyJsonRule(38) && rhyRule.getCommonSwitchValue(38) == 1) {
            z2 = true;
        }
        if (z5 || z2) {
            X(rhyRule);
        }
    }
}