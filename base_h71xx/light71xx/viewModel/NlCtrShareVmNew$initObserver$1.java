package com.govee.base_h71xx.light71xx.viewModel;

import com.govee.skubusiness.chain.UiStatus;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

@DebugMetadata(c = "com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$initObserver$1", f = "NlCtrShareVmNew.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class NlCtrShareVmNew$initObserver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NlCtrShareVmNew this$0;

    @DebugMetadata(c = "com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$initObserver$1$1", f = "NlCtrShareVmNew.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$initObserver$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NlCtrShareVmNew this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NlCtrShareVmNew nlCtrShareVmNew, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = nlCtrShareVmNew;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<Boolean> sharedFlowP = this.this$0.u().I().p();
                final NlCtrShareVmNew nlCtrShareVmNew = this.this$0;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew.initObserver.1.1.1
                    public final Object a(boolean z2, Continuation<? super Unit> continuation) {
                        nlCtrShareVmNew.O0(z2);
                        return Unit.f141676a;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return a(((Boolean) obj2).booleanValue(), continuation);
                    }
                };
                this.label = 1;
                if (sharedFlowP.collect(flowCollector, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    @DebugMetadata(c = "com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$initObserver$1$2", f = "NlCtrShareVmNew.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$initObserver$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NlCtrShareVmNew this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(NlCtrShareVmNew nlCtrShareVmNew, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = nlCtrShareVmNew;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UiStatus> sharedFlowS = this.this$0.u().I().s();
                final NlCtrShareVmNew nlCtrShareVmNew = this.this$0;
                FlowCollector<? super UiStatus> flowCollector = new FlowCollector() { // from class: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew.initObserver.1.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UiStatus uiStatus, Continuation<? super Unit> continuation) {
                        if (uiStatus == UiStatus.CONNECT_SUC) {
                            NlCtrShareVmNew nlCtrShareVmNew2 = nlCtrShareVmNew;
                            nlCtrShareVmNew2.R0(nlCtrShareVmNew2.u().I().q());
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NlCtrShareVmNew$initObserver$1(NlCtrShareVmNew nlCtrShareVmNew, Continuation<? super NlCtrShareVmNew$initObserver$1> continuation) {
        super(2, continuation);
        this.this$0 = nlCtrShareVmNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NlCtrShareVmNew$initObserver$1 nlCtrShareVmNew$initObserver$1 = new NlCtrShareVmNew$initObserver$1(this.this$0, continuation);
        nlCtrShareVmNew$initObserver$1.L$0 = obj;
        return nlCtrShareVmNew$initObserver$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.this$0, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3, null);
        return Unit.f141676a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NlCtrShareVmNew$initObserver$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}