package com.govee.base_h71xx.sku_base.chart;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$chartRunnable$1$runSafe$1", f = "H71xxThChartDetailAc.kt", i = {}, l = {1051}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class H71xxThChartDetailAc$chartRunnable$1$runSafe$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ H71xxThChartDetailAc$chartRunnable$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H71xxThChartDetailAc$chartRunnable$1$runSafe$1(H71xxThChartDetailAc$chartRunnable$1 h71xxThChartDetailAc$chartRunnable$1, Continuation<? super H71xxThChartDetailAc$chartRunnable$1$runSafe$1> continuation) {
        super(2, continuation);
        this.this$0 = h71xxThChartDetailAc$chartRunnable$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxThChartDetailAc$chartRunnable$1$runSafe$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            H71xxThChartDetailAc$chartRunnable$1 h71xxThChartDetailAc$chartRunnable$1 = this.this$0;
            this.label = 1;
            if (h71xxThChartDetailAc$chartRunnable$1.c(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxThChartDetailAc$chartRunnable$1$runSafe$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}