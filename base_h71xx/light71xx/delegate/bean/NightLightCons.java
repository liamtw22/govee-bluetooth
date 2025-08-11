package com.govee.base_h71xx.light71xx.delegate.bean;

import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class NightLightCons {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final NightLightCons f77450a = new NightLightCons();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Map<LightModeUIType, LightModeUI> f77451b;

    static {
        LightModeUIType lightModeUIType = LightModeUIType.STATE;
        Pair pair = new Pair(lightModeUIType, new LightModeUI(lightModeUIType, R.mipmap.control_btn_zhuangtai_press, R.mipmap.control_btn_zhuangtai, R.string.h8121_state_show, true, ResUtil.getString(R.string.app_light_state_mode_remind)));
        LightModeUIType lightModeUIType2 = LightModeUIType.COLOR;
        Pair pair2 = new Pair(lightModeUIType2, new LightModeUI(lightModeUIType2, R.mipmap.control_btn_color_press, R.mipmap.control_btn_color, R.string.b2light_mode_color, true, ResUtil.getString(R.string.b2light_mode_color_des)));
        LightModeUIType lightModeUIType3 = LightModeUIType.SCENE;
        Pair pair3 = new Pair(lightModeUIType3, new LightModeUI(lightModeUIType3, R.mipmap.control_btn_scenes_press, R.mipmap.control_btn_scenes, R.string.b2light_mode_scene, true, ResUtil.getString(R.string.b2light_mode_scene_des)));
        LightModeUIType lightModeUIType4 = LightModeUIType.DIY;
        f77451b = MapsKt.mutableMapOf(pair, pair2, pair3, new Pair(lightModeUIType4, new LightModeUI(lightModeUIType4, R.mipmap.control_btn_diy_press, R.mipmap.control_btn_diy, R.string.b2light_mode_diy, true, ResUtil.getString(R.string.b2light_mode_diy_label))));
    }

    private NightLightCons() {
    }

    @NotNull
    public final Map<LightModeUIType, LightModeUI> a() {
        return f77451b;
    }
}