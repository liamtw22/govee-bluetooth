package com.govee.base_h71xx.sku_base.wash;

import cn.carbswang.android.numberpickerview.library.NumberPickerView;

/* loaded from: classes9.dex */
public final /* synthetic */ class e implements NumberPickerView.OnValueChangeListener {
    public /* synthetic */ e() {
    }

    @Override // cn.carbswang.android.numberpickerview.library.NumberPickerView.OnValueChangeListener
    public final void a(NumberPickerView numberPickerView, int i2, int i3) {
        H71xxWashRemindTimerSetDialog.m(h71xxDialogWashRemindTimerSetBinding, numberPickerView, i2, i3);
    }
}