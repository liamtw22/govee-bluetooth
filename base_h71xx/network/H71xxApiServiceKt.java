package com.govee.base_h71xx.network;

import com.govee.base_h71xx.network.H71xxApiServiceKt;
import com.ihoment.base2app.networkV2.NetWork;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxApiServiceKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Lazy f77730a = LazyKt.lazy(new Function0() { // from class: e0.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H71xxApiServiceKt.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxApiService b() {
        return (H71xxApiService) NetWork.INSTANCE.getService(H71xxApiService.class);
    }

    @NotNull
    public static final H71xxApiService getH71xxApiService() {
        return (H71xxApiService) f77730a.getValue();
    }
}