package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base_h71xx.network.ChartApiService;
import com.govee.base_h71xx.network.ChartApiServiceKt;
import com.govee.base_h71xx.network.ChartTaskReq;
import com.govee.base_h71xx.network.ChartTaskResp;
import com.govee.mvvm.network.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$loadChartData$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$loadChartData$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<ChartTaskResp>>, Object> {
    final /* synthetic */ ChartTaskReq $info;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xxNew$loadChartData$1(ChartTaskReq chartTaskReq, Continuation<? super ServiceDataOpH71xxNew$loadChartData$1> continuation) {
        super(1, continuation);
        this.$info = chartTaskReq;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ServiceDataOpH71xxNew$loadChartData$1(this.$info, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ChartApiService chartApiService = ChartApiServiceKt.getChartApiService();
        ChartTaskReq chartTaskReq = this.$info;
        this.label = 1;
        Object objGenerateChartDownloadTask = chartApiService.generateChartDownloadTask(chartTaskReq, this);
        return objGenerateChartDownloadTask == coroutine_suspended ? coroutine_suspended : objGenerateChartDownloadTask;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResponse<ChartTaskResp>> continuation) {
        return ((ServiceDataOpH71xxNew$loadChartData$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}