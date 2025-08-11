package com.govee.base_h71xx.light71xx.delegate.adapter;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class LightStateParentItem implements MultiItemEntity {
    private final int itemType;

    @NotNull
    private final String title;

    public LightStateParentItem(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.itemType = 1;
    }

    public static /* synthetic */ LightStateParentItem copy$default(LightStateParentItem lightStateParentItem, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lightStateParentItem.title;
        }
        return lightStateParentItem.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final LightStateParentItem copy(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new LightStateParentItem(title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LightStateParentItem) && Intrinsics.areEqual(this.title, ((LightStateParentItem) obj).title);
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "LightStateParentItem(title=" + this.title + ")";
    }
}