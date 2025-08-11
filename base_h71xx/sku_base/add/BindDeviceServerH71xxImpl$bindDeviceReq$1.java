package com.govee.base_h71xx.sku_base.add;

import com.govee.base2home.device.net.DeviceBindRequest;
import com.govee.bind.bean.DeviceBindResp;
import com.govee.bind.behavior.IBindNet;
import com.govee.bind.behavior.IBindNetKt;
import com.govee.mvvm.network.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.add.BindDeviceServerH71xxImpl$bindDeviceReq$1", f = "BindDeviceServerH71xxImpl.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class BindDeviceServerH71xxImpl$bindDeviceReq$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<DeviceBindResp>>, Object> {
    final /* synthetic */ DeviceBindRequest $request;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BindDeviceServerH71xxImpl$bindDeviceReq$1(DeviceBindRequest deviceBindRequest, Continuation<? super BindDeviceServerH71xxImpl$bindDeviceReq$1> continuation) {
        super(1, continuation);
        this.$request = deviceBindRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BindDeviceServerH71xxImpl$bindDeviceReq$1(this.$request, continuation);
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
        IBindNet safeBindService = IBindNetKt.getSafeBindService();
        DeviceBindRequest deviceBindRequest = this.$request;
        this.label = 1;
        Object objBindDevice = safeBindService.bindDevice(deviceBindRequest, this);
        return objBindDevice == coroutine_suspended ? coroutine_suspended : objBindDevice;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResponse<DeviceBindResp>> continuation) {
        return ((BindDeviceServerH71xxImpl$bindDeviceReq$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}