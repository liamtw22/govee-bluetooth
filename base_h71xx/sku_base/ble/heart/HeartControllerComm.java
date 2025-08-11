package com.govee.base_h71xx.sku_base.ble.heart;

import com.govee.base2home.pact.Protocol;
import com.govee.base2light.ble.controller.HeartController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nHeartControllerComm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartControllerComm.kt\ncom/govee/base_h71xx/sku_base/ble/heart/HeartControllerComm\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
/* loaded from: classes9.dex */
public class HeartControllerComm extends HeartController {

    /* renamed from: g, reason: collision with root package name */
    private final int f78633g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private final Protocol f78634h;

    public HeartControllerComm(int i2, @NotNull Protocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f78633g = i2;
        this.f78634h = protocol;
    }

    @Override // com.govee.base2light.ble.controller.HeartController, com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        HeartPluginImpl heartPluginImplA = HeartPluginRouter.f78639a.a(this.f78633g, this.f78634h);
        if (heartPluginImplA != null && bArr != null) {
            if (bArr.length == 0) {
                bArr = null;
            }
            if (bArr != null) {
                heartPluginImplA.parseModels(bArr);
            }
        }
        return true;
    }

    public final int v() {
        return this.f78633g;
    }

    @NotNull
    public final Protocol w() {
        return this.f78634h;
    }
}