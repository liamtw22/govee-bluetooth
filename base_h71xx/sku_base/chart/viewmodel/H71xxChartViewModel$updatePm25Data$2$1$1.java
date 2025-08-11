package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.db.dao.H71xxModeChartDao;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.mvvm.network.BaseStatusResponse;
import com.ihoment.base2app.infra.SafeLog;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updatePm25Data$2$1$1", f = "H71xxChartViewModel.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nH71xxChartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel$updatePm25Data$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1869#2,2:268\n*S KotlinDebug\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel$updatePm25Data$2$1$1\n*L\n253#1:268,2\n*E\n"})
/* loaded from: classes9.dex */
final class H71xxChartViewModel$updatePm25Data$2$1$1 extends SuspendLambda implements Function3<CoroutineScope, Object, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callBack;
    final /* synthetic */ String $device;
    final /* synthetic */ BaseStatusResponse<Object> $result;
    final /* synthetic */ String $sku;
    final /* synthetic */ List<H71xxModeChartTable> $temHums;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ H71xxChartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    H71xxChartViewModel$updatePm25Data$2$1$1(H71xxChartViewModel h71xxChartViewModel, BaseStatusResponse<Object> baseStatusResponse, List<H71xxModeChartTable> list, Function1<? super Boolean, Unit> function1, String str, String str2, Continuation<? super H71xxChartViewModel$updatePm25Data$2$1$1> continuation) {
        super(3, continuation);
        this.this$0 = h71xxChartViewModel;
        this.$result = baseStatusResponse;
        this.$temHums = list;
        this.$callBack = function1;
        this.$sku = str;
        this.$device = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it2;
        H71xxChartViewModel h71xxChartViewModel;
        String str;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = this.this$0.g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            companion.i(strG, "-------h71xx result: " + this.$result);
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                return Unit.f141676a;
            }
            List<H71xxModeChartTable> list = this.$temHums;
            H71xxChartViewModel h71xxChartViewModel2 = this.this$0;
            String str3 = this.$sku;
            String str4 = this.$device;
            it2 = list.iterator();
            h71xxChartViewModel = h71xxChartViewModel2;
            str = str4;
            str2 = str3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) this.L$3;
            String str5 = (String) this.L$2;
            str2 = (String) this.L$1;
            H71xxChartViewModel h71xxChartViewModel3 = (H71xxChartViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            h71xxChartViewModel = h71xxChartViewModel3;
            str = str5;
        }
        while (it2.hasNext()) {
            H71xxModeChartTable h71xxModeChartTable = (H71xxModeChartTable) it2.next();
            H71xxModeChartDao h71xxModeChartDaoY = h71xxChartViewModel.y();
            long jQ = h71xxModeChartTable.q();
            this.L$0 = h71xxChartViewModel;
            this.L$1 = str2;
            this.L$2 = str;
            this.L$3 = it2;
            this.label = 1;
            if (h71xxModeChartDaoY.updateForm(str2, str, jQ, 4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$callBack.invoke(Boxing.boxBoolean(true));
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(CoroutineScope coroutineScope, Object obj, Continuation<? super Unit> continuation) {
        H71xxChartViewModel$updatePm25Data$2$1$1 h71xxChartViewModel$updatePm25Data$2$1$1 = new H71xxChartViewModel$updatePm25Data$2$1$1(this.this$0, this.$result, this.$temHums, this.$callBack, this.$sku, this.$device, continuation);
        h71xxChartViewModel$updatePm25Data$2$1$1.L$0 = coroutineScope;
        return h71xxChartViewModel$updatePm25Data$2$1$1.invokeSuspend(Unit.f141676a);
    }
}