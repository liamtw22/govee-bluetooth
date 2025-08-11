package com.govee.base_h71xx.chart_v2;

import com.govee.ctlchannel.ClientUnionMgr;
import com.govee.ctlchannel.ble.BgcMsg;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM$initObserver$1", f = "ChartReadSkuSubVM.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ChartReadSkuSubVM$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChartReadSkuSubVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChartReadSkuSubVM$initObserver$1(ChartReadSkuSubVM chartReadSkuSubVM, Continuation<? super ChartReadSkuSubVM$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = chartReadSkuSubVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChartReadSkuSubVM$initObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowTakeBleReportFlow$default = ClientUnionMgr.takeBleReportFlow$default(this.this$0.v(), null, 1, null);
            if (flowTakeBleReportFlow$default != null) {
                final ChartReadSkuSubVM chartReadSkuSubVM = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM$initObserver$1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BgcMsg bgcMsg, Continuation<? super Unit> continuation) {
                        if (chartReadSkuSubVM.V == null) {
                            return Unit.f141676a;
                        }
                        chartReadSkuSubVM.Q(bgcMsg.c(), bgcMsg.b().toString(), bgcMsg.a().toString());
                        return Unit.f141676a;
                    }
                };
                this.label = 1;
                if (flowTakeBleReportFlow$default.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((ChartReadSkuSubVM$initObserver$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}