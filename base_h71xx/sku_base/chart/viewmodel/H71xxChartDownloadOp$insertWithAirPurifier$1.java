package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.db.dao.H71xxModeChartDao;
import com.govee.db.table.H71xxModeChartTable;
import com.ihoment.base2app.infra.SafeLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartDownloadOp$insertWithAirPurifier$1", f = "H71xxChartDownloadOp.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class H71xxChartDownloadOp$insertWithAirPurifier$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<H71xxModeChartTable> $list;
    int label;
    final /* synthetic */ H71xxChartDownloadOp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    H71xxChartDownloadOp$insertWithAirPurifier$1(List<H71xxModeChartTable> list, H71xxChartDownloadOp h71xxChartDownloadOp, Continuation<? super H71xxChartDownloadOp$insertWithAirPurifier$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = h71xxChartDownloadOp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxChartDownloadOp$insertWithAirPurifier$1(this.$list, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            SafeLog.Companion.i("DownloadOp", "pm2.5 有效数据 size=" + this.$list.size());
            H71xxModeChartDao h71xxModeChartDaoV = this.this$0.v();
            List<H71xxModeChartTable> list = this.$list;
            this.label = 1;
            if (h71xxModeChartDaoV.saveChartDataList(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxChartDownloadOp$insertWithAirPurifier$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}