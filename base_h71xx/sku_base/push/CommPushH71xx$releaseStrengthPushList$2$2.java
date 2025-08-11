package com.govee.base_h71xx.sku_base.push;

import com.govee.push.PushDataLocal;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$2$2", f = "CommPushH71xx.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class CommPushH71xx$releaseStrengthPushList$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PushDataLocal $it;
    int label;
    final /* synthetic */ CommPushH71xx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommPushH71xx$releaseStrengthPushList$2$2(CommPushH71xx commPushH71xx, PushDataLocal pushDataLocal, Continuation<? super CommPushH71xx$releaseStrengthPushList$2$2> continuation) {
        super(2, continuation);
        this.this$0 = commPushH71xx;
        this.$it = pushDataLocal;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommPushH71xx$releaseStrengthPushList$2$2(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CommPushH71xx commPushH71xx = this.this$0;
        String sku = this.$it.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String device = this.$it.device;
        Intrinsics.checkNotNullExpressionValue(device, "device");
        String deviceName = this.$it.f130250c;
        Intrinsics.checkNotNullExpressionValue(deviceName, "deviceName");
        commPushH71xx.d(sku, device, deviceName);
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CommPushH71xx$releaseStrengthPushList$2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}