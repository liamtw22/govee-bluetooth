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
public final class AbsPactAdjustAc4BleIotV2$onCreate$frameResult$1 implements IFrameResult {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbsPactAdjustAc4BleIotV2 f78047a;

    AbsPactAdjustAc4BleIotV2$onCreate$frameResult$1(AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2) {
        this.f78047a = absPactAdjustAc4BleIotV2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2, int i2) {
        absPactAdjustAc4BleIotV2.finish();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void finding() {
        if (this.f78047a.h1()) {
            return;
        }
        this.f78047a.R2();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void initFucUi() {
        IFrame iFrameI2;
        if (this.f78047a.h1() || (iFrameI2 = this.f78047a.I2()) == null) {
            return;
        }
        AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2 = this.f78047a;
        PercentRelativeLayout percentRelativeLayout = absPactAdjustAc4BleIotV2.F2().f76918d;
        View viewE = this.f78047a.K2().e();
        Intrinsics.checkNotNull(viewE);
        iFrameI2.layout(absPactAdjustAc4BleIotV2, percentRelativeLayout, viewE.getId());
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void noFoundDevice() {
        if (this.f78047a.h1()) {
            return;
        }
        this.f78047a.Q2();
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void noSupportPact() {
        String str;
        String str2;
        if (this.f78047a.h1()) {
            return;
        }
        this.f78047a.Q2();
        if (this.f78047a.R) {
            return;
        }
        this.f78047a.R = true;
        BleIotInfo bleIotInfoM2 = this.f78047a.M2();
        String strReplace$default = null;
        if (bleIotInfoM2 != null) {
            str = bleIotInfoM2.sku + "_" + bleIotInfoM2.goodsType + "_" + bleIotInfoM2.pactType + "_" + bleIotInfoM2.pactCode;
        } else {
            str = null;
        }
        final AbsPactAdjustAc4BleIotV2 absPactAdjustAc4BleIotV2 = this.f78047a;
        AppOlderDialog.showAppOlderDialogWithErrorMsg(absPactAdjustAc4BleIotV2, str, new AppOlderDialog.Listener() { // from class: com.govee.base_h71xx.sku_base.adjust.j
            @Override // com.govee.base2home.custom.AppOlderDialog.Listener
            public final void onClickBtn(int i2) {
                AbsPactAdjustAc4BleIotV2$onCreate$frameResult$1.b(absPactAdjustAc4BleIotV2, i2);
            }
        });
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        BleIotInfo bleIotInfoM22 = this.f78047a.M2();
        String str3 = bleIotInfoM22 != null ? bleIotInfoM22.sku : null;
        BleIotInfo bleIotInfoM23 = this.f78047a.M2();
        if (bleIotInfoM23 != null && (str2 = bleIotInfoM23.device) != null) {
            strReplace$default = StringsKt.replace$default(str2, ":", "_", false, 4, (Object) null);
        }
        analyticsRecorder.g(str3 + "_" + strReplace$default, ParamFixedValue.Ir);
    }

    @Override // com.govee.base2light.pact.IFrameResult
    public void normal() {
        if (this.f78047a.h1()) {
            return;
        }
        this.f78047a.S2();
    }
}