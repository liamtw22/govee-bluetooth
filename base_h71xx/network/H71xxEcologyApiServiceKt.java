package com.govee.base_h71xx.network;

import com.govee.base_h71xx.network.H71xxEcologyApiServiceKt;
import com.ihoment.base2app.networkV2.NetWork;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxEcologyApiServiceKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Lazy f77731a = LazyKt.lazy(new Function0() { // from class: e0.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H71xxEcologyApiServiceKt.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxEcologyApiService b() {
        return (H71xxEcologyApiService) NetWork.INSTANCE.getService(H71xxEcologyApiService.class);
    }

    @NotNull
    public static final H71xxEcologyApiService getH71xxEcologyApiService() {
        return (H71xxEcologyApiService) f77731a.getValue();
    }
}