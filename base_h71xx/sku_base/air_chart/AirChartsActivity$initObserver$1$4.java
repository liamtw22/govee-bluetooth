package com.govee.base_h71xx.sku_base.air_chart;

import com.govee.base2newth.db.TemHum;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.air_chart.AirChartsActivity$initObserver$1$4", f = "AirChartsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AirChartsActivity$initObserver$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TemHum> $temHums;
    int label;
    final /* synthetic */ AirChartsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AirChartsActivity$initObserver$1$4(AirChartsActivity airChartsActivity, List<? extends TemHum> list, Continuation<? super AirChartsActivity$initObserver$1$4> continuation) {
        super(2, continuation);
        this.this$0 = airChartsActivity;
        this.$temHums = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(AirChartsActivity airChartsActivity) {
        airChartsActivity.U2();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AirChartsActivity$initObserver$1$4(this.this$0, this.$temHums, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.R3(this.$temHums);
        this.this$0.Q3(this.$temHums);
        this.this$0.P3(this.$temHums);
        final AirChartsActivity airChartsActivity = this.this$0;
        airChartsActivity.runOnUiThread(new Runnable() { // from class: com.govee.base_h71xx.sku_base.air_chart.y
            @Override // java.lang.Runnable
            public final void run() {
                AirChartsActivity$initObserver$1$4.g(airChartsActivity);
            }
        });
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AirChartsActivity$initObserver$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}