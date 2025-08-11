package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.annotation.SuppressLint;
import android.widget.TextView;
import com.govee.base_h71xx.sku_base.adjust.component.bean.LightRgbData;
import com.govee.ui.component.LinearProgressSeekBarV1;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class ComponentLightRGBV2$initListener$2 implements LinearProgressSeekBarV1.ISeekBarListener {
    ComponentLightRGBV2$initListener$2() {
    }

    @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListener
    @SuppressLint({"SetTextI18n"})
    public void onProgressChangeEnd(int i2) {
        LightRgbData lightRgbDataD = this.f78282c.d();
        if (i2 == 0) {
            i2 = 1;
        }
        lightRgbDataD.setBrightness(i2);
        TextView textView = this.f78282c.f;
        if (textView != null) {
            textView.setText(this.f78282c.d().getBrightness() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        }
        Function1 function1 = this.f78282c.f78281j;
        if (function1 != null) {
            function1.invoke(this.f78282c.d());
        }
    }

    @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListener
    public void onProgressUser(int i2) {
        String str;
        TextView textView = this.f78282c.f;
        if (textView != null) {
            if (i2 == 0) {
                str = "1%";
            } else {
                str = i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
            }
            textView.setText(str);
        }
    }
}