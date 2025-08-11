package com.govee.ble.multi;

import com.govee.ble.BleController;
import com.ihoment.base2app.infra.LogInfra;
import java.util.ArrayList;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class MultiPackageManager {

    /* renamed from: c, reason: collision with root package name */
    private static final long f80172c = 300;

    /* renamed from: d, reason: collision with root package name */
    private static final String f80173d = "MultiPackageManager";

    /* renamed from: e, reason: collision with root package name */
    private static final byte f80174e = -95;
    private static final byte f = -94;

    /* renamed from: g, reason: collision with root package name */
    private static final byte f80175g = 0;

    /* renamed from: h, reason: collision with root package name */
    private static final byte f80176h = -1;

    /* renamed from: i, reason: collision with root package name */
    private static final byte f80177i = 0;

    /* renamed from: a, reason: collision with root package name */
    private boolean f80178a = false;

    /* renamed from: b, reason: collision with root package name */
    private MultiReadResponse f80179b;

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b3 : bArr) {
            sb.append("0x");
            String hexString = Integer.toHexString(b3 & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
            sb.append(" ");
        }
        return sb.toString();
    }

    private static byte b(byte[] bArr, int i2) {
        byte b3 = bArr[0];
        for (int i3 = 1; i3 < i2; i3++) {
            b3 = (byte) (b3 ^ bArr[i3]);
        }
        return b3;
    }

    private byte[] c(byte b3, byte b5, byte[] bArr) {
        byte[] bArr2 = new byte[20];
        bArr2[0] = -95;
        bArr2[1] = b3;
        bArr2[2] = b5;
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        bArr2[19] = b(bArr2, 19);
        return bArr2;
    }

    private boolean e(byte b3) {
        return -94 == b3;
    }

    private boolean f(byte b3) {
        return -95 == b3;
    }

    public boolean d(byte b3) {
        return f(b3) || e(b3);
    }

    public void g(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        if (d(bArr[0])) {
            LogInfra.Log.w(f80173d, "parseData toHexString = " + a(bArr));
            byte b3 = bArr[0];
            if (b3 == -95) {
                MultiWriteResponse multiWriteResponse = new MultiWriteResponse();
                multiWriteResponse.comType = bArr[1];
                multiWriteResponse.result = bArr[2] == 0;
                EventBus.getDefault().n(multiWriteResponse);
                return;
            }
            if (b3 == -94) {
                MultiReadResponse multiReadResponse = this.f80179b;
                if (multiReadResponse != null && multiReadResponse.comType != bArr[1]) {
                    MultiReadResponse multiReadResponse2 = new MultiReadResponse();
                    multiReadResponse2.result = false;
                    EventBus.getDefault().n(multiReadResponse2);
                    this.f80179b = null;
                }
                byte b5 = bArr[2];
                if (b5 == 0) {
                    MultiReadResponse multiReadResponse3 = this.f80179b;
                    if (multiReadResponse3 != null) {
                        multiReadResponse3.result = false;
                        EventBus.getDefault().n(this.f80179b);
                    }
                    MultiReadResponse multiReadResponse4 = new MultiReadResponse();
                    this.f80179b = multiReadResponse4;
                    multiReadResponse4.comType = bArr[1];
                    multiReadResponse4.amount = bArr[3];
                    multiReadResponse4.datas = new ArrayList();
                    return;
                }
                if (b5 != -1) {
                    MultiReadResponse multiReadResponse5 = this.f80179b;
                    if (multiReadResponse5 == null || b5 != multiReadResponse5.datas.size() + 1) {
                        return;
                    }
                    byte[] bArr2 = new byte[16];
                    System.arraycopy(bArr, 3, bArr2, 0, 16);
                    this.f80179b.datas.add(bArr2);
                    return;
                }
                MultiReadResponse multiReadResponse6 = this.f80179b;
                if (multiReadResponse6 != null) {
                    multiReadResponse6.result = multiReadResponse6.amount == multiReadResponse6.datas.size();
                    EventBus.getDefault().n(this.f80179b);
                    this.f80179b = null;
                } else {
                    MultiReadResponse multiReadResponse7 = new MultiReadResponse();
                    multiReadResponse7.result = false;
                    multiReadResponse7.comType = bArr[1];
                    EventBus.getDefault().n(multiReadResponse7);
                }
            }
        }
    }

    public void h() {
        this.f80178a = true;
    }

    public boolean i(UUID uuid, UUID uuid2, byte b3, byte[] bArr) {
        byte[] bArr2 = new byte[20];
        bArr2[0] = -94;
        bArr2[1] = b3;
        bArr2[2] = 0;
        if (bArr != null) {
            System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        }
        bArr2[19] = b(bArr2, 19);
        if (LogInfra.openLog()) {
            LogInfra.Log.w(f80173d, "sendRead toHexString = " + a(bArr2));
        }
        return BleController.getInstance().C(uuid, uuid2, bArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j(UUID uuid, UUID uuid2, byte b3, byte[] bArr) throws InterruptedException {
        boolean z2;
        boolean z5 = false;
        if (bArr == null || bArr.length <= 0 || bArr.length >= 4080) {
            return false;
        }
        this.f80178a = false;
        try {
            int length = bArr.length;
            int i2 = length % 16;
            boolean z6 = i2 == 0;
            int i3 = (length / 16) + (!z6);
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80173d, "length = " + length + " ; lastPacketFull = " + z6 + " ; packets = " + i3);
            }
            ArrayList arrayList = new ArrayList();
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(bArr, i6, bArr2, 0, (i5 != i3 + (-1) || z6) ? 16 : i2);
                arrayList.add(bArr2);
                i6 += 16;
                i5++;
            }
            int size = arrayList.size();
            if (LogInfra.openLog()) {
                LogInfra.Log.i(f80173d, "packetSize = " + size);
            }
            byte[] bArr3 = new byte[20];
            bArr3[0] = -95;
            bArr3[1] = b3;
            bArr3[2] = 0;
            bArr3[3] = (byte) size;
            bArr3[19] = b(bArr3, 19);
            if (!BleController.getInstance().C(uuid, uuid2, bArr3)) {
                return false;
            }
            if (LogInfra.openLog()) {
                LogInfra.Log.w(f80173d, "start toHexString = " + a(bArr3));
            }
            Thread.sleep(300L);
            int i7 = 0;
            while (i7 < size) {
                if (this.f80178a) {
                    return z5;
                }
                int i8 = i7 + 1;
                z2 = z5;
                try {
                    if (!BleController.getInstance().C(uuid, uuid2, c(b3, (byte) i8, (byte[]) arrayList.get(i7)))) {
                        return z2;
                    }
                    Thread.sleep(300L);
                    i7 = i8;
                    z5 = z2 ? 1 : 0;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    return z2;
                }
            }
            z2 = z5;
            if (this.f80178a) {
                return z2;
            }
            byte[] bArr4 = new byte[20];
            bArr4[z2 ? 1 : 0] = -95;
            bArr4[1] = b3;
            bArr4[2] = -1;
            bArr4[19] = b(bArr4, 19);
            if (!BleController.getInstance().C(uuid, uuid2, bArr4)) {
                return z2;
            }
            if (LogInfra.openLog()) {
                LogInfra.Log.w(f80173d, "end toHexString = " + a(bArr4));
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            z2 = z5;
        }
    }
}