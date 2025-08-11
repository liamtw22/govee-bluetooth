package com.govee.base_h71xx.base.dialog;

import com.govee.base_h71xx.base.dialog.FilterExpiredDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final /* synthetic */ class v implements Function1 {

    /* renamed from: d */
    public final /* synthetic */ BaseDialog f76468d;

    public /* synthetic */ v(BaseDialog baseDialog) {
        baseDialog = baseDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return FilterExpiredDialog.Builder.W(this.f76467c, baseDialog, (List) obj);
    }
}