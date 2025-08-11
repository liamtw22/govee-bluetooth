package com.govee.ble.scan;

import java.util.List;
import java.util.UUID;

/* loaded from: classes10.dex */
public class ScanParams {

    /* renamed from: a, reason: collision with root package name */
    public UUID[] f80240a;

    /* renamed from: b, reason: collision with root package name */
    public String[] f80241b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f80242c;

    /* renamed from: d, reason: collision with root package name */
    public String f80243d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f80244e = true;
    public boolean f = true;

    /* renamed from: g, reason: collision with root package name */
    public int f80245g = 0;

    public boolean a() {
        UUID[] uuidArr = this.f80240a;
        if (uuidArr != null && uuidArr.length != 0) {
            return false;
        }
        String[] strArr = this.f80241b;
        if (strArr != null && strArr.length != 0) {
            return false;
        }
        String[] strArr2 = this.f80242c;
        return strArr2 == null || strArr2.length == 0;
    }

    public void b(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = list.get(i2);
        }
        this.f80241b = strArr;
    }

    public void c(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        String[] strArr = new String[size];
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = list.get(i2);
        }
        this.f80242c = strArr;
    }
}