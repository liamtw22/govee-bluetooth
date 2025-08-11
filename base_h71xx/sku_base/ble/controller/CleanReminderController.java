package com.govee.base_h71xx.sku_base.ble.controller;

import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCleanReminderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanReminderController.kt\ncom/govee/base_h71xx/sku_base/ble/controller/CleanReminderController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
/* loaded from: classes9.dex */
public final class CleanReminderController extends AbsSingleController {

    @Nullable
    private final CleanReminder f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private final Boolean f78543g;

    public CleanReminderController() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.govee.base2light.ble.controller.AbsController
    protected void c() {
        CleanReminderEvent.f78544i.a(isWrite(), getCommandType(), getProType());
    }

    @Override // com.govee.base2light.ble.controller.IController
    public byte getCommandType() {
        return BleProtocolConstants.f77953a.C();
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController, com.govee.base2light.ble.controller.IController
    public byte getProType() {
        return Intrinsics.areEqual(this.f78543g, Boolean.TRUE) ? isWrite() ? BleProtocolConstants.f77953a.v1() : BleProtocolConstants.f77953a.O0() : super.getProType();
    }

    @Override // com.govee.base2light.ble.controller.IController
    public boolean parseValidBytes(@Nullable byte[] bArr) {
        if (bArr != null) {
            if ((!(bArr.length == 0) ? bArr : null) != null) {
                CleanReminderEvent.f78544i.c(isWrite(), getCommandType(), getProType(), CleanReminder.Companion.b(bArr));
            }
        }
        return true;
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    @NotNull
    protected byte[] r() {
        CleanReminder cleanReminder = this.f;
        return cleanReminder == null ? new byte[0] : new byte[]{(byte) cleanReminder.isOpenInt(), (byte) this.f.getSetCleanHour()};
    }

    @Override // com.govee.base2light.ble.controller.AbsSingleController
    protected boolean s(boolean z2) {
        CleanReminder cleanReminder;
        CleanReminder cleanReminder2 = this.f;
        if (cleanReminder2 == null || (cleanReminder = CleanReminder.copy$default(cleanReminder2, 0, 0, 0, 7, null)) == null) {
            cleanReminder = new CleanReminder(0, 0, 0, 7, null);
        }
        if (cleanReminder.isOpenInt() == 2) {
            cleanReminder.setOpenInt(1);
            cleanReminder.setRemainCleanTime(cleanReminder.getSetCleanHour());
        }
        CleanReminderEvent.f78544i.d(z2, getCommandType(), getProType(), cleanReminder);
        return true;
    }

    public /* synthetic */ CleanReminderController(CleanReminder cleanReminder, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cleanReminder, (i2 & 2) != 0 ? Boolean.FALSE : bool);
    }

    public CleanReminderController(@Nullable CleanReminder cleanReminder, @Nullable Boolean bool) {
        super(cleanReminder != null);
        this.f = cleanReminder;
        this.f78543g = bool;
    }
}