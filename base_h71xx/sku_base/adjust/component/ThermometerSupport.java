package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.data.SkuCons;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ThermometerSupport {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ThermometerSupport f78087a = new ThermometerSupport();

    private ThermometerSupport() {
    }

    @NotNull
    public final String a(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        if (Intrinsics.areEqual(sku, SkuCons.F) || Intrinsics.areEqual(sku, SkuCons.f86324n)) {
            String string = ResUtil.getString(R.string.h7143_bind_support_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = ResUtil.getString(R.string.app_group_support_label);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7143_hint_4_bind_th);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r3.equals("H7111") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.I) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.G) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.H) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r3.equals("H7102") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r3.equals("H7101") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0062, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7111_hint_4_bind_th);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (r3.equals("H7100") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7100_hint_4_bind_th);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86324n) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.F) == false) goto L35;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            java.lang.String r1 = "getString(...)"
            switch(r0) {
                case 68180642: goto L6c;
                case 68180643: goto L59;
                case 68180644: goto L50;
                case 68180647: goto L47;
                case 68180648: goto L3e;
                case 68180649: goto L35;
                case 68180674: goto L2c;
                case 68180769: goto L19;
                case 68180771: goto L10;
                default: goto Le;
            }
        Le:
            goto L74
        L10:
            java.lang.String r0 = "H7145"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L22
            goto L74
        L19:
            java.lang.String r0 = "H7143"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L22
            goto L74
        L22:
            int r3 = com.govee.ui.R.string.h7143_hint_4_bind_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L2c:
            java.lang.String r0 = "H7111"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
            goto L74
        L35:
            java.lang.String r0 = "H7107"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L7e
            goto L74
        L3e:
            java.lang.String r0 = "H7106"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L7e
            goto L74
        L47:
            java.lang.String r0 = "H7105"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L7e
            goto L74
        L50:
            java.lang.String r0 = "H7102"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
            goto L74
        L59:
            java.lang.String r0 = "H7101"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
            goto L74
        L62:
            int r3 = com.govee.ui.R.string.h7111_hint_4_bind_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L6c:
            java.lang.String r0 = "H7100"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L7e
        L74:
            int r3 = com.govee.ui.R.string.humidify_hint_4_bind_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L7e:
            int r3 = com.govee.ui.R.string.h7100_hint_4_bind_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport.b(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.V) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86324n) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.F) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7143_thermometer_what_des);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.I) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.G) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.H) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        if (r3.equals("H7100") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7100_thermometer_what_des);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.Z) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.W) == false) goto L38;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            java.lang.String r1 = "getString(...)"
            switch(r0) {
                case 68180642: goto L76;
                case 68180647: goto L6d;
                case 68180648: goto L64;
                case 68180649: goto L5b;
                case 68180706: goto L48;
                case 68180769: goto L35;
                case 68180771: goto L2c;
                case 68180773: goto L23;
                case 68180774: goto L1a;
                case 68180775: goto L10;
                default: goto Le;
            }
        Le:
            goto L7e
        L10:
            java.lang.String r0 = "H7149"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L1a:
            java.lang.String r0 = "H7148"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L23:
            java.lang.String r0 = "H7147"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L2c:
            java.lang.String r0 = "H7145"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L35:
            java.lang.String r0 = "H7143"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L3e:
            int r3 = com.govee.ui.R.string.h7143_thermometer_what_des
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L48:
            java.lang.String r0 = "H7122"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L51
            goto L7e
        L51:
            int r3 = com.govee.ui.R.string.h7122_thermometer_what_des
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L5b:
            java.lang.String r0 = "H7107"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L7e
            goto L88
        L64:
            java.lang.String r0 = "H7106"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
            goto L7e
        L6d:
            java.lang.String r0 = "H7105"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
            goto L7e
        L76:
            java.lang.String r0 = "H7100"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
        L7e:
            int r3 = com.govee.ui.R.string.h7100_thermometer_what_des
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L88:
            int r3 = com.govee.ui.R.string.h7100_thermometer_what_des
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport.c(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.V) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86324n) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.F) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7143_thermometer_what_des_pre);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.I) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.G) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.H) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
    
        if (r3.equals("H7100") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7100_thermometer_what_des_pre);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0091, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.Z) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.W) == false) goto L38;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "sku"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int r0 = r3.hashCode()
            java.lang.String r1 = "getString(...)"
            switch(r0) {
                case 68180642: goto L76;
                case 68180647: goto L6d;
                case 68180648: goto L64;
                case 68180649: goto L5b;
                case 68180706: goto L48;
                case 68180769: goto L35;
                case 68180771: goto L2c;
                case 68180773: goto L23;
                case 68180774: goto L1a;
                case 68180775: goto L10;
                default: goto Le;
            }
        Le:
            goto L7e
        L10:
            java.lang.String r0 = "H7149"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L1a:
            java.lang.String r0 = "H7148"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L23:
            java.lang.String r0 = "H7147"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L2c:
            java.lang.String r0 = "H7145"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L35:
            java.lang.String r0 = "H7143"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3e
            goto L7e
        L3e:
            int r3 = com.govee.ui.R.string.h7143_thermometer_what_des_pre
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L48:
            java.lang.String r0 = "H7122"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L51
            goto L7e
        L51:
            int r3 = com.govee.ui.R.string.h7122_thermometer_what_des_pre
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L5b:
            java.lang.String r0 = "H7107"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L7e
            goto L88
        L64:
            java.lang.String r0 = "H7106"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
            goto L7e
        L6d:
            java.lang.String r0 = "H7105"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
            goto L7e
        L76:
            java.lang.String r0 = "H7100"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L88
        L7e:
            int r3 = com.govee.ui.R.string.h7100_thermometer_what_des_pre
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        L88:
            int r3 = com.govee.ui.R.string.h7100_thermometer_what_des_pre
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport.d(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86324n) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.F) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7143_dialog_unbind_4_th);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.f86321k) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        r3 = com.ihoment.base2app.util.ResUtil.getString(com.govee.ui.R.string.h7140_dialog_unbind_4_th);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        if (r3.equals(com.govee.data.SkuCons.S) == false) goto L23;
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
    public final java.lang.String e(@org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "getString(...)"
            if (r3 == 0) goto L44
            int r1 = r3.hashCode()
            switch(r1) {
                case 68180766: goto L31;
                case 68180767: goto Lb;
                case 68180768: goto Lb;
                case 68180769: goto L1e;
                case 68180770: goto Lb;
                case 68180771: goto L15;
                case 68180772: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L44
        Lc:
            java.lang.String r1 = "H7146"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3a
            goto L44
        L15:
            java.lang.String r1 = "H7145"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L27
            goto L44
        L1e:
            java.lang.String r1 = "H7143"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L27
            goto L44
        L27:
            int r3 = com.govee.ui.R.string.h7143_dialog_unbind_4_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        L31:
            java.lang.String r1 = "H7140"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3a
            goto L44
        L3a:
            int r3 = com.govee.ui.R.string.h7140_dialog_unbind_4_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        L44:
            int r3 = com.govee.ui.R.string.humidify_dialog_unbind_4_th
            java.lang.String r3 = com.ihoment.base2app.util.ResUtil.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport.e(java.lang.String):java.lang.String");
    }
}