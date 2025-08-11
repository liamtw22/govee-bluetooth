package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.ctlchannel.core.ConnectStatus;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$3", f = "AirBindShareVmV1.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
final class AirBindShareVmV1$initObserver$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AirBindShareVmV1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirBindShareVmV1$initObserver$3(AirBindShareVmV1 airBindShareVmV1, Continuation<? super AirBindShareVmV1$initObserver$3> continuation) {
        super(2, continuation);
        this.this$0 = airBindShareVmV1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirBindShareVmV1$initObserver$3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<ConnectStatus> stateFlowTakeStatusFlow = this.this$0.u().F().requireBleProxy().takeStatusFlow();
            final AirBindShareVmV1 airBindShareVmV1 = this.this$0;
            FlowCollector<? super ConnectStatus> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(ConnectStatus connectStatus, Continuation<? super Unit> continuation) {
                    if (connectStatus == ConnectStatus.CONNECT_SUC || !airBindShareVmV1.u().hasIotConnected()) {
                        airBindShareVmV1.O();
                    } else {
                        airBindShareVmV1.e0();
                    }
                    return Unit.f141676a;
                }
            };
            this.label = 1;
            if (stateFlowTakeStatusFlow.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((AirBindShareVmV1$initObserver$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}