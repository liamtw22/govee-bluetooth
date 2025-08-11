package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.data.SkuCons;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerSupport {
    public static final int M = 0;
    public static final int N = 1;
    public static final int O = 2;

    /* renamed from: b, reason: collision with root package name */
    public static final int f78089b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static final int f78090c = 20;

    /* renamed from: d, reason: collision with root package name */
    public static final int f78091d = 1001;

    /* renamed from: e, reason: collision with root package name */
    public static final int f78092e = 1002;
    public static final int f = 1003;

    /* renamed from: g, reason: collision with root package name */
    public static final int f78093g = 1004;

    /* renamed from: h, reason: collision with root package name */
    public static final int f78094h = 2000;

    /* renamed from: i, reason: collision with root package name */
    public static final int f78095i = 3000;

    /* renamed from: j, reason: collision with root package name */
    public static final int f78096j = 5000;

    /* renamed from: k, reason: collision with root package name */
    public static final int f78097k = 6000;

    /* renamed from: l, reason: collision with root package name */
    public static final int f78098l = 7000;

    /* renamed from: m, reason: collision with root package name */
    public static final int f78099m = 8000;

    /* renamed from: n, reason: collision with root package name */
    public static final int f78100n = 9000;

    /* renamed from: o, reason: collision with root package name */
    public static final int f78101o = 4000;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final TimerSupport f78088a = new TimerSupport();

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78102p = {1, 2, 3, 4, 5, 6, 7, 8, 2000, 3000, 6000, 5000};

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78103q = {1, 2, 3, 4, 5, 6, 7, 8, 2000, 3000, 6000, 7000, 5000};

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78104r = {1, 2, 3, 4, 5, 6, 7, 8, 2000};

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78105s = {1, 2, 3, 4, 5, 6, 7, 8, 9, 2000, 3000};

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78106t = {1, 2, 3, 4, 5, 6, 7, 8, 2000};

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78107u = {1, 2, 3, 4, 5, 6, 7, 8, 9, 3000};

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78108v = {1, 2, 3, 4, 5, 6, 7, 8, 9, 3000};

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78109w = {1, 2, 3, 4, 5, 6, 7, 8, 3000};

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78110x = {1001, 1003, 3000, 8000};

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78111y = {1001, 1002, 1003, 3000, 8000};

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private static final Integer[] f78112z = {1001, 1002, 1003, 2000};

    @NotNull
    private static final Integer[] A = {1, 2, 3, 4, 5, 6, 7, 8, 9, 2000};

    @NotNull
    private static final Integer[] B = {1001, 1002, 1003, 5000, 3000, 2000};

    @NotNull
    private static final Integer[] C = {1001, 1002, 1003, 5000, 3000};

    @NotNull
    private static final Integer[] D = {1001, 1002, 1003, 5000, 3000, 7000};

    @NotNull
    private static final Integer[] E = {1001, 1002, 1003, 5000, 7000};

    @NotNull
    private static final Integer[] F = {1001, 1002, 1003, 5000};

    @NotNull
    private static final Integer[] G = {1001, 1002, 1003, 1004};

    @NotNull
    private static final Integer[] H = {1001, 1002, 1003, 9000, 3000};

    @NotNull
    private static final Integer[] I = {1001, 1002, 1003, 9000, 5000, 3000};

    @NotNull
    private static final Integer[] J = {1001, 1002, 1003, 4000};

    @NotNull
    private static final String[] K = {"H7101", "H7102", "H7100", "H7111", SkuCons.f86321k, SkuCons.f86310c0, SkuCons.f86319i, SkuCons.F, SkuCons.S, SkuCons.T, SkuCons.f86324n, SkuCons.V, SkuCons.W, SkuCons.Z};

    @NotNull
    private static final Integer[] L = {1000, 2000};

    private TimerSupport() {
    }

    private final String c(int i2, int i3) {
        if (i2 == BleProtocolConstants.f77953a.o0()) {
            return ResUtil.getString(R.string.h7111_mode_normal) + ": " + i3;
        }
        if (i2 == 3) {
            return ResUtil.getString(R.string.app_sleep_lead) + ": " + i3;
        }
        if (i2 == 4) {
            return ResUtil.getString(R.string.h7111_mode_nature) + ": " + i3;
        }
        if (i2 == 5) {
            String string = ResUtil.getString(R.string.humidity_4_h7141_custom);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 != 2) {
            return "";
        }
        String string2 = ResUtil.getString(R.string.humidity_4_h7141_auto);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final String d(int i2) {
        if (i2 == 2000) {
            String string = ResUtil.getString(R.string.humidity_4_h7141_custom);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 == 3000) {
            String string2 = ResUtil.getString(R.string.humidity_4_h7141_auto);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        switch (i2) {
            case 1001:
                String string3 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNull(string3);
                return string3;
            case 1002:
                String string4 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNull(string4);
                return string4;
            case 1003:
                String string5 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNull(string5);
                return string5;
            default:
                return "";
        }
    }

    private final String e(int i2) {
        if (i2 == 3000) {
            String string = ResUtil.getString(R.string.humidity_4_h7141_auto);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 == 5000) {
            String string2 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (i2 == 7000) {
            String string3 = ResUtil.getString(R.string.h7129_gear_strong);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        switch (i2) {
            case 1001:
                String string4 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                Intrinsics.checkNotNull(string4);
                return string4;
            case 1002:
                String string5 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                Intrinsics.checkNotNull(string5);
                return string5;
            case 1003:
                String string6 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                Intrinsics.checkNotNull(string6);
                return string6;
            default:
                return "";
        }
    }

    private final String f(int i2) {
        if (i2 == 1000) {
            String string = ResUtil.getString(R.string.h7184_kitchen_waste);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 != 2000) {
            return "";
        }
        String string2 = ResUtil.getString(R.string.h7184_storage);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static /* synthetic */ String getModeRemindStr$default(TimerSupport timerSupport, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        return timerSupport.h(str, z2);
    }

    public static /* synthetic */ Integer[] getSupportMode$default(TimerSupport timerSupport, String str, boolean z2, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return timerSupport.l(str, z2, str2);
    }

    public final int a(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        switch (sku.hashCode()) {
            case 68180710:
                return !sku.equals(SkuCons.f86320j) ? 0 : 1;
            case 68180711:
                return !sku.equals(SkuCons.X) ? 0 : 1;
            case 68180766:
                return sku.equals(SkuCons.f86321k) ? 1 : 0;
            case 68180772:
                return !sku.equals(SkuCons.S) ? 0 : 1;
            default:
                return 0;
        }
    }

    public final int b(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        switch (sku.hashCode()) {
            case 68180710:
                return !sku.equals(SkuCons.f86320j) ? 0 : 1;
            case 68180711:
                return !sku.equals(SkuCons.X) ? 0 : 1;
            case 68180766:
                return sku.equals(SkuCons.f86321k) ? 1 : 0;
            case 68180772:
                return !sku.equals(SkuCons.S) ? 0 : 1;
            default:
                return 0;
        }
    }

    public final byte g(int i2) {
        int i3 = i2 * 1000;
        return (byte) (i3 != 1004 ? i3 != 2000 ? i3 != 3000 ? i3 != 5000 ? i3 != 6000 ? i3 != 7000 ? i3 != 8000 ? i3 != 9000 ? BleProtocolConstants.f77953a.o0() : BleProtocolConstants.f77953a.n0() : BleProtocolConstants.f77953a.m0() : BleProtocolConstants.f77953a.H0() : BleProtocolConstants.f77953a.w0() : BleProtocolConstants.f77953a.B0() : BleProtocolConstants.f77953a.f0() : BleProtocolConstants.f77953a.k0() : BleProtocolConstants.f77953a.p0());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86319i) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86310c0) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86321k) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        if (r4 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.X) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86320j) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0069, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86332v) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (r4 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        if (r3.equals("H7111") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.G) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r3.equals("H7102") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0097, code lost:
    
        if (r3.equals("H7101") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        if (r3.equals("H7100") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.T) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.S) == false) goto L53;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String h(@org.jetbrains.annotations.NotNull java.lang.String r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            r1 = 0
            switch(r0) {
                case 68180642: goto L9a;
                case 68180643: goto L91;
                case 68180644: goto L88;
                case 68180648: goto L7f;
                case 68180674: goto L76;
                case 68180704: goto L63;
                case 68180710: goto L5a;
                case 68180711: goto L51;
                case 68180766: goto L3e;
                case 68180767: goto L2d;
                case 68180768: goto L23;
                case 68180772: goto L19;
                case 68180828: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto La2
        Lf:
            java.lang.String r4 = "H7160"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L37
            goto La2
        L19:
            java.lang.String r0 = "H7146"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L47
            goto La2
        L23:
            java.lang.String r4 = "H7142"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L37
            goto La2
        L2d:
            java.lang.String r4 = "H7141"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L37
            goto La2
        L37:
            int r3 = com.govee.ui.R.string.h7160_mode_timer_remind
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            return r3
        L3e:
            java.lang.String r0 = "H7140"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L47
            goto La2
        L47:
            if (r4 == 0) goto L50
            int r3 = com.govee.ui.R.string.h7160_mode_timer_remind
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            return r3
        L50:
            return r1
        L51:
            java.lang.String r0 = "H7127"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6c
            goto La2
        L5a:
            java.lang.String r0 = "H7126"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6c
            goto La2
        L63:
            java.lang.String r0 = "H7120"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L6c
            goto La2
        L6c:
            if (r4 == 0) goto L75
            int r3 = com.govee.ui.R.string.h7120_mode_timer_auto_remind
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            return r3
        L75:
            return r1
        L76:
            java.lang.String r4 = "H7111"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto La3
            goto La2
        L7f:
            java.lang.String r4 = "H7106"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto La2
            goto La3
        L88:
            java.lang.String r4 = "H7102"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto La3
            goto La2
        L91:
            java.lang.String r4 = "H7101"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto La3
            goto La2
        L9a:
            java.lang.String r4 = "H7100"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto La3
        La2:
            return r1
        La3:
            int r3 = com.govee.ui.R.string.h7111_mode_timer_remind
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.h(java.lang.String, boolean):java.lang.String");
    }

    @NotNull
    public final String i(int i2) {
        if (i2 == 2000) {
            String string = ResUtil.getString(R.string.humidity_4_h7141_custom);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (i2 == 3000) {
            String string2 = ResUtil.getString(R.string.humidity_4_h7141_auto);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (i2 == 4000) {
            String string3 = ResUtil.getString(R.string.h7130_constant_temperature);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (i2 != 5000) {
            if (i2 == 6000) {
                String string4 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            if (i2 == 7000) {
                String string5 = ResUtil.getString(R.string.h7111_mode_turbo);
                Intrinsics.checkNotNull(string5);
                return string5;
            }
            if (i2 == 8000) {
                String string6 = ResUtil.getString(R.string.h7150_mode_dry_clothes);
                Intrinsics.checkNotNull(string6);
                return string6;
            }
            if (i2 == 9000) {
                String string7 = ResUtil.getString(R.string.h7132_mode_fan);
                Intrinsics.checkNotNull(string7);
                return string7;
            }
            switch (i2) {
                case 1001:
                    String string8 = ResUtil.getString(R.string.heater_4_h7130_gear_low);
                    Intrinsics.checkNotNull(string8);
                    return string8;
                case 1002:
                    String string9 = ResUtil.getString(R.string.heater_4_h7130_gear_mid);
                    Intrinsics.checkNotNull(string9);
                    return string9;
                case 1003:
                    String string10 = ResUtil.getString(R.string.heater_4_h7130_gear_high);
                    Intrinsics.checkNotNull(string10);
                    return string10;
                case 1004:
                    break;
                default:
                    if (1 > i2 || i2 >= 21) {
                        return "";
                    }
                    String stringFormat = ResUtil.getStringFormat(R.string.h7111_mode_auto_gear, String.valueOf(i2));
                    Intrinsics.checkNotNull(stringFormat);
                    return stringFormat;
            }
        }
        String string11 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
        Intrinsics.checkNotNull(string11);
        return string11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.M) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.P) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.X) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86320j) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        return d(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.O) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.N) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        return e(r4);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String j(@org.jetbrains.annotations.NotNull java.lang.String r3, int r4) {
        /*
            r2 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            r1 = 68180708(0x4105ae4, float:1.6968854E-36)
            if (r0 == r1) goto L5c
            r1 = 68180723(0x4105af3, float:1.696888E-36)
            if (r0 == r1) goto L53
            r1 = 68180894(0x4105b9e, float:1.6969187E-36)
            if (r0 == r1) goto L45
            switch(r0) {
                case 68180710: goto L37;
                case 68180711: goto L2e;
                case 68180712: goto L25;
                case 68180713: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L64
        L1c:
            java.lang.String r0 = "H7129"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L69
            goto L64
        L25:
            java.lang.String r0 = "H7128"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L69
            goto L64
        L2e:
            java.lang.String r0 = "H7127"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L40
            goto L64
        L37:
            java.lang.String r0 = "H7126"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L40
            goto L64
        L40:
            java.lang.String r3 = r2.d(r4)
            return r3
        L45:
            java.lang.String r0 = "H7184"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L4e
            goto L64
        L4e:
            java.lang.String r3 = r2.f(r4)
            return r3
        L53:
            java.lang.String r0 = "H712C"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L69
            goto L64
        L5c:
            java.lang.String r0 = "H7124"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L69
        L64:
            java.lang.String r3 = r2.i(r4)
            return r3
        L69:
            java.lang.String r3 = r2.e(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.j(java.lang.String, int):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.M) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.P) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.X) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86320j) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004f, code lost:
    
        return d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.I) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.G) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0068, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.H) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006f, code lost:
    
        return c(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0084, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.O) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008d, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.N) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0094, code lost:
    
        return e(r1);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String k(@org.jetbrains.annotations.Nullable java.lang.String r4, int r5, int r6) {
        /*
            r3 = this;
            int r0 = r5 * 1000
            r1 = 3000(0xbb8, float:4.204E-42)
            if (r0 != r1) goto L7
            goto L9
        L7:
            int r1 = r0 + r6
        L9:
            if (r4 == 0) goto L95
            int r0 = r4.hashCode()
            r2 = 68180708(0x4105ae4, float:1.6968854E-36)
            if (r0 == r2) goto L87
            r2 = 68180723(0x4105af3, float:1.696888E-36)
            if (r0 == r2) goto L7e
            r2 = 68180894(0x4105b9e, float:1.6969187E-36)
            if (r0 == r2) goto L70
            switch(r0) {
                case 68180647: goto L62;
                case 68180648: goto L59;
                case 68180649: goto L50;
                default: goto L21;
            }
        L21:
            switch(r0) {
                case 68180710: goto L42;
                case 68180711: goto L39;
                case 68180712: goto L30;
                case 68180713: goto L26;
                default: goto L24;
            }
        L24:
            goto L95
        L26:
            java.lang.String r5 = "H7129"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L90
            goto L95
        L30:
            java.lang.String r5 = "H7128"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L90
            goto L95
        L39:
            java.lang.String r5 = "H7127"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4b
            goto L95
        L42:
            java.lang.String r5 = "H7126"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L4b
            goto L95
        L4b:
            java.lang.String r4 = r3.d(r1)
            return r4
        L50:
            java.lang.String r0 = "H7107"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L6b
            goto L95
        L59:
            java.lang.String r0 = "H7106"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L6b
            goto L95
        L62:
            java.lang.String r0 = "H7105"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L6b
            goto L95
        L6b:
            java.lang.String r4 = r3.c(r5, r6)
            return r4
        L70:
            java.lang.String r5 = "H7184"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L79
            goto L95
        L79:
            java.lang.String r4 = r3.f(r1)
            return r4
        L7e:
            java.lang.String r5 = "H712C"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L90
            goto L95
        L87:
            java.lang.String r5 = "H7124"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L90
            goto L95
        L90:
            java.lang.String r4 = r3.e(r1)
            return r4
        L95:
            java.lang.String r4 = r3.i(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.k(java.lang.String, int, int):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0141, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.A) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x014b, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0155, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86313e) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x015f, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86334x) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0169, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86333w) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x016f, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0176, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86306a0) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x017c, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.J;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0183, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.M) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x018d, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.P) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0197, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.X) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01a1, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86320j) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01a5, code lost:
    
        if (r5 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01af, code lost:
    
        return (java.lang.Integer[]) kotlin.collections.ArraysKt.plus((int[]) com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78112z, 3000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01b2, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78112z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01b9, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.N) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01bf, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0229, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86322l) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x022c, code lost:
    
        if (r5 == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0236, code lost:
    
        return (java.lang.Integer[]) kotlin.collections.ArraysKt.plus((int[]) com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78106t, 3000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0239, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78106t;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0240, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.O) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0243, code lost:
    
        if (r5 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0247, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x024a, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.E;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x025d, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.G) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0266, code lost:
    
        if (r4.equals("H7102") == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x026f, code lost:
    
        if (r4.equals("H7101") == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86315f0) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0278, code lost:
    
        if (r4.equals("H7100") == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0280, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78102p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86318h) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86316g) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78111y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.Z) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.W) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.S) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86324n) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ad, code lost:
    
        return com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.f78108v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e6, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86321k) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f0, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.E) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00fa, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.C) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0104, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86336z) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x010e, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.f86335y) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0118, code lost:
    
        if (r4.equals("H713A") == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x012d, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.D) == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0137, code lost:
    
        if (r4.equals(com.govee.data.SkuCons.B) == false) goto L213;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer[] l(@org.jetbrains.annotations.NotNull java.lang.String r4, boolean r5, @org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.TimerSupport.l(java.lang.String, boolean, java.lang.String):java.lang.Integer[]");
    }

    public final int m(int i2, int i3) {
        return i2 <= 1 ? (i2 * 1000) + i3 : i2 * 1000;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final int n(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        int iHashCode = sku.hashCode();
        if (iHashCode == 68180704) {
            return !sku.equals(SkuCons.f86332v) ? 0 : 1;
        }
        if (iHashCode == 68180766) {
            return sku.equals(SkuCons.f86321k) ? 1 : 0;
        }
        if (iHashCode == 68180769) {
            return !sku.equals(SkuCons.F) ? 0 : 2;
        }
        switch (iHashCode) {
            case 68180738:
                return !sku.equals(SkuCons.f86313e) ? 0 : 1;
            case 68180739:
                return !sku.equals(SkuCons.f) ? 0 : 1;
            default:
                switch (iHashCode) {
                    case 68180771:
                        return !sku.equals(SkuCons.f86324n) ? 0 : 1;
                    case 68180772:
                        return !sku.equals(SkuCons.S) ? 0 : 1;
                    case 68180773:
                        return !sku.equals(SkuCons.V) ? 0 : 1;
                    case 68180774:
                        return !sku.equals(SkuCons.W) ? 0 : 1;
                    case 68180775:
                        return !sku.equals(SkuCons.Z) ? 0 : 1;
                    default:
                        return 0;
                }
        }
    }

    public final boolean o(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return Intrinsics.areEqual(sku, SkuCons.K) || Intrinsics.areEqual(sku, SkuCons.f86320j) || Intrinsics.areEqual(sku, SkuCons.X) || Intrinsics.areEqual(sku, SkuCons.f86333w) || Intrinsics.areEqual(sku, SkuCons.f86334x) || Intrinsics.areEqual(sku, SkuCons.f86335y);
    }

    public final boolean p(@Nullable String str) {
        if (str != null) {
            return ArraysKt.contains(K, str);
        }
        return false;
    }
}