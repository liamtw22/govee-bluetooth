package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.util.UIUtil;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.light71xx.CommonFgDialog;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.base_h71xx.light71xx.viewModel.NlCtrShareViewModel;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.mvvm.ScopeConfigKt;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.ui.R;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nComponentLightRGBV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentLightRGBV3.kt\ncom/govee/base_h71xx/sku_base/adjust/component/view/ComponentLightRGBV3\n+ 2 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n*L\n1#1,211:1\n40#2,4:212\n40#2,4:216\n*S KotlinDebug\n*F\n+ 1 ComponentLightRGBV3.kt\ncom/govee/base_h71xx/sku_base/adjust/component/view/ComponentLightRGBV3\n*L\n76#1:212,4\n98#1:216,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ComponentLightRGBV3 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f78283a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private final View f78284b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private final BaseSkuSharedViewModel<?, ?> f78285c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f78286d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private View f78287e;

    @Nullable
    private ImageView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TextView f78288g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private Group f78289h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private ImageView f78290i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private TextView f78291j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private TextView f78292k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private ImageView f78293l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private View f78294m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private NightLightMergeVM f78295n;

    /* renamed from: o, reason: collision with root package name */
    @Nullable
    private CommonFgDialog f78296o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private String f78297p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f78298q;

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78299a;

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
            f78299a = iArr;
        }
    }

    public ComponentLightRGBV3(@NotNull FragmentActivity activity, @Nullable View view, @Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f78283a = activity;
        this.f78284b = view;
        this.f78285c = baseSkuSharedViewModel;
        this.f78286d = "ComponentLightRGBV3";
        j();
        f();
    }

    @SuppressLint({"SetTextI18n"})
    private final void f() {
        NlCtrShareViewModel nlCtrShareViewModelT;
        MutableLiveData<Boolean> mutableLiveDataT;
        MutableLiveData<LightModeInfo> mutableLiveDataS;
        MutableLiveData<BrightnessOnOff> mutableLiveDataO;
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel = this.f78285c;
        NightLightMergeVM nightLightMergeVMBuildNightLightSubVm$default = baseSkuSharedViewModel != null ? NightLightMergeVM.Companion.buildNightLightSubVm$default(NightLightMergeVM.f77693y, this.f78283a, false, false, baseSkuSharedViewModel, 6, null) : NightLightMergeVM.Companion.produceInstance$default(NightLightMergeVM.f77693y, this.f78283a, false, false, 6, null);
        this.f78295n = nightLightMergeVMBuildNightLightSubVm$default;
        if (nightLightMergeVMBuildNightLightSubVm$default != null && (mutableLiveDataO = nightLightMergeVMBuildNightLightSubVm$default.o()) != null) {
            mutableLiveDataO.observe(this.f78283a, new ComponentLightRGBV3$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentLightRGBV3.g(this.f78336c, (BrightnessOnOff) obj);
                }
            }));
        }
        NightLightMergeVM nightLightMergeVM = this.f78295n;
        if (nightLightMergeVM != null && (mutableLiveDataS = nightLightMergeVM.s()) != null) {
            mutableLiveDataS.observe(this.f78283a, new ComponentLightRGBV3$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentLightRGBV3.h(this.f78337c, (LightModeInfo) obj);
                }
            }));
        }
        NightLightMergeVM nightLightMergeVM2 = this.f78295n;
        if (ExtKt.isTrue(nightLightMergeVM2 != null ? Boolean.valueOf(nightLightMergeVM2.z()) : null)) {
            ScopeConfigKt.lifecycleScopeLaunch$default(this.f78283a, (CoroutineDispatcher) null, new ComponentLightRGBV3$createObserver$3(this, null), 1, (Object) null);
            return;
        }
        NightLightMergeVM nightLightMergeVM3 = this.f78295n;
        if (nightLightMergeVM3 == null || (nlCtrShareViewModelT = nightLightMergeVM3.t()) == null || (mutableLiveDataT = nlCtrShareViewModelT.t()) == null) {
            return;
        }
        mutableLiveDataT.observe(this.f78283a, new ComponentLightRGBV3$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ComponentLightRGBV3.i(this.f78338c, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(ComponentLightRGBV3 componentLightRGBV3, BrightnessOnOff brightnessOnOff) {
        NightLightMergeVM nightLightMergeVM;
        MutableLiveData<LightModeInfo> mutableLiveDataS;
        LightModeInfo value;
        if (LogInfra.openLog()) {
            String str = componentLightRGBV3.f78286d;
            Intrinsics.checkNotNull(brightnessOnOff);
            UtlisKt.logd(str, "mBrightnessOnOffLD:" + KtExKt.toJson(brightnessOnOff));
        }
        if (brightnessOnOff.f() == 1) {
            ImageView imageView = componentLightRGBV3.f;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_btn_switch_on));
            }
            Group group = componentLightRGBV3.f78289h;
            if (group != null) {
                Ext4ViewKt.visibleByBoolean(group, true);
            }
            TextView textView = componentLightRGBV3.f78288g;
            if (textView != null) {
                textView.setText(brightnessOnOff.d() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
            }
            if (!componentLightRGBV3.f78298q && (nightLightMergeVM = componentLightRGBV3.f78295n) != null && (mutableLiveDataS = nightLightMergeVM.s()) != null && (value = mutableLiveDataS.getValue()) != null) {
                componentLightRGBV3.s(value);
            }
            componentLightRGBV3.f78298q = true;
        } else {
            ImageView imageView2 = componentLightRGBV3.f;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_btn_switch_off));
            }
            Group group2 = componentLightRGBV3.f78289h;
            if (group2 != null) {
                Ext4ViewKt.visibleByBoolean(group2, false);
            }
            ImageView imageView3 = componentLightRGBV3.f78290i;
            if (imageView3 != null) {
                Ext4ViewKt.visibleByBoolean(imageView3, false);
            }
            TextView textView2 = componentLightRGBV3.f78291j;
            if (textView2 != null) {
                Ext4ViewKt.visibleByBoolean(textView2, false);
            }
            componentLightRGBV3.f78298q = false;
            CommonFgDialog commonFgDialog = componentLightRGBV3.f78296o;
            if (commonFgDialog != null) {
                commonFgDialog.h();
            }
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(ComponentLightRGBV3 componentLightRGBV3, LightModeInfo lightModeInfo) {
        if (LogInfra.openLog()) {
            String str = componentLightRGBV3.f78286d;
            Intrinsics.checkNotNull(lightModeInfo);
            UtlisKt.logd(str, "mLightModeInfoLD:" + KtExKt.toJson(lightModeInfo));
        }
        if (!componentLightRGBV3.l()) {
            return Unit.f141676a;
        }
        Intrinsics.checkNotNull(lightModeInfo);
        componentLightRGBV3.s(lightModeInfo);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ComponentLightRGBV3 componentLightRGBV3, Boolean bool) {
        CommonFgDialog commonFgDialog;
        if (!bool.booleanValue() && (commonFgDialog = componentLightRGBV3.f78296o) != null) {
            commonFgDialog.h();
        }
        return Unit.f141676a;
    }

    private final boolean l() {
        MutableLiveData<BrightnessOnOff> mutableLiveDataO;
        BrightnessOnOff value;
        NightLightMergeVM nightLightMergeVM = this.f78295n;
        return (nightLightMergeVM == null || (mutableLiveDataO = nightLightMergeVM.o()) == null || (value = mutableLiveDataO.getValue()) == null || value.f() != 1) ? false : true;
    }

    private final void m() {
        ImageView imageView = this.f;
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentLightRGBV3.o(this.f78339c);
                }
            }, 1, null);
        }
        ImageView imageView2 = this.f78293l;
        if (imageView2 != null) {
            Ext4ViewKt.clickDelay$default(imageView2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentLightRGBV3.n(this.f78340c);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(ComponentLightRGBV3 componentLightRGBV3) {
        CommonFgDialog commonFgDialog;
        if (componentLightRGBV3.f78295n != null && (commonFgDialog = componentLightRGBV3.f78296o) != null) {
            commonFgDialog.k(componentLightRGBV3.f78283a, componentLightRGBV3.f78297p);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(ComponentLightRGBV3 componentLightRGBV3) {
        MutableLiveData<BrightnessOnOff> mutableLiveDataO;
        BrightnessOnOff value;
        NightLightMergeVM nightLightMergeVM = componentLightRGBV3.f78295n;
        if (nightLightMergeVM == null || (mutableLiveDataO = nightLightMergeVM.o()) == null || (value = mutableLiveDataO.getValue()) == null || value.f() != 1) {
            ImageView imageView = componentLightRGBV3.f;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_btn_switch_on));
            }
        } else {
            ImageView imageView2 = componentLightRGBV3.f;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_public_btn_switch_off));
            }
        }
        NightLightMergeVM nightLightMergeVM2 = componentLightRGBV3.f78295n;
        if (nightLightMergeVM2 != null) {
            nightLightMergeVM2.m();
        }
        return Unit.f141676a;
    }

    @SuppressLint({"SetTextI18n"})
    private final void s(LightModeInfo lightModeInfo) {
        int i2 = WhenMappings.f78299a[lightModeInfo.k().ordinal()];
        if (i2 == 1) {
            TextView textView = this.f78292k;
            if (textView != null) {
                textView.setText(((Object) ResUtil.getText(R.string.b2light_icon_label_for_color)) + ":");
            }
            TextView textView2 = this.f78292k;
            if (textView2 != null) {
                Ext4ViewKt.visibleByBoolean(textView2, true);
            }
            TextView textView3 = this.f78291j;
            if (textView3 != null) {
                Ext4ViewKt.visibleByBoolean(textView3, false);
            }
            ImageView imageView = this.f78290i;
            if (imageView != null) {
                Ext4ViewKt.visibleByBoolean(imageView, true);
            }
            ModeColor modeColorI = lightModeInfo.i();
            if (modeColorI == null) {
                modeColorI = new ModeColor(0, 0, 3, null);
            }
            UIUtil.setColorPiece(this.f78290i, modeColorI.e());
            return;
        }
        if (i2 == 2) {
            TextView textView4 = this.f78291j;
            if (textView4 != null) {
                Ext4ViewKt.visibleByBoolean(textView4, true);
            }
            ImageView imageView2 = this.f78290i;
            if (imageView2 != null) {
                Ext4ViewKt.visibleByBoolean(imageView2, false);
            }
            TextView textView5 = this.f78292k;
            if (textView5 != null) {
                textView5.setText(((Object) ResUtil.getText(R.string.b2light_icon_label_for_scenes)) + ":");
            }
            TextView textView6 = this.f78292k;
            if (textView6 != null) {
                Ext4ViewKt.visibleByBoolean(textView6, true);
            }
            NightLightMergeVM nightLightMergeVM = this.f78295n;
            if (nightLightMergeVM != null) {
                ModeScene modeSceneJ = lightModeInfo.j();
                Integer numW = nightLightMergeVM.w(modeSceneJ != null ? Integer.valueOf(modeSceneJ.d()) : null);
                if (numW != null) {
                    int iIntValue = numW.intValue();
                    TextView textView7 = this.f78291j;
                    if (textView7 != null) {
                        textView7.setText(ResUtil.getText(iIntValue));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 3) {
            TextView textView8 = this.f78291j;
            if (textView8 != null) {
                Ext4ViewKt.visibleByBoolean(textView8, true);
            }
            ImageView imageView3 = this.f78290i;
            if (imageView3 != null) {
                Ext4ViewKt.visibleByBoolean(imageView3, false);
            }
            TextView textView9 = this.f78292k;
            if (textView9 != null) {
                textView9.setText("");
            }
            TextView textView10 = this.f78291j;
            if (textView10 != null) {
                textView10.setText(ResUtil.getText(R.string.b2light_diy_ac_title));
                return;
            }
            return;
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        TextView textView11 = this.f78291j;
        if (textView11 != null) {
            Ext4ViewKt.visibleByBoolean(textView11, true);
        }
        ImageView imageView4 = this.f78290i;
        if (imageView4 != null) {
            Ext4ViewKt.visibleByBoolean(imageView4, false);
        }
        TextView textView12 = this.f78292k;
        if (textView12 != null) {
            textView12.setText("");
        }
        TextView textView13 = this.f78291j;
        if (textView13 != null) {
            textView13.setText(ResUtil.getText(R.string.app_default_sort));
        }
    }

    public static /* synthetic */ void setClickAble$default(ComponentLightRGBV3 componentLightRGBV3, boolean z2, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        componentLightRGBV3.p(z2, f);
    }

    public final void j() {
        View view = this.f78284b;
        if (view != null) {
            this.f78287e = view.findViewById(com.govee.base_h71xx.R.id.container_light_rgb);
            this.f = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.iv_light_rgb_switch_ext1);
            this.f78288g = (TextView) view.findViewById(com.govee.base_h71xx.R.id.tv_light_rgb_brightness);
            this.f78289h = (Group) view.findViewById(com.govee.base_h71xx.R.id.group_light_onoff);
            this.f78290i = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.ivColor);
            this.f78291j = (TextView) view.findViewById(com.govee.base_h71xx.R.id.tv_light_mode_desc);
            this.f78292k = (TextView) view.findViewById(com.govee.base_h71xx.R.id.tv_light_rgb_color_title);
            this.f78293l = (ImageView) view.findViewById(com.govee.base_h71xx.R.id.iv_light_arrow);
            this.f78294m = view.findViewById(com.govee.base_h71xx.R.id.line_light);
            m();
            this.f78296o = new CommonFgDialog(this.f78283a, this.f78285c);
        }
    }

    @NotNull
    public final FragmentActivity k() {
        return this.f78283a;
    }

    public final void p(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean(this.f78287e, z2, f);
    }

    public final void q(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f78297p = title;
    }

    @Nullable
    public final Unit r(boolean z2) {
        View view = this.f78287e;
        if (view == null) {
            return null;
        }
        Ext4ViewKt.visibleByBoolean(view, z2);
        return Unit.f141676a;
    }

    public /* synthetic */ ComponentLightRGBV3(FragmentActivity fragmentActivity, View view, BaseSkuSharedViewModel baseSkuSharedViewModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, view, (i2 & 4) != 0 ? null : baseSkuSharedViewModel);
    }
}