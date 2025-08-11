package com.govee.base_h71xx.network.bean;

import androidx.annotation.Keep;
import com.govee.base2light.ble.BleUtil;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.home.R2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes9.dex */
public final class AtmosphereEdit {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private int atmosphereCode;
    private int brightness;

    @NotNull
    private List<Integer> colorList;
    private int diyCode;

    @Nullable
    private ModeColor modeColor;

    @Nullable
    private ModeScene modeScene;
    private int onOffFog;
    private int onOffLight;
    private int onOffVoice;
    private int speed;
    private int subDiyMode;

    @NotNull
    private LightSubMode subMode;
    private int voiceCode;
    private int voiceVolume;

    @SourceDebugExtension({"SMAP\nAtmosphereEdit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtmosphereEdit.kt\ncom/govee/base_h71xx/network/bean/AtmosphereEdit$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1878#2,3:142\n*S KotlinDebug\n*F\n+ 1 AtmosphereEdit.kt\ncom/govee/base_h71xx/network/bean/AtmosphereEdit$Companion\n*L\n60#1:142,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final byte[] a(@NotNull List<AtmosphereEdit> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            int i2 = 0;
            byte[] bArrPlus = {(byte) list.size()};
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                bArrPlus = ArraysKt.plus(bArrPlus, ((AtmosphereEdit) obj).getEditWriteBytes(i2));
                i2 = i3;
            }
            return bArrPlus;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77732a;

        static {
            int[] iArr = new int[LightSubMode.values().length];
            try {
                iArr[LightSubMode.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightSubMode.SCENE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightSubMode.DIY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77732a = iArr;
        }
    }

    public AtmosphereEdit() {
        this(0, 0, 0, 0, 0, 0, 0, null, null, null, 0, 0, null, R2.color.Ux0, null);
    }

    public static /* synthetic */ AtmosphereEdit copy$default(AtmosphereEdit atmosphereEdit, int i2, int i3, int i5, int i6, int i7, int i8, int i9, LightSubMode lightSubMode, ModeColor modeColor, ModeScene modeScene, int i10, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i2 = atmosphereEdit.onOffFog;
        }
        return atmosphereEdit.copy(i2, (i12 & 2) != 0 ? atmosphereEdit.onOffVoice : i3, (i12 & 4) != 0 ? atmosphereEdit.voiceCode : i5, (i12 & 8) != 0 ? atmosphereEdit.voiceVolume : i6, (i12 & 16) != 0 ? atmosphereEdit.atmosphereCode : i7, (i12 & 32) != 0 ? atmosphereEdit.onOffLight : i8, (i12 & 64) != 0 ? atmosphereEdit.brightness : i9, (i12 & 128) != 0 ? atmosphereEdit.subMode : lightSubMode, (i12 & 256) != 0 ? atmosphereEdit.modeColor : modeColor, (i12 & 512) != 0 ? atmosphereEdit.modeScene : modeScene, (i12 & 1024) != 0 ? atmosphereEdit.subDiyMode : i10, (i12 & 2048) != 0 ? atmosphereEdit.speed : i11, (i12 & 4096) != 0 ? atmosphereEdit.colorList : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getEditWriteBytes(int i2) {
        return ArraysKt.plus(ArraysKt.plus(new byte[]{(byte) i2}, (byte) (getModeLength() + 10)), getWriteBytes());
    }

    private final int getModeLength() {
        int i2 = WhenMappings.f77732a[this.subMode.ordinal()];
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 2 || i2 != 3) {
            return 2;
        }
        return (this.colorList.size() * 3) + 4;
    }

    public final int component1() {
        return this.onOffFog;
    }

    @Nullable
    public final ModeScene component10() {
        return this.modeScene;
    }

    public final int component11() {
        return this.subDiyMode;
    }

    public final int component12() {
        return this.speed;
    }

    @NotNull
    public final List<Integer> component13() {
        return this.colorList;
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
    public final LightSubMode component8() {
        return this.subMode;
    }

    @Nullable
    public final ModeColor component9() {
        return this.modeColor;
    }

    @NotNull
    public final AtmosphereEdit copy(int i2, int i3, int i5, int i6, int i7, int i8, int i9, @NotNull LightSubMode subMode, @Nullable ModeColor modeColor, @Nullable ModeScene modeScene, int i10, int i11, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(subMode, "subMode");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        return new AtmosphereEdit(i2, i3, i5, i6, i7, i8, i9, subMode, modeColor, modeScene, i10, i11, colorList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AtmosphereEdit)) {
            return false;
        }
        AtmosphereEdit atmosphereEdit = (AtmosphereEdit) obj;
        return this.onOffFog == atmosphereEdit.onOffFog && this.onOffVoice == atmosphereEdit.onOffVoice && this.voiceCode == atmosphereEdit.voiceCode && this.voiceVolume == atmosphereEdit.voiceVolume && this.atmosphereCode == atmosphereEdit.atmosphereCode && this.onOffLight == atmosphereEdit.onOffLight && this.brightness == atmosphereEdit.brightness && this.subMode == atmosphereEdit.subMode && Intrinsics.areEqual(this.modeColor, atmosphereEdit.modeColor) && Intrinsics.areEqual(this.modeScene, atmosphereEdit.modeScene) && this.subDiyMode == atmosphereEdit.subDiyMode && this.speed == atmosphereEdit.speed && Intrinsics.areEqual(this.colorList, atmosphereEdit.colorList);
    }

    public final int getAtmosphereCode() {
        return this.atmosphereCode;
    }

    public final int getBrightness() {
        return this.brightness;
    }

    @NotNull
    public final List<Integer> getColorList() {
        return this.colorList;
    }

    public final int getDiyCode() {
        return this.diyCode;
    }

    @Nullable
    public final ModeColor getModeColor() {
        return this.modeColor;
    }

    @Nullable
    public final ModeScene getModeScene() {
        return this.modeScene;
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

    public final int getSpeed() {
        return this.speed;
    }

    public final int getSubDiyMode() {
        return this.subDiyMode;
    }

    @NotNull
    public final LightSubMode getSubMode() {
        return this.subMode;
    }

    public final int getVoiceCode() {
        return this.voiceCode;
    }

    public final int getVoiceVolume() {
        return this.voiceVolume;
    }

    @NotNull
    public final byte[] getWriteBytes() {
        byte[] bArr = new byte[getModeLength() + 8];
        bArr[0] = (byte) this.onOffFog;
        bArr[1] = (byte) this.onOffVoice;
        bArr[2] = (byte) this.voiceCode;
        bArr[3] = (byte) this.voiceVolume;
        bArr[4] = (byte) this.atmosphereCode;
        bArr[5] = (byte) this.onOffLight;
        bArr[6] = (byte) this.brightness;
        bArr[7] = this.subMode.getByteValue();
        int i2 = WhenMappings.f77732a[this.subMode.ordinal()];
        if (i2 == 1) {
            ModeColor modeColor = this.modeColor;
            if (modeColor != null) {
                byte[] bArrD = modeColor.d();
                bArr[8] = bArrD[0];
                bArr[9] = bArrD[1];
                bArr[10] = bArrD[2];
            }
        } else if (i2 == 2) {
            ModeScene modeScene = this.modeScene;
            if (modeScene != null) {
                byte[] bArrC = modeScene.c();
                bArr[8] = bArrC[0];
                bArr[9] = bArrC[1];
                return bArr;
            }
        } else if (i2 == 3) {
            bArr[8] = (byte) this.diyCode;
            bArr[9] = (byte) this.subDiyMode;
            bArr[10] = (byte) this.speed;
            bArr[11] = (byte) (this.colorList.size() * 3);
            Iterator<Integer> it2 = this.colorList.iterator();
            int i3 = 12;
            while (it2.hasNext()) {
                byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(it2.next().intValue(), true);
                bArr[i3] = signedBytesFor3[0];
                bArr[i3 + 1] = signedBytesFor3[1];
                bArr[i3 + 2] = signedBytesFor3[2];
                i3 += 3;
            }
        }
        return bArr;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((Integer.hashCode(this.onOffFog) * 31) + Integer.hashCode(this.onOffVoice)) * 31) + Integer.hashCode(this.voiceCode)) * 31) + Integer.hashCode(this.voiceVolume)) * 31) + Integer.hashCode(this.atmosphereCode)) * 31) + Integer.hashCode(this.onOffLight)) * 31) + Integer.hashCode(this.brightness)) * 31) + this.subMode.hashCode()) * 31;
        ModeColor modeColor = this.modeColor;
        int iHashCode2 = (iHashCode + (modeColor == null ? 0 : modeColor.hashCode())) * 31;
        ModeScene modeScene = this.modeScene;
        return ((((((iHashCode2 + (modeScene != null ? modeScene.hashCode() : 0)) * 31) + Integer.hashCode(this.subDiyMode)) * 31) + Integer.hashCode(this.speed)) * 31) + this.colorList.hashCode();
    }

    public final void setAtmosphereCode(int i2) {
        this.atmosphereCode = i2;
    }

    public final void setBrightness(int i2) {
        this.brightness = i2;
    }

    public final void setColorList(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.colorList = list;
    }

    public final void setDiyCode(int i2) {
        this.diyCode = i2;
    }

    public final void setModeColor(@Nullable ModeColor modeColor) {
        this.modeColor = modeColor;
    }

    public final void setModeScene(@Nullable ModeScene modeScene) {
        this.modeScene = modeScene;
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

    public final void setSpeed(int i2) {
        this.speed = i2;
    }

    public final void setSubDiyMode(int i2) {
        this.subDiyMode = i2;
    }

    public final void setSubMode(@NotNull LightSubMode lightSubMode) {
        Intrinsics.checkNotNullParameter(lightSubMode, "<set-?>");
        this.subMode = lightSubMode;
    }

    public final void setVoiceCode(int i2) {
        this.voiceCode = i2;
    }

    public final void setVoiceVolume(int i2) {
        this.voiceVolume = i2;
    }

    @NotNull
    public String toString() {
        return "AtmosphereEdit(onOffFog=" + this.onOffFog + ", onOffVoice=" + this.onOffVoice + ", voiceCode=" + this.voiceCode + ", voiceVolume=" + this.voiceVolume + ", atmosphereCode=" + this.atmosphereCode + ", onOffLight=" + this.onOffLight + ", brightness=" + this.brightness + ", subMode=" + this.subMode + ", modeColor=" + this.modeColor + ", modeScene=" + this.modeScene + ", subDiyMode=" + this.subDiyMode + ", speed=" + this.speed + ", colorList=" + this.colorList + ")";
    }

    public AtmosphereEdit(int i2, int i3, int i5, int i6, int i7, int i8, int i9, @NotNull LightSubMode subMode, @Nullable ModeColor modeColor, @Nullable ModeScene modeScene, int i10, int i11, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(subMode, "subMode");
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        this.onOffFog = i2;
        this.onOffVoice = i3;
        this.voiceCode = i5;
        this.voiceVolume = i6;
        this.atmosphereCode = i7;
        this.onOffLight = i8;
        this.brightness = i9;
        this.subMode = subMode;
        this.modeColor = modeColor;
        this.modeScene = modeScene;
        this.subDiyMode = i10;
        this.speed = i11;
        this.colorList = colorList;
    }

    public /* synthetic */ AtmosphereEdit(int i2, int i3, int i5, int i6, int i7, int i8, int i9, LightSubMode lightSubMode, ModeColor modeColor, ModeScene modeScene, int i10, int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 1 : i2, (i12 & 2) != 0 ? 1 : i3, (i12 & 4) != 0 ? 1 : i5, (i12 & 8) != 0 ? 50 : i6, (i12 & 16) != 0 ? 1 : i7, (i12 & 32) == 0 ? i8 : 1, (i12 & 64) != 0 ? 100 : i9, (i12 & 128) != 0 ? LightSubMode.COLOR : lightSubMode, (i12 & 256) != 0 ? null : modeColor, (i12 & 512) == 0 ? modeScene : null, (i12 & 1024) != 0 ? ModeDiy.f77595e.c() : i10, (i12 & 2048) != 0 ? 70 : i11, (i12 & 4096) != 0 ? ModeDiy.f77595e.a() : list);
    }
}