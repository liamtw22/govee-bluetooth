package com.govee.base_h71xx.sku_base.chart.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.BaseResponse;
import com.govee.mvvm.state.ResultState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1", f = "ServiceDataOpH71xxNew.kt", i = {0}, l = {363, 371, 390, 400}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$request$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super BaseResponse<T>>, Object> $block;
    final /* synthetic */ Function1<AppException, Unit> $error;
    final /* synthetic */ CoroutineContext $errorDispatcher;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ String $loadingMessage;
    final /* synthetic */ MutableLiveData<ResultState<T>> $resultState;
    final /* synthetic */ CoroutineContext $sucDispatcher;
    final /* synthetic */ Function1<T, Unit> $success;
    final /* synthetic */ Function1<String, Unit> $successMsg;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ServiceDataOpH71xxNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ServiceDataOpH71xxNew$request$1(boolean z2, MutableLiveData<ResultState<T>> mutableLiveData, String str, Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> function1, Function1<? super T, Unit> function12, CoroutineContext coroutineContext, Function1<? super String, Unit> function13, ServiceDataOpH71xxNew serviceDataOpH71xxNew, CoroutineContext coroutineContext2, Function1<? super AppException, Unit> function14, Continuation<? super ServiceDataOpH71xxNew$request$1> continuation) {
        super(2, continuation);
        this.$isShowDialog = z2;
        this.$resultState = mutableLiveData;
        this.$loadingMessage = str;
        this.$block = function1;
        this.$success = function12;
        this.$sucDispatcher = coroutineContext;
        this.$successMsg = function13;
        this.this$0 = serviceDataOpH71xxNew;
        this.$errorDispatcher = coroutineContext2;
        this.$error = function14;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ServiceDataOpH71xxNew$request$1 serviceDataOpH71xxNew$request$1 = new ServiceDataOpH71xxNew$request$1(this.$isShowDialog, this.$resultState, this.$loadingMessage, this.$block, this.$success, this.$sucDispatcher, this.$successMsg, this.this$0, this.$errorDispatcher, this.$error, continuation);
        serviceDataOpH71xxNew$request$1.L$0 = obj;
        return serviceDataOpH71xxNew$request$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x015e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r0, r19) == r2) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012a A[PHI: r11
  0x012a: PHI (r11v5 java.lang.Object) = (r11v0 java.lang.Object), (r11v3 java.lang.Object), (r11v6 java.lang.Object) binds: [B:34:0x00af, B:54:0x00fd, B:62:0x0129] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0138  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$request$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xxNew$request$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}