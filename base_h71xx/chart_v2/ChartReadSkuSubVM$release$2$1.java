package com.govee.base_h71xx.chart_v2;

import com.govee.ctlchannel.resp.ApiResponse;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.govee.base_h71xx.chart_v2.ChartReadSkuSubVM$release$2$1", f = "ChartReadSkuSubVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ChartReadSkuSubVM$release$2$1 extends SuspendLambda implements Function2<ApiResponse<Object>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChartReadSkuSubVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChartReadSkuSubVM$release$2$1(ChartReadSkuSubVM chartReadSkuSubVM, Continuation<? super ChartReadSkuSubVM$release$2$1> continuation) {
        super(2, continuation);
        this.this$0 = chartReadSkuSubVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChartReadSkuSubVM$release$2$1 chartReadSkuSubVM$release$2$1 = new ChartReadSkuSubVM$release$2$1(this.this$0, continuation);
        chartReadSkuSubVM$release$2$1.L$0 = obj;
        return chartReadSkuSubVM$release$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ApiResponse<Object> apiResponse, Continuation<? super Unit> continuation) {
        return ((ChartReadSkuSubVM$release$2$1) create(apiResponse, continuation)).invokeSuspend(Unit.f141676a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ApiResponse apiResponse = (ApiResponse) this.L$0;
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = this.this$0.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        companion.i(strG, "发送停止拉取图表指令结果：" + apiResponse);
        return Unit.f141676a;
    }
}