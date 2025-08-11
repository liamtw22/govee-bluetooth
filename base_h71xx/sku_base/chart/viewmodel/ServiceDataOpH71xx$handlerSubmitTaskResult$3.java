package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.db.table.H71xxModeChartTable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx$handlerSubmitTaskResult$3", f = "ServiceDataOpH71xx.kt", i = {}, l = {321, 332}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nServiceDataOpH71xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceDataOpH71xx.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xx$handlerSubmitTaskResult$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,563:1\n1869#2:564\n1870#2:566\n1#3:565\n*S KotlinDebug\n*F\n+ 1 ServiceDataOpH71xx.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/ServiceDataOpH71xx$handlerSubmitTaskResult$3\n*L\n323#1:564\n323#1:566\n*E\n"})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xx$handlerSubmitTaskResult$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<H71xxModeChartTable> $insertList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xx$handlerSubmitTaskResult$3(List<H71xxModeChartTable> list, Continuation<? super ServiceDataOpH71xx$handlerSubmitTaskResult$3> continuation) {
        super(2, continuation);
        this.$insertList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceDataOpH71xx$handlerSubmitTaskResult$3(this.$insertList, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
    
        if (r11.saveChartDataList(r1, r10) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r11)
            goto La5
        L13:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1b:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3d
        L1f:
            kotlin.ResultKt.throwOnFailure(r11)
            com.govee.db.dao.AccountDatabase$Companion r11 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r11 = r11.c(r1)
            com.govee.db.dao.H71xxModeChartDao r11 = r11.l()
            r10.label = r3
            java.lang.Object r11 = r11.getAllData(r10)
            if (r11 != r0) goto L3d
            goto La4
        L3d:
            java.util.List r11 = (java.util.List) r11
            java.util.List<com.govee.db.table.H71xxModeChartTable> r1 = r10.$insertList
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L47:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L88
            java.lang.Object r3 = r1.next()
            com.govee.db.table.H71xxModeChartTable r3 = (com.govee.db.table.H71xxModeChartTable) r3
            r4 = r11
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L5a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L74
            java.lang.Object r5 = r4.next()
            r6 = r5
            com.govee.db.table.H71xxModeChartTable r6 = (com.govee.db.table.H71xxModeChartTable) r6
            long r6 = r6.q()
            long r8 = r3.q()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto L5a
            goto L75
        L74:
            r5 = 0
        L75:
            com.govee.db.table.H71xxModeChartTable r5 = (com.govee.db.table.H71xxModeChartTable) r5
            if (r5 == 0) goto L47
            int r4 = r5.l()
            r3.v(r4)
            int r4 = r5.p()
            r3.z(r4)
            goto L47
        L88:
            com.govee.db.dao.AccountDatabase$Companion r11 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r11 = r11.c(r1)
            com.govee.db.dao.H71xxModeChartDao r11 = r11.l()
            java.util.List<com.govee.db.table.H71xxModeChartTable> r1 = r10.$insertList
            r10.label = r2
            java.lang.Object r11 = r11.saveChartDataList(r1, r10)
            if (r11 != r0) goto La5
        La4:
            return r0
        La5:
            kotlin.Unit r11 = kotlin.Unit.f141676a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xx$handlerSubmitTaskResult$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xx$handlerSubmitTaskResult$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}