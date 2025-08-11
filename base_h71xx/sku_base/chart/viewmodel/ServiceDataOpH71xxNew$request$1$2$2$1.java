package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.ExceptionHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$2$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$request$1$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Throwable $e;
    final /* synthetic */ Function1<AppException, Unit> $error;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ServiceDataOpH71xxNew$request$1$2$2$1(Function1<? super AppException, Unit> function1, Throwable th, Continuation<? super ServiceDataOpH71xxNew$request$1$2$2$1> continuation) {
        super(2, continuation);
        this.$error = function1;
        this.$e = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceDataOpH71xxNew$request$1$2$2$1(this.$error, this.$e, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<AppException, Unit> function1 = this.$error;
        if (function1 != null) {
            function1.invoke(ExceptionHandle.f120411a.a(this.$e));
        }
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xxNew$request$1$2$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}