package com.govee.base_h71xx.base.view;

import android.widget.TextView;
import com.govee.base_h71xx.base.view.ComponentSeekbarLayout;
import com.govee.ui.component.LinearProgressSeekBarV1;
import com.ihoment.base2app.infra.LogInfra;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class ComponentSeekbarLayout$initData$2 implements LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick {
    ComponentSeekbarLayout$initData$2() {
    }

    @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
    public boolean canClick() {
        ComponentSeekbarLayout.CanClickListener canClickListener = this.f76664a.getCanClickListener();
        if (canClickListener != null) {
            return canClickListener.canClick();
        }
        return true;
    }

    @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
    public void onProgressChangeEnd(int i2) {
        int iE = this.f76664a.e(i2);
        LogInfra.Log.d("ComponentSeekbarLayout", "destValue" + iE);
        Function1<Integer, Unit> onSeekDestValueCallback = this.f76664a.getOnSeekDestValueCallback();
        if (onSeekDestValueCallback != null) {
            onSeekDestValueCallback.invoke(Integer.valueOf(iE));
        }
    }

    @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListenerWithCheckCanClick
    public void onProgressUser(int i2) {
        TextView mTvPercent;
        ComponentSeekbarLayout componentSeekbarLayout = this.f76664a;
        String strG = componentSeekbarLayout.g(i2 + componentSeekbarLayout.A);
        if (this.f76664a.getMTvPercent() == null || (mTvPercent = this.f76664a.getMTvPercent()) == null) {
            return;
        }
        mTvPercent.setText(strG);
    }
}