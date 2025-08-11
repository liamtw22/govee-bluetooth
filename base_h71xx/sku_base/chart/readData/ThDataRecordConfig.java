package com.govee.base_h71xx.sku_base.chart.readData;

import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThDataRecordConfig extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static transient ThDataRecordConfig instance;

    @NotNull
    private final Map<String, Long> lastReadTimeMap;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            StorageInfra.remove(ThDataRecordConfig.class.getSimpleName(), ThDataRecordConfig.class.getName());
        }

        @Nullable
        public final synchronized ThDataRecordConfig b() {
            try {
                if (ThDataRecordConfig.instance == null) {
                    ThDataRecordConfig.instance = (ThDataRecordConfig) StorageInfra.get(ThDataRecordConfig.class.getSimpleName(), ThDataRecordConfig.class);
                    if (ThDataRecordConfig.instance == null) {
                        ThDataRecordConfig.instance = new ThDataRecordConfig(null);
                        ThDataRecordConfig thDataRecordConfig = ThDataRecordConfig.instance;
                        Intrinsics.checkNotNull(thDataRecordConfig);
                        thDataRecordConfig.writeDef();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
            return ThDataRecordConfig.instance;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ThDataRecordConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String getKey(String str, String str2) {
        return str + "_" + str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getStartOffTime(@org.jetbrains.annotations.Nullable java.lang.String r6) {
        /*
            r5 = this;
            java.util.Map<java.lang.String, java.lang.Long> r0 = r5.lastReadTimeMap
            java.lang.Object r6 = r0.get(r6)
            java.lang.Long r6 = (java.lang.Long) r6
            r0 = 30241(0x7621, float:4.2377E-41)
            if (r6 == 0) goto L32
            long r1 = r6.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L32
            long r1 = r6.longValue()
            int r6 = com.govee.base2newth.chart.BleUtil.getTimeStamp(r1)
            long r1 = java.lang.System.currentTimeMillis()
            int r1 = com.govee.base2newth.chart.BleUtil.getTimeStamp(r1)
            long r1 = (long) r1
            long r3 = (long) r6
            long r1 = r1 - r3
            long r3 = (long) r0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 >= 0) goto L32
            int r6 = (int) r1
            int r6 = r6 + 1
            goto L33
        L32:
            r6 = r0
        L33:
            int r6 = java.lang.Math.min(r6, r0)
            r0 = 8
            int r6 = java.lang.Math.max(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.readData.ThDataRecordConfig.getStartOffTime(java.lang.String):int");
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final void updateStartTime(long j2, @Nullable String str, @Nullable String str2) {
        this.lastReadTimeMap.put(getKey(str, str2), Long.valueOf(j2));
        writeDef();
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    public void writeDef() {
        StorageInfra.put(ThDataRecordConfig.class.getSimpleName(), this);
    }

    private ThDataRecordConfig() {
        this.lastReadTimeMap = new ConcurrentHashMap();
    }
}