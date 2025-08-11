package com.govee.base_h71xx.sku_base.shop;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class Shopping {

    @NotNull
    private String country;

    @NotNull
    private String iconUrl;

    @SerializedName("trackUrl")
    @NotNull
    private String listingUrl;

    @NotNull
    private String site;

    public Shopping(@NotNull String site, @NotNull String country, @NotNull String iconUrl, @NotNull String listingUrl) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(listingUrl, "listingUrl");
        this.site = site;
        this.country = country;
        this.iconUrl = iconUrl;
        this.listingUrl = listingUrl;
    }

    public static /* synthetic */ Shopping copy$default(Shopping shopping, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shopping.site;
        }
        if ((i2 & 2) != 0) {
            str2 = shopping.country;
        }
        if ((i2 & 4) != 0) {
            str3 = shopping.iconUrl;
        }
        if ((i2 & 8) != 0) {
            str4 = shopping.listingUrl;
        }
        return shopping.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.site;
    }

    @NotNull
    public final String component2() {
        return this.country;
    }

    @NotNull
    public final String component3() {
        return this.iconUrl;
    }

    @NotNull
    public final String component4() {
        return this.listingUrl;
    }

    @NotNull
    public final Shopping copy(@NotNull String site, @NotNull String country, @NotNull String iconUrl, @NotNull String listingUrl) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(listingUrl, "listingUrl");
        return new Shopping(site, country, iconUrl, listingUrl);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shopping)) {
            return false;
        }
        Shopping shopping = (Shopping) obj;
        return Intrinsics.areEqual(this.site, shopping.site) && Intrinsics.areEqual(this.country, shopping.country) && Intrinsics.areEqual(this.iconUrl, shopping.iconUrl) && Intrinsics.areEqual(this.listingUrl, shopping.listingUrl);
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getListingUrl() {
        return this.listingUrl;
    }

    @NotNull
    public final String getSite() {
        return this.site;
    }

    public int hashCode() {
        return (((((this.site.hashCode() * 31) + this.country.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + this.listingUrl.hashCode();
    }

    public final void setCountry(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.country = str;
    }

    public final void setIconUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setListingUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listingUrl = str;
    }

    public final void setSite(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.site = str;
    }

    @NotNull
    public String toString() {
        return "Shopping(site=" + this.site + ", country=" + this.country + ", iconUrl=" + this.iconUrl + ", listingUrl=" + this.listingUrl + ")";
    }
}