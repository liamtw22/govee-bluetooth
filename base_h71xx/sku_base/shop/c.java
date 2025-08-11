package com.govee.base_h71xx.sku_base.shop;

import com.govee.ui.component.SettingItemView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ SettingItemView f79123d;

    public /* synthetic */ c(SettingItemView settingItemView) {
        settingItemView2 = settingItemView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return SkuAccessoryService.f(settingItemView, settingItemView2, (List) obj);
    }
}