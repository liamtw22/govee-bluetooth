package com.govee.base_h71xx.sku_base.shop;

import com.govee.mvvm.network.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.shop.SkuAccessoryMgr$queryAccessories$1", f = "SkuAccessoryMgr.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SkuAccessoryMgr$queryAccessories$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Accessories>>, Object> {
    int label;
    final /* synthetic */ SkuAccessoryMgr this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SkuAccessoryMgr$queryAccessories$1(SkuAccessoryMgr skuAccessoryMgr, Continuation<? super SkuAccessoryMgr$queryAccessories$1> continuation) {
        super(1, continuation);
        this.this$0 = skuAccessoryMgr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SkuAccessoryMgr$queryAccessories$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SkuAccessoryMgr skuAccessoryMgr = this.this$0;
        String strF = skuAccessoryMgr.f();
        this.label = 1;
        Object objC = skuAccessoryMgr.c(strF, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResponse<Accessories>> continuation) {
        return ((SkuAccessoryMgr$queryAccessories$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}