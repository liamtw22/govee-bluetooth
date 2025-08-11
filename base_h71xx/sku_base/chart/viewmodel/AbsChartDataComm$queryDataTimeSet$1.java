package com.govee.base_h71xx.sku_base.chart.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm", f = "AbsChartDataComm.kt", i = {0, 0, 0}, l = {123}, m = "queryDataTimeSet", n = {"dataTimeSet", "minutesMax", "lastClearDataTime"}, s = {"L$0", "I$0", "J$0"})
/* loaded from: classes9.dex */
final class AbsChartDataComm$queryDataTimeSet$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsChartDataComm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbsChartDataComm$queryDataTimeSet$1(AbsChartDataComm absChartDataComm, Continuation<? super AbsChartDataComm$queryDataTimeSet$1> continuation) {
        super(continuation);
        this.this$0 = absChartDataComm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S(null, null, 0L, 0, this);
    }
}