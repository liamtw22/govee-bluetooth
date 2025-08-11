package com.govee.base_h71xx.recommend.bean;

import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.govee.base_h71xx.utils.ThermometerUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class AutoSceneRecommend implements Serializable {
    private long id;

    @NotNull
    private final List<Scence> scences;

    @NotNull
    private final String type;

    @NotNull
    private final String url;

    @Keep
    public static final class PairVal implements Serializable {
        private final int humidity;
        private final int maxTemp;

        @Nullable
        private Integer maxTempFaq;
        private final int minTemp;

        @Nullable
        private Integer minTempFaq;

        public PairVal(int i2, int i3, int i5) {
            this.maxTemp = i2;
            this.humidity = i3;
            this.minTemp = i5;
        }

        public static /* synthetic */ PairVal copy$default(PairVal pairVal, int i2, int i3, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = pairVal.maxTemp;
            }
            if ((i6 & 2) != 0) {
                i3 = pairVal.humidity;
            }
            if ((i6 & 4) != 0) {
                i5 = pairVal.minTemp;
            }
            return pairVal.copy(i2, i3, i5);
        }

        public final int component1() {
            return this.maxTemp;
        }

        public final int component2() {
            return this.humidity;
        }

        public final int component3() {
            return this.minTemp;
        }

        @NotNull
        public final PairVal copy(int i2, int i3, int i5) {
            return new PairVal(i2, i3, i5);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PairVal)) {
                return false;
            }
            PairVal pairVal = (PairVal) obj;
            return this.maxTemp == pairVal.maxTemp && this.humidity == pairVal.humidity && this.minTemp == pairVal.minTemp;
        }

        public final int getHumidity() {
            return this.humidity;
        }

        public final int getMaxTemp() {
            return this.maxTemp;
        }

        public final int getMaxTempFaq() {
            Integer num = this.maxTempFaq;
            if (num != null) {
                return num.intValue();
            }
            int faqValueFloat$default = (int) ThermometerUtils.getFaqValueFloat$default(ThermometerUtils.f79262a, this.maxTemp, false, 2, (Object) null);
            this.maxTempFaq = Integer.valueOf(faqValueFloat$default);
            return faqValueFloat$default;
        }

        public final int getMinTemp() {
            return this.minTemp;
        }

        public final int getMinTempFaq() {
            Integer num = this.minTempFaq;
            if (num != null) {
                return num.intValue();
            }
            int faqValueFloat$default = (int) ThermometerUtils.getFaqValueFloat$default(ThermometerUtils.f79262a, this.minTemp, false, 2, (Object) null);
            this.minTempFaq = Integer.valueOf(faqValueFloat$default);
            return faqValueFloat$default;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.maxTemp) * 31) + Integer.hashCode(this.humidity)) * 31) + Integer.hashCode(this.minTemp);
        }

        @NotNull
        public String toString() {
            return "PairVal(maxTemp=" + this.maxTemp + ", humidity=" + this.humidity + ", minTemp=" + this.minTemp + ")";
        }
    }

    public AutoSceneRecommend(long j2, @NotNull String type, @NotNull String url, @NotNull List<Scence> scences) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scences, "scences");
        this.id = j2;
        this.type = type;
        this.url = url;
        this.scences = scences;
    }

    public static /* synthetic */ AutoSceneRecommend copy$default(AutoSceneRecommend autoSceneRecommend, long j2, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = autoSceneRecommend.id;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            str = autoSceneRecommend.type;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = autoSceneRecommend.url;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            list = autoSceneRecommend.scences;
        }
        return autoSceneRecommend.copy(j3, str3, str4, list);
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.url;
    }

    @NotNull
    public final List<Scence> component4() {
        return this.scences;
    }

    @NotNull
    public final AutoSceneRecommend copy(long j2, @NotNull String type, @NotNull String url, @NotNull List<Scence> scences) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scences, "scences");
        return new AutoSceneRecommend(j2, type, url, scences);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(AutoSceneRecommend.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.recommend.bean.AutoSceneRecommend");
        AutoSceneRecommend autoSceneRecommend = (AutoSceneRecommend) obj;
        if (this.id == autoSceneRecommend.id && Intrinsics.areEqual(this.type, autoSceneRecommend.type) && Intrinsics.areEqual(this.url, autoSceneRecommend.url)) {
            return Intrinsics.areEqual(this.scences, autoSceneRecommend.scences);
        }
        return false;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final List<Scence> getScences() {
        return this.scences;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + this.url.hashCode()) * 31) + this.scences.hashCode();
    }

    public final void setId(long j2) {
        this.id = j2;
    }

    @NotNull
    public String toString() {
        return "AutoSceneRecommend(id=" + this.id + ", type=" + this.type + ", url=" + this.url + ", scences=" + this.scences + ")";
    }

    @Keep
    public static final class Scence implements Serializable, MultiItemEntity {

        @NotNull
        public static final Companion Companion = new Companion(null);
        public static final int TYPE_CUSTOM = 1;
        public static final int TYPE_CUSTOM_DATA = 2;
        public static final int TYPE_NORMAL = 3;

        @NotNull
        private final String desc;
        private transient boolean endItem;

        @Nullable
        private final String examples;
        private int itemType;

        @NotNull
        private final String name;

        @NotNull
        private final String sku;
        private final int type;

        @Nullable
        private final String url;

        @NotNull
        private final PairVal val;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public Scence(@NotNull String sku, @NotNull String name, @NotNull String desc, @NotNull PairVal val, int i2, @Nullable String str, @Nullable String str2, int i3) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(val, "val");
            this.sku = sku;
            this.name = name;
            this.desc = desc;
            this.val = val;
            this.type = i2;
            this.examples = str;
            this.url = str2;
            this.itemType = i3;
        }

        public static /* synthetic */ Scence copy$default(Scence scence, String str, String str2, String str3, PairVal pairVal, int i2, String str4, String str5, int i3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = scence.sku;
            }
            if ((i5 & 2) != 0) {
                str2 = scence.name;
            }
            if ((i5 & 4) != 0) {
                str3 = scence.desc;
            }
            if ((i5 & 8) != 0) {
                pairVal = scence.val;
            }
            if ((i5 & 16) != 0) {
                i2 = scence.type;
            }
            if ((i5 & 32) != 0) {
                str4 = scence.examples;
            }
            if ((i5 & 64) != 0) {
                str5 = scence.url;
            }
            if ((i5 & 128) != 0) {
                i3 = scence.itemType;
            }
            String str6 = str5;
            int i6 = i3;
            int i7 = i2;
            String str7 = str4;
            return scence.copy(str, str2, str3, pairVal, i7, str7, str6, i6);
        }

        @NotNull
        public final String component1() {
            return this.sku;
        }

        @NotNull
        public final String component2() {
            return this.name;
        }

        @NotNull
        public final String component3() {
            return this.desc;
        }

        @NotNull
        public final PairVal component4() {
            return this.val;
        }

        public final int component5() {
            return this.type;
        }

        @Nullable
        public final String component6() {
            return this.examples;
        }

        @Nullable
        public final String component7() {
            return this.url;
        }

        public final int component8() {
            return this.itemType;
        }

        @NotNull
        public final Scence copy(@NotNull String sku, @NotNull String name, @NotNull String desc, @NotNull PairVal val, int i2, @Nullable String str, @Nullable String str2, int i3) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(val, "val");
            return new Scence(sku, name, desc, val, i2, str, str2, i3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(Scence.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.recommend.bean.AutoSceneRecommend.Scence");
            Scence scence = (Scence) obj;
            return Intrinsics.areEqual(this.sku, scence.sku) && Intrinsics.areEqual(this.name, scence.name) && Intrinsics.areEqual(this.desc, scence.desc) && Intrinsics.areEqual(this.val, scence.val) && this.type == scence.type && Intrinsics.areEqual(this.examples, scence.examples) && Intrinsics.areEqual(this.url, scence.url) && getItemType() == scence.getItemType() && this.endItem == scence.endItem;
        }

        @NotNull
        public final String getDesc() {
            return this.desc;
        }

        public final boolean getEndItem() {
            return this.endItem;
        }

        @Nullable
        public final String getExamples() {
            return this.examples;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.itemType;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getSku() {
            return this.sku;
        }

        public final int getType() {
            return this.type;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final PairVal getVal() {
            return this.val;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.sku.hashCode() * 31) + this.name.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.val.hashCode()) * 31) + this.type) * 31;
            String str = this.examples;
            int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.url;
            return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + getItemType()) * 31) + Boolean.hashCode(this.endItem);
        }

        public final void setEndItem(boolean z2) {
            this.endItem = z2;
        }

        public void setItemType(int i2) {
            this.itemType = i2;
        }

        @NotNull
        public String toString() {
            return "Scence(sku=" + this.sku + ", name=" + this.name + ", desc=" + this.desc + ", val=" + this.val + ", type=" + this.type + ", examples=" + this.examples + ", url=" + this.url + ", itemType=" + this.itemType + ")";
        }

        public /* synthetic */ Scence(String str, String str2, String str3, PairVal pairVal, int i2, String str4, String str5, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, pairVal, i2, str4, str5, (i5 & 128) != 0 ? 3 : i3);
        }
    }
}