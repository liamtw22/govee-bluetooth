package com.govee.base_h71xx.light71xx.view;

import com.govee.base2light.view.MusicColorListView;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class NlDiyFragment$initView$3 implements MusicColorListView.ApplyListener {
    NlDiyFragment$initView$3() {
    }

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
        this.f77659a.K().f.setBackground(ResUtil.getDrawable(R.drawable.component_bg_style_28));
    }
}