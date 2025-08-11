package com.govee.base_h71xx.base.dialog;

import androidx.viewpager2.widget.ViewPager2;
import com.govee.base2home.custom.CodeBanner;
import com.govee.base2kt.ext.Ext4ViewKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ViewpagerDialog$initView$1$1 extends ViewPager2.OnPageChangeCallback {
    ViewpagerDialog$initView$1$1() {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i2) {
        super.onPageSelected(i2);
        CodeBanner codeBanner = this.f76421a.f76418w;
        CodeBanner codeBanner2 = null;
        if (codeBanner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
            codeBanner = null;
        }
        codeBanner.f(i2);
        CodeBanner codeBanner3 = this.f76421a.f76418w;
        if (codeBanner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
        } else {
            codeBanner2 = codeBanner3;
        }
        Ext4ViewKt.visibleByBoolean(codeBanner2, this.f76421a.f76419x.size() - 1 != i2);
    }
}