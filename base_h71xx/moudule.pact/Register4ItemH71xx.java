package com.govee.base_h71xx.moudule.pact;

import com.govee.base2home.main.AbsDevice;
import com.govee.base_h71xx.moudule.pact.Register4ItemH71xx;
import com.govee.base_h71xx.pact.AbBleIotItem4H71xx;
import com.govee.base_h71xx.pact.AbsDeviceModel4BleIotH71xx;
import com.govee.base_h71xx.pact.LightHolder4Sensor;
import com.govee.kt.ui.device.DevicesOp;
import com.govee.kt.ui.device.IDeviceHolder;
import com.govee.kt.ui.device.IRegister4DeviceItem;
import com.govee.kt.ui.device.Item;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class Register4ItemH71xx<T extends AbsDeviceModel4BleIotH71xx> implements IRegister4DeviceItem {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f77722d = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final int[] f77723a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<Integer> f77724b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Function1<AbsDevice, AbBleIotItem4H71xx<T>> f77725c;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void register$default(Companion companion, int[] iArr, List list, Function1 function1, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                list = Item.f119248a.q();
            }
            companion.a(iArr, list, function1);
        }

        public final <T extends AbsDeviceModel4BleIotH71xx> void a(@NotNull int[] goodsTypes, @NotNull List<Integer> itemTypes, @NotNull Function1<? super AbsDevice, ? extends AbBleIotItem4H71xx<T>> itemProvider) {
            Intrinsics.checkNotNullParameter(goodsTypes, "goodsTypes");
            Intrinsics.checkNotNullParameter(itemTypes, "itemTypes");
            Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
            new Register4ItemH71xx(goodsTypes, itemTypes, itemProvider).register();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Register4ItemH71xx(@NotNull int[] goodsTypes, @NotNull List<Integer> itemTypes, @NotNull Function1<? super AbsDevice, ? extends AbBleIotItem4H71xx<T>> itemProvider) {
        Intrinsics.checkNotNullParameter(goodsTypes, "goodsTypes");
        Intrinsics.checkNotNullParameter(itemTypes, "itemTypes");
        Intrinsics.checkNotNullParameter(itemProvider, "itemProvider");
        this.f77723a = goodsTypes;
        this.f77724b = itemTypes;
        this.f77725c = itemProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IDeviceHolder e() {
        return new LightHolder4Sensor();
    }

    @NotNull
    public final int[] b() {
        return this.f77723a;
    }

    @NotNull
    public final Function1<AbsDevice, AbBleIotItem4H71xx<T>> c() {
        return this.f77725c;
    }

    @NotNull
    public final List<Integer> d() {
        return this.f77724b;
    }

    @Override // com.govee.kt.ui.device.IRegister4DeviceItem
    public void register() {
        DevicesOp devicesOp = DevicesOp.f119170a;
        devicesOp.x(LightHolder4Sensor.class, new Function0() { // from class: d0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Register4ItemH71xx.e();
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SubLibH7xx(this.f77723a, this.f77724b, this.f77725c));
        devicesOp.w(arrayList);
    }

    public /* synthetic */ Register4ItemH71xx(int[] iArr, List list, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, (i2 & 2) != 0 ? Item.f119248a.q() : list, function1);
    }
}