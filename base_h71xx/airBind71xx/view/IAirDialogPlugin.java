package com.govee.base_h71xx.airBind71xx.view;

import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public interface IAirDialogPlugin {
    @NotNull
    AirExpandInfo getAirExpandInfo();

    void rmBindDevSp();
}