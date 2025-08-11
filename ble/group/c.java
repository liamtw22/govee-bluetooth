package com.govee.ble.group;

import com.govee.ble.group.BleGroupController;
import java.util.List;
import java.util.UUID;

/* loaded from: classes10.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BleGroupController.IMsgCallBack f80115d;
    public final /* synthetic */ List f;

    /* renamed from: g */
    public final /* synthetic */ UUID f80116g;

    /* renamed from: p */
    public final /* synthetic */ UUID f80117p;

    /* renamed from: v */
    public final /* synthetic */ String f80118v;

    public /* synthetic */ c(BleGroupController.IMsgCallBack iMsgCallBack, List list, UUID uuid, UUID uuid2, String str) {
        iMsgCallBack = iMsgCallBack;
        list = list;
        uuid = uuid;
        uuid = uuid2;
        str = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BleGroupController.b(connectModel, iMsgCallBack, list, uuid, uuid, str);
    }
}