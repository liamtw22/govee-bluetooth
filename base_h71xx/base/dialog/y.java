package com.govee.base_h71xx.base.dialog;

import com.govee.base_h71xx.base.dialog.FilterExpiringDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class y implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ BaseDialog f76474d;

    public /* synthetic */ y(BaseDialog baseDialog) {
        baseDialog = baseDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return FilterExpiringDialog.Builder.V(this.f76473c, baseDialog, (List) obj);
    }
}