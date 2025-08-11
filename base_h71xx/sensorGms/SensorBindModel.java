package com.govee.base_h71xx.sensorGms;

import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.Constant4L5;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportSku;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.govee.mvvm.ext.BaseViewModelExtKt;
import com.govee.mvvm.network.AppException;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nSensorBindModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SensorBindModel.kt\ncom/govee/base_h71xx/sensorGms/SensorBindModel\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,72:1\n32#2,4:73\n32#2,4:77\n*S KotlinDebug\n*F\n+ 1 SensorBindModel.kt\ncom/govee/base_h71xx/sensorGms/SensorBindModel\n*L\n35#1:73,4\n50#1:77,4\n*E\n"})
/* loaded from: classes9.dex */
public final class SensorBindModel extends BaseViewModel {

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final List<String> f77826v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f77827w = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sensorGms.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SensorBindModel.G();
        }
    });

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final String[] f77828x = {Constant4L5.R};

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(SensorBindModel sensorBindModel, ResponseSupportDevice.Data res) {
        Intrinsics.checkNotNullParameter(res, "res");
        sensorBindModel.y().postValue(res.getSupport());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(SensorBindModel sensorBindModel, AppException err) {
        Intrinsics.checkNotNullParameter(err, "err");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = sensorBindModel.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "getSupportDevices() err = " + err);
        }
        sensorBindModel.y().postValue(null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(SensorBindModel sensorBindModel, ResponseSupportSku.Data res) {
        Intrinsics.checkNotNullParameter(res, "res");
        sensorBindModel.f77826v.clear();
        List<String> support = res.getSupport();
        if (support != null) {
            sensorBindModel.f77826v.addAll(support);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(SensorBindModel sensorBindModel, AppException err) {
        Intrinsics.checkNotNullParameter(err, "err");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = sensorBindModel.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(strG, "getSupportSkus() err = " + err);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData G() {
        return new MutableLiveData();
    }

    public final void C(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        BaseViewModelExtKt.request$default(this, new SensorBindModel$getSupportSkus$1(sku, device, null), null, new Function1() { // from class: com.govee.base_h71xx.sensorGms.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorBindModel.D(this.f77857c, (ResponseSupportSku.Data) obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.sensorGms.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorBindModel.E(this.f77858c, (AppException) obj);
            }
        }, false, null, null, null, null, 498, null);
    }

    @NotNull
    public final String F() {
        StringBuilder sb = new StringBuilder();
        if (this.f77826v.isEmpty()) {
            for (String str : this.f77828x) {
                sb.append(str);
                sb.append(",");
            }
        } else {
            Iterator<String> it2 = this.f77826v.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next());
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() <= 1) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public final MutableLiveData<List<ResponseSupportDevice.Device>> y() {
        return (MutableLiveData) this.f77827w.getValue();
    }

    public final void z(@NotNull String sku, @NotNull String device) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        BaseViewModelExtKt.request$default(this, new SensorBindModel$getSupportDevices$1(sku, device, null), null, new Function1() { // from class: com.govee.base_h71xx.sensorGms.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorBindModel.A(this.f77839c, (ResponseSupportDevice.Data) obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.sensorGms.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SensorBindModel.B(this.f77856c, (AppException) obj);
            }
        }, false, null, null, null, null, 498, null);
    }
}