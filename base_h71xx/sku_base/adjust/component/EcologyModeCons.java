package com.govee.base_h71xx.sku_base.adjust.component;

import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EcologyModeCons {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final EcologyModeCons f78083a = new EcologyModeCons();

    private EcologyModeCons() {
    }

    @NotNull
    public final List<EcologyMode> a(@NotNull DeviceModel info) {
        Intrinsics.checkNotNullParameter(info, "info");
        switch (info.getGoodsType()) {
            case 86:
                EcologyModeType ecologyModeType = EcologyModeType.GEAR;
                BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
                int iO0 = bleProtocolConstants.o0();
                String string = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                EcologyMode ecologyMode = new EcologyMode(ecologyModeType, iO0, 0, string);
                EcologyModeType ecologyModeType2 = EcologyModeType.SlEEP;
                int iB0 = bleProtocolConstants.B0();
                String string2 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                EcologyMode ecologyMode2 = new EcologyMode(ecologyModeType2, iB0, 0, string2);
                EcologyModeType ecologyModeType3 = EcologyModeType.NATURAL;
                int iW0 = bleProtocolConstants.w0();
                String string3 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                EcologyMode ecologyMode3 = new EcologyMode(ecologyModeType3, iW0, 0, string3);
                EcologyModeType ecologyModeType4 = EcologyModeType.CUSTOM;
                int iK0 = bleProtocolConstants.k0();
                String string4 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                EcologyMode ecologyMode4 = new EcologyMode(ecologyModeType4, iK0, 0, string4);
                EcologyModeType ecologyModeType5 = EcologyModeType.TURBO_WIND;
                int iH0 = bleProtocolConstants.H0();
                String string5 = ResUtil.getString(R.string.h7111_mode_turbo);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode, ecologyMode2, ecologyMode3, ecologyMode4, new EcologyMode(ecologyModeType5, iH0, 0, string5));
            case 93:
                EcologyModeType ecologyModeType6 = EcologyModeType.GEAR;
                BleProtocolConstants bleProtocolConstants2 = BleProtocolConstants.f77953a;
                int iO02 = bleProtocolConstants2.o0();
                String string6 = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                EcologyMode ecologyMode5 = new EcologyMode(ecologyModeType6, iO02, 0, string6);
                EcologyModeType ecologyModeType7 = EcologyModeType.SlEEP;
                int iB02 = bleProtocolConstants2.B0();
                String string7 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                EcologyMode ecologyMode6 = new EcologyMode(ecologyModeType7, iB02, 0, string7);
                EcologyModeType ecologyModeType8 = EcologyModeType.NATURAL;
                int iW02 = bleProtocolConstants2.w0();
                String string8 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                EcologyMode ecologyMode7 = new EcologyMode(ecologyModeType8, iW02, 0, string8);
                EcologyModeType ecologyModeType9 = EcologyModeType.CUSTOM;
                int iK02 = bleProtocolConstants2.k0();
                String string9 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode5, ecologyMode6, ecologyMode7, new EcologyMode(ecologyModeType9, iK02, 0, string9));
            case 103:
            case 168:
                EcologyModeType ecologyModeType10 = EcologyModeType.GREEN_TEA;
                BleProtocolConstants bleProtocolConstants3 = BleProtocolConstants.f77953a;
                byte bQ0 = bleProtocolConstants3.q0();
                String string10 = ResUtil.getString(R.string.h7170_green_tea);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                EcologyMode ecologyMode8 = new EcologyMode(ecologyModeType10, bQ0, 0, string10);
                EcologyModeType ecologyModeType11 = EcologyModeType.OO_LONG_TEA;
                byte bY0 = bleProtocolConstants3.y0();
                String string11 = ResUtil.getString(R.string.app_oo_long_tea);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                EcologyMode ecologyMode9 = new EcologyMode(ecologyModeType11, bY0, 0, string11);
                EcologyModeType ecologyModeType12 = EcologyModeType.COFFEE;
                byte bI0 = bleProtocolConstants3.i0();
                String string12 = ResUtil.getString(R.string.h7170_coffee);
                Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                EcologyMode ecologyMode10 = new EcologyMode(ecologyModeType12, bI0, 0, string12);
                EcologyModeType ecologyModeType13 = EcologyModeType.RED_TEA;
                byte bZ0 = bleProtocolConstants3.z0();
                String string13 = ResUtil.getString(R.string.h7170_red_tea);
                Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                EcologyMode ecologyMode11 = new EcologyMode(ecologyModeType13, bZ0, 0, string13);
                EcologyModeType ecologyModeType14 = EcologyModeType.DIY;
                byte bL0 = bleProtocolConstants3.l0();
                String string14 = ResUtil.getString(R.string.diy);
                Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode8, ecologyMode9, ecologyMode10, ecologyMode11, new EcologyMode(ecologyModeType14, bL0, 0, string14));
            case 117:
                EcologyModeType ecologyModeType15 = EcologyModeType.LARGE_ICE;
                BleProtocolConstants bleProtocolConstants4 = BleProtocolConstants.f77953a;
                byte bG0 = bleProtocolConstants4.g0();
                String string15 = ResUtil.getString(R.string.h7172_big_ice);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                EcologyMode ecologyMode12 = new EcologyMode(ecologyModeType15, bG0, 0, string15);
                EcologyModeType ecologyModeType16 = EcologyModeType.MIDDLE_ICE;
                byte bV0 = bleProtocolConstants4.v0();
                String string16 = ResUtil.getString(R.string.h7172_middle_ice);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                EcologyMode ecologyMode13 = new EcologyMode(ecologyModeType16, bV0, 0, string16);
                EcologyModeType ecologyModeType17 = EcologyModeType.SMALL_ICE;
                byte bE0 = bleProtocolConstants4.E0();
                String string17 = ResUtil.getString(R.string.h7172_small_ice);
                Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode12, ecologyMode13, new EcologyMode(ecologyModeType17, bE0, 0, string17));
            case 129:
                EcologyModeType ecologyModeType18 = EcologyModeType.GEAR;
                BleProtocolConstants bleProtocolConstants5 = BleProtocolConstants.f77953a;
                int iO03 = bleProtocolConstants5.o0();
                String string18 = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
                EcologyMode ecologyMode14 = new EcologyMode(ecologyModeType18, iO03, 0, string18);
                EcologyModeType ecologyModeType19 = EcologyModeType.SlEEP;
                int iB03 = bleProtocolConstants5.B0();
                String string19 = ResUtil.getString(R.string.h7121_gear_sleep_mode);
                Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                EcologyMode ecologyMode15 = new EcologyMode(ecologyModeType19, iB03, 0, string19);
                EcologyModeType ecologyModeType20 = EcologyModeType.NATURAL;
                int iW03 = bleProtocolConstants5.w0();
                String string20 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
                EcologyMode ecologyMode16 = new EcologyMode(ecologyModeType20, iW03, 0, string20);
                EcologyModeType ecologyModeType21 = EcologyModeType.CUSTOM;
                int iK03 = bleProtocolConstants5.k0();
                String string21 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
                EcologyMode ecologyMode17 = new EcologyMode(ecologyModeType21, iK03, 0, string21);
                EcologyModeType ecologyModeType22 = EcologyModeType.AUTO;
                int iF0 = bleProtocolConstants5.f0();
                String string22 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode14, ecologyMode15, ecologyMode16, ecologyMode17, new EcologyMode(ecologyModeType22, iF0, 0, string22));
            case 135:
                EcologyModeType ecologyModeType23 = EcologyModeType.GREEN_TEA;
                BleProtocolConstants bleProtocolConstants6 = BleProtocolConstants.f77953a;
                byte bQ02 = bleProtocolConstants6.q0();
                String string23 = ResUtil.getString(R.string.h7170_green_tea);
                Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
                EcologyMode ecologyMode18 = new EcologyMode(ecologyModeType23, bQ02, 0, string23);
                EcologyModeType ecologyModeType24 = EcologyModeType.OO_LONG_TEA;
                byte bY02 = bleProtocolConstants6.y0();
                String string24 = ResUtil.getString(R.string.app_oo_long_tea);
                Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
                EcologyMode ecologyMode19 = new EcologyMode(ecologyModeType24, bY02, 0, string24);
                EcologyModeType ecologyModeType25 = EcologyModeType.COFFEE;
                byte bI02 = bleProtocolConstants6.i0();
                String string25 = ResUtil.getString(R.string.h7170_coffee);
                Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
                EcologyMode ecologyMode20 = new EcologyMode(ecologyModeType25, bI02, 0, string25);
                EcologyModeType ecologyModeType26 = EcologyModeType.RED_TEA;
                byte bZ02 = bleProtocolConstants6.z0();
                String string26 = ResUtil.getString(R.string.h7170_red_tea);
                Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode18, ecologyMode19, ecologyMode20, new EcologyMode(ecologyModeType26, bZ02, 0, string26));
            case 177:
                EcologyModeType ecologyModeType27 = EcologyModeType.BOIL;
                BleProtocolConstants bleProtocolConstants7 = BleProtocolConstants.f77953a;
                byte bH0 = bleProtocolConstants7.h0();
                String string27 = ResUtil.getString(R.string.h7173_boil);
                Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
                EcologyMode ecologyMode21 = new EcologyMode(ecologyModeType27, bH0, 0, string27);
                EcologyModeType ecologyModeType28 = EcologyModeType.OO_LONG_TEA;
                byte bY03 = bleProtocolConstants7.y0();
                String string28 = ResUtil.getString(R.string.app_oo_long_tea);
                Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
                EcologyMode ecologyMode22 = new EcologyMode(ecologyModeType28, bY03, 0, string28);
                EcologyModeType ecologyModeType29 = EcologyModeType.COFFEE;
                byte bI03 = bleProtocolConstants7.i0();
                String string29 = ResUtil.getString(R.string.h7170_coffee);
                Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
                EcologyMode ecologyMode23 = new EcologyMode(ecologyModeType29, bI03, 0, string29);
                EcologyModeType ecologyModeType30 = EcologyModeType.DIY;
                byte bL02 = bleProtocolConstants7.l0();
                String string30 = ResUtil.getString(R.string.diy);
                Intrinsics.checkNotNullExpressionValue(string30, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode21, ecologyMode22, ecologyMode23, new EcologyMode(ecologyModeType30, bL02, 0, string30));
            case 200:
            case 201:
            case 297:
                EcologyModeType ecologyModeType31 = EcologyModeType.GEAR;
                int iO04 = BleProtocolConstants.f77953a.o0();
                String string31 = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string31, "getString(...)");
                EcologyMode ecologyMode24 = new EcologyMode(ecologyModeType31, iO04, 0, string31);
                EcologyModeType ecologyModeType32 = EcologyModeType.SlEEP;
                String string32 = ResUtil.getString(R.string.app_sleep_lead);
                Intrinsics.checkNotNullExpressionValue(string32, "getString(...)");
                EcologyMode ecologyMode25 = new EcologyMode(ecologyModeType32, 3, 0, string32);
                EcologyModeType ecologyModeType33 = EcologyModeType.NATURAL;
                String string33 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string33, "getString(...)");
                EcologyMode ecologyMode26 = new EcologyMode(ecologyModeType33, 4, 0, string33);
                EcologyModeType ecologyModeType34 = EcologyModeType.CUSTOM;
                String string34 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string34, "getString(...)");
                EcologyMode ecologyMode27 = new EcologyMode(ecologyModeType34, 5, 0, string34);
                EcologyModeType ecologyModeType35 = EcologyModeType.AUTO;
                String string35 = ResUtil.getString(R.string.humidity_4_h7141_auto);
                Intrinsics.checkNotNullExpressionValue(string35, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode24, ecologyMode25, ecologyMode26, ecologyMode27, new EcologyMode(ecologyModeType35, 2, 0, string35));
            case 211:
                EcologyModeType ecologyModeType36 = EcologyModeType.LARGE_ICE;
                String string36 = ResUtil.getString(R.string.h7172_big_ice);
                Intrinsics.checkNotNullExpressionValue(string36, "getString(...)");
                EcologyMode ecologyMode28 = new EcologyMode(ecologyModeType36, 3, 0, string36);
                EcologyModeType ecologyModeType37 = EcologyModeType.MIDDLE_ICE;
                String string37 = ResUtil.getString(R.string.h7172_middle_ice);
                Intrinsics.checkNotNullExpressionValue(string37, "getString(...)");
                EcologyMode ecologyMode29 = new EcologyMode(ecologyModeType37, 2, 0, string37);
                EcologyModeType ecologyModeType38 = EcologyModeType.SMALL_ICE;
                String string38 = ResUtil.getString(R.string.h7172_small_ice);
                Intrinsics.checkNotNullExpressionValue(string38, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode28, ecologyMode29, new EcologyMode(ecologyModeType38, 1, 0, string38));
            case 236:
                EcologyModeType ecologyModeType39 = EcologyModeType.GEAR;
                int iO05 = BleProtocolConstants.f77953a.o0();
                String string39 = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string39, "getString(...)");
                EcologyMode ecologyMode30 = new EcologyMode(ecologyModeType39, iO05, 0, string39);
                EcologyModeType ecologyModeType40 = EcologyModeType.SlEEP;
                String string40 = ResUtil.getString(R.string.app_sleep_lead);
                Intrinsics.checkNotNullExpressionValue(string40, "getString(...)");
                EcologyMode ecologyMode31 = new EcologyMode(ecologyModeType40, 3, 0, string40);
                EcologyModeType ecologyModeType41 = EcologyModeType.NATURAL;
                String string41 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string41, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode30, ecologyMode31, new EcologyMode(ecologyModeType41, 4, 0, string41));
            case 251:
                EcologyModeType ecologyModeType42 = EcologyModeType.GEAR;
                int iO06 = BleProtocolConstants.f77953a.o0();
                String string42 = ResUtil.getString(R.string.h7111_mode_normal);
                Intrinsics.checkNotNullExpressionValue(string42, "getString(...)");
                EcologyMode ecologyMode32 = new EcologyMode(ecologyModeType42, iO06, 0, string42);
                EcologyModeType ecologyModeType43 = EcologyModeType.SlEEP;
                String string43 = ResUtil.getString(R.string.app_sleep_lead);
                Intrinsics.checkNotNullExpressionValue(string43, "getString(...)");
                EcologyMode ecologyMode33 = new EcologyMode(ecologyModeType43, 3, 0, string43);
                EcologyModeType ecologyModeType44 = EcologyModeType.NATURAL;
                String string44 = ResUtil.getString(R.string.h7111_mode_nature);
                Intrinsics.checkNotNullExpressionValue(string44, "getString(...)");
                EcologyMode ecologyMode34 = new EcologyMode(ecologyModeType44, 4, 0, string44);
                EcologyModeType ecologyModeType45 = EcologyModeType.CUSTOM;
                String string45 = ResUtil.getString(R.string.humidity_4_h7141_custom);
                Intrinsics.checkNotNullExpressionValue(string45, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode32, ecologyMode33, ecologyMode34, new EcologyMode(ecologyModeType45, 5, 0, string45));
            case 306:
                EcologyModeType ecologyModeType46 = EcologyModeType.ICE_MAKING;
                String string46 = ResUtil.getString(R.string.app_ice_making);
                Intrinsics.checkNotNullExpressionValue(string46, "getString(...)");
                EcologyMode ecologyMode35 = new EcologyMode(ecologyModeType46, 1, 0, string46);
                EcologyModeType ecologyModeType47 = EcologyModeType.CLEANING;
                String string47 = ResUtil.getString(R.string.h7172_wash);
                Intrinsics.checkNotNullExpressionValue(string47, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode35, new EcologyMode(ecologyModeType47, 2, 0, string47));
            case 317:
                EcologyModeType ecologyModeType48 = EcologyModeType.ICE_MAKING;
                String string48 = ResUtil.getString(R.string.app_ice_making);
                Intrinsics.checkNotNullExpressionValue(string48, "getString(...)");
                EcologyMode ecologyMode36 = new EcologyMode(ecologyModeType48, 1, 0, string48);
                EcologyModeType ecologyModeType49 = EcologyModeType.CLEANING;
                String string49 = ResUtil.getString(R.string.h7172_wash);
                Intrinsics.checkNotNullExpressionValue(string49, "getString(...)");
                EcologyMode ecologyMode37 = new EcologyMode(ecologyModeType49, 2, 0, string49);
                EcologyModeType ecologyModeType50 = EcologyModeType.DESCALING;
                String string50 = ResUtil.getString(R.string.h8120_descaling);
                Intrinsics.checkNotNullExpressionValue(string50, "getString(...)");
                return CollectionsKt.mutableListOf(ecologyMode36, ecologyMode37, new EcologyMode(ecologyModeType50, 3, 0, string50));
            default:
                return new ArrayList();
        }
    }
}