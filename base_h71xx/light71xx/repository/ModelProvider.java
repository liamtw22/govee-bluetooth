package com.govee.base_h71xx.light71xx.repository;

import android.graphics.Color;
import android.util.ArrayMap;
import androidx.fragment.app.Fragment;
import com.govee.base2home.util.StrUtil;
import com.govee.base2light.ac.diy.DiyM;
import com.govee.base2light.rhythm.ui.EffectChooseDialog;
import com.govee.base_h71xx.light71xx.model.LightMode;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.govee.base_h71xx.light71xx.view.DiyModeView;
import com.govee.base_h71xx.light71xx.view.NlColorFragment;
import com.govee.base_h71xx.light71xx.view.NlDefaultFragment;
import com.govee.base_h71xx.light71xx.view.NlDiyFragment;
import com.govee.base_h71xx.light71xx.view.NlSceneFragment;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.data.SkuCons;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nModelProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModelProvider.kt\ncom/govee/base_h71xx/light71xx/repository/ModelProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,935:1\n1869#2,2:936\n1869#2,2:938\n774#2:940\n865#2,2:941\n1869#2,2:943\n*S KotlinDebug\n*F\n+ 1 ModelProvider.kt\ncom/govee/base_h71xx/light71xx/repository/ModelProvider\n*L\n222#1:936,2\n435#1:938,2\n862#1:940\n862#1:941,2\n917#1:943,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ModelProvider {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f77618j = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final ArrayMap<LightSubMode, Fragment> f77619a = new ArrayMap<>();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final Lazy f77620b = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.A();
        }
    });

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f77621c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.v();
        }
    });

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f77622d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.u();
        }
    });

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private final Lazy f77623e = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.B();
        }
    });

    @NotNull
    private final Lazy f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.w();
        }
    });

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f77624g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.y();
        }
    });

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private final Lazy f77625h = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.z();
        }
    });

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    private final Lazy f77626i = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.repository.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModelProvider.x();
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(List<DiyModeView.DiyBean> list) {
            int[] iArr = DiyM.EffectCode.f36973l;
            list.add(new DiyModeView.DiyBean(iArr[0], iArr[1], null, null, 12, null));
            int[] iArr2 = DiyM.EffectCode.f36978n;
            list.add(new DiyModeView.DiyBean(iArr2[0], iArr2[1], null, null, 12, null));
        }

        private final void c(List<DiyModeView.DiyBean> list) {
            int[] iArr = DiyM.EffectCode.f36964h;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int[] iArr2 = DiyM.EffectCode.f36967i;
            int i5 = iArr2[0];
            int[] iArr3 = DiyM.EffectCode.f36970j;
            int i6 = iArr3[0];
            int[] iArr4 = DiyM.EffectCode.f36971k;
            list.add(new DiyModeView.DiyBean(i2, i3, new int[]{i5, i6, iArr4[0]}, new int[]{iArr2[1], iArr3[1], iArr4[1]}));
            int[] iArr5 = DiyM.EffectCode.f36978n;
            list.add(new DiyModeView.DiyBean(iArr5[0], iArr5[1], new int[]{iArr2[0], iArr3[0], iArr4[0]}, new int[]{iArr2[1], iArr3[1], iArr4[1]}));
            int[] iArr6 = DiyM.EffectCode.f36981o;
            int i7 = iArr6[0];
            int i8 = iArr6[1];
            int[] iArr7 = DiyM.EffectCode.f36983p;
            int i9 = iArr7[0];
            int[] iArr8 = DiyM.EffectCode.f36985q;
            int i10 = iArr8[0];
            int[] iArr9 = DiyM.EffectCode.f36988r;
            list.add(new DiyModeView.DiyBean(i7, i8, new int[]{i9, i10, iArr9[0]}, new int[]{iArr7[1], iArr8[1], iArr9[1]}));
            int[] iArr10 = DiyM.EffectCode.f36998v;
            int i11 = iArr10[0];
            int i12 = iArr10[1];
            int[] iArr11 = DiyM.EffectCode.f37001w;
            int i13 = iArr11[0];
            int[] iArr12 = DiyM.EffectCode.f37004x;
            list.add(new DiyModeView.DiyBean(i11, i12, new int[]{i13, iArr12[0]}, new int[]{iArr11[1], iArr12[1]}));
            int[] iArr13 = DiyM.EffectCode.f37006y;
            list.add(new DiyModeView.DiyBean(iArr13[0], iArr13[1], new int[]{iArr11[0], iArr12[0]}, new int[]{iArr11[1], iArr12[1]}));
            int[] iArr14 = DiyM.EffectCode.f37008z;
            list.add(new DiyModeView.DiyBean(iArr14[0], iArr14[1], null, null, 12, null));
        }

        @NotNull
        public final List<DiyModeView.DiyBean> b(@Nullable String str) {
            ArrayList arrayList = new ArrayList();
            if (StrUtil.isSameStr(str, SkuCons.f86309c) || StrUtil.isSameStr(str, SkuCons.f86311d) || StrUtil.isSameStr(str, SkuCons.f86313e)) {
                ModelProvider.f77618j.c(arrayList);
                return arrayList;
            }
            ModelProvider.f77618j.a(arrayList);
            return arrayList;
        }

        public final boolean d(@Nullable String str) {
            return StrUtil.isSameStr(str, SkuCons.f86309c) || StrUtil.isSameStr(str, SkuCons.f86311d) || StrUtil.isSameStr(str, SkuCons.f86313e);
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77627a;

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
            try {
                iArr[LightSubMode.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f77627a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List A() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_party_press, R.mipmap.new_light_btn_scenes_party, R.string.b2light_scenes_party, 1), new SceneItem(R.mipmap.new_light_btn_scenes_cheerful_press, R.mipmap.new_light_btn_scenes_cheerful, R.string.b2light_scenes_cheerful, 2), new SceneItem(R.mipmap.new_light_btn_scenes_rest_press, R.mipmap.new_light_btn_scenes_rest, R.string.b2light_scenes_rest, 3), new SceneItem(R.mipmap.new_light_btn_scenes_jiejing_press, R.mipmap.new_light_btn_scenes_jiejing, R.string.b2light_scenes_clean, 4), new SceneItem(R.mipmap.new_light_btn_scenes_hanleng_press, R.mipmap.new_light_btn_scenes_hanleng, R.string.b2light_scenes_code, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List B() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_juhui_press, R.mipmap.new_light_btn_scenes_juhui, R.string.h7184_sub_mode_dj_label, 1), new SceneItem(R.mipmap.new_light_btn_scenes_party_press, R.mipmap.new_light_btn_scenes_party, R.string.b2light_scenes_party, 2), new SceneItem(R.mipmap.new_light_btn_scenes_shengtaiguang_press, R.mipmap.new_light_btn_scenes_shengtaiguang, R.string.app_plant_room, 3), new SceneItem(R.mipmap.new_light_btn_scenes_chuyu_press, R.mipmap.new_light_btn_scenes_chuyu, R.string.app_kitchen, 5), new SceneItem(R.mipmap.new_light_btn_scenes_xiaoyedeng_press, R.mipmap.new_light_btn_scenes_xiaoyedeng, R.string.b2light_scenes_night_light, 4));
    }

    private final Fragment C(LightSubMode lightSubMode) {
        int i2 = WhenMappings.f77627a[lightSubMode.ordinal()];
        if (i2 == 1) {
            Fragment fragment = this.f77619a.get(lightSubMode);
            return fragment == null ? NlColorFragment.A.a() : fragment;
        }
        if (i2 == 2) {
            Fragment fragment2 = this.f77619a.get(lightSubMode);
            return fragment2 == null ? NlSceneFragment.f77661z.a() : fragment2;
        }
        if (i2 == 3) {
            Fragment fragment3 = this.f77619a.get(lightSubMode);
            return fragment3 == null ? NlDiyFragment.B.a() : fragment3;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        Fragment fragment4 = this.f77619a.get(lightSubMode);
        return fragment4 == null ? NlDefaultFragment.f77650y.a() : fragment4;
    }

    public static /* synthetic */ int chooseItemScenesLabelResId$default(ModelProvider modelProvider, String str, Integer num, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = R.string.b2light_scenes_fire;
        }
        return modelProvider.i(str, num, i2);
    }

    private final List<SceneItem> l() {
        return (List) this.f77621c.getValue();
    }

    private final List<SceneItem> m() {
        return (List) this.f.getValue();
    }

    private final List<SceneItem> n() {
        return (List) this.f77626i.getValue();
    }

    private final List<SceneItem> o() {
        return (List) this.f77624g.getValue();
    }

    private final List<SceneItem> p() {
        return (List) this.f77625h.getValue();
    }

    public static /* synthetic */ List produceSceneTabs$default(ModelProvider modelProvider, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        return modelProvider.E(num);
    }

    private final List<SceneItem> q() {
        return (List) this.f77620b.getValue();
    }

    private final List<SceneItem> r() {
        return (List) this.f77623e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List u() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_green_forest_press, R.mipmap.new_light_btn_scenes_green_forest, R.string.b2light_scenes_forest, 1), new SceneItem(R.mipmap.new_light_btn_scenes_ocean_press, R.mipmap.new_light_btn_scenes_ocean, R.string.b2light_scenes_ocean, 2), new SceneItem(R.mipmap.new_light_btn_scenes_xiaoyedeng_press, R.mipmap.new_light_btn_scenes_xiaoyedeng, R.string.b2light_scenes_night_light, 3), new SceneItem(R.mipmap.new_light_btn_scenes_youxian_press, R.mipmap.new_light_btn_scenes_youxian, R.string.b2light_scenes_ease, 4), new SceneItem(R.mipmap.new_light_btn_scenes_anmian_press, R.mipmap.new_light_btn_scenes_anmian, R.string.b2light_scenes_sleep_peacefully, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_green_forest_press, R.mipmap.new_light_btn_scenes_green_forest, R.string.b2light_scenes_forest, 1), new SceneItem(R.mipmap.new_light_btn_scenes_ocean_press, R.mipmap.new_light_btn_scenes_ocean, R.string.b2light_scenes_ocean, 2), new SceneItem(R.mipmap.new_light_btn_scenes_shidi_press, R.mipmap.new_light_btn_scenes_shidi, R.string.b2light_scenes_shidi, 3), new SceneItem(R.mipmap.new_light_btn_scenes_youxian_press, R.mipmap.new_light_btn_scenes_youxian, R.string.b2light_scenes_ease, 4), new SceneItem(R.mipmap.new_light_btn_scenes_anmian_press, R.mipmap.new_light_btn_scenes_anmian, R.string.b2light_scenes_sleep_peacefully, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_fire_press, R.mipmap.new_light_btn_scenes_fire, R.string.b2light_scenes_fire, 1), new SceneItem(R.mipmap.new_light_btn_scenes_four_color_press, R.mipmap.new_light_btn_scenes_four_color, R.string.b2light_scenes_stream, 2), new SceneItem(R.mipmap.new_light_btn_scenes_lvdong_press, R.mipmap.new_light_btn_scenes_lvdong, R.string.effect_lvdong_des, 3), new SceneItem(R.mipmap.new_light_btn_scenes_youxian_press, R.mipmap.new_light_btn_scenes_youxian, R.string.b2light_scenes_ease, 4), new SceneItem(R.mipmap.new_light_btn_scenes_anmian_press, R.mipmap.new_light_btn_scenes_anmian, R.string.b2light_scenes_sleep_peacefully, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_reading_press, R.mipmap.new_light_btn_scenes_reading, R.string.b2light_scenes_reading, 1), new SceneItem(R.mipmap.new_light_btn_scenes_movie_press, R.mipmap.new_light_btn_scenes_movie, R.string.b2light_scenes_film, 2), new SceneItem(R.mipmap.new_light_btn_scenes_work_press, R.mipmap.new_light_btn_scenes_work, R.string.b2light_scenes_work, 3), new SceneItem(R.mipmap.new_light_btn_scenes_night_light_press, R.mipmap.new_light_btn_scenes_night_light, R.string.b2light_scenes_night_light, 4), new SceneItem(R.mipmap.new_light_btn_scenes_party_press, R.mipmap.new_light_btn_scenes_party, R.string.b2light_scenes_party, 5), new SceneItem(R.mipmap.new_light_btn_scenes_sport_press, R.mipmap.new_light_btn_scenes_sport, R.string.b2light_scenes_sport, 6), new SceneItem(R.mipmap.h7133_light_btn_scenes_yinyue_press, R.mipmap.h7133_light_btn_scenes_yinyue, R.string.category_voice_qingyinyue, 7), new SceneItem(R.mipmap.new_light_btn_scenes_warm_press, R.mipmap.new_light_btn_scenes_warm, R.string.b2light_scenes_warm_1, 8), new SceneItem(R.mipmap.h7133_light_btn_scenes_bilu_press, R.mipmap.h7133_light_btn_scenes_bilu, R.string.b2light_scenes_fireplace, 9), new SceneItem(R.mipmap.h7133_light_btn_scenes_hecha_press, R.mipmap.h7133_light_btn_scenes_hecha, R.string.b2light_scenes_tea, 10), new SceneItem(R.mipmap.new_light_btn_scenes_rest_press, R.mipmap.new_light_btn_scenes_rest, R.string.b2light_scenes_rest, 11), new SceneItem(R.mipmap.h7133_light_btn_scenes_kafei_press, R.mipmap.h7133_light_btn_scenes_kafei, R.string.h7170_coffee, 12), new SceneItem(R.mipmap.new_light_btn_scenes_sleep_press, R.mipmap.new_light_btn_scenes_sleep, R.string.b2light_scenes_sleep, 13), new SceneItem(R.mipmap.new_light_btn_scenes_dreamland_press, R.mipmap.new_light_btn_scenes_dreamland, R.string.b2light_scenes_dream, 14), new SceneItem(R.mipmap.new_light_btn_scenes_qingxin_press, R.mipmap.new_light_btn_scenes_qingxin, R.string.b2light_scenes_qingxin, 15), new SceneItem(R.mipmap.new_light_btn_scenes_quiet_press, R.mipmap.new_light_btn_scenes_quiet, R.string.b2light_scenes_quite, 16), new SceneItem(R.mipmap.new_light_btn_scenes_meditation_press, R.mipmap.new_light_btn_scenes_meditation, R.string.b2light_scenes_meditation, 17), new SceneItem(R.mipmap.h7133_light_btn_scenes_yujia_press, R.mipmap.h7133_light_btn_scenes_yujia, R.string.b2light_voice_yoga, 18), new SceneItem(R.mipmap.h7133_light_btn_scenes_sikao_press, R.mipmap.h7133_light_btn_scenes_sikao, R.string.b2light_voice_think, 19), new SceneItem(R.mipmap.h7133_light_btn_scenes_fangkong_press, R.mipmap.h7133_light_btn_scenes_fangkong, R.string.b2light_scenes_empty_thought, 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List y() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_bonfire_press, R.mipmap.new_light_btn_scenes_bonfire, R.string.b2light_voice_gou_huo, 1), new SceneItem(R.mipmap.new_light_btn_scenes_breath_press, R.mipmap.new_light_btn_scenes_breath, R.string.b2light_scenes_breath, 2), new SceneItem(R.mipmap.new_light_btn_scenes_candle_press, R.mipmap.new_light_btn_scenes_candle, R.string.b2light_scenes_cl, 3), new SceneItem(R.mipmap.new_light_btn_scenes_warm_hot_press, R.mipmap.new_light_btn_scenes_warm_hot, R.string.b2light_scenes_warm_1, 4), new SceneItem(R.mipmap.new_light_btn_scenes_bright_press, R.mipmap.new_light_btn_scenes_bright, R.string.b2light_scenes_steady_on, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List z() {
        return CollectionsKt.mutableListOf(new SceneItem(R.mipmap.new_light_btn_scenes_niaoyu_press, R.mipmap.new_light_btn_scenes_niaoyu, R.string.b2light_voice_niao_yu, 0), new SceneItem(R.mipmap.new_light_btn_scenes_chanming_press, R.mipmap.new_light_btn_scenes_chanming, R.string.b2light_voice_chan_ming, 1), new SceneItem(R.mipmap.new_light_btn_scenes_siji_press, R.mipmap.new_light_btn_scenes_siji, R.string.b2light_scenes_seasons, 2), new SceneItem(R.mipmap.new_light_btn_scenes_fire_press, R.mipmap.new_light_btn_scenes_fire, R.string.b2light_scenes_fire, 3), new SceneItem(R.mipmap.new_light_btn_scenes_shuidi_press, R.mipmap.new_light_btn_scenes_shuidi, R.string.b2light_voice_shui_di, 4), new SceneItem(R.mipmap.new_light_btn_scenes_qipao_press, R.mipmap.new_light_btn_scenes_qipao, R.string.b2light_scenes_bubble, 5), new SceneItem(R.mipmap.new_light_btn_scenes_chunyu_press, R.mipmap.new_light_btn_scenes_chunyu, R.string.b2light_voice_chun_yu, 6), new SceneItem(R.mipmap.new_light_btn_scenes_weifengxiyu_press, R.mipmap.new_light_btn_scenes_weifengxiyu, R.string.b2light_voice_wei_feng_xi_yu, 7), new SceneItem(R.mipmap.new_light_btn_scenes_yuluowuyan_press, R.mipmap.new_light_btn_scenes_yuluowuyan, R.string.b2light_voice_yu_luo_wu_yan, 8), new SceneItem(R.mipmap.new_light_btn_scenes_fengchuiyedong_press, R.mipmap.new_light_btn_scenes_fengchuiyedong, R.string.b2light_voice_feng_chui_cao_dong, 9), new SceneItem(R.mipmap.new_light_btn_scenes_leiyu_press, R.mipmap.new_light_btn_scenes_leiyu, R.string.b2light_scenes_thunderstorm, 10), new SceneItem(R.mipmap.new_light_btn_scenes_sea_wave_press, R.mipmap.new_light_btn_scenes_sea_wave, R.string.b2light_voice_waves, 11), new SceneItem(R.mipmap.new_light_btn_scenes_heliu_press, R.mipmap.new_light_btn_scenes_heliu, R.string.b2light_voice_he_liu, 12), new SceneItem(R.mipmap.new_light_btn_scenes_fengling_press, R.mipmap.new_light_btn_scenes_fengling, R.string.b2light_voice_feng_ling, 13), new SceneItem(R.mipmap.new_light_btn_scenes_hanshui_press, R.mipmap.new_light_btn_scenes_hanshui, R.string.b2light_voice_han_shui, 14), new SceneItem(R.mipmap.new_light_btn_scenes_huahai_press, R.mipmap.new_light_btn_scenes_huahai, R.string.b2light_scenes_flower_sea, 15), new SceneItem(R.mipmap.new_light_btn_scenes_xiaohuoche_press, R.mipmap.new_light_btn_scenes_xiaohuoche, R.string.b2light_voice_train, 16), new SceneItem(R.mipmap.new_light_btn_scenes_taikong_press, R.mipmap.new_light_btn_scenes_taikong, R.string.b2light_voice_space, 17), new SceneItem(R.mipmap.new_light_btn_scenes_cuichan_press, R.mipmap.new_light_btn_scenes_cuichan, R.string.new_music_cuican, 18), new SceneItem(R.mipmap.new_light_btn_scenes_xuanzhuanmuma_press, R.mipmap.new_light_btn_scenes_xuanzhuanmuma, R.string.b2light_voice_carousel, 19), new SceneItem(R.mipmap.new_light_btn_scenes_yaolan_press, R.mipmap.new_light_btn_scenes_yaolan, R.string.b2light_voice_cradle, 20), new SceneItem(R.mipmap.new_light_btn_scenes_xiaoyedeng_press, R.mipmap.new_light_btn_scenes_xiaoyedeng, R.string.b2light_scenes_night_light, 21), new SceneItem(R.mipmap.new_light_btn_scenes_anmian_press, R.mipmap.new_light_btn_scenes_anmian, R.string.b2light_voice_rui_mian, 22), new SceneItem(R.mipmap.new_light_btn_scenes_bright_press, R.mipmap.new_light_btn_scenes_bright, R.string.b2light_scenes_brightness, 23), new SceneItem(R.mipmap.new_light_btn_scenes_rest_press, R.mipmap.new_light_btn_scenes_rest, R.string.b2light_scenes_rest, 24));
    }

    @NotNull
    public final ArrayMap<LightSubMode, Fragment> D(@NotNull List<LightMode> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        ArrayMap<LightSubMode, Fragment> arrayMap = new ArrayMap<>();
        for (LightMode lightMode : tabs) {
            arrayMap.put(lightMode.i(), C(lightMode.i()));
        }
        return arrayMap;
    }

    @NotNull
    public final List<LightMode> E(@Nullable Integer num) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt.mutableListOf(new LightMode(R.mipmap.new_control_light_btb_mode_color_press, R.mipmap.new_control_light_btb_mode_color, R.mipmap.new_control_light_btb_mode_color_mini_press, R.mipmap.new_control_light_btb_mode_color_mini, R.string.b2light_icon_label_for_color, LightSubMode.COLOR), new LightMode(R.mipmap.new_control_light_btb_mode_scene_press, R.mipmap.new_control_light_btb_mode_scene, R.mipmap.new_control_light_btb_mode_scenes_mini_press, R.mipmap.new_control_light_btb_mode_scene_mini, R.string.b2light_icon_label_for_scenes, LightSubMode.SCENE), new LightMode(R.mipmap.new_control_light_btb_mode_diy_press, R.mipmap.new_control_light_btb_mode_diy, R.mipmap.new_control_light_btb_mode_diy_mini_press, R.mipmap.new_control_light_btb_mode_diy_mini, R.string.b2light_diy_ac_title, LightSubMode.DIY)));
        if ((num == null || 226 != num.intValue()) && ((num == null || 225 != num.intValue()) && ((num == null || 223 != num.intValue()) && (num == null || 224 != num.intValue())))) {
            return arrayList;
        }
        arrayList.add(0, new LightMode(R.mipmap.h7129_btn_mode_pm25_press, R.mipmap.h7129_btn_mode_pm25, R.mipmap.h7129_btn_mode_pm25_mini_press, R.mipmap.h7129_btn_mode_pm25_mini, R.string.app_default, LightSubMode.DEFAULT));
        return arrayList;
    }

    @NotNull
    public final List<SceneItem> F(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        return (StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86332v, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.F, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86321k, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86324n, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.S, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.M, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.P, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.N, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.O, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.V, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.W, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.Z, false, 2, (Object) null)) ? l() : (StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86309c, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86311d, false, 2, (Object) null)) ? p() : StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86313e, false, 2, (Object) null) ? n() : StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f, false, 2, (Object) null) ? o() : (StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.H, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.I, false, 2, (Object) null)) ? k() : StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.R, false, 2, (Object) null) ? r() : StringsKt.contains$default((CharSequence) sku, (CharSequence) SkuCons.f86330t, false, 2, (Object) null) ? q() : m();
    }

    @NotNull
    public final List<Integer> G() {
        return CollectionsKt.mutableListOf(Integer.valueOf(Color.rgb(255, 0, 0)), Integer.valueOf(Color.rgb(255, 127, 0)), Integer.valueOf(Color.rgb(255, 255, 0)), Integer.valueOf(Color.rgb(0, 255, 0)), Integer.valueOf(Color.rgb(0, 255, 255)), Integer.valueOf(Color.rgb(0, 0, 255)), Integer.valueOf(Color.rgb(139, 0, 255)), Integer.valueOf(Color.rgb(255, 255, 255)));
    }

    @NotNull
    public final List<EffectChooseDialog.ScenesItem> H(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        List<SceneItem> listF = F(sku);
        ArrayList arrayList = new ArrayList();
        for (SceneItem sceneItem : listF) {
            arrayList.add(new EffectChooseDialog.ScenesItem(ResUtil.getString(sceneItem.f()), sceneItem.g(), new int[]{sceneItem.i(), sceneItem.h()}));
        }
        return arrayList;
    }

    public final int i(@NotNull String sku, @Nullable Integer num, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        List<SceneItem> listF = F(sku);
        if (listF.isEmpty()) {
            return i2;
        }
        for (SceneItem sceneItem : listF) {
            int iG = sceneItem.g();
            if (num != null && iG == num.intValue()) {
                return sceneItem.f();
            }
        }
        return ((SceneItem) CollectionsKt.first((List) listF)).f();
    }

    @NotNull
    public final String j(@Nullable Integer num) {
        if ((num == null || 225 != num.intValue()) && (num == null || 223 != num.intValue())) {
            String string = ResUtil.getString(R.string.h71xx_night_mode_default_hint);
            Intrinsics.checkNotNull(string);
            return string;
        }
        return ResUtil.getString(R.string.h71xx_night_mode_default_hint) + "\n" + ResUtil.getString(R.string.h71xx_night_default_no_sensor_hint);
    }

    @NotNull
    public final List<SceneItem> k() {
        return (List) this.f77622d.getValue();
    }

    public final byte s(boolean z2) {
        return z2 ? BleProtocolConstants.f77953a.v1() : BleProtocolConstants.f77953a.O0();
    }

    public final int t(int i2) {
        List<SceneItem> listP = p();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP) {
            if (((SceneItem) obj).g() == i2) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return -1;
        }
        return ((SceneItem) arrayList.get(0)).f();
    }
}