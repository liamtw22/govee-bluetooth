package com.govee.base_h71xx.pact;

import com.govee.data.SkuCons;
import com.govee.kt.ui.device.CardStyle;
import com.govee.kt.ui.device.Item1;
import com.govee.kt.ui.device.ItemTypeStyle;
import com.govee.kt.ui.device.SpanSize;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nItem4H71xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Item4H71xx.kt\ncom/govee/base_h71xx/pact/Item4H71xx\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,67:1\n18#2,4:68\n*S KotlinDebug\n*F\n+ 1 Item4H71xx.kt\ncom/govee/base_h71xx/pact/Item4H71xx\n*L\n51#1:68,4\n*E\n"})
/* loaded from: classes9.dex */
public final class Item4H71xx extends Item1 {

    /* renamed from: t, reason: collision with root package name */
    @Nullable
    private Boolean f77737t;

    /* renamed from: u, reason: collision with root package name */
    @Nullable
    private SensorData f77738u;

    public final boolean U(@Nullable SensorData sensorData) {
        if (ExtKt.isFalse(this.f77737t) || Intrinsics.areEqual(this.f77738u, sensorData)) {
            return false;
        }
        this.f77738u = sensorData;
        return true;
    }

    public final boolean V(boolean z2) {
        if (Intrinsics.areEqual(this.f77737t, Boolean.valueOf(z2))) {
            return false;
        }
        this.f77737t = Boolean.valueOf(z2);
        SafeLog.Companion companion = SafeLog.Companion;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return true;
        }
        LogInfra.Log.d(SkuCons.M, "checkSensorSwitchChange showSensorUi:" + z2);
        return true;
    }

    @Nullable
    public final SensorData W() {
        return this.f77738u;
    }

    @Nullable
    public final Boolean X() {
        return this.f77737t;
    }

    public final void Y(@Nullable SensorData sensorData) {
        this.f77738u = sensorData;
    }

    public final void Z(@Nullable Boolean bool) {
        this.f77737t = bool;
    }

    @Override // com.govee.kt.ui.device.Item1, com.govee.kt.ui.device.IItemType
    @NotNull
    public ItemTypeStyle itemType(boolean z2, int i2) {
        return i2 == CardStyle.CLASSICS.getStyle() ? z2 ? new ItemTypeStyle(35, SpanSize.BIG) : new ItemTypeStyle(34, SpanSize.SMALL) : new ItemTypeStyle(95, SpanSize.SMALL);
    }
}