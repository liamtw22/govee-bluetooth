package com.govee.base_h71xx.sku_base.air_chart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$chartRunnable$1", f = "AirChartsActivity.kt", i = {0}, l = {882}, m = "queryDataUpdateChartOp", n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class AirChartsActivity$chartRunnable$1$queryDataUpdateChartOp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AirChartsActivity$chartRunnable$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirChartsActivity$chartRunnable$1$queryDataUpdateChartOp$1(AirChartsActivity$chartRunnable$1 airChartsActivity$chartRunnable$1, Continuation<? super AirChartsActivity$chartRunnable$1$queryDataUpdateChartOp$1> continuation) {
        super(continuation);
        this.this$0 = airChartsActivity$chartRunnable$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(this);
    }
}