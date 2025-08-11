package com.govee.base_h71xx.chart_v2;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM$startReadChartData$2", f = "ChartReadSkuSubVM.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ChartReadSkuSubVM$startReadChartData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChartReadSkuSubVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChartReadSkuSubVM$startReadChartData$2(ChartReadSkuSubVM chartReadSkuSubVM, Continuation<? super ChartReadSkuSubVM$startReadChartData$2> continuation) {
        super(2, continuation);
        this.this$0 = chartReadSkuSubVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChartReadSkuSubVM$startReadChartData$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ChartReadSkuSubVM chartReadSkuSubVM = this.this$0;
            this.label = 1;
            if (chartReadSkuSubVM.X(this) == coroutine_suspended) {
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
        return ((ChartReadSkuSubVM$startReadChartData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}