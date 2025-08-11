package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1$1", f = "ServiceDataOpH71xxNew.kt", i = {0}, l = {221}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$downloadFile$1$job$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ServiceDataOpH71xxNew$downloadFile$1$job$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ServiceDataOpH71xxNew$downloadFile$1$job$1$1$emit$1(ServiceDataOpH71xxNew$downloadFile$1$job$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super ServiceDataOpH71xxNew$downloadFile$1$job$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}