package com.govee.base_h71xx.light71xx.view;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2light.view.MusicColorListView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDiyBinding;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNlDiyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlDiyFragment.kt\ncom/govee/base_h71xx/light71xx/view/NlDiyFragment\n+ 2 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,120:1\n40#2,4:121\n40#2,4:129\n32#3,4:125\n*S KotlinDebug\n*F\n+ 1 NlDiyFragment.kt\ncom/govee/base_h71xx/light71xx/view/NlDiyFragment\n*L\n114#1:121,4\n96#1:129,4\n93#1:125,4\n*E\n"})
/* loaded from: classes9.dex */
public final class NlDiyFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightDiyBinding> {

    @NotNull
    public static final Companion B = new Companion(null);
    private boolean A;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77655w = "NightLight";

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private List<Integer> f77656x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    private int f77657y;

    /* renamed from: z, reason: collision with root package name */
    private int f77658z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NlDiyFragment a() {
            return new NlDiyFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit S(NlDiyFragment nlDiyFragment, ModeDiy modeDiy) {
        if (modeDiy == null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strL = nlDiyFragment.L();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(strL, "mViewModel.getDiyDatasLD() observe()  ModeDiy is null ");
            }
            return Unit.f141676a;
        }
        if (LogInfra.openLog()) {
            UtlisKt.logd("NightLight", "mDiyDatasLD:" + KtExKt.toJson(modeDiy));
        }
        nlDiyFragment.A = true;
        nlDiyFragment.f77657y = modeDiy.g();
        nlDiyFragment.f77658z = modeDiy.e();
        DiyModeView diyModeView = nlDiyFragment.K().f77142d;
        ModelProvider.Companion companion2 = ModelProvider.f77618j;
        diyModeView.g(companion2.d(((NightLightMergeVM) nlDiyFragment.t()).x()), companion2.b(((NightLightMergeVM) nlDiyFragment.t()).x()), nlDiyFragment.f77657y, nlDiyFragment.f77658z);
        ComponentSeekbarLayout.updateProgress$default(nlDiyFragment.K().f77143g, modeDiy.i(), false, 2, null);
        nlDiyFragment.V(modeDiy.f());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(NlDiyFragment nlDiyFragment, int i2) {
        nlDiyFragment.R();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(NlDiyFragment nlDiyFragment, int i2, int i3) {
        nlDiyFragment.f77657y = i2;
        nlDiyFragment.f77658z = i3;
        nlDiyFragment.R();
        return Unit.f141676a;
    }

    private final void V(List<Integer> list) {
        this.f77656x = list;
        if (LogInfra.openLog()) {
            UtlisKt.logd("NightLight", "mDiyDatasLD:" + KtExKt.toJson(this.f77656x));
        }
        K().f.K(1, 8, this.f77656x, false);
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    protected boolean J() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77655w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77655w = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        ArrayList arrayList = new ArrayList();
        if (this.f77656x.isEmpty()) {
            List<Integer> list = this.f77656x;
            List<Integer> colors = K().f.getColors();
            if (colors == null) {
                colors = new ArrayList<>();
            }
            list.addAll(colors);
        } else {
            arrayList.addAll(this.f77656x);
        }
        int seekdestValue = K().f77143g.getSeekdestValue();
        K().f.F();
        K().f.setBackground(null);
        ((NightLightMergeVM) t()).i(this.f77657y, this.f77658z, seekdestValue, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void p() {
        MutableLiveData<ModeDiy> mutableLiveDataP = ((NightLightMergeVM) t()).p();
        if (mutableLiveDataP != null) {
            mutableLiveDataP.observe(this, new NlDiyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NlDiyFragment.S(this.f77690c, (ModeDiy) obj);
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        ComponentSeekbarLayout.updateProgress$default(K().f77143g, 0, false, 2, null);
        K().f77143g.setOnSeekDestValueCallback(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NlDiyFragment.T(this.f77691c, ((Integer) obj).intValue());
            }
        });
        K().f77142d.setChangeModeListener(new Function2() { // from class: com.govee.base_h71xx.light71xx.view.z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlDiyFragment.U(this.f77692c, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        K().f.setEditColorItemRes(R.layout.h71xx_item_light_diy);
        K().f.setAddItemRes(R.layout.h71xx_item_diy_add);
        K().f.setApplyItemRes(R.layout.h71xx_item_diy_apply);
        K().f.setShowApplyMode(!((NightLightMergeVM) t()).r());
        K().f.setListener(new MusicColorListView.ApplyListener() { // from class: com.govee.base_h71xx.light71xx.view.NlDiyFragment$initView$3
            @Override // com.govee.base2light.view.MusicColorListView.ApplyListener
            public void apply() {
                this.f77659a.R();
            }

            @Override // com.govee.base2light.view.MusicColorListView.ApplyListener
            public void colorChanged() {
                UtlisKt.logd("NightLight", "colorChanged:" + this.f77659a.f77656x.size());
                this.f77659a.f77656x.clear();
                List list = this.f77659a.f77656x;
                List<Integer> colors = this.f77659a.K().f.getColors();
                if (colors == null) {
                    colors = new ArrayList<>();
                }
                list.addAll(colors);
                this.f77659a.K().f.setBackground(ResUtil.getDrawable(com.govee.ui.R.drawable.component_bg_style_28));
            }
        });
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return R.layout.h71xx_fragment_nightlight_diy;
    }
}