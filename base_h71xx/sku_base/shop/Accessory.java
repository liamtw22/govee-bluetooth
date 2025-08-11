package com.govee.base_h71xx.sku_base.shop;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class Accessory {

    @SerializedName("name")
    @NotNull
    private final String goodsContent;

    @SerializedName("accessoryId")
    private final int goodsId;

    @SerializedName("imgUrl")
    @NotNull
    private final String iconUrl;

    @SerializedName("shoppings")
    @NotNull
    private final List<Shopping> sites;

    public Accessory(int i2, @NotNull String iconUrl, @NotNull String goodsContent, @NotNull List<Shopping> sites) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(goodsContent, "goodsContent");
        Intrinsics.checkNotNullParameter(sites, "sites");
        this.goodsId = i2;
        this.iconUrl = iconUrl;
        this.goodsContent = goodsContent;
        this.sites = sites;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Accessory copy$default(Accessory accessory, int i2, String str, String str2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = accessory.goodsId;
        }
        if ((i3 & 2) != 0) {
            str = accessory.iconUrl;
        }
        if ((i3 & 4) != 0) {
            str2 = accessory.goodsContent;
        }
        if ((i3 & 8) != 0) {
            list = accessory.sites;
        }
        return accessory.copy(i2, str, str2, list);
    }

    public final int component1() {
        return this.goodsId;
    }

    @NotNull
    public final String component2() {
        return this.iconUrl;
    }

    @NotNull
    public final String component3() {
        return this.goodsContent;
    }

    @NotNull
    public final List<Shopping> component4() {
        return this.sites;
    }

    @NotNull
    public final Accessory copy(int i2, @NotNull String iconUrl, @NotNull String goodsContent, @NotNull List<Shopping> sites) {
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(goodsContent, "goodsContent");
        Intrinsics.checkNotNullParameter(sites, "sites");
        return new Accessory(i2, iconUrl, goodsContent, sites);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Accessory)) {
            return false;
        }
        Accessory accessory = (Accessory) obj;
        return this.goodsId == accessory.goodsId && Intrinsics.areEqual(this.iconUrl, accessory.iconUrl) && Intrinsics.areEqual(this.goodsContent, accessory.goodsContent) && Intrinsics.areEqual(this.sites, accessory.sites);
    }

    @NotNull
    public final String getGoodsContent() {
        return this.goodsContent;
    }

    public final int getGoodsId() {
        return this.goodsId;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final List<Shopping> getSites() {
        return this.sites;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.goodsId) * 31) + this.iconUrl.hashCode()) * 31) + this.goodsContent.hashCode()) * 31) + this.sites.hashCode();
    }

    @NotNull
    public String toString() {
        return "Accessory(goodsId=" + this.goodsId + ", iconUrl=" + this.iconUrl + ", goodsContent=" + this.goodsContent + ", sites=" + this.sites + ")";
    }
}