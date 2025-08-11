package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base_h71xx.network.ChartApiService;
import com.govee.base_h71xx.network.ChartApiServiceKt;
import com.govee.base_h71xx.network.ChartTaskLinkInfo;
import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.BaseResponse;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$loadChartDownloadLink$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$loadChartDownloadLink$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Integer> $taskIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ServiceDataOpH71xxNew this$0;

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$loadChartDownloadLink$1$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$loadChartDownloadLink$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends ChartTaskLinkInfo>>>, Object> {
        final /* synthetic */ List<Integer> $taskIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<Integer> list, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$taskIds = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$taskIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BaseResponse<List<? extends ChartTaskLinkInfo>>> continuation) {
            return invoke2((Continuation<? super BaseResponse<List<ChartTaskLinkInfo>>>) continuation);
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
            List<Integer> list = this.$taskIds;
            this.label = 1;
            Object chartDataLinks = chartApiService.getChartDataLinks(list, this);
            return chartDataLinks == coroutine_suspended ? coroutine_suspended : chartDataLinks;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super BaseResponse<List<ChartTaskLinkInfo>>> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xxNew$loadChartDownloadLink$1(ServiceDataOpH71xxNew serviceDataOpH71xxNew, List<Integer> list, Continuation<? super ServiceDataOpH71xxNew$loadChartDownloadLink$1> continuation) {
        super(2, continuation);
        this.this$0 = serviceDataOpH71xxNew;
        this.$taskIds = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(ServiceDataOpH71xxNew serviceDataOpH71xxNew, List list) {
        SafeLog.Companion companion = SafeLog.Companion;
        String str = serviceDataOpH71xxNew.f79035e;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        companion.i(str, "chart loadChartDownloadLink() success: " + list);
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ChartTaskLinkInfo chartTaskLinkInfo = (ChartTaskLinkInfo) it2.next();
                int state = chartTaskLinkInfo.getState();
                if (state == 0) {
                    serviceDataOpH71xxNew.f79040k.add(Integer.valueOf(chartTaskLinkInfo.getTaskId()));
                } else if (state == 1) {
                    serviceDataOpH71xxNew.f79040k.remove(Integer.valueOf(chartTaskLinkInfo.getTaskId()));
                    List<String> links = chartTaskLinkInfo.getLinks();
                    if (links != null) {
                        List<String> list2 = links;
                        if (!list2.isEmpty()) {
                            serviceDataOpH71xxNew.f79039j.addAll(list2);
                        }
                    }
                } else if (state == 2 || state == 3) {
                    serviceDataOpH71xxNew.f79040k.remove(Integer.valueOf(chartTaskLinkInfo.getTaskId()));
                }
            }
        }
        if (serviceDataOpH71xxNew.f79040k.isEmpty()) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            String str2 = serviceDataOpH71xxNew.f79035e;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            companion2.i(str2, "taskId全部处理完成，开始下载链接，链接数量：" + serviceDataOpH71xxNew.f79039j.size());
            serviceDataOpH71xxNew.f79044o.removeMessages(2);
            serviceDataOpH71xxNew.f79044o.sendEmptyMessage(2);
        } else {
            SafeLog.Companion companion3 = SafeLog.Companion;
            String str3 = serviceDataOpH71xxNew.f79035e;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$p(...)");
            companion3.i(str3, "taskId还没有处理完成：" + serviceDataOpH71xxNew.f79040k);
            serviceDataOpH71xxNew.f79044o.removeMessages(1);
            serviceDataOpH71xxNew.f79044o.sendEmptyMessageDelayed(1, 15000L);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(ServiceDataOpH71xxNew serviceDataOpH71xxNew, AppException appException) {
        serviceDataOpH71xxNew.o();
        SafeLog.Companion companion = SafeLog.Companion;
        String str = serviceDataOpH71xxNew.f79035e;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        companion.i(str, "chart loadChartDownloadLink() error: " + appException.getErrorMsg());
        return Unit.f141676a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ServiceDataOpH71xxNew$loadChartDownloadLink$1 serviceDataOpH71xxNew$loadChartDownloadLink$1 = new ServiceDataOpH71xxNew$loadChartDownloadLink$1(this.this$0, this.$taskIds, continuation);
        serviceDataOpH71xxNew$loadChartDownloadLink$1.L$0 = obj;
        return serviceDataOpH71xxNew$loadChartDownloadLink$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        ServiceDataOpH71xxNew serviceDataOpH71xxNew = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$taskIds, null);
        final ServiceDataOpH71xxNew serviceDataOpH71xxNew2 = this.this$0;
        Function1 function1 = new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ServiceDataOpH71xxNew$loadChartDownloadLink$1.i(serviceDataOpH71xxNew2, (List) obj2);
            }
        };
        final ServiceDataOpH71xxNew serviceDataOpH71xxNew3 = this.this$0;
        ServiceDataOpH71xxNew.request$default(serviceDataOpH71xxNew, coroutineScope, anonymousClass1, null, function1, new Function1() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ServiceDataOpH71xxNew$loadChartDownloadLink$1.j(serviceDataOpH71xxNew3, (AppException) obj2);
            }
        }, false, null, null, null, null, 498, null);
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xxNew$loadChartDownloadLink$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}