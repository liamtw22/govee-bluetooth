package com.govee.base_h71xx.sku_base.adjust.component.view;

import com.govee.base_h71xx.light71xx.CommonFgDialog;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew;
import com.govee.skubusiness.chain.UiStatus;
import com.govee.skubusiness.repo.BaseSkuRepo;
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
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.adjust.component.view.ComponentLightRGBV3$createObserver$3", f = "ComponentLightRGBV3.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class ComponentLightRGBV3$createObserver$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ComponentLightRGBV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentLightRGBV3$createObserver$3(ComponentLightRGBV3 componentLightRGBV3, Continuation<? super ComponentLightRGBV3$createObserver$3> continuation) {
        super(2, continuation);
        this.this$0 = componentLightRGBV3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComponentLightRGBV3$createObserver$3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NlCtrShareVmNew nlCtrShareVmNewU;
        BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModelU;
        BaseSkuRepo baseSkuRepoI;
        SharedFlow<UiStatus> sharedFlowS;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            NightLightMergeVM nightLightMergeVM = this.this$0.f78295n;
            if (nightLightMergeVM == null || (nlCtrShareVmNewU = nightLightMergeVM.u()) == null || (baseSkuSharedViewModelU = nlCtrShareVmNewU.u()) == null || (baseSkuRepoI = baseSkuSharedViewModelU.I()) == null || (sharedFlowS = baseSkuRepoI.s()) == null) {
                return Unit.f141676a;
            }
            final ComponentLightRGBV3 componentLightRGBV3 = this.this$0;
            FlowCollector<? super UiStatus> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.ComponentLightRGBV3$createObserver$3.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UiStatus uiStatus, Continuation<? super Unit> continuation) {
                    CommonFgDialog commonFgDialog;
                    if (uiStatus != UiStatus.CONNECT_SUC && (commonFgDialog = componentLightRGBV3.f78296o) != null) {
                        commonFgDialog.h();
                    }
                    return Unit.f141676a;
                }
            };
            this.label = 1;
            if (sharedFlowS.collect(flowCollector, this) == coroutine_suspended) {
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
        return ((ComponentLightRGBV3$createObserver$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}