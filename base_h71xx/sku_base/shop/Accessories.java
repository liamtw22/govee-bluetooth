package com.govee.base_h71xx.sku_base.shop;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class Accessories {

    @Nullable
    private final List<Accessory> accessories;

    public Accessories(@Nullable List<Accessory> list) {
        this.accessories = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Accessories copy$default(Accessories accessories, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = accessories.accessories;
        }
        return accessories.copy(list);
    }

    @Nullable
    public final List<Accessory> component1() {
        return this.accessories;
    }

    @NotNull
    public final Accessories copy(@Nullable List<Accessory> list) {
        return new Accessories(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Accessories) && Intrinsics.areEqual(this.accessories, ((Accessories) obj).accessories);
    }

    @Nullable
    public final List<Accessory> getAccessories() {
        return this.accessories;
    }

    public int hashCode() {
        List<Accessory> list = this.accessories;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "Accessories(accessories=" + this.accessories + ")";
    }
}