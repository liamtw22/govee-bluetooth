package com.govee.base_h71xx.base.dialog;

import android.view.View;
import com.govee.base_h71xx.network.bean.AtmosphereListResponse;
import com.ihoment.base2app.adapter.BaseListAdapter;

/* loaded from: classes9.dex */
public final /* synthetic */ class q0 implements BaseListAdapter.OnClickItemCallback {
    public /* synthetic */ q0() {
    }

    @Override // com.ihoment.base2app.adapter.BaseListAdapter.OnClickItemCallback
    public final void onClickItem(int i2, Object obj, View view) {
        RhythmChooseDialog.Y(this.f76456c, i2, (AtmosphereListResponse.Data) obj, view);
    }
}