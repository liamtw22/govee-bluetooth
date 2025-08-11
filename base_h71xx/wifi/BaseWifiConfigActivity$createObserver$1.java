package com.govee.base_h71xx.wifi;

import com.govee.ctlchannel.ClientUnionMgr;
import com.govee.ctlchannel.core.BleProxy;
import com.govee.ctlchannel.core.ConnectStatus;
import com.govee.ctlchannel.core.IClientProxy;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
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

@DebugMetadata(c = "com.govee.base_h71xx.wifi.BaseWifiConfigActivity$createObserver$1", f = "BaseWifiConfigActivity.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class BaseWifiConfigActivity$createObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseWifiConfigActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseWifiConfigActivity$createObserver$1(BaseWifiConfigActivity baseWifiConfigActivity, Continuation<? super BaseWifiConfigActivity$createObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = baseWifiConfigActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseWifiConfigActivity$createObserver$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClientUnionMgr clientUnionMgrF;
        IClientProxy<BleProxy> iClientProxyK;
        StateFlow<ConnectStatus> stateFlowTakeStatusFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseSkuSharedViewModel baseSkuSharedViewModel = this.this$0.X;
            if (baseSkuSharedViewModel == null || (clientUnionMgrF = baseSkuSharedViewModel.F()) == null || (iClientProxyK = clientUnionMgrF.k()) == null || (stateFlowTakeStatusFlow = iClientProxyK.takeStatusFlow()) == null) {
                return Unit.f141676a;
            }
            final BaseWifiConfigActivity baseWifiConfigActivity = this.this$0;
            FlowCollector<? super ConnectStatus> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$createObserver$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(ConnectStatus connectStatus, Continuation<? super Unit> continuation) {
                    baseWifiConfigActivity.X3(connectStatus == ConnectStatus.CONNECT_SUC);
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
        return ((BaseWifiConfigActivity$createObserver$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}