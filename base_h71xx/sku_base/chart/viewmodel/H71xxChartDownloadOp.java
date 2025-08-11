package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.ThUtil;
import com.govee.base2newth.data.AbsDownloadOp;
import com.govee.base_h71xx.sku_base.adjust.component.ServiceChartDataConfig;
import com.govee.base_h71xx.sku_base.chart.H71xxChartCons;
import com.govee.db.dao.AccountDatabase;
import com.govee.db.dao.H71xxModeChartDao;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.account.config.AccountConfig;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxChartDownloadOp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartDownloadOp.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartDownloadOp\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,227:1\n37#2:228\n36#2,3:229\n37#2:232\n36#2,3:233\n37#2:236\n36#2,3:237\n37#2:240\n36#2,3:241\n37#2:244\n36#2,3:245\n37#2:248\n36#2,3:249\n*S KotlinDebug\n*F\n+ 1 H71xxChartDownloadOp.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartDownloadOp\n*L\n54#1:228\n54#1:229,3\n56#1:232\n56#1:233,3\n91#1:236\n91#1:237,3\n93#1:240\n93#1:241,3\n137#1:244\n137#1:245,3\n177#1:248\n177#1:249,3\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxChartDownloadOp extends AbsDownloadOp {

    /* renamed from: q, reason: collision with root package name */
    private final int f78970q;

    /* renamed from: r, reason: collision with root package name */
    private long f78971r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f78972s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private final Lazy f78973t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private HashMap<Long, Integer> f78974u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H71xxChartDownloadOp(@NotNull String sku, @NotNull String device, int i2, long j2, boolean z2) {
        super(sku, device);
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        this.f78970q = i2;
        this.f78971r = j2;
        this.f78972s = z2;
        this.f78973t = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxChartDownloadOp.u();
            }
        });
        this.f78974u = new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxModeChartDao u() {
        return AccountDatabase.f86342b.c(AccountConfig.read().getAccountId()).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final H71xxModeChartDao v() {
        return (H71xxModeChartDao) this.f78973t.getValue();
    }

    private final boolean y(String str, String str2, String[] strArr, long j2) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArr) {
            String[] strArr2 = (String[]) new Regex(",").split(str3, 0).toArray(new String[0]);
            if (!Intrinsics.areEqual(strArr2[1], "65535") && strArr2.length == 3 && Integer.parseInt(strArr2[1]) >= 0) {
                int i2 = Integer.parseInt(strArr2[0]);
                int i3 = Integer.parseInt(strArr2[1]);
                long time = ThUtil.parseTime(strArr2[2]);
                long j3 = time - (time % 60000);
                if (j3 >= j2) {
                    arrayList.add(new H71xxModeChartTable(j3, str, str2, 1, 9000, 5100, i2, i3));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new H71xxChartDownloadOp$insertWithAirPurifier$1(arrayList, this, null), 3, null);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean z(java.lang.String r22, java.lang.String r23, java.lang.String[] r24, long r25) throws java.lang.NumberFormatException {
        /*
            r21 = this;
            r0 = r21
            r1 = r24
            com.ihoment.base2app.infra.SafeLog$Companion r2 = com.ihoment.base2app.infra.SafeLog.Companion
            int r3 = r1.length
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "thSet size="
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DownloadOp"
            r2.i(r4, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L25:
            r6 = 1
            if (r5 >= r3) goto Laf
            r7 = r1[r5]
            kotlin.text.Regex r8 = new kotlin.text.Regex
            java.lang.String r9 = ","
            r8.<init>(r9)
            java.util.List r7 = r8.split(r7, r4)
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.String[] r8 = new java.lang.String[r4]
            java.lang.Object[] r7 = r7.toArray(r8)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r8 = r7.length
            r9 = 4
            if (r8 != r9) goto Lab
            r8 = r7[r4]
            int r17 = java.lang.Integer.parseInt(r8)
            r8 = r7[r6]
            int r15 = com.govee.base2newth.ThUtil.parseTem(r8)
            r8 = 2
            r8 = r7[r8]
            int r8 = com.govee.base2newth.ThUtil.parseHum(r8)
            r9 = 3
            r7 = r7[r9]
            long r9 = com.govee.base2newth.ThUtil.parseTime(r7)
            r7 = 60000(0xea60, float:8.4078E-41)
            long r11 = (long) r7
            long r11 = r9 % r11
            long r10 = r9 - r11
            boolean r7 = com.govee.base2newth.ThUtil.isValidThData(r15, r8, r10)
            boolean r9 = r0.f78972s
            if (r9 == 0) goto L6f
            if (r8 <= 0) goto L73
        L6f:
            r9 = 9990(0x2706, float:1.3999E-41)
            if (r8 < r9) goto L77
        L73:
            r12 = r22
        L75:
            r7 = r4
            goto L8a
        L77:
            com.govee.base_h71xx.sku_base.chart.H71xxChartCons r9 = com.govee.base_h71xx.sku_base.chart.H71xxChartCons.f78777a
            r12 = r22
            boolean r9 = r9.l(r12)
            if (r9 == 0) goto L8a
            r9 = 10000(0x2710, float:1.4013E-41)
            if (r15 >= r9) goto L75
            r9 = -10000(0xffffffffffffd8f0, float:NaN)
            if (r15 > r9) goto L8a
            goto L75
        L8a:
            r9 = 32767(0x7fff, float:4.5916E-41)
            if (r15 != r9) goto L91
            if (r8 != r9) goto L91
            goto L92
        L91:
            r6 = r7
        L92:
            if (r6 == 0) goto Lab
            int r6 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            if (r6 < 0) goto Lab
            com.govee.db.table.H71xxModeChartTable r9 = new com.govee.db.table.H71xxModeChartTable
            r19 = 128(0x80, float:1.8E-43)
            r20 = 0
            r14 = 1
            r18 = 0
            r13 = r23
            r16 = r8
            r9.<init>(r10, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2.add(r9)
        Lab:
            int r5 = r5 + 1
            goto L25
        Laf:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto Lca
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            kotlinx.coroutines.CoroutineScope r7 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r1)
            com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartDownloadOp$insertWithMergeSku$1 r10 = new com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartDownloadOp$insertWithMergeSku$1
            r1 = 0
            r10.<init>(r0, r2, r1)
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
        Lca:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartDownloadOp.z(java.lang.String, java.lang.String, java.lang.String[], long):boolean");
    }

    public final void A(@NotNull HashMap<Long, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f78974u = map;
    }

    @Override // com.govee.base2newth.data.AbsDownloadOp
    protected long o() {
        return this.f78971r;
    }

    @Override // com.govee.base2newth.data.AbsDownloadOp, com.govee.base2newth.data.IDownloadOp
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.govee.base2newth.data.AbsDownloadOp
    protected boolean p(@NotNull String str, @NotNull String str2, @Nullable String[] strArr, long j2) {
        ArrayList arrayList;
        String sku = str;
        Integer num = -1;
        Intrinsics.checkNotNullParameter(sku, "sku");
        String device = str2;
        Intrinsics.checkNotNullParameter(device, "device");
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        ServiceChartDataConfig serviceChartDataConfig = ServiceChartDataConfig.f78086a;
        if (serviceChartDataConfig.a(this.f78970q)) {
            return y(str, str2, strArr, j2);
        }
        if (serviceChartDataConfig.c(this.f78970q)) {
            SafeLog.Companion.i("DownloadOp", "-----insertServiceData merge-----");
            return z(str, str2, strArr, j2);
        }
        SafeLog.Companion.i("DownloadOp", "-----insertServiceData not merge-----");
        ArrayList arrayList2 = new ArrayList();
        String str3 = ",";
        int i2 = 60000;
        int i3 = 3;
        if (new Regex(",").split(strArr[0], 0).toArray(new String[0]).length == 3) {
            Iterator it2 = ArrayIteratorKt.iterator(strArr);
            while (it2.hasNext()) {
                String[] strArr2 = (String[]) new Regex(str3).split((String) it2.next(), 0).toArray(new String[0]);
                if (strArr2.length == i3) {
                    int tem = ThUtil.parseTem(strArr2[0]);
                    int hum = ThUtil.parseHum(strArr2[1]);
                    long time = ThUtil.parseTime(strArr2[2]);
                    Integer num2 = num;
                    long j3 = time - (time % i2);
                    boolean zIsValidThData = ThUtil.isValidThData(tem, hum, j3);
                    if ((this.f78972s && hum <= 0) || hum >= 9990 || (H71xxChartCons.f78777a.l(sku) && (tem >= 10000 || tem <= -10000))) {
                        zIsValidThData = false;
                    }
                    if (!zIsValidThData || j3 < j2) {
                        sku = str;
                        device = str2;
                        num = num2;
                    } else {
                        Integer num3 = this.f78974u.containsKey(Long.valueOf(j3)) ? this.f78974u.get(Long.valueOf(j3)) : num2;
                        String str4 = str3;
                        ArrayList arrayList3 = arrayList2;
                        arrayList3.add(new H71xxModeChartTable(j3, sku, device, 1, tem, hum, num3 != null ? num3.intValue() : -1, 0, 128, null));
                        sku = str;
                        device = str2;
                        arrayList2 = arrayList3;
                        str3 = str4;
                        num = num2;
                        i3 = i3;
                        i2 = 60000;
                    }
                } else {
                    sku = str;
                    device = str2;
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = arrayList2;
            if (new Regex(",").split(strArr[0], 0).toArray(new String[0]).length == 4) {
                Iterator it3 = ArrayIteratorKt.iterator(strArr);
                while (it3.hasNext()) {
                    String[] strArr3 = (String[]) new Regex(",").split((String) it3.next(), 0).toArray(new String[0]);
                    if (strArr3.length == 4) {
                        int tem2 = ThUtil.parseTem(strArr3[0]);
                        int hum2 = ThUtil.parseHum(strArr3[1]);
                        int hum3 = ThUtil.parseHum(strArr3[2]);
                        long time2 = ThUtil.parseTime(strArr3[3]);
                        long j5 = time2 - (time2 % 60000);
                        if (ThUtil.isValidThpData(tem2, hum2, hum3, j5) && j5 >= j2) {
                            Integer num4 = this.f78974u.containsKey(Long.valueOf(j5)) ? this.f78974u.get(Long.valueOf(j5)) : num;
                            arrayList.add(new H71xxModeChartTable(j5, str, str2, 1, tem2, hum2, num4 != null ? num4.intValue() : -1, hum3));
                        }
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new H71xxChartDownloadOp$insertServiceData$1(this, arrayList, null), 3, null);
        }
        return true;
    }

    public final int w() {
        return this.f78970q;
    }

    @NotNull
    public final HashMap<Long, Integer> x() {
        return this.f78974u;
    }
}