package com.govee.base_h71xx.sku_base.chart.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew", f = "ServiceDataOpH71xxNew.kt", i = {0, 0, 0, 0}, l = {276}, m = "parseFile", n = {"this", "file", "result", "lastMinTime"}, s = {"L$0", "L$1", "L$4", "J$0"})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$parseFile$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ServiceDataOpH71xxNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xxNew$parseFile$1(ServiceDataOpH71xxNew serviceDataOpH71xxNew, Continuation<? super ServiceDataOpH71xxNew$parseFile$1> continuation) {
        super(continuation);
        this.this$0 = serviceDataOpH71xxNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.p(null, this);
    }
}