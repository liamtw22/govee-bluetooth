package com.govee.base_h71xx.wifi;

import com.govee.matter.MatterManagerNew;
import com.govee.matter.pair.Dialog4ChangeWifiRemind;
import com.govee.matter.pair.MatterInfo;
import com.govee.skubusiness.chain.HandleGms4Matter;
import com.ihoment.base2app.ext.ExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.wifi.BaseWifiConfigActivity$getMatterWifiSsid$1$2", f = "BaseWifiConfigActivity.kt", i = {}, l = {1133}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class BaseWifiConfigActivity$getMatterWifiSsid$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HandleGms4Matter $matterHandler;
    int label;
    final /* synthetic */ BaseWifiConfigActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BaseWifiConfigActivity$getMatterWifiSsid$1$2(HandleGms4Matter handleGms4Matter, BaseWifiConfigActivity baseWifiConfigActivity, Continuation<? super BaseWifiConfigActivity$getMatterWifiSsid$1$2> continuation) {
        super(2, continuation);
        this.$matterHandler = handleGms4Matter;
        this.this$0 = baseWifiConfigActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseWifiConfigActivity$getMatterWifiSsid$1$2(this.$matterHandler, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MatterManagerNew matterManagerNewA = MatterManagerNew.f120240h.a();
            HandleGms4Matter handleGms4Matter = this.$matterHandler;
            final BaseWifiConfigActivity baseWifiConfigActivity = this.this$0;
            MatterManagerNew.OnMtInfo4WifiChooseListener onMtInfo4WifiChooseListener = new MatterManagerNew.OnMtInfo4WifiChooseListener() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$getMatterWifiSsid$1$2.1
                @Override // com.govee.matter.MatterManagerNew.OnMtInfo4WifiChooseListener
                public void finish() {
                    if (baseWifiConfigActivity.k1 != null) {
                        baseWifiConfigActivity.g4();
                        MatterInfo matterInfo = baseWifiConfigActivity.k1;
                        Intrinsics.checkNotNull(matterInfo);
                        if (matterInfo.hasMatterWifi()) {
                            if (baseWifiConfigActivity.Z2() == null) {
                                BaseWifiConfigActivity baseWifiConfigActivity2 = baseWifiConfigActivity;
                                baseWifiConfigActivity2.N3(Dialog4ChangeWifiRemind.f120333g.a(baseWifiConfigActivity2));
                            }
                            Dialog4ChangeWifiRemind dialog4ChangeWifiRemindZ2 = baseWifiConfigActivity.Z2();
                            Intrinsics.checkNotNull(dialog4ChangeWifiRemindZ2);
                            MatterInfo matterInfo2 = baseWifiConfigActivity.k1;
                            Intrinsics.checkNotNull(matterInfo2);
                            String wifiSsid = matterInfo2.getWifiSsid();
                            final BaseWifiConfigActivity baseWifiConfigActivity3 = baseWifiConfigActivity;
                            dialog4ChangeWifiRemindZ2.T(wifiSsid, new Dialog4ChangeWifiRemind.OnUseMatterWifiListener() { // from class: com.govee.base_h71xx.wifi.BaseWifiConfigActivity$getMatterWifiSsid$1$2$1$finish$1
                                @Override // com.govee.matter.pair.Dialog4ChangeWifiRemind.OnUseMatterWifiListener
                                public void onUseMatterWifi() {
                                    Dialog4ChangeWifiRemind dialog4ChangeWifiRemindZ22;
                                    Dialog4ChangeWifiRemind dialog4ChangeWifiRemindZ23 = baseWifiConfigActivity3.Z2();
                                    if (ExtKt.isTrue(dialog4ChangeWifiRemindZ23 != null ? Boolean.valueOf(dialog4ChangeWifiRemindZ23.isShowing()) : null) && (dialog4ChangeWifiRemindZ22 = baseWifiConfigActivity3.Z2()) != null) {
                                        dialog4ChangeWifiRemindZ22.hide();
                                    }
                                    BaseWifiConfigActivity baseWifiConfigActivity4 = baseWifiConfigActivity3;
                                    MatterInfo matterInfo3 = baseWifiConfigActivity4.k1;
                                    Intrinsics.checkNotNull(matterInfo3);
                                    baseWifiConfigActivity4.M3(matterInfo3.getWifiSsid(), "GoveePassword");
                                }
                            });
                        }
                    }
                }

                @Override // com.govee.matter.MatterManagerNew.OnMtInfo4WifiChooseListener
                public void getBaseInfo(boolean z2, boolean z5, boolean z6) {
                    if (baseWifiConfigActivity.k1 == null) {
                        baseWifiConfigActivity.k1 = new MatterInfo();
                    }
                    MatterInfo matterInfo = baseWifiConfigActivity.k1;
                    Intrinsics.checkNotNull(matterInfo);
                    matterInfo.setSupportMatter(z2);
                    MatterInfo matterInfo2 = baseWifiConfigActivity.k1;
                    Intrinsics.checkNotNull(matterInfo2);
                    matterInfo2.setHasPairNet(z5);
                    MatterInfo matterInfo3 = baseWifiConfigActivity.k1;
                    Intrinsics.checkNotNull(matterInfo3);
                    matterInfo3.setHasAddedEcology(z6);
                }

                @Override // com.govee.matter.MatterManagerNew.OnMtInfo4WifiChooseListener
                public void getWifiSsid(String wifiSsid) {
                    Intrinsics.checkNotNullParameter(wifiSsid, "wifiSsid");
                    if (baseWifiConfigActivity.k1 != null) {
                        MatterInfo matterInfo = baseWifiConfigActivity.k1;
                        Intrinsics.checkNotNull(matterInfo);
                        matterInfo.setWifiSsid(wifiSsid);
                    }
                }
            };
            this.label = 1;
            if (matterManagerNewA.h(handleGms4Matter, onMtInfo4WifiChooseListener, this) == coroutine_suspended) {
                return coroutine_suspended;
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
        return ((BaseWifiConfigActivity$getMatterWifiSsid$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}