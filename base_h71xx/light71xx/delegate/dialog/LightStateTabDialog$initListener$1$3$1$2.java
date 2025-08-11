package com.govee.base_h71xx.light71xx.delegate.dialog;

import com.govee.base_h71xx.light71xx.delegate.DelegateStateMode;
import com.govee.ui.dialog.LoadingDialogV4_2;
import com.ihoment.base2app.dialog.BaseEventDialog;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nLightStateTabDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog$initListener$1$3$1$2\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,320:1\n63#2,4:321\n63#2,4:325\n*S KotlinDebug\n*F\n+ 1 LightStateTabDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/LightStateTabDialog$initListener$1$3$1$2\n*L\n259#1:321,4\n264#1:325,4\n*E\n"})
/* loaded from: classes9.dex */
public final class LightStateTabDialog$initListener$1$3$1$2 implements LoadingDialogV4_2.AutoCloseListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ LightStateTabDialog f77495a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f77496b;

    LightStateTabDialog$initListener$1$3$1$2(LightStateTabDialog lightStateTabDialog, String str) {
        this.f77495a = lightStateTabDialog;
        this.f77496b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("LightStateTabDialog", "clickClose()  isSuccess = " + z2 + " ");
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, boolean z2) {
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i("LightStateTabDialog", "clickClose()  isSuccess = " + z2 + " ");
        }
        BaseEventDialog.DialogHideEvent.sendDialogHideEvent(str);
        return Unit.f141676a;
    }

    @Override // com.govee.ui.dialog.LoadingDialogV4_2.AutoCloseListener
    public void autoClose() {
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77495a.M;
        if (iStateModeBehavior != null) {
            iStateModeBehavior.closePreview(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LightStateTabDialog$initListener$1$3$1$2.c(((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // com.govee.ui.dialog.LoadingDialogV4_2.AutoCloseListener
    public void clickClose() {
        DelegateStateMode.IStateModeBehavior iStateModeBehavior = this.f77495a.M;
        if (iStateModeBehavior != null) {
            final String str = this.f77496b;
            iStateModeBehavior.closePreview(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LightStateTabDialog$initListener$1$3$1$2.d(str, ((Boolean) obj).booleanValue());
                }
            });
        }
    }
}