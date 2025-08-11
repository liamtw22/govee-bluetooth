package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.db.dao.AccountDatabase;
import com.govee.db.dao.H71xxModeChartDao;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.account.config.AccountConfig;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.AbsChartDataComm$doParse$10", f = "AbsChartDataComm.kt", i = {}, l = {405}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AbsChartDataComm$doParse$10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<H71xxModeChartTable> $chartList;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbsChartDataComm$doParse$10(List<H71xxModeChartTable> list, Continuation<? super AbsChartDataComm$doParse$10> continuation) {
        super(2, continuation);
        this.$chartList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsChartDataComm$doParse$10(this.$chartList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            H71xxModeChartDao h71xxModeChartDaoL = AccountDatabase.f86342b.c(AccountConfig.read().getAccountId()).l();
            List<H71xxModeChartTable> list = this.$chartList;
            this.label = 1;
            if (h71xxModeChartDaoL.saveChartDataList(list, this) == coroutine_suspended) {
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
        return ((AbsChartDataComm$doParse$10) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}