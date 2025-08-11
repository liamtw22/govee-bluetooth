package com.govee.base_h71xx.light71xx.delegate.configuration;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public interface IDelegateInterceptor {
    @NotNull
    BaseViewDelegate getDelegateView(@NotNull AppCompatActivity appCompatActivity, @NotNull ViewGroup viewGroup, @NotNull BleIotInfo bleIotInfo);
}