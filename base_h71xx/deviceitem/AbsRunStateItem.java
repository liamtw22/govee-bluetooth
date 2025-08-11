package com.govee.base_h71xx.deviceitem;

import android.content.Context;
import android.view.View;
import com.govee.base2home.R;
import com.govee.base2home.main.AbsDevice;
import com.govee.base2home.qa.QaSkipEvent;
import com.govee.kt.ui.device.DevicesOp;
import com.govee.kt.ui.device.IDeviceItem;
import com.govee.kt.ui.device.IItem;
import com.govee.kt.ui.device.Item28;
import com.govee.kt.ui.device.base.IModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nRunStateItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsRunStateItem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,571:1\n1#2:572\n63#3,4:573\n63#3,4:577\n*S KotlinDebug\n*F\n+ 1 RunStateItem.kt\ncom/govee/base_h71xx/deviceitem/AbsRunStateItem\n*L\n553#1:573,4\n558#1:577,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsRunStateItem extends IDeviceItem {
    private final String X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRunStateItem(@NotNull AbsDevice device) {
        super(device);
        Intrinsics.checkNotNullParameter(device, "device");
        this.X = getClass().getSimpleName();
        G(N(device));
    }

    private final IItem N(AbsDevice absDevice) {
        Item28 item28 = new Item28();
        item28.syncDevice(absDevice);
        return item28;
    }

    public static /* synthetic */ void getTAG$annotations() {
    }

    @Override // com.govee.kt.ui.device.IDeviceItem
    protected void J() {
        IItem iItemL = l();
        Item28 item28 = iItemL instanceof Item28 ? (Item28) iItemL : null;
        if (item28 == null) {
            return;
        }
        item28.j(j().getDeviceName());
        l().syncDevice(j());
        L().syncDevice(j());
    }

    @NotNull
    public final IModel L() {
        DevicesOp devicesOp = DevicesOp.f119170a;
        IModel iModelU = devicesOp.u(j());
        if (iModelU != null) {
            return iModelU;
        }
        IModel iModelU2 = u();
        devicesOp.v(j(), iModelU2);
        return iModelU2;
    }

    public final String M() {
        return this.X;
    }

    protected abstract void O(@NotNull Context context, boolean z2);

    @Override // com.govee.kt.ui.device.IItemOp
    public final void onChildViewClick(@NotNull View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onChildViewClick() ");
        }
        if (v2.getId() == R.id.ivQa) {
            QaSkipEvent.sendQaSkipEvent(j().getKey());
        }
    }

    @Override // com.govee.kt.ui.device.IItemOp
    public final void onItemClick(@NotNull View v2) {
        Intrinsics.checkNotNullParameter(v2, "v");
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.X;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "onItemClick() ");
        }
        IModel iModelL = L();
        Context context = v2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iModelL.itemClickOp(context);
    }
}