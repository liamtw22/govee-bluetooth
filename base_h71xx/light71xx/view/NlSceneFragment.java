package com.govee.base_h71xx.light71xx.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightSceneBinding;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNlSceneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlSceneFragment.kt\ncom/govee/base_h71xx/light71xx/view/NlSceneFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n1878#2,3:116\n*S KotlinDebug\n*F\n+ 1 NlSceneFragment.kt\ncom/govee/base_h71xx/light71xx/view/NlSceneFragment\n*L\n92#1:116,3\n*E\n"})
/* loaded from: classes9.dex */
public final class NlSceneFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightSceneBinding> {

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public static final Companion f77661z = new Companion(null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77662w = "NightLight";

    /* renamed from: x, reason: collision with root package name */
    private int f77663x = -1;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f77664y = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.a0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NlSceneFragment.V(this.f77668c);
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NlSceneFragment a() {
            return new NlSceneFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(SceneItem sceneItem) {
        ((NightLightMergeVM) t()).n(sceneItem);
    }

    private final int R(List<SceneItem> list, int i2) {
        int i3 = 0;
        for (Object obj : list) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((SceneItem) obj).g() == i2) {
                return i3;
            }
            i3 = i5;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(NlSceneFragment nlSceneFragment, LightModeInfo lightModeInfo) {
        ModeScene modeSceneJ;
        if (lightModeInfo.k() == LightSubMode.SCENE && (modeSceneJ = lightModeInfo.j()) != null) {
            nlSceneFragment.X(modeSceneJ.d());
        }
        return Unit.f141676a;
    }

    private final NlSceneFragment$mAdapter$2$1 T() {
        return (NlSceneFragment$mAdapter$2$1) this.f77664y.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NlSceneFragment$mAdapter$2$1 V(NlSceneFragment nlSceneFragment) {
        return new NlSceneFragment$mAdapter$2$1(nlSceneFragment, R.layout.h71xx_item_scene_item);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void X(int i2) {
        this.f77663x = R(T().getData(), i2);
        T().notifyDataSetChanged();
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    protected boolean J() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77662w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77662w = str;
    }

    public final int U() {
        return this.f77663x;
    }

    public final void W(int i2) {
        this.f77663x = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void p() {
        super.p();
        MutableLiveData<LightModeInfo> mutableLiveDataS = ((NightLightMergeVM) t()).s();
        if (mutableLiveDataS != null) {
            mutableLiveDataS.observe(this, new NlSceneFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.view.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NlSceneFragment.S(this.f77670c, (LightModeInfo) obj);
                }
            }));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void v() {
        List<SceneItem> listF;
        super.v();
        ModelProvider modelProviderY = ((NightLightMergeVM) t()).y();
        if (modelProviderY != null) {
            String strX = ((NightLightMergeVM) t()).x();
            if (strX == null) {
                strX = "";
            }
            listF = modelProviderY.F(strX);
        } else {
            listF = null;
        }
        T().setNewInstance(listF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        Log.d(L(), "NlSceneFragment: mViewModel:" + ((NightLightMergeVM) t()).hashCode());
        K().f77151c.setLayoutManager(new GridLayoutManager(getContext(), 4, 1, false));
        K().f77151c.setAdapter(T());
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return R.layout.h71xx_fragment_nightlight_scene;
    }
}