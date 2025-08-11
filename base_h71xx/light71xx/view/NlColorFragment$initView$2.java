package com.govee.base_h71xx.light71xx.view;

import androidx.fragment.app.FragmentActivity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.sku.Colors;
import com.govee.base2light.ac.club.EventColorStrip;
import com.govee.base_h71xx.base.view.ComponentMyColorLayout;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.ui.ac.MyColorEditAc;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class NlColorFragment$initView$2 implements ComponentMyColorLayout.OnClickListener {
    NlColorFragment$initView$2() {
    }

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
}