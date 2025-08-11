package com.govee.base_h71xx.wifi;

import com.govee.base2home.ac.AbsBaseActivity;
import com.govee.ctlchannel.ClientUnionMgr;
import com.govee.ctlchannel.ble.BgcMsg;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.govee.base_h71xx.wifi.BaseWifiConfigActivity$createObserver$2", f = "BaseWifiConfigActivity.kt", i = {}, l = {424}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class BaseWifiConfigActivity$createObserver$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseWifiConfigActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseWifiConfigActivity$createObserver$2(BaseWifiConfigActivity baseWifiConfigActivity, Continuation<? super BaseWifiConfigActivity$createObserver$2> continuation) {
        super(2, continuation);
        this.this$0 = baseWifiConfigActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseWifiConfigActivity$createObserver$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ClientUnionMgr clientUnionMgrF;
        Flow flowTakeBleReportFlow$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseSkuSharedViewModel baseSkuSharedViewModel = this.this$0.X;
            if (baseSkuSharedViewModel != null && (clientUnionMgrF = baseSkuSharedViewModel.F()) != null && (flowTakeBleReportFlow$default = ClientUnionMgr.takeBleReportFlow$default(clientUnionMgrF, null, 1, null)) != null) {
                final BaseWifiConfigActivity baseWifiConfigActivity = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$createObserver$2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(BgcMsg bgcMsg, Continuation<? super Unit> continuation) {
                        byte[] bArrC;
                        if (!baseWifiConfigActivity.f3().checkSame(bgcMsg.b(), bgcMsg.a(), bgcMsg.c())) {
                            bgcMsg = null;
                        }
                        if (bgcMsg != null && (bArrC = bgcMsg.c()) != null) {
                            BaseWifiConfigActivity baseWifiConfigActivity2 = baseWifiConfigActivity;
                            boolean z2 = bArrC[2] == 0;
                            SafeLog.Companion companion = SafeLog.Companion;
                            String str = ((AbsBaseActivity) baseWifiConfigActivity2).f26536c;
                            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-388618313(...)");
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.w(str, "wifiNotifyReport，connectSuc:" + z2);
                            }
                            baseWifiConfigActivity2.G3(z2);
                        }
                        return Unit.f141676a;
                    }
                };
                this.label = 1;
                if (flowTakeBleReportFlow$default.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((BaseWifiConfigActivity$createObserver$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}