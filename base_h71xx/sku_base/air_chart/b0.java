package com.govee.base_h71xx.sku_base.air_chart;

import android.util.ArrayMap;

/* loaded from: classes9.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayMap f78512d;
    public final /* synthetic */ long f;

    /* renamed from: g */
    public final /* synthetic */ long f78513g;

    public /* synthetic */ b0(ArrayMap arrayMap, long j2, long j3) {
        dataArrayMap = arrayMap;
        j2 = j2;
        j3 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChartController4PmMode.z(this.f78511c, dataArrayMap, j2, j3);
    }
}