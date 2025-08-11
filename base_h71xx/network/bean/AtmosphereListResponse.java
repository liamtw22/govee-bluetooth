package com.govee.base_h71xx.network.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.ihoment.base2app.network.BaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AtmosphereListResponse extends BaseResponse {

    @NotNull
    private List<Data> data;

    @Parcelize
    @Keep
    public static final class AtmospherInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<AtmospherInfo> CREATOR = new Creator();
        private int atmosphereCode;
        private int brightness;
        private int onOffFog;
        private int onOffLight;
        private int onOffVoice;
        private int voiceCode;
        private int voiceVolume;

        public static final class Creator implements Parcelable.Creator<AtmospherInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AtmospherInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AtmospherInfo(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AtmospherInfo[] newArray(int i2) {
                return new AtmospherInfo[i2];
            }
        }

        public AtmospherInfo() {
            this(0, 0, 0, 0, 0, 0, 0, 127, null);
        }

        public static /* synthetic */ AtmospherInfo copy$default(AtmospherInfo atmospherInfo, int i2, int i3, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i2 = atmospherInfo.onOffFog;
            }
            if ((i10 & 2) != 0) {
                i3 = atmospherInfo.onOffVoice;
            }
            if ((i10 & 4) != 0) {
                i5 = atmospherInfo.voiceCode;
            }
            if ((i10 & 8) != 0) {
                i6 = atmospherInfo.voiceVolume;
            }
            if ((i10 & 16) != 0) {
                i7 = atmospherInfo.atmosphereCode;
            }
            if ((i10 & 32) != 0) {
                i8 = atmospherInfo.onOffLight;
            }
            if ((i10 & 64) != 0) {
                i9 = atmospherInfo.brightness;
            }
            int i11 = i8;
            int i12 = i9;
            int i13 = i7;
            int i14 = i5;
            return atmospherInfo.copy(i2, i3, i14, i6, i13, i11, i12);
        }

        public final int component1() {
            return this.onOffFog;
        }

        public final int component2() {
            return this.onOffVoice;
        }

        public final int component3() {
            return this.voiceCode;
        }

        public final int component4() {
            return this.voiceVolume;
        }

        public final int component5() {
            return this.atmosphereCode;
        }

        public final int component6() {
            return this.onOffLight;
        }

        public final int component7() {
            return this.brightness;
        }

        @NotNull
        public final AtmospherInfo copy(int i2, int i3, int i5, int i6, int i7, int i8, int i9) {
            return new AtmospherInfo(i2, i3, i5, i6, i7, i8, i9);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AtmospherInfo)) {
                return false;
            }
            AtmospherInfo atmospherInfo = (AtmospherInfo) obj;
            return this.onOffFog == atmospherInfo.onOffFog && this.onOffVoice == atmospherInfo.onOffVoice && this.voiceCode == atmospherInfo.voiceCode && this.voiceVolume == atmospherInfo.voiceVolume && this.atmosphereCode == atmospherInfo.atmosphereCode && this.onOffLight == atmospherInfo.onOffLight && this.brightness == atmospherInfo.brightness;
        }

        public final int getAtmosphereCode() {
            return this.atmosphereCode;
        }

        public final int getBrightness() {
            return this.brightness;
        }

        public final int getOnOffFog() {
            return this.onOffFog;
        }

        public final int getOnOffLight() {
            return this.onOffLight;
        }

        public final int getOnOffVoice() {
            return this.onOffVoice;
        }

        public final int getVoiceCode() {
            return this.voiceCode;
        }

        public final int getVoiceVolume() {
            return this.voiceVolume;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.onOffFog) * 31) + Integer.hashCode(this.onOffVoice)) * 31) + Integer.hashCode(this.voiceCode)) * 31) + Integer.hashCode(this.voiceVolume)) * 31) + Integer.hashCode(this.atmosphereCode)) * 31) + Integer.hashCode(this.onOffLight)) * 31) + Integer.hashCode(this.brightness);
        }

        public final void setAtmosphereCode(int i2) {
            this.atmosphereCode = i2;
        }

        public final void setBrightness(int i2) {
            this.brightness = i2;
        }

        public final void setOnOffFog(int i2) {
            this.onOffFog = i2;
        }

        public final void setOnOffLight(int i2) {
            this.onOffLight = i2;
        }

        public final void setOnOffVoice(int i2) {
            this.onOffVoice = i2;
        }

        public final void setVoiceCode(int i2) {
            this.voiceCode = i2;
        }

        public final void setVoiceVolume(int i2) {
            this.voiceVolume = i2;
        }

        @NotNull
        public String toString() {
            return "AtmospherInfo(onOffFog=" + this.onOffFog + ", onOffVoice=" + this.onOffVoice + ", voiceCode=" + this.voiceCode + ", voiceVolume=" + this.voiceVolume + ", atmosphereCode=" + this.atmosphereCode + ", onOffLight=" + this.onOffLight + ", brightness=" + this.brightness + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.onOffFog);
            dest.writeInt(this.onOffVoice);
            dest.writeInt(this.voiceCode);
            dest.writeInt(this.voiceVolume);
            dest.writeInt(this.atmosphereCode);
            dest.writeInt(this.onOffLight);
            dest.writeInt(this.brightness);
        }

        public AtmospherInfo(int i2, int i3, int i5, int i6, int i7, int i8, int i9) {
            this.onOffFog = i2;
            this.onOffVoice = i3;
            this.voiceCode = i5;
            this.voiceVolume = i6;
            this.atmosphereCode = i7;
            this.onOffLight = i8;
            this.brightness = i9;
        }

        public /* synthetic */ AtmospherInfo(int i2, int i3, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : i2, (i10 & 2) != 0 ? 0 : i3, (i10 & 4) != 0 ? 0 : i5, (i10 & 8) != 0 ? 0 : i6, (i10 & 16) != 0 ? 0 : i7, (i10 & 32) != 0 ? 0 : i8, (i10 & 64) != 0 ? 0 : i9);
        }
    }

    @Parcelize
    @Keep
    public static final class Data implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Data> CREATOR = new Creator();

        @Nullable
        private String atmCmd;

        @Nullable
        private AtmospherInfo atmosphereInfo;
        private int code;

        @Nullable
        private DiyInfo diyInfo;
        private int id;

        @Nullable
        private String imgUrl;

        @Nullable
        private LightInfo lightInfo;

        @Nullable
        private String name;
        private int preinstall;

        @Nullable
        private String sku;

        public static final class Creator implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Data createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Data(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt() == 0 ? null : AtmospherInfo.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : LightInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? DiyInfo.CREATOR.createFromParcel(parcel) : null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Data[] newArray(int i2) {
                return new Data[i2];
            }
        }

        public Data() {
            this(0, null, null, null, 0, 0, null, null, null, null, 1023, null);
        }

        public static /* synthetic */ Data copy$default(Data data, int i2, String str, String str2, String str3, int i3, int i5, String str4, AtmospherInfo atmospherInfo, LightInfo lightInfo, DiyInfo diyInfo, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = data.id;
            }
            if ((i6 & 2) != 0) {
                str = data.name;
            }
            if ((i6 & 4) != 0) {
                str2 = data.imgUrl;
            }
            if ((i6 & 8) != 0) {
                str3 = data.sku;
            }
            if ((i6 & 16) != 0) {
                i3 = data.preinstall;
            }
            if ((i6 & 32) != 0) {
                i5 = data.code;
            }
            if ((i6 & 64) != 0) {
                str4 = data.atmCmd;
            }
            if ((i6 & 128) != 0) {
                atmospherInfo = data.atmosphereInfo;
            }
            if ((i6 & 256) != 0) {
                lightInfo = data.lightInfo;
            }
            if ((i6 & 512) != 0) {
                diyInfo = data.diyInfo;
            }
            LightInfo lightInfo2 = lightInfo;
            DiyInfo diyInfo2 = diyInfo;
            String str5 = str4;
            AtmospherInfo atmospherInfo2 = atmospherInfo;
            int i7 = i3;
            int i8 = i5;
            return data.copy(i2, str, str2, str3, i7, i8, str5, atmospherInfo2, lightInfo2, diyInfo2);
        }

        public final int component1() {
            return this.id;
        }

        @Nullable
        public final DiyInfo component10() {
            return this.diyInfo;
        }

        @Nullable
        public final String component2() {
            return this.name;
        }

        @Nullable
        public final String component3() {
            return this.imgUrl;
        }

        @Nullable
        public final String component4() {
            return this.sku;
        }

        public final int component5() {
            return this.preinstall;
        }

        public final int component6() {
            return this.code;
        }

        @Nullable
        public final String component7() {
            return this.atmCmd;
        }

        @Nullable
        public final AtmospherInfo component8() {
            return this.atmosphereInfo;
        }

        @Nullable
        public final LightInfo component9() {
            return this.lightInfo;
        }

        @NotNull
        public final Data copy(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, int i3, int i5, @Nullable String str4, @Nullable AtmospherInfo atmospherInfo, @Nullable LightInfo lightInfo, @Nullable DiyInfo diyInfo) {
            return new Data(i2, str, str2, str3, i3, i5, str4, atmospherInfo, lightInfo, diyInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.id == data.id && Intrinsics.areEqual(this.name, data.name) && Intrinsics.areEqual(this.imgUrl, data.imgUrl) && Intrinsics.areEqual(this.sku, data.sku) && this.preinstall == data.preinstall && this.code == data.code && Intrinsics.areEqual(this.atmCmd, data.atmCmd) && Intrinsics.areEqual(this.atmosphereInfo, data.atmosphereInfo) && Intrinsics.areEqual(this.lightInfo, data.lightInfo) && Intrinsics.areEqual(this.diyInfo, data.diyInfo);
        }

        @Nullable
        public final String getAtmCmd() {
            return this.atmCmd;
        }

        @Nullable
        public final AtmospherInfo getAtmosphereInfo() {
            return this.atmosphereInfo;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final DiyInfo getDiyInfo() {
            return this.diyInfo;
        }

        public final int getId() {
            return this.id;
        }

        @Nullable
        public final String getImgUrl() {
            return this.imgUrl;
        }

        @Nullable
        public final LightInfo getLightInfo() {
            return this.lightInfo;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        public final int getPreinstall() {
            return this.preinstall;
        }

        @Nullable
        public final String getSku() {
            return this.sku;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.imgUrl;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.sku;
            int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.preinstall)) * 31) + Integer.hashCode(this.code)) * 31;
            String str4 = this.atmCmd;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            AtmospherInfo atmospherInfo = this.atmosphereInfo;
            int iHashCode6 = (iHashCode5 + (atmospherInfo == null ? 0 : atmospherInfo.hashCode())) * 31;
            LightInfo lightInfo = this.lightInfo;
            int iHashCode7 = (iHashCode6 + (lightInfo == null ? 0 : lightInfo.hashCode())) * 31;
            DiyInfo diyInfo = this.diyInfo;
            return iHashCode7 + (diyInfo != null ? diyInfo.hashCode() : 0);
        }

        public final void setAtmCmd(@Nullable String str) {
            this.atmCmd = str;
        }

        public final void setAtmosphereInfo(@Nullable AtmospherInfo atmospherInfo) {
            this.atmosphereInfo = atmospherInfo;
        }

        public final void setCode(int i2) {
            this.code = i2;
        }

        public final void setDiyInfo(@Nullable DiyInfo diyInfo) {
            this.diyInfo = diyInfo;
        }

        public final void setId(int i2) {
            this.id = i2;
        }

        public final void setImgUrl(@Nullable String str) {
            this.imgUrl = str;
        }

        public final void setLightInfo(@Nullable LightInfo lightInfo) {
            this.lightInfo = lightInfo;
        }

        public final void setName(@Nullable String str) {
            this.name = str;
        }

        public final void setPreinstall(int i2) {
            this.preinstall = i2;
        }

        public final void setSku(@Nullable String str) {
            this.sku = str;
        }

        @NotNull
        public String toString() {
            return "Data(id=" + this.id + ", name=" + this.name + ", imgUrl=" + this.imgUrl + ", sku=" + this.sku + ", preinstall=" + this.preinstall + ", code=" + this.code + ", atmCmd=" + this.atmCmd + ", atmosphereInfo=" + this.atmosphereInfo + ", lightInfo=" + this.lightInfo + ", diyInfo=" + this.diyInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.id);
            dest.writeString(this.name);
            dest.writeString(this.imgUrl);
            dest.writeString(this.sku);
            dest.writeInt(this.preinstall);
            dest.writeInt(this.code);
            dest.writeString(this.atmCmd);
            AtmospherInfo atmospherInfo = this.atmosphereInfo;
            if (atmospherInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                atmospherInfo.writeToParcel(dest, i2);
            }
            LightInfo lightInfo = this.lightInfo;
            if (lightInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                lightInfo.writeToParcel(dest, i2);
            }
            DiyInfo diyInfo = this.diyInfo;
            if (diyInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                diyInfo.writeToParcel(dest, i2);
            }
        }

        public Data(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, int i3, int i5, @Nullable String str4, @Nullable AtmospherInfo atmospherInfo, @Nullable LightInfo lightInfo, @Nullable DiyInfo diyInfo) {
            this.id = i2;
            this.name = str;
            this.imgUrl = str2;
            this.sku = str3;
            this.preinstall = i3;
            this.code = i5;
            this.atmCmd = str4;
            this.atmosphereInfo = atmospherInfo;
            this.lightInfo = lightInfo;
            this.diyInfo = diyInfo;
        }

        public /* synthetic */ Data(int i2, String str, String str2, String str3, int i3, int i5, String str4, AtmospherInfo atmospherInfo, LightInfo lightInfo, DiyInfo diyInfo, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? null : str, (i6 & 4) != 0 ? null : str2, (i6 & 8) != 0 ? null : str3, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i5, (i6 & 64) != 0 ? null : str4, (i6 & 128) != 0 ? null : atmospherInfo, (i6 & 256) != 0 ? null : lightInfo, (i6 & 512) != 0 ? null : diyInfo);
        }
    }

    @Parcelize
    @Keep
    public static final class DiyInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<DiyInfo> CREATOR = new Creator();

        @Nullable
        private List<Integer> colorList;
        private int diyMode;
        private int speed;
        private int subDiyMode;

        public static final class Creator implements Parcelable.Creator<DiyInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DiyInfo createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                int i5 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i6 = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i6);
                    for (int i7 = 0; i7 != i6; i7++) {
                        arrayList2.add(Integer.valueOf(parcel.readInt()));
                    }
                    arrayList = arrayList2;
                }
                return new DiyInfo(i2, i3, i5, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DiyInfo[] newArray(int i2) {
                return new DiyInfo[i2];
            }
        }

        public DiyInfo() {
            this(0, 0, 0, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DiyInfo copy$default(DiyInfo diyInfo, int i2, int i3, int i5, List list, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = diyInfo.diyMode;
            }
            if ((i6 & 2) != 0) {
                i3 = diyInfo.subDiyMode;
            }
            if ((i6 & 4) != 0) {
                i5 = diyInfo.speed;
            }
            if ((i6 & 8) != 0) {
                list = diyInfo.colorList;
            }
            return diyInfo.copy(i2, i3, i5, list);
        }

        public final int component1() {
            return this.diyMode;
        }

        public final int component2() {
            return this.subDiyMode;
        }

        public final int component3() {
            return this.speed;
        }

        @Nullable
        public final List<Integer> component4() {
            return this.colorList;
        }

        @NotNull
        public final DiyInfo copy(int i2, int i3, int i5, @Nullable List<Integer> list) {
            return new DiyInfo(i2, i3, i5, list);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DiyInfo)) {
                return false;
            }
            DiyInfo diyInfo = (DiyInfo) obj;
            return this.diyMode == diyInfo.diyMode && this.subDiyMode == diyInfo.subDiyMode && this.speed == diyInfo.speed && Intrinsics.areEqual(this.colorList, diyInfo.colorList);
        }

        @Nullable
        public final List<Integer> getColorList() {
            return this.colorList;
        }

        public final int getDiyMode() {
            return this.diyMode;
        }

        public final int getSpeed() {
            return this.speed;
        }

        public final int getSubDiyMode() {
            return this.subDiyMode;
        }

        public int hashCode() {
            int iHashCode = ((((Integer.hashCode(this.diyMode) * 31) + Integer.hashCode(this.subDiyMode)) * 31) + Integer.hashCode(this.speed)) * 31;
            List<Integer> list = this.colorList;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public final void setColorList(@Nullable List<Integer> list) {
            this.colorList = list;
        }

        public final void setDiyMode(int i2) {
            this.diyMode = i2;
        }

        public final void setSpeed(int i2) {
            this.speed = i2;
        }

        public final void setSubDiyMode(int i2) {
            this.subDiyMode = i2;
        }

        @NotNull
        public String toString() {
            return "DiyInfo(diyMode=" + this.diyMode + ", subDiyMode=" + this.subDiyMode + ", speed=" + this.speed + ", colorList=" + this.colorList + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.diyMode);
            dest.writeInt(this.subDiyMode);
            dest.writeInt(this.speed);
            List<Integer> list = this.colorList;
            if (list == null) {
                dest.writeInt(0);
                return;
            }
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Integer> it2 = list.iterator();
            while (it2.hasNext()) {
                dest.writeInt(it2.next().intValue());
            }
        }

        public DiyInfo(int i2, int i3, int i5, @Nullable List<Integer> list) {
            this.diyMode = i2;
            this.subDiyMode = i3;
            this.speed = i5;
            this.colorList = list;
        }

        public /* synthetic */ DiyInfo(int i2, int i3, int i5, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i5, (i6 & 8) != 0 ? new ArrayList() : list);
        }
    }

    @Parcelize
    @Keep
    public static final class LightInfo implements Parcelable {
        private int lightColor;
        private int lightMode;
        private int lightScene;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        public static final Parcelable.Creator<LightInfo> CREATOR = new Creator();

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public static final class Creator implements Parcelable.Creator<LightInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final LightInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LightInfo(parcel.readInt(), parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LightInfo[] newArray(int i2) {
                return new LightInfo[i2];
            }
        }

        public LightInfo() {
            this(0, 0, 0, 7, null);
        }

        public static /* synthetic */ LightInfo copy$default(LightInfo lightInfo, int i2, int i3, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = lightInfo.lightMode;
            }
            if ((i6 & 2) != 0) {
                i3 = lightInfo.lightColor;
            }
            if ((i6 & 4) != 0) {
                i5 = lightInfo.lightScene;
            }
            return lightInfo.copy(i2, i3, i5);
        }

        public final int component1() {
            return this.lightMode;
        }

        public final int component2() {
            return this.lightColor;
        }

        public final int component3() {
            return this.lightScene;
        }

        @NotNull
        public final LightInfo copy(int i2, int i3, int i5) {
            return new LightInfo(i2, i3, i5);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LightInfo)) {
                return false;
            }
            LightInfo lightInfo = (LightInfo) obj;
            return this.lightMode == lightInfo.lightMode && this.lightColor == lightInfo.lightColor && this.lightScene == lightInfo.lightScene;
        }

        public final int getLightColor() {
            return this.lightColor;
        }

        public final int getLightMode() {
            return this.lightMode;
        }

        public final int getLightScene() {
            return this.lightScene;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.lightMode) * 31) + Integer.hashCode(this.lightColor)) * 31) + Integer.hashCode(this.lightScene);
        }

        public final void setLightColor(int i2) {
            this.lightColor = i2;
        }

        public final void setLightMode(int i2) {
            this.lightMode = i2;
        }

        public final void setLightScene(int i2) {
            this.lightScene = i2;
        }

        @NotNull
        public String toString() {
            return "LightInfo(lightMode=" + this.lightMode + ", lightColor=" + this.lightColor + ", lightScene=" + this.lightScene + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i2) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.lightMode);
            dest.writeInt(this.lightColor);
            dest.writeInt(this.lightScene);
        }

        public LightInfo(int i2, int i3, int i5) {
            this.lightMode = i2;
            this.lightColor = i3;
            this.lightScene = i5;
        }

        public /* synthetic */ LightInfo(int i2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 0 : i5);
        }
    }

    public AtmosphereListResponse(@NotNull List<Data> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    @NotNull
    public final List<Data> getData() {
        return this.data;
    }

    public final void setData(@NotNull List<Data> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }
}