package com.govee.base_h71xx.sku_base.chart;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$loadDataFromService$1", f = "H71xxThChartDetailAc.kt", i = {}, l = {1017, 1021}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nH71xxThChartDetailAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$loadDataFromService$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1326:1\n18#2,4:1327\n*S KotlinDebug\n*F\n+ 1 H71xxThChartDetailAc.kt\ncom/govee/base_h71xx/sku_base/chart/H71xxThChartDetailAc$loadDataFromService$1\n*L\n1023#1:1327,4\n*E\n"})
/* loaded from: classes9.dex */
final class H71xxThChartDetailAc$loadDataFromService$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ H71xxThChartDetailAc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H71xxThChartDetailAc$loadDataFromService$1(H71xxThChartDetailAc h71xxThChartDetailAc, Continuation<? super H71xxThChartDetailAc$loadDataFromService$1> continuation) {
        super(2, continuation);
        this.this$0 = h71xxThChartDetailAc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxThChartDetailAc$loadDataFromService$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L21
            if (r1 != r4) goto L19
            java.lang.Object r0 = r8.L$0
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r0 = (com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9b
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.L$0
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r1 = (com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4f
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r1 = r8.this$0
            com.govee.db.dao.AccountDatabase$Companion r9 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r6 = com.govee.home.account.config.AccountConfig.read()
            int r6 = r6.getAccountId()
            com.govee.db.dao.AccountDatabase r9 = r9.c(r6)
            com.govee.db.dao.H71xxModeChartDao r9 = r9.l()
            long r6 = java.lang.System.currentTimeMillis()
            r8.L$0 = r1
            r8.label = r5
            java.lang.Object r9 = r9.queryValidDataLength(r6, r8)
            if (r9 != r0) goto L4f
            goto L98
        L4f:
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L58
            long r5 = r9.longValue()
            goto L59
        L58:
            r5 = r2
        L59:
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$setLastValidDataLength$p(r1, r5)
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r9 = r8.this$0
            com.govee.db.dao.AccountDatabase$Companion r1 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r5 = com.govee.home.account.config.AccountConfig.read()
            int r5 = r5.getAccountId()
            com.govee.db.dao.AccountDatabase r1 = r1.c(r5)
            com.govee.db.dao.H71xxModeChartDao r1 = r1.l()
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r5 = r8.this$0
            java.lang.String r5 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getSku$p(r5)
            r6 = 0
            if (r5 != 0) goto L7f
            java.lang.String r5 = "sku"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r5 = r6
        L7f:
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r7 = r8.this$0
            java.lang.String r7 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getDevice$p(r7)
            if (r7 != 0) goto L8d
            java.lang.String r7 = "device"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            goto L8e
        L8d:
            r6 = r7
        L8e:
            r8.L$0 = r9
            r8.label = r4
            java.lang.Object r1 = r1.queryLastValidTime(r5, r6, r8)
            if (r1 != r0) goto L99
        L98:
            return r0
        L99:
            r0 = r9
            r9 = r1
        L9b:
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto La3
            long r2 = r9.longValue()
        La3:
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$setLastDataTime$p(r0, r2)
            com.ihoment.base2app.infra.SafeLog$Companion r9 = com.ihoment.base2app.infra.SafeLog.Companion
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r9 = r8.this$0
            java.lang.String r9 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.m7325access$getTAG$p$s266835909(r9)
            java.lang.String r0 = "access$getTAG$p$s-266835909(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r0 = r8.this$0
            boolean r1 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r1 != 0) goto Lbf
            boolean r1 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r1 == 0) goto Lf0
        Lbf:
            long r1 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getLastValidDataLength$p(r0)
            com.govee.base2home.util.TimeFormatM r3 = com.govee.base2home.util.TimeFormatM.getInstance()
            long r4 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getLastDataTime$p(r0)
            java.lang.String r0 = r3.E(r4)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "lastValidDataLength = "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = " ; lastDataTime = "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = " "
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.ihoment.base2app.infra.LogInfra.Log.d(r9, r0)
        Lf0:
            kotlin.Unit r9 = kotlin.Unit.f141676a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$loadDataFromService$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxThChartDetailAc$loadDataFromService$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}