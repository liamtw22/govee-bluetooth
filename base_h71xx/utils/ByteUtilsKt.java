package com.govee.base_h71xx.utils;

import com.govee.base2home.pact.BleUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ByteUtilsKt {
    @NotNull
    public static final List<Integer> bytesToInt(@NotNull byte[] value, boolean z2) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length;
        ArrayList arrayList = new ArrayList();
        int signedBytesToInt = getSignedBytesToInt(value, z2);
        int i2 = (length * 8) - 1;
        int i3 = (1 << i2) & signedBytesToInt;
        arrayList.add(Integer.valueOf((i3 >> i2) & 255));
        arrayList.add(Integer.valueOf(signedBytesToInt - i3));
        return arrayList;
    }

    public static /* synthetic */ List bytesToInt$default(byte[] bArr, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        return bytesToInt(bArr, z2);
    }

    public static final int getByteValueByIndex(int i2, int i3) {
        switch (i3) {
            case 1:
                return (i2 & 2) >> 1;
            case 2:
                return (i2 & 4) >> 2;
            case 3:
                return (i2 & 8) >> 3;
            case 4:
                return (i2 & 16) >> 4;
            case 5:
                return (i2 & 32) >> 5;
            case 6:
                return (i2 & 64) >> 6;
            case 7:
                return (i2 & 128) >> 7;
            default:
                return i2 & 1;
        }
    }

    @NotNull
    public static final byte[] getIntToBytes(int i2, boolean z2) {
        byte[] bArr = new byte[2];
        if (z2) {
            bArr[0] = (byte) ((i2 >> 8) & 255);
            bArr[1] = (byte) (i2 & 255);
            return bArr;
        }
        bArr[0] = (byte) (i2 & 255);
        bArr[1] = (byte) ((i2 >> 8) & 255);
        return bArr;
    }

    public static /* synthetic */ byte[] getIntToBytes$default(int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return getIntToBytes(i2, z2);
    }

    public static final int getSignedBytesToInt(@NotNull byte[] value, boolean z2) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length;
        int i2 = 0;
        if (z2) {
            int i3 = 0;
            while (i2 < length) {
                i3 += (value[(length - 1) - i2] & 255) << (i2 * 8);
                i2++;
            }
            return i3;
        }
        int i5 = 0;
        while (i2 < length) {
            i5 += (value[i2] & 255) << (i2 * 8);
            i2++;
        }
        return i5;
    }

    public static /* synthetic */ int getSignedBytesToInt$default(byte[] bArr, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        return getSignedBytesToInt(bArr, z2);
    }

    public static final int getUnSignedBytesToInt(@NotNull byte[] value, boolean z2) {
        Intrinsics.checkNotNullParameter(value, "value");
        int length = value.length;
        int i2 = 0;
        if (z2) {
            int unsignedByte = 0;
            while (i2 < length) {
                unsignedByte += (BleUtil.getUnsignedByte(value[(length - 1) - i2]) & 255) << (i2 * 8);
                i2++;
            }
            return unsignedByte;
        }
        int unsignedByte2 = 0;
        while (i2 < length) {
            unsignedByte2 += (BleUtil.getUnsignedByte(value[i2]) & 255) << (i2 * 8);
            i2++;
        }
        return unsignedByte2;
    }

    public static /* synthetic */ int getUnSignedBytesToInt$default(byte[] bArr, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        return getUnSignedBytesToInt(bArr, z2);
    }

    @NotNull
    public static final List<Byte> macGetByteList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ArrayList arrayList = new ArrayList();
        if (str.length() == 0) {
            return arrayList;
        }
        Iterator it2 = StringsKt.split$default((CharSequence) str, new String[]{":"}, false, 0, 6, (Object) null).iterator();
        while (it2.hasNext()) {
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it2.next(), CharsKt.checkRadix(16))));
        }
        return arrayList;
    }

    @NotNull
    public static final byte[] macGetReverseByteArray(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            return new byte[0];
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{":"}, false, 0, 6, (Object) null);
        byte[] bArr = new byte[listSplit$default.size()];
        int size = listSplit$default.size();
        for (int i2 = 0; i2 < size; i2++) {
            bArr[i2] = (byte) Integer.parseInt((String) listSplit$default.get((listSplit$default.size() - 1) - i2), CharsKt.checkRadix(16));
        }
        return bArr;
    }

    public static final int toUnsignedInt(byte b3) {
        return b3 & 255;
    }
}