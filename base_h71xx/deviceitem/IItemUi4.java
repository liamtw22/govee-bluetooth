package com.govee.base_h71xx.deviceitem;

import com.govee.kt.ui.device.IItem;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public interface IItemUi4 extends IItem {
    boolean checkBleVis(boolean z2);

    boolean checkHintResId(int i2);

    boolean checkHintStateResId(int i2);

    boolean checkSwitchOn(boolean z2);

    boolean checkWifiStatus(int i2);

    boolean checkWorkStatusBgResId(int i2);

    boolean checkWorkStatusFlagDrawableResId(int i2);

    boolean checkWorkStatusStr(@Nullable String str);

    boolean checkWorkStatusTextColor(int i2);
}