package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.scenes.IBleCmd;

/* loaded from: classes9.dex */
public final /* synthetic */ class a implements IBleCmd {
    public /* synthetic */ a() {
    }

    @Override // com.govee.base2home.scenes.IBleCmd
    public final byte[] getBleCmd() {
        return BleSwitchBuilderH71xx.k(switchModel);
    }
}