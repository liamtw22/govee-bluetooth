package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2light.ac.diy.IRoomOp4Ble;
import com.govee.base2light.ac.diy.IRoomOp4Iot;
import com.govee.base2light.ac.diy.ISmartRoomOp;
import com.govee.base2light.ble.controller.HeartController;
import com.govee.base2light.ble.controller.SwitchController;
import com.govee.base_h71xx.sku_base.ble.BleCommH71xx;
import com.govee.base_h71xx.sku_base.iot.CmdTurn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SmartRoomOp471xx implements ISmartRoomOp {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f79104a = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private static final ArrayList<Integer> f79105b = CollectionsKt.arrayListOf(129, 200, 201, 297, 251, 93, 86, 118, 72, 79, 110, 60, 164, 166, 153, 174, 179, 165, 115, 61, 81, 126, 94, 99, 146, 189, 147, 308, 309, 170, 232, 233, 258, 214, 215, 222, 237, 252, 224, 226, 223, 225, 254, 151, 259, 160);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ArrayList<Integer> a() {
            return SmartRoomOp471xx.f79105b;
        }

        private Companion() {
        }
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    @NotNull
    public String getKey() {
        StringBuilder sb = new StringBuilder();
        Iterator<Integer> it2 = f79105b.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            sb.append(it2.next().intValue());
            sb.append("_");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    @NotNull
    public IRoomOp4Ble getRoomOp() {
        return new IRoomOp4Ble() { // from class: com.govee.base_h71xx.sku_base.scenes.builder.SmartRoomOp471xx.getRoomOp.1
            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public UUID getCharacteristicUUID() {
                return BleCommH71xx.N.a();
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public UUID getServiceUUID() {
                return BleCommH71xx.N.b();
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] heartBytes() {
                byte[] value = new HeartController().getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] makeBrightnessOpBytes(DeviceModel deviceModel, int i2) {
                return new byte[0];
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] makeMicBytesByRgb(DeviceModel deviceModel, int i2) {
                return new byte[0];
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] makeSetColorOpBytes(DeviceModel deviceModel, int i2) {
                return new byte[0];
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] makeSetColorTemOpBytes(DeviceModel deviceModel, int i2, int i3) {
                return new byte[0];
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public byte[] makeSwitchOpBytes(DeviceModel deviceModel, boolean z2) {
                byte[] value = new SwitchController(z2).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public int supportMic(DeviceModel deviceModel) {
                return 0;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public List<byte[]> makeSetColorOpBytes(DeviceModel deviceModel, int[] iArr) {
                return new ArrayList();
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Ble
            public List<byte[]> makeSetColorTemOpBytes(DeviceModel deviceModel, int[] iArr, int[] iArr2) {
                return new ArrayList();
            }
        };
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    @NotNull
    public IRoomOp4Iot getRoomOp4Iot() {
        return new IRoomOp4Iot() { // from class: com.govee.base_h71xx.sku_base.scenes.builder.SmartRoomOp471xx.getRoomOp4Iot.1
            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public String getOnlineCmd() {
                return "online";
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public AbsCmd makeBrightnessCmd(DeviceModel deviceModel, int i2) {
                return null;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public List<AbsCmd> makeColorCmd(DeviceModel deviceModel, int[] iArr) {
                return null;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public List<AbsCmd> makeColorTemCmd(DeviceModel deviceModel, int[] iArr, int[] iArr2) {
                return null;
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public AbsCmd makeSwitchCmd(DeviceModel deviceModel, boolean z2) {
                return new CmdTurn(z2);
            }

            @Override // com.govee.base2light.ac.diy.IRoomOp4Iot
            public int onlineCmdVersion(DeviceModel deviceModel) {
                return 0;
            }
        };
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    public boolean supportBle() {
        return true;
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    public int supportColorSize(@Nullable DeviceModel deviceModel) {
        return 0;
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    public boolean supportDevice(@Nullable DeviceModel deviceModel) {
        if (deviceModel == null) {
            return false;
        }
        return f79105b.contains(Integer.valueOf(deviceModel.getGoodsType()));
    }

    @Override // com.govee.base2light.ac.diy.ISmartRoomOp
    public boolean supportWifi() {
        return true;
    }
}