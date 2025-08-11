package com.govee.base_h71xx.light71xx.delegate;

import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes9.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f77517d;
    public final /* synthetic */ ViewPager2 f;

    public /* synthetic */ h(int i2, ViewPager2 viewPager2) {
        i2 = i2;
        viewPager2 = viewPager2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DelegateSceneMode.r0(this.f77516c, i2, viewPager2);
    }
}