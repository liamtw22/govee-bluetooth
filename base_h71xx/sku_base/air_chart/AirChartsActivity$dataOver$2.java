package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.ui.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2", f = "AirChartsActivity.kt", i = {1}, l = {789, 792, 797}, m = "invokeSuspend", n = {"validDataLength"}, s = {"J$0"})
/* loaded from: classes9.dex */
final class AirChartsActivity$dataOver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    int label;
    final /* synthetic */ AirChartsActivity this$0;

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2$1", f = "AirChartsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $dataTime;
        final /* synthetic */ long $validDataLength;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AirChartsActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j2, AirChartsActivity airChartsActivity, long j3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dataTime = j2;
            this.this$0 = airChartsActivity;
            this.$validDataLength = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$dataTime, this.this$0, this.$validDataLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                this.this$0.y1((this.$dataTime > this.this$0.m1 || this.$validDataLength > this.this$0.l1) ? R.string.hint_fresh_done : R.string.temhum_data_sync_suc_no_new);
            }
            return Unit.f141676a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirChartsActivity$dataOver$2(AirChartsActivity airChartsActivity, Continuation<? super AirChartsActivity$dataOver$2> continuation) {
        super(2, continuation);
        this.this$0 = airChartsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirChartsActivity$dataOver$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ba, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r14, r5, r13) == r0) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r5) goto L20
            if (r1 != r4) goto L18
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lbd
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L20:
            long r5 = r13.J$0
            kotlin.ResultKt.throwOnFailure(r14)
            r9 = r5
            goto L82
        L27:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4e
        L2b:
            kotlin.ResultKt.throwOnFailure(r14)
            com.govee.db.dao.AccountDatabase$Companion r14 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r14 = r14.c(r1)
            com.govee.db.dao.H71xxModeChartDao r14 = r14.l()
            long r7 = java.lang.System.currentTimeMillis()
            r13.label = r6
            java.lang.Object r14 = r14.queryValidDataLength(r7, r13)
            if (r14 != r0) goto L4e
            goto Lbc
        L4e:
            java.lang.Long r14 = (java.lang.Long) r14
            if (r14 == 0) goto L57
            long r6 = r14.longValue()
            goto L58
        L57:
            r6 = r2
        L58:
            com.govee.db.dao.AccountDatabase$Companion r14 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r14 = r14.c(r1)
            com.govee.db.dao.H71xxModeChartDao r14 = r14.l()
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r1 = r13.this$0
            java.lang.String r1 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getSku(r1)
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r8 = r13.this$0
            java.lang.String r8 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getDevice(r8)
            r13.J$0 = r6
            r13.label = r5
            java.lang.Object r14 = r14.queryLastValidTime(r1, r8, r13)
            if (r14 != r0) goto L81
            goto Lbc
        L81:
            r9 = r6
        L82:
            java.lang.Long r14 = (java.lang.Long) r14
            if (r14 == 0) goto L8a
            long r2 = r14.longValue()
        L8a:
            r6 = r2
            long r1 = java.lang.System.currentTimeMillis()
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r14 = r13.this$0
            long r11 = com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$getLastToastTime$p(r14)
            long r1 = r1 - r11
            r11 = 4000(0xfa0, double:1.9763E-320)
            int r14 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r14 >= 0) goto L9f
            kotlin.Unit r14 = kotlin.Unit.f141676a
            return r14
        L9f:
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r14 = r13.this$0
            long r1 = java.lang.System.currentTimeMillis()
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity.access$setLastToastTime$p(r14, r1)
            kotlinx.coroutines.MainCoroutineDispatcher r14 = kotlinx.coroutines.Dispatchers.getMain()
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2$1 r5 = new com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2$1
            com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity r8 = r13.this$0
            r11 = 0
            r5.<init>(r6, r8, r9, r11)
            r13.label = r4
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r5, r13)
            if (r14 != r0) goto Lbd
        Lbc:
            return r0
        Lbd:
            kotlin.Unit r14 = kotlin.Unit.f141676a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$dataOver$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AirChartsActivity$dataOver$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}