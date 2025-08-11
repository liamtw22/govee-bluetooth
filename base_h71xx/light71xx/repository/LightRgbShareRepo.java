package com.govee.base_h71xx.light71xx.repository;

import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.AbsExpandInfo;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.message.GMessage;
import com.govee.ctlchannel.message.ParserAdapter;
import com.govee.skubusiness.repo.BaseShareRepo;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class LightRgbShareRepo extends BaseShareRepo {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private AbsExpandInfo f77614c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f77615d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function2<? super Boolean, ? super SourceType, Unit> f77616e;

    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> delayMessages() {
        return new ArrayList();
    }

    @Nullable
    public final AbsExpandInfo g() {
        return this.f77614c;
    }

    @Nullable
    public final Function2<Boolean, SourceType, Unit> h() {
        return this.f77616e;
    }

    public final void i(@NotNull AbsExpandInfo extInfo, boolean z2, @NotNull Function2<? super Boolean, ? super SourceType, Unit> syncCurrentDiyCall) {
        Intrinsics.checkNotNullParameter(extInfo, "extInfo");
        Intrinsics.checkNotNullParameter(syncCurrentDiyCall, "syncCurrentDiyCall");
        this.f77614c = extInfo;
        this.f77615d = z2;
        this.f77616e = syncCurrentDiyCall;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    public void initRepoInfo() {
    }

    public final boolean j() {
        return this.f77615d;
    }

    public final void k(boolean z2) {
        this.f77615d = z2;
    }

    public final void l(@Nullable AbsExpandInfo absExpandInfo) {
        this.f77614c = absExpandInfo;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @Nullable
    public ParserAdapter<?> loadParser(byte b3, byte b5, @Nullable UUID uuid) {
        if (b5 == BleProtocolConstants.f77953a.b0()) {
            return new ParserAdapter<Object>() { // from class: com.govee.base_h71xx.light71xx.repository.LightRgbShareRepo.loadParser.1
                @Override // com.govee.ctlchannel.message.ParserAdapter, com.govee.ctlchannel.resp.IParser
                public Object transObj4Ble(byte[] bArr, byte b6, byte b7, SourceType sourceType, Continuation<Object> continuation) {
                    Function2<Boolean, SourceType, Unit> function2H;
                    LightModeInfo lightModeInfoB;
                    int unsignedByte = BleUtil.getUnsignedByte(bArr[0]);
                    LightSubCmd.Companion companion = LightSubCmd.f77585b;
                    LightSubMode lightSubModeK = null;
                    if (unsignedByte == companion.b()) {
                        if (LightRgbShareRepo.this.j()) {
                            return null;
                        }
                        BrightnessOnOff brightnessOnOffB = BrightnessOnOff.f77571h.b(bArr, 1);
                        SafeLog.Companion companion2 = SafeLog.Companion;
                        String strD = LightRgbShareRepo.this.d();
                        Intrinsics.checkNotNullExpressionValue(strD, "<get-TAG>(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.d(strD, "brightnessOnOff:" + KtExtKt.toJson(brightnessOnOffB));
                        }
                        AbsExpandInfo absExpandInfoG = LightRgbShareRepo.this.g();
                        if (absExpandInfoG == null) {
                            return null;
                        }
                        absExpandInfoG.e(brightnessOnOffB);
                        return Unit.f141676a;
                    }
                    if (unsignedByte != companion.a() || LightRgbShareRepo.this.j()) {
                        return null;
                    }
                    LightModeInfo lightModeInfoB2 = LightModeInfo.f77579i.b(bArr, 1);
                    AbsExpandInfo absExpandInfoG2 = LightRgbShareRepo.this.g();
                    if (absExpandInfoG2 != null) {
                        absExpandInfoG2.f(lightModeInfoB2);
                    }
                    AbsExpandInfo absExpandInfoG3 = LightRgbShareRepo.this.g();
                    if (absExpandInfoG3 != null && (lightModeInfoB = absExpandInfoG3.b()) != null) {
                        lightSubModeK = lightModeInfoB.k();
                    }
                    if (lightSubModeK == LightSubMode.DIY && (function2H = LightRgbShareRepo.this.h()) != null) {
                        function2H.invoke(Boxing.boxBoolean(false), sourceType);
                    }
                    SafeLog.Companion companion3 = SafeLog.Companion;
                    String strD2 = LightRgbShareRepo.this.d();
                    Intrinsics.checkNotNullExpressionValue(strD2, "<get-TAG>(...)");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.d(strD2, "LightModeInfo:" + KtExtKt.toJson(lightModeInfoB2));
                    }
                    return Unit.f141676a;
                }
            };
        }
        return null;
    }

    public final void m(@Nullable Function2<? super Boolean, ? super SourceType, Unit> function2) {
        this.f77616e = function2;
    }

    @Override // com.govee.skubusiness.repo.IShareRepo
    @NotNull
    public List<GMessage<?>> necessaryMessages() {
        int i2 = 1;
        return BaseShareRepo.covertController2BleMsg$default(this, new AbsSingleController[]{new BrightnessOnOffController(null, i2, 0 == true ? 1 : 0), new LightRgbController(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)}, null, 2, null);
    }
}