package com.govee.base_h71xx.sku_base.chart;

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

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2", f = "H71xxThChartDetailAc.kt", i = {1}, l = {926, 929, 931}, m = "invokeSuspend", n = {"validDataLength"}, s = {"J$0"})
/* loaded from: classes9.dex */
final class H71xxThChartDetailAc$dataOver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    int label;
    final /* synthetic */ H71xxThChartDetailAc this$0;

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2$1", f = "H71xxThChartDetailAc.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $dataTime;
        final /* synthetic */ long $validDataLength;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ H71xxThChartDetailAc this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j2, H71xxThChartDetailAc h71xxThChartDetailAc, long j3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dataTime = j2;
            this.this$0 = h71xxThChartDetailAc;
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
                this.this$0.y1((this.$dataTime > this.this$0.o1 || this.$validDataLength > this.this$0.n1) ? R.string.hint_fresh_done : R.string.temhum_data_sync_suc_no_new);
            }
            return Unit.f141676a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H71xxThChartDetailAc$dataOver$2(H71xxThChartDetailAc h71xxThChartDetailAc, Continuation<? super H71xxThChartDetailAc$dataOver$2> continuation) {
        super(2, continuation);
        this.this$0 = h71xxThChartDetailAc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxThChartDetailAc$dataOver$2(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00af, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r5, r12) != r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L28
            if (r1 == r5) goto L20
            if (r1 != r4) goto L18
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lb2
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            long r5 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r13)
            r9 = r5
            goto L94
        L28:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4e
        L2c:
            kotlin.ResultKt.throwOnFailure(r13)
            com.govee.db.dao.AccountDatabase$Companion r13 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r13 = r13.c(r1)
            com.govee.db.dao.H71xxModeChartDao r13 = r13.l()
            long r7 = java.lang.System.currentTimeMillis()
            r12.label = r6
            java.lang.Object r13 = r13.queryValidDataLength(r7, r12)
            if (r13 != r0) goto L4e
            goto Lb1
        L4e:
            java.lang.Long r13 = (java.lang.Long) r13
            if (r13 == 0) goto L57
            long r6 = r13.longValue()
            goto L58
        L57:
            r6 = r2
        L58:
            com.govee.db.dao.AccountDatabase$Companion r13 = com.govee.db.dao.AccountDatabase.f86342b
            com.govee.home.account.config.AccountConfig r1 = com.govee.home.account.config.AccountConfig.read()
            int r1 = r1.getAccountId()
            com.govee.db.dao.AccountDatabase r13 = r13.c(r1)
            com.govee.db.dao.H71xxModeChartDao r13 = r13.l()
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r1 = r12.this$0
            java.lang.String r1 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getSku$p(r1)
            r8 = 0
            if (r1 != 0) goto L79
            java.lang.String r1 = "sku"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r8
        L79:
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r9 = r12.this$0
            java.lang.String r9 = com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc.access$getDevice$p(r9)
            if (r9 != 0) goto L87
            java.lang.String r9 = "device"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r9)
            goto L88
        L87:
            r8 = r9
        L88:
            r12.J$0 = r6
            r12.label = r5
            java.lang.Object r13 = r13.queryLastValidTime(r1, r8, r12)
            if (r13 != r0) goto L93
            goto Lb1
        L93:
            r9 = r6
        L94:
            java.lang.Long r13 = (java.lang.Long) r13
            if (r13 == 0) goto L9c
            long r2 = r13.longValue()
        L9c:
            r6 = r2
            kotlinx.coroutines.MainCoroutineDispatcher r13 = kotlinx.coroutines.Dispatchers.getMain()
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2$1 r5 = new com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2$1
            com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc r8 = r12.this$0
            r11 = 0
            r5.<init>(r6, r8, r9, r11)
            r12.label = r4
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r13, r5, r12)
            if (r13 != r0) goto Lb2
        Lb1:
            return r0
        Lb2:
            kotlin.Unit r13 = kotlin.Unit.f141676a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.H71xxThChartDetailAc$dataOver$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxThChartDetailAc$dataOver$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}