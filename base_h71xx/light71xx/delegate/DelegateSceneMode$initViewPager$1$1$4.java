package com.govee.base_h71xx.light71xx.delegate;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.govee.base2light.R;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base2light.pact.newdetail.content.scene.SceneDataVM;
import com.govee.base_h71xx.light71xx.delegate.vm.H71xxSceneDataVM;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DelegateSceneMode$initViewPager$1$1$4 implements OnItemChildClickListener {
    DelegateSceneMode$initViewPager$1$1$4() {
    }

    @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter<?, ?> adapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.tvRetry) {
            H71xxSceneDataVM h71xxSceneDataVMU = this.f77418a.U();
            CategoryV1 categoryV1 = (CategoryV1) CollectionsKt.getOrNull(this.f77418a.U().s0(), i2);
            if (categoryV1 == null) {
                return;
            }
            SceneDataVM.findScenesList$default(h71xxSceneDataVMU, categoryV1, null, null, null, 14, null);
        }
    }
}