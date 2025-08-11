package com.govee.base_h71xx.chart_v2;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM", f = "ChartReadSkuSubVM.kt", i = {0}, l = {100}, m = TtmlNode.f11256o0, n = {"this"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class ChartReadSkuSubVM$start$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChartReadSkuSubVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChartReadSkuSubVM$start$1(ChartReadSkuSubVM chartReadSkuSubVM, Continuation<? super ChartReadSkuSubVM$start$1> continuation) {
        super(continuation);
        this.this$0 = chartReadSkuSubVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.X(this);
    }
}