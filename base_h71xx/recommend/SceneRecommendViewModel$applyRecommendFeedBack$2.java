package com.govee.base_h71xx.recommend;

import com.govee.mvvm.network.BaseResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.recommend.SceneRecommendViewModel$applyRecommendFeedBack$2", f = "SceneRecommendViewModel.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SceneRecommendViewModel$applyRecommendFeedBack$2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
    final /* synthetic */ String $feedBackDes;
    final /* synthetic */ String $sku;
    final /* synthetic */ int $start;
    final /* synthetic */ int $type;
    int label;
    final /* synthetic */ SceneRecommendViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SceneRecommendViewModel$applyRecommendFeedBack$2(SceneRecommendViewModel sceneRecommendViewModel, String str, String str2, int i2, int i3, Continuation<? super SceneRecommendViewModel$applyRecommendFeedBack$2> continuation) {
        super(1, continuation);
        this.this$0 = sceneRecommendViewModel;
        this.$sku = str;
        this.$feedBackDes = str2;
        this.$start = i2;
        this.$type = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SceneRecommendViewModel$applyRecommendFeedBack$2(this.this$0, this.$sku, this.$feedBackDes, this.$start, this.$type, continuation);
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
        SceneRecommendRepository sceneRecommendRepositoryU = this.this$0.u();
        String str = this.$sku;
        String str2 = this.$feedBackDes;
        int i3 = this.$start;
        int i5 = this.$type;
        this.label = 1;
        Object objH = sceneRecommendRepositoryU.h(str, str2, i3, i5, this);
        return objH == coroutine_suspended ? coroutine_suspended : objH;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
        return ((SceneRecommendViewModel$applyRecommendFeedBack$2) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}