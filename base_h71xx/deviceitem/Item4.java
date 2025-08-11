package com.govee.base_h71xx.deviceitem;

import com.govee.base2home.main.AbsDevice;
import com.govee.kt.ui.device.CardStyle;
import com.govee.kt.ui.device.IBaseItemInfo;
import com.govee.kt.ui.device.ItemTypeStyle;
import com.govee.kt.ui.device.SpanSize;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public class Item4 extends IBaseItemInfo implements IItemUi4 {

    /* renamed from: i, reason: collision with root package name */
    private boolean f77355i;

    /* renamed from: j, reason: collision with root package name */
    private int f77356j;

    /* renamed from: k, reason: collision with root package name */
    private int f77357k = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f77358l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f77359m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f77360n = -1;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private String f77361o = "";

    /* renamed from: p, reason: collision with root package name */
    private int f77362p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f77363q;

    public final boolean A() {
        return C() || this.f77355i;
    }

    public final void B(boolean z2) {
        this.f77363q = z2;
    }

    public final boolean C() {
        return this.f77356j == 2;
    }

    public final boolean D() {
        return this.f77356j != 0;
    }

    public final boolean E() {
        return this.f77360n != -1;
    }

    public final boolean F() {
        return this.f77359m != -1;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkBleVis(boolean z2) {
        if (this.f77355i == z2) {
            return false;
        }
        this.f77355i = z2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkHintResId(int i2) {
        if (this.f77357k == i2) {
            return false;
        }
        this.f77357k = i2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkHintStateResId(int i2) {
        if (this.f77358l == i2) {
            return false;
        }
        this.f77358l = i2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkSwitchOn(boolean z2) {
        if (this.f77363q == z2) {
            return false;
        }
        this.f77363q = z2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkWifiStatus(int i2) {
        if (this.f77356j == i2) {
            return false;
        }
        this.f77356j = i2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkWorkStatusBgResId(int i2) {
        if (this.f77359m == i2) {
            return false;
        }
        this.f77359m = i2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkWorkStatusFlagDrawableResId(int i2) {
        if (this.f77360n == i2) {
            return false;
        }
        this.f77360n = i2;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkWorkStatusStr(@Nullable String str) {
        if (Intrinsics.areEqual(this.f77361o, str)) {
            return false;
        }
        this.f77361o = str;
        return true;
    }

    @Override // com.govee.base_h71xx.deviceitem.IItemUi4
    public boolean checkWorkStatusTextColor(int i2) {
        if (this.f77362p == i2) {
            return false;
        }
        this.f77362p = i2;
        return true;
    }

    @Override // com.govee.kt.ui.device.IItemType
    @NotNull
    public ItemTypeStyle itemType(boolean z2, int i2) {
        return i2 == CardStyle.CLASSICS.getStyle() ? z2 ? new ItemTypeStyle(9, SpanSize.BIG) : new ItemTypeStyle(8, SpanSize.SMALL) : new ItemTypeStyle(96, SpanSize.SMALL);
    }

    public final boolean p() {
        return this.f77355i;
    }

    public final int q() {
        return this.f77357k;
    }

    public final int r() {
        return this.f77358l;
    }

    public final boolean s() {
        return this.f77363q;
    }

    @Override // com.govee.kt.ui.device.IItem
    public void syncDevice(@NotNull AbsDevice device) {
        Intrinsics.checkNotNullParameter(device, "device");
        a(device);
    }

    public final int t() {
        return this.f77356j;
    }

    public final int u() {
        return this.f77359m;
    }

    public final int v() {
        return this.f77360n;
    }

    @Nullable
    public final String w() {
        return this.f77361o;
    }

    public final int x() {
        return this.f77362p;
    }

    public final boolean y() {
        return this.f77358l != -1;
    }

    public final boolean z() {
        return this.f77357k != -1;
    }
}