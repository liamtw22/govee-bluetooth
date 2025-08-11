package com.govee.base_h71xx.sku_base.chart.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updatePm25Data$2", f = "H71xxChartViewModel.kt", i = {1}, l = {220, 249, 250}, m = "invokeSuspend", n = {"temHums"}, s = {"L$4"})
/* loaded from: classes9.dex */
final class H71xxChartViewModel$updatePm25Data$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callBack;
    final /* synthetic */ String $device;
    final /* synthetic */ String $sku;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ H71xxChartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    H71xxChartViewModel$updatePm25Data$2(H71xxChartViewModel h71xxChartViewModel, String str, String str2, Function1<? super Boolean, Unit> function1, Continuation<? super H71xxChartViewModel$updatePm25Data$2> continuation) {
        super(2, continuation);
        this.this$0 = h71xxChartViewModel;
        this.$sku = str;
        this.$device = str2;
        this.$callBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxChartViewModel$updatePm25Data$2(this.this$0, this.$sku, this.$device, this.$callBack, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|59|(1:(1:(1:(7:7|8|50|53|(1:55)|56|57)(2:11|12))(5:13|14|15|16|47))(3:17|18|19))(3:20|21|(2:23|49)(1:24))|25|26|58|27|(2:29|30)(5:33|(4:36|(2:38|61)(1:62)|39|34)|60|40|(2:42|43)(3:44|(1:46)(2:16|47)|49))|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0192, code lost:
    
        if (com.govee.mvvm.ext.BaseViewModelExtKt.executeResponse(r21, r19, r27) != r8) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x019c, code lost:
    
        r1 = kotlin.Result.Companion;
        r0 = kotlin.Result.m7396constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ae  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updatePm25Data$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxChartViewModel$updatePm25Data$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}