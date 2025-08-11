package com.govee.base_h71xx.sensorGms;

import com.govee.base_h71xx.network.H71xxApiService;
import com.govee.base_h71xx.network.H71xxApiServiceKt;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.mvvm.network.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.sensorGms.SensorBindModel$getSupportDevices$1", f = "SensorBindModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SensorBindModel$getSupportDevices$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<ResponseSupportDevice.Data>>, Object> {
    final /* synthetic */ String $device;
    final /* synthetic */ String $sku;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SensorBindModel$getSupportDevices$1(String str, String str2, Continuation<? super SensorBindModel$getSupportDevices$1> continuation) {
        super(1, continuation);
        this.$sku = str;
        this.$device = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SensorBindModel$getSupportDevices$1(this.$sku, this.$device, continuation);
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
        H71xxApiService h71xxApiService = H71xxApiServiceKt.getH71xxApiService();
        String str = this.$sku;
        String str2 = this.$device;
        this.label = 1;
        Object supportDevices = h71xxApiService.getSupportDevices(str, str2, this);
        return supportDevices == coroutine_suspended ? coroutine_suspended : supportDevices;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResponse<ResponseSupportDevice.Data>> continuation) {
        return ((SensorBindModel$getSupportDevices$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}