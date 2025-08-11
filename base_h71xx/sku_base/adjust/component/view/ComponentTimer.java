package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.view.View;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentTimer extends AbsComponentContainer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentTimer(@NotNull Context context, @Nullable View view) {
        super(context, view);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public int f() {
        return R.id.container_timer;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public boolean i() {
        return true;
    }
}