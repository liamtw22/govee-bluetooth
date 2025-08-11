package com.govee.base_h71xx.sku_base.chart.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.govee.mvvm.network.BaseResponse;
import com.govee.mvvm.state.ResultState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [T] */
@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {375, 380}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$request$1$2$1$1<T> extends SuspendLambda implements Function3<CoroutineScope, T, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResponse<T> $it;
    final /* synthetic */ MutableLiveData<ResultState<T>> $resultState;
    final /* synthetic */ CoroutineContext $sucDispatcher;
    final /* synthetic */ Function1<T, Unit> $success;
    final /* synthetic */ Function1<String, Unit> $successMsg;
    /* synthetic */ Object L$0;
    int label;

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<T, Unit> $success;
        final /* synthetic */ T $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super T, Unit> function1, T t2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$success = function1;
            this.$t = t2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$success, this.$t, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$success.invoke(this.$t);
            return Unit.f141676a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ServiceDataOpH71xxNew$request$1$2$1$1(MutableLiveData<ResultState<T>> mutableLiveData, BaseResponse<T> baseResponse, Function1<? super T, Unit> function1, CoroutineContext coroutineContext, Function1<? super String, Unit> function12, Continuation<? super ServiceDataOpH71xxNew$request$1$2$1$1> continuation) {
        super(3, continuation);
        this.$resultState = mutableLiveData;
        this.$it = baseResponse;
        this.$success = function1;
        this.$sucDispatcher = coroutineContext;
        this.$successMsg = function12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj, Continuation<? super Unit> continuation) {
        return invoke2(coroutineScope, (CoroutineScope) obj, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r1, r5, r7) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L57
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            androidx.lifecycle.MutableLiveData<com.govee.mvvm.state.ResultState<T>> r1 = r7.$resultState
            if (r1 == 0) goto L2d
            com.govee.mvvm.network.BaseResponse<T> r5 = r7.$it
            com.govee.mvvm.state.ResultStateKt.paresResult(r1, r5)
        L2d:
            kotlin.jvm.functions.Function1<T, kotlin.Unit> r1 = r7.$success
            if (r1 == 0) goto L41
            kotlin.coroutines.CoroutineContext r5 = r7.$sucDispatcher
            com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$1 r6 = new com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$1
            r6.<init>(r1, r8, r2)
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
            if (r8 != r0) goto L41
            goto L56
        L41:
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r8 = r7.$successMsg
            if (r8 == 0) goto L57
            kotlin.coroutines.CoroutineContext r1 = r7.$sucDispatcher
            com.govee.mvvm.network.BaseResponse<T> r4 = r7.$it
            com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$2$1 r5 = new com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1$2$1
            r5.<init>(r8, r4, r2)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r5, r7)
            if (r8 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r8 = kotlin.Unit.f141676a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, T t2, Continuation<? super Unit> continuation) {
        ServiceDataOpH71xxNew$request$1$2$1$1 serviceDataOpH71xxNew$request$1$2$1$1 = new ServiceDataOpH71xxNew$request$1$2$1$1(this.$resultState, this.$it, this.$success, this.$sucDispatcher, this.$successMsg, continuation);
        serviceDataOpH71xxNew$request$1$2$1$1.L$0 = t2;
        return serviceDataOpH71xxNew$request$1$2$1$1.invokeSuspend(Unit.f141676a);
    }
}