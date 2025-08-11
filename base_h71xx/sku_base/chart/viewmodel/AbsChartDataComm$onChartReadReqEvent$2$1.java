package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.data.DataTimeSet;
import com.govee.base_h71xx.sku_base.chart.event.ChartReadReqEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$onChartReadReqEvent$2$1", f = "AbsChartDataComm.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AbsChartDataComm$onChartReadReqEvent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChartReadReqEvent $this_apply;
    int label;
    final /* synthetic */ AbsChartDataComm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbsChartDataComm$onChartReadReqEvent$2$1(AbsChartDataComm absChartDataComm, ChartReadReqEvent chartReadReqEvent, Continuation<? super AbsChartDataComm$onChartReadReqEvent$2$1> continuation) {
        super(2, continuation);
        this.this$0 = absChartDataComm;
        this.$this_apply = chartReadReqEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsChartDataComm$onChartReadReqEvent$2$1(this.this$0, this.$this_apply, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbsChartDataComm$onChartReadReqEvent$2$1 absChartDataComm$onChartReadReqEvent$2$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AbsChartDataComm absChartDataComm = this.this$0;
            String strG = this.$this_apply.g();
            String strE = this.$this_apply.e();
            long jF = this.$this_apply.f();
            int i3 = this.this$0.P;
            this.label = 1;
            absChartDataComm$onChartReadReqEvent$2$1 = this;
            obj = absChartDataComm.S(strG, strE, jF, i3, absChartDataComm$onChartReadReqEvent$2$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            absChartDataComm$onChartReadReqEvent$2$1 = this;
        }
        absChartDataComm$onChartReadReqEvent$2$1.this$0.startDataOp(absChartDataComm$onChartReadReqEvent$2$1.$this_apply.g(), absChartDataComm$onChartReadReqEvent$2$1.$this_apply.e(), (DataTimeSet) obj);
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AbsChartDataComm$onChartReadReqEvent$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}