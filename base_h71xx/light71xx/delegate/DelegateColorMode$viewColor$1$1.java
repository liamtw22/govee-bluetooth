package com.govee.base_h71xx.light71xx.delegate;

import com.govee.base2light.pact.newdetail.content.color.Color;
import com.govee.base2light.pact.newdetail.content.color.MyColorDialog;
import com.govee.base2light.pact.newdetail.view.ViewColor;
import com.govee.base_h71xx.light71xx.delegate.bean.LightColor;
import com.govee.ui.ac.MyColorEditAc;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nDelegateColorMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateColorMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateColorMode$viewColor$1$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,122:1\n63#2,4:123\n63#2,4:127\n63#2,4:131\n63#2,4:135\n63#2,4:139\n63#2,4:143\n*S KotlinDebug\n*F\n+ 1 DelegateColorMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateColorMode$viewColor$1$1\n*L\n30#1:123,4\n41#1:127,4\n58#1:131,4\n63#1:135,4\n68#1:139,4\n72#1:143,4\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateColorMode$viewColor$1$1 implements ViewColor.Listener {

    /* renamed from: b */
    final /* synthetic */ ViewColor f77404b;

    DelegateColorMode$viewColor$1$1(ViewColor viewColor) {
        viewColor = viewColor;
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public boolean canClickColorPlate() {
        return true;
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public boolean canClickMyColorDialogColor(Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        Integer orNull = ArraysKt.getOrNull(color.g(), 0);
        if (orNull != null) {
            DelegateColorMode delegateColorMode = this.f77403a;
            int iIntValue = orNull.intValue();
            LightColor value = delegateColorMode.B().getLightColorLiveData().getValue();
            if (value != null) {
                delegateColorMode.B().changeLightColor(value.copy(iIntValue));
            }
        }
        MyColorDialog myColorDialog = viewColor.getMyColorDialog();
        if (myColorDialog != null) {
            myColorDialog.hide();
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return true;
        }
        LogInfra.Log.i(strE, "canClickMyColorDialogColor() color = " + color);
        return true;
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void clickColor(Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void clickEditColor() {
        MyColorEditAc.jump2MyColorEditAc(viewColor.getContext(), this.f77403a.C().sku, false);
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void clickSaveColor() {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "clickSaveColor() ");
        }
        DelegateColorMode delegateColorMode = this.f77403a;
        LightColor value = delegateColorMode.B().getLightColorLiveData().getValue();
        delegateColorMode.F(value != null ? Integer.valueOf(value.getColor()) : null);
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void clickShowMoreColor() {
        ViewColor.Listener.DefaultImpls.clickShowMoreColor(this);
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "clickShowMoreColor() ");
        }
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void clickSingleColor(int i2, int i3) {
        LightColor value = this.f77403a.B().getLightColorLiveData().getValue();
        if (value != null) {
            this.f77403a.B().changeLightColor(value.copy(i2));
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "clickSingleColor()  color = " + i2 + " ; colorFrom = " + i3);
        }
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void onSelectedPlatePos(int i2, String str, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ViewColor.Listener.DefaultImpls.onSelectedPlatePos(this, i2, str, tag);
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "onSelectedPlatePos() called with: pos = " + i2 + ", name = " + str + ", tag = " + tag);
        }
    }

    @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
    public void realTimeColor(int i2, int i3, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = this.f77403a.e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "realTimeColor() called with: color = " + i2 + ", colorFrom = " + i3 + ", isFirstDown = " + z2);
        }
    }
}