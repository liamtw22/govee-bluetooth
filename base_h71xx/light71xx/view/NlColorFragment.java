package com.govee.base_h71xx.light71xx.view;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.account.LoginActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.custom.PaletteDialogV1;
import com.govee.base2home.sku.Colors;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ac.club.EventColorStrip;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.base.view.ComponentColorSelectLayout;
import com.govee.base_h71xx.base.view.ComponentMyColorLayout;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightColorBinding;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.home.account.config.AccountConfig;
import com.govee.ui.R;
import com.govee.ui.ac.MyColorEditAc;
import com.govee.ui.dialog.ConfirmDialogV3;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlColorFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightColorBinding> {

    @NotNull
    public static final Companion A = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    private int f77644x;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77643w = "NightLight";

    /* renamed from: y, reason: collision with root package name */
    private int f77645y = 1;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f77646z = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NlColorFragment.f0(this.f77687c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NlColorFragment a() {
            Bundle bundle = new Bundle();
            NlColorFragment nlColorFragment = new NlColorFragment();
            nlColorFragment.setArguments(bundle);
            return nlColorFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(NlColorFragment nlColorFragment, LightModeInfo lightModeInfo) {
        ModeColor modeColorI;
        if (lightModeInfo.k() == LightSubMode.COLOR && (modeColorI = lightModeInfo.i()) != null) {
            nlColorFragment.k0(modeColorI.e());
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(NlColorFragment nlColorFragment, Boolean bool) {
        if (bool.booleanValue()) {
            ComponentMyColorLayout componentMyColorLayout = nlColorFragment.K().f77125p;
            List<Colors> listL = ColorsM.f34423p.l(false);
            Intrinsics.checkNotNullExpressionValue(listL, "getColors(...)");
            componentMyColorLayout.y(listL, nlColorFragment.f77645y);
        }
        return Unit.f141676a;
    }

    private final List<Integer> X() {
        return (List) this.f77646z.getValue();
    }

    private final void a0() {
        ComponentColorSelectLayout.initChooseColor$default(K().f77123d, 0, 1, null);
        K().f77125p.setSelectColor(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(final NlColorFragment nlColorFragment, ConstraintLayout it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        PaletteDialogV1.RealtimeColorListener realtimeColorListenerZ = nlColorFragment.Z();
        if (realtimeColorListenerZ != null) {
            PaletteDialogV1.createDialog(nlColorFragment.getContext(), 0, new PaletteDialogV1.ColorChooseListener() { // from class: com.govee.base_h71xx.light71xx.view.u
                @Override // com.govee.base2home.custom.PaletteDialogV1.ColorChooseListener
                public final void chooseColor(int i2) {
                    NlColorFragment.c0(this.f77688a, i2);
                }
            }, realtimeColorListenerZ).setEventKey(nlColorFragment.L()).show();
        } else {
            PaletteDialogV1.createDialog(nlColorFragment.getContext(), 0, new PaletteDialogV1.ColorChooseListener() { // from class: com.govee.base_h71xx.light71xx.view.v
                @Override // com.govee.base2home.custom.PaletteDialogV1.ColorChooseListener
                public final void chooseColor(int i2) {
                    NlColorFragment.d0(this.f77689a, i2);
                }
            }).setEventKey(nlColorFragment.L()).show();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(NlColorFragment nlColorFragment, int i2) {
        nlColorFragment.g0(4, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(NlColorFragment nlColorFragment, int i2) {
        nlColorFragment.g0(4, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(NlColorFragment nlColorFragment, int i2, int i3) {
        nlColorFragment.g0(6, i3);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List f0(NlColorFragment nlColorFragment) {
        ModelProvider modelProviderY = ((NightLightMergeVM) nlColorFragment.t()).y();
        Intrinsics.checkNotNull(modelProviderY);
        return modelProviderY.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g0(int i2, int i3) {
        this.f77644x = i3;
        NightLightMergeVM.changeLightRgb$default((NightLightMergeVM) t(), i2, i3, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void h0(List<Integer> list, Colors colors) {
        if (!AccountConfig.read().isHadToken()) {
            ConfirmDialogV3.showConfirmDialog(getActivity(), ResUtil.getString(R.string.login_first_label), ResUtil.getString(R.string.cancel), ResUtil.getString(R.string.to_login_now), new ConfirmDialogV3.DoneListener() { // from class: com.govee.base_h71xx.light71xx.view.NlColorFragment$saveColors$1
                @Override // com.govee.ui.dialog.ConfirmDialogV3.DoneListener
                public void doCancel() {
                }

                @Override // com.govee.ui.dialog.ConfirmDialogV3.DoneListener
                public void doDone() {
                    LoginActivity.jump2LoginAc(this.f77649a.getActivity(), "", false);
                }
            });
            return;
        }
        List<Integer> list2 = list;
        if ((list2 == null || list2.isEmpty()) && colors == null) {
            return;
        }
        String strX = ((NightLightMergeVM) t()).x();
        if (strX != null) {
            AnalyticsRecorder.getInstance().f("use_count", ParamKey.T0, ParamFixedValue.saveMyColor(strX, "color"));
        }
        ColorsM.f34423p.v(getActivity(), list, colors);
    }

    static /* synthetic */ void i0(NlColorFragment nlColorFragment, List list, Colors colors, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            colors = null;
        }
        nlColorFragment.h0(list, colors);
    }

    private final void k0(int i2) {
        this.f77644x = i2;
        K().f77123d.q(i2);
        K().f77125p.setSelectColor(i2);
        K().f77125p.setSelectColor(i2);
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    protected boolean J() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77643w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77643w = str;
    }

    public final int Y() {
        return this.f77644x;
    }

    @Nullable
    protected final PaletteDialogV1.RealtimeColorListener Z() {
        return null;
    }

    public final void j0(int i2) {
        this.f77644x = i2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PaletteDialogV1.hideDialog(L());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void p() {
        super.p();
        MutableLiveData<LightModeInfo> mutableLiveDataS = ((NightLightMergeVM) t()).s();
        if (mutableLiveDataS != null) {
            mutableLiveDataS.observe(this, new NlColorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NlColorFragment.V(this.f77683c, (LightModeInfo) obj);
                }
            }));
        }
        MutableLiveData<Boolean> mutableLiveDataV = ((NightLightMergeVM) t()).v();
        if (mutableLiveDataV != null) {
            mutableLiveDataV.observe(this, new NlColorFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NlColorFragment.W(this.f77684c, (Boolean) obj);
                }
            }));
        }
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        ComponentColorSelectLayout.setModeDatas$default(K().f77123d, X(), 0, 2, null);
        Ext4ViewKt.clickWithTrigger$default(K().f77122c, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.view.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NlColorFragment.b0(this.f77685c, (ConstraintLayout) obj);
            }
        }, 1, null);
        ComponentMyColorLayout componentMyColorLayout = K().f77125p;
        List<Colors> listL = ColorsM.f34423p.l(true);
        Intrinsics.checkNotNullExpressionValue(listL, "getColors(...)");
        componentMyColorLayout.y(listL, this.f77645y);
        K().f77125p.setColorShow(AccountConfig.read().isHadToken());
        K().f77125p.setOnClickListener(new ComponentMyColorLayout.OnClickListener() { // from class: com.govee.base_h71xx.light71xx.view.NlColorFragment$initView$2
            @Override // com.govee.base_h71xx.base.view.ComponentMyColorLayout.OnClickListener
            public void onClickColor(Colors color) {
                Intrinsics.checkNotNullParameter(color, "color");
                if (color.viewType == 0) {
                    this.f77647a.g0(6, color.colorSet[0]);
                } else {
                    EventColorStrip.sendEventColorStrip(color);
                }
                AnalyticsRecorder.getInstance().f("use_count", ParamKey.U0, ParamFixedValue.w2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.govee.base_h71xx.base.view.ComponentMyColorLayout.OnClickListener
            public void onClickDetail() {
                String strX;
                FragmentActivity activity = this.f77647a.getActivity();
                if (activity == null || activity.isFinishing() || activity.isDestroyed() || (strX = ((NightLightMergeVM) this.f77647a.t()).x()) == null) {
                    return;
                }
                MyColorEditAc.jump2MyColorEditAc(activity, strX, false);
            }

            @Override // com.govee.base_h71xx.base.view.ComponentMyColorLayout.OnClickListener
            public void onClickSave() {
                NlColorFragment nlColorFragment = this.f77647a;
                NlColorFragment.i0(nlColorFragment, CollectionsKt.listOf(Integer.valueOf(nlColorFragment.Y())), null, 2, null);
            }
        });
        K().f77123d.setOnColorChangeCallback(new Function2() { // from class: com.govee.base_h71xx.light71xx.view.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlColorFragment.e0(this.f77686c, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        a0();
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return com.govee.base_h71xx.R.layout.h71xx_fragment_nightlight_color;
    }
}