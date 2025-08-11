package com.govee.base_h71xx.wifi;

import com.govee.base2home.pact.BleUtil;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.message.ParserAdapter;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$bleConnected$2 extends ParserAdapter<Object> {
    BaseWifiConfigActivity$bleConnected$2() {
    }

    @Override // com.govee.ctlchannel.message.ParserAdapter, com.govee.ctlchannel.resp.IParser
    public Object transObj4Ble(byte[] bArr, byte b3, byte b5, SourceType sourceType, Continuation<? super Integer> continuation) {
        this.f79291b.W = BleUtil.getUnsignedByte(bArr[0]);
        return Boxing.boxInt(this.f79291b.W);
    }
}