package com.govee.base_h71xx.airBind71xx.viewModel;

import com.govee.base_h71xx.airBind71xx.model.BindEvent;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.ctlchannel.core.SourceType;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$6", f = "AirBindShareVmV1.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
final class AirBindShareVmV1$initObserver$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AirBindShareVmV1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AirBindShareVmV1$initObserver$6(AirBindShareVmV1 airBindShareVmV1, Continuation<? super AirBindShareVmV1$initObserver$6> continuation) {
        super(2, continuation);
        this.this$0 = airBindShareVmV1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirBindShareVmV1$initObserver$6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<BindEvent> stateFlowI = this.this$0.x().i();
            final AirBindShareVmV1 airBindShareVmV1 = this.this$0;
            FlowCollector<? super BindEvent> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.airBind71xx.viewModel.AirBindShareVmV1$initObserver$6.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BindEvent bindEvent, Continuation<? super Unit> continuation) {
                    if (bindEvent == null) {
                        return Unit.f141676a;
                    }
                    SafeLog.Companion companion = SafeLog.Companion;
                    String strG = airBindShareVmV1.g();
                    Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(strG, "bindStatusFlow collect:  " + KtExKt.toJson(bindEvent));
                    }
                    boolean zB = bindEvent.b();
                    String strA = bindEvent.a();
                    airBindShareVmV1.S().w().postValue(Boxing.boxBoolean(zB));
                    if (zB) {
                        String strG2 = airBindShareVmV1.g();
                        Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.d(strG2, "当前设备仍处于bind状态，校验绑定设备是否有效");
                        }
                        airBindShareVmV1.S().O();
                        if (bindEvent.c() == SourceType.BLE && airBindShareVmV1.S().l()) {
                            ResponseSupportDevice.Device deviceT = airBindShareVmV1.S().t();
                            if (Intrinsics.areEqual(deviceT != null ? deviceT.getBleAddress() : null, strA)) {
                                String strG3 = airBindShareVmV1.g();
                                Intrinsics.checkNotNullExpressionValue(strG3, "<get-TAG>(...)");
                                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                    LogInfra.Log.w(strG3, "ble read-------当前设备已在连接中");
                                }
                                return Unit.f141676a;
                            }
                        }
                        airBindShareVmV1.P(strA);
                    } else {
                        String strG4 = airBindShareVmV1.g();
                        Intrinsics.checkNotNullExpressionValue(strG4, "<get-TAG>(...)");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.e(strG4, "当前设备已解除绑定，刷新状态");
                        }
                        airBindShareVmV1.S().Z();
                    }
                    return Unit.f141676a;
                }
            };
            this.label = 1;
            if (stateFlowI.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((AirBindShareVmV1$initObserver$6) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}