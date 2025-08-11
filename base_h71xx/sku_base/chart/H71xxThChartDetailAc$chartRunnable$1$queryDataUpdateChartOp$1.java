package com.govee.base_h71xx.sku_base.chart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$chartRunnable$1", f = "H71xxThChartDetailAc.kt", i = {0}, l = {1068}, m = "queryDataUpdateChartOp", n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class H71xxThChartDetailAc$chartRunnable$1$queryDataUpdateChartOp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ H71xxThChartDetailAc$chartRunnable$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H71xxThChartDetailAc$chartRunnable$1$queryDataUpdateChartOp$1(H71xxThChartDetailAc$chartRunnable$1 h71xxThChartDetailAc$chartRunnable$1, Continuation<? super H71xxThChartDetailAc$chartRunnable$1$queryDataUpdateChartOp$1> continuation) {
        super(continuation);
        this.this$0 = h71xxThChartDetailAc$chartRunnable$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(this);
    }
}