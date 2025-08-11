package com.govee.base_h71xx.sku_base.air_chart;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$loadDataFromService$1", f = "AirChartsActivity.kt", i = {}, l = {836, 840}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAirChartsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$loadDataFromService$1\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1196:1\n18#2,4:1197\n*S KotlinDebug\n*F\n+ 1 AirChartsActivity.kt\ncom/govee/base_h71xx/sku_base/air_chart/AirChartsActivity$loadDataFromService$1\n*L\n842#1:1197,4\n*E\n"})
/* loaded from: classes9.dex */
final class AirChartsActivity$loadDataFromService$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ AirChartsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirChartsActivity$loadDataFromService$1(AirChartsActivity airChartsActivity, Continuation<? super AirChartsActivity$loadDataFromService$1> continuation) {
        super(2, continuation);
        this.this$0 = airChartsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirChartsActivity$loadDataFromService$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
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
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r0 = (com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L89
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.L$0
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r1 = (com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4f
        L29:
            kotlin.ResultKt.throwOnFailure(r9)
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r1 = r8.this$0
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
            goto L86
        L4f:
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L58
            long r5 = r9.longValue()
            goto L59
        L58:
            r5 = r2
        L59:
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$setLastValidDataLength$p(r1, r5)
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r9 = r8.this$0
            com.govee.db.dao.AccountDatabase$Companion r1 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r5 = com.govee.home.account.config.AccountConfig.read()
            int r5 = r5.getAccountId()
            com.govee.db.dao.AccountDatabase r1 = r1.c(r5)
            com.govee.db.dao.H71xxModeChartDao r1 = r1.l()
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r5 = r8.this$0
            java.lang.String r5 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getSku(r5)
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r6 = r8.this$0
            java.lang.String r6 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getDevice(r6)
            r8.L$0 = r9
            r8.label = r4
            java.lang.Object r1 = r1.queryLastValidTime(r5, r6, r8)
            if (r1 != r0) goto L87
        L86:
            return r0
        L87:
            r0 = r9
            r9 = r1
        L89:
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L91
            long r2 = r9.longValue()
        L91:
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$setLastDataTime$p(r0, r2)
            com.ihoment.base2app.infra.SafeLog$Companion r9 = com.ihoment.base2app.infra.SafeLog.Companion
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r9 = r8.this$0
            boolean r0 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r0 != 0) goto La2
            boolean r0 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r0 == 0) goto Ld5
        La2:
            long r0 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getLastValidDataLength$p(r9)
            com.govee.base2home.util.TimeFormatM r2 = com.govee.base2home.util.TimeFormatM.getInstance()
            long r3 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getLastDataTime$p(r9)
            java.lang.String r9 = r2.E(r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "lastValidDataLength = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = " ; lastDataTime = "
            r2.append(r0)
            r2.append(r9)
            java.lang.String r9 = " "
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            java.lang.String r0 = "chart_temp"
            com.ihoment.base2app.infra.LogInfra.Log.d(r0, r9)
        Ld5:
            kotlin.Unit r9 = kotlin.Unit.f141676a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$loadDataFromService$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AirChartsActivity$loadDataFromService$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}