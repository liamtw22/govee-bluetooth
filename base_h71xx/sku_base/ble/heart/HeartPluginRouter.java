package com.govee.base_h71xx.sku_base.ble.heart;

import com.govee.base2home.pact.Protocol;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nHeartPluginRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartPluginRouter.kt\ncom/govee/base_h71xx/sku_base/ble/heart/HeartPluginRouter\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,62:1\n70#2,4:63\n*S KotlinDebug\n*F\n+ 1 HeartPluginRouter.kt\ncom/govee/base_h71xx/sku_base/ble/heart/HeartPluginRouter\n*L\n38#1:63,4\n*E\n"})
/* loaded from: classes9.dex */
public final class HeartPluginRouter {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HeartPluginRouter f78639a = new HeartPluginRouter();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f78640b = "HeartPlugin";

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private static String f78641c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private static HeartPluginImpl f78642d;

    private HeartPluginRouter() {
    }

    private final String d(int i2, Protocol protocol) {
        return "G:" + i2 + "P:" + protocol.f33656c + "-" + protocol.f33657d;
    }

    @Nullable
    public final HeartPluginImpl a(int i2, @NotNull Protocol protocol) {
        HeartPluginImpl heartPluginImpl;
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        String strD = d(i2, protocol);
        if (Intrinsics.areEqual(strD, f78641c) && (heartPluginImpl = f78642d) != null) {
            return heartPluginImpl;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String str = f78640b;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return null;
        }
        LogInfra.Log.e(str, "HeartPluginRouter getHearPlugin null: " + strD + "  mPluginKey:" + f78641c);
        return null;
    }

    @NotNull
    public final String b() {
        return f78640b;
    }

    public final void c() {
        UtlisKt.logd(f78640b, "HeartPluginRouter: 在ViewModel结束时释放资源");
        f78641c = null;
        f78642d = null;
    }

    public final void e(int i2, @NotNull Protocol protocol, @NotNull HeartPluginImpl plugin) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        String strD = d(i2, protocol);
        f78641c = strD;
        f78642d = plugin;
        UtlisKt.logd(f78640b, "HeartPluginRouter registerHeartPlugin: " + strD);
    }
}