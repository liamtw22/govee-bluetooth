package com.govee.base_h71xx.base.dialog;

import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.sku_base.shop.Accessory;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: d */
    public final /* synthetic */ Accessory f76426d;

    public /* synthetic */ b(Accessory accessory) {
        item = accessory;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AccessoriesDialog.AccessoryAdapter.c(this.f76425c, item);
    }
}