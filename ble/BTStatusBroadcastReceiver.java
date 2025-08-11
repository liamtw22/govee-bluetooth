package com.govee.ble;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ihoment.base2app.broadcast.AbsDynamicBroadcastReceiver;
import com.ihoment.base2app.broadcast.Event4DynamicBroadcastReceiver;
import com.ihoment.base2app.infra.LogInfra;

/* loaded from: classes10.dex */
public class BTStatusBroadcastReceiver extends AbsDynamicBroadcastReceiver {
    @Override // com.ihoment.base2app.broadcast.AbsDynamicBroadcastReceiver
    protected IntentFilter getIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z2;
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
            if (12 == intExtra) {
                z2 = true;
            } else if (10 != intExtra) {
                return;
            } else {
                z2 = false;
            }
            if (LogInfra.openLog()) {
                LogInfra.Log.i("AbsDynamicBroadcastReceiver", "onReceive() btOpen = " + z2);
            }
            Event4DynamicBroadcastReceiver.sendBtChange(z2);
        }
    }
}