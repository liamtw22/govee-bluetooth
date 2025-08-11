package com.govee.base_h71xx.sku_base.chart.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1", f = "H71xxChartViewModel.kt", i = {1, 1}, l = {37, 84, 85}, m = "invokeSuspend", n = {"temHums", "requestUploadData"}, s = {"L$4", "L$5"})
/* loaded from: classes9.dex */
final class H71xxChartViewModel$updateData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callBack;
    final /* synthetic */ String $device;
    final /* synthetic */ String $sku;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ H71xxChartViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    H71xxChartViewModel$updateData$1(H71xxChartViewModel h71xxChartViewModel, String str, String str2, Function1<? super Boolean, Unit> function1, Continuation<? super H71xxChartViewModel$updateData$1> continuation) {
        super(2, continuation);
        this.this$0 = h71xxChartViewModel;
        this.$sku = str;
        this.$device = str2;
        this.$callBack = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new H71xxChartViewModel$updateData$1(this.this$0, this.$sku, this.$device, this.$callBack, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01da, code lost:
    
        if (com.govee.mvvm.ext.BaseViewModelExtKt.executeResponse((com.govee.mvvm.network.BaseStatusResponse) r0, r22, r30) != r8) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((H71xxChartViewModel$updateData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}