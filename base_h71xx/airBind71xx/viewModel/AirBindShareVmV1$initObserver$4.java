package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginImpl;
import com.govee.base_h71xx.sku_base.ble.heart.HeartPluginRouter;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$4", f = "AirBindShareVmV1.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
final class AirBindShareVmV1$initObserver$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AirBindShareVmV1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirBindShareVmV1$initObserver$4(AirBindShareVmV1 airBindShareVmV1, Continuation<? super AirBindShareVmV1$initObserver$4> continuation) {
        super(2, continuation);
        this.this$0 = airBindShareVmV1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirBindShareVmV1$initObserver$4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<byte[]> sharedFlowM = this.this$0.u().I().m();
            final AirBindShareVmV1 airBindShareVmV1 = this.this$0;
            FlowCollector<? super byte[]> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$4.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(byte[] bArr, Continuation<? super Unit> continuation) {
                    HeartPluginRouter heartPluginRouter = HeartPluginRouter.f78639a;
                    IAirBindConfig iAirBindConfig = airBindShareVmV1.P;
                    if (iAirBindConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                        iAirBindConfig = null;
                    }
                    int goodsType = iAirBindConfig.getGoodsType();
                    IAirBindConfig iAirBindConfig2 = airBindShareVmV1.P;
                    if (iAirBindConfig2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                        iAirBindConfig2 = null;
                    }
                    HeartPluginImpl heartPluginImplA = heartPluginRouter.a(goodsType, iAirBindConfig2.getProtocol());
                    if (heartPluginImplA != null && bArr != null) {
                        if (bArr.length == 0) {
                            bArr = null;
                        }
                        if (bArr != null) {
                            heartPluginImplA.parseModels(bArr);
                        }
                    }
                    return Unit.f141676a;
                }
            };
            this.label = 1;
            if (sharedFlowM.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AirBindShareVmV1$initObserver$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}