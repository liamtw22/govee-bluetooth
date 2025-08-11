package com.govee.base_h71xx.deviceitem;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IModeUi4 {
    boolean bleVis();

    int hintResId();

    int hintStateResId();

    boolean uiChangeResult(@NotNull IItemUi4 iItemUi4);

    int wifiStatus();

    int workStatusBgResId();

    int workStatusFlagDrawableResId();

    @Nullable
    String workStatusStr();

    int workStatusTextColor();
}