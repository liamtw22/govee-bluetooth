package com.govee.base_h71xx.moudule.pact;

import com.govee.base2home.main.AbsDevice;
import com.govee.base_h71xx.pact.AbBleIotItem4H71xx;
import com.govee.base_h71xx.pact.AbsDeviceModel4BleIotH71xx;
import com.govee.kt.ui.device.IDeviceItem;
import com.govee.kt.ui.device.ISubLib;
import com.govee.kt.ui.device.Item;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SubLibH7xx<T extends AbsDeviceModel4BleIotH71xx> implements ISubLib {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final int[] f77726a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<Integer> f77727b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Function1<AbsDevice, AbBleIotItem4H71xx<T>> f77728c;

    /* JADX WARN: Multi-variable type inference failed */
    public SubLibH7xx(@NotNull int[] goodsTypes, @NotNull List<Integer> itemTypes, @NotNull Function1<? super AbsDevice, ? extends AbBleIotItem4H71xx<T>> itemProvider) {
        Intrinsics.checkNotNullParameter(goodsTypes, "goodsTypes");
        Intrinsics.checkNotNullParameter(itemTypes, "itemTypes");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        this.f77726a = goodsTypes;
        this.f77727b = itemTypes;
        this.f77728c = itemProvider;
    }

    @NotNull
    public final int[] a() {
        return this.f77726a;
    }

    @NotNull
    public final Function1<AbsDevice, AbBleIotItem4H71xx<T>> b() {
        return this.f77728c;
    }

    @NotNull
    public final List<Integer> c() {
        return this.f77727b;
    }

    @Override // com.govee.kt.ui.device.ISubLib
    @NotNull
    public List<Integer> itemTypes() {
        return this.f77727b;
    }

    @Override // com.govee.kt.ui.device.ISubLib
    @NotNull
    public List<String> keys() {
        ArrayList arrayList = new ArrayList();
        for (int i2 : this.f77726a) {
            arrayList.add(String.valueOf(i2));
        }
        return arrayList;
    }

    @Override // com.govee.kt.ui.device.ISubLib
    @NotNull
    public IDeviceItem transform(@NotNull AbsDevice absDevice) {
        Intrinsics.checkNotNullParameter(absDevice, "absDevice");
        return this.f77728c.invoke(absDevice);
    }

    public /* synthetic */ SubLibH7xx(int[] iArr, List list, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, (i2 & 2) != 0 ? Item.f119248a.q() : list, function1);
    }
}