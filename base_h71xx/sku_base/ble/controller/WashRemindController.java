package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nWashRemindController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WashRemindController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/WashRemindController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
/* loaded from: classes9.dex */
public final class WashRemindController extends AbsSingleController {

    @Nullable
    private final WashRemind f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f78628g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f78629h;

    public WashRemindController() {
        this(null, false, false, 7, null);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        WashRemindEvent.f78630i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return (byte) 39;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController, com.govee.base2light.ble.controller.IController
    public byte getProType() {
        return this.f78629h ? isWrite() ? BleProtocolConstants.f77953a.v1() : BleProtocolConstants.f77953a.O0() : super.getProType();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                WashRemindEvent.f78630i.c(isWrite(), getCommandType(), getProType(), WashRemind.f78624d.a(bArr));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        WashRemind washRemind = this.f;
        if (washRemind == null) {
            return new byte[0];
        }
        ArrayList arrayList = new ArrayList();
        if (this.f78628g) {
            arrayList.add((byte) 2);
        } else {
            arrayList.add(Byte.valueOf(washRemind.e() ? (byte) 1 : (byte) 0));
        }
        arrayList.addAll(ArraysKt.toList(BleUtils.f35496a.z(washRemind.g(), true)));
        return CollectionsKt.toByteArray(arrayList);
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        WashRemind washRemind;
        WashRemind washRemind2 = this.f;
        if (washRemind2 == null || (washRemind = WashRemind.copy$default(washRemind2, false, 0, 0, 7, null)) == null) {
            washRemind = new WashRemind(false, 0, 0, 7, null);
        }
        if (this.f78628g) {
            washRemind.h(true);
            washRemind.i(washRemind.g());
        }
        WashRemindEvent.f78630i.d(z2, getCommandType(), getProType(), washRemind);
        return true;
    }

    public /* synthetic */ WashRemindController(WashRemind washRemind, boolean z2, boolean z5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : washRemind, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? true : z5);
    }

    public WashRemindController(@Nullable WashRemind washRemind, boolean z2, boolean z5) {
        super(washRemind != null);
        this.f = washRemind;
        this.f78628g = z2;
        this.f78629h = z5;
    }
}