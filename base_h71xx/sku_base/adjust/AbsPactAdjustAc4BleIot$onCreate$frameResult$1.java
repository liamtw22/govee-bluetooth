package com.govee.base_h71xx.sku_base.adjust;

import android.view.View;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.custom.AppOlderDialog;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.IFrame;
import com.govee.base2light.pact.IFrameResult;
import com.zhy.android.percent.support.PercentRelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes9.dex */
public final class AbsPactAdjustAc4BleIot$onCreate$frameResult$1 implements IFrameResult {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbsPactAdjustAc4BleIot f78044a;

    AbsPactAdjustAc4BleIot$onCreate$frameResult$1(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot) {
        this.f78044a = absPactAdjustAc4BleIot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot, int i2) {
        absPactAdjustAc4BleIot.finish();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void finding() {
        this.f78044a.b3();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void initFucUi() {
        IFrame iFrameO2;
        if (this.f78044a.h1() || (iFrameO2 = this.f78044a.O2()) == null) {
            return;
        }
        AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot = this.f78044a;
        PercentRelativeLayout percentRelativeLayoutN2 = absPactAdjustAc4BleIot.N2();
        View viewE = this.f78044a.Q2().e();
        Intrinsics.checkNotNull(viewE);
        iFrameO2.layout(absPactAdjustAc4BleIot, percentRelativeLayoutN2, viewE.getId());
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void noFoundDevice() {
        this.f78044a.a3();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void noSupportPact() {
        String str;
        String str2;
        this.f78044a.a3();
        if (this.f78044a.W) {
            return;
        }
        this.f78044a.W = true;
        BleIotInfo bleIotInfoS2 = this.f78044a.S2();
        String strReplace$default = null;
        if (bleIotInfoS2 != null) {
            str = bleIotInfoS2.sku + "_" + bleIotInfoS2.goodsType + "_" + bleIotInfoS2.pactType + "_" + bleIotInfoS2.pactCode;
        } else {
            str = null;
        }
        final AbsPactAdjustAc4BleIot absPactAdjustAc4BleIot = this.f78044a;
        AppOlderDialog.showAppOlderDialogWithErrorMsg(absPactAdjustAc4BleIot, str, new AppOlderDialog.Listener() { // from class: com.govee.base_h71xx.sku_base.adjust.g
            @Override // com.govee.base2home.custom.AppOlderDialog.Listener
            public final void onClickBtn(int i2) {
                AbsPactAdjustAc4BleIot$onCreate$frameResult$1.b(absPactAdjustAc4BleIot, i2);
            }
        });
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        BleIotInfo bleIotInfoS22 = this.f78044a.S2();
        String str3 = bleIotInfoS22 != null ? bleIotInfoS22.sku : null;
        BleIotInfo bleIotInfoS23 = this.f78044a.S2();
        if (bleIotInfoS23 != null && (str2 = bleIotInfoS23.device) != null) {
            strReplace$default = StringsKt.replace$default(str2, ":", "_", false, 4, (Object) null);
        }
        analyticsRecorder.g(str3 + "_" + strReplace$default, ParamFixedValue.Ir);
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void normal() {
        this.f78044a.c3();
    }
}