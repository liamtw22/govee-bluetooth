package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1", f = "ServiceDataOpH71xxNew.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$downloadFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $links;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ServiceDataOpH71xxNew this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xxNew$downloadFile$1(List<String> list, ServiceDataOpH71xxNew serviceDataOpH71xxNew, Continuation<? super ServiceDataOpH71xxNew$downloadFile$1> continuation) {
        super(2, continuation);
        this.$links = list;
        this.this$0 = serviceDataOpH71xxNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ServiceDataOpH71xxNew$downloadFile$1 serviceDataOpH71xxNew$downloadFile$1 = new ServiceDataOpH71xxNew$downloadFile$1(this.$links, this.this$0, continuation);
        serviceDataOpH71xxNew$downloadFile$1.L$0 = obj;
        return serviceDataOpH71xxNew$downloadFile$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            Iterator<String> it2 = this.$links.iterator();
            while (it2.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ServiceDataOpH71xxNew$downloadFile$1$job$1(it2.next(), this.this$0, null), 3, null));
            }
            this.label = 1;
            if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String str = this.this$0.f79035e;
        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
        companion.i(str, "chart downFile: All done!");
        this.this$0.o();
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xxNew$downloadFile$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}