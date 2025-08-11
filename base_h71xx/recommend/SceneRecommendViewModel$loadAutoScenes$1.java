package com.govee.base_h71xx.recommend;

import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.mvvm.network.BaseResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.govee.base_h71xx.recommend.SceneRecommendViewModel$loadAutoScenes$1", f = "SceneRecommendViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SceneRecommendViewModel$loadAutoScenes$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends AutoSceneRecommend>>>, Object> {
    final /* synthetic */ String $sku;
    int label;
    final /* synthetic */ SceneRecommendViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SceneRecommendViewModel$loadAutoScenes$1(SceneRecommendViewModel sceneRecommendViewModel, String str, Continuation<? super SceneRecommendViewModel$loadAutoScenes$1> continuation) {
        super(1, continuation);
        this.this$0 = sceneRecommendViewModel;
        this.$sku = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SceneRecommendViewModel$loadAutoScenes$1(this.this$0, this.$sku, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super BaseResponse<List<? extends AutoSceneRecommend>>> continuation) {
        return invoke2((Continuation<? super BaseResponse<List<AutoSceneRecommend>>>) continuation);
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
        this.label = 1;
        Object objI = sceneRecommendRepositoryU.i(str, this);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super BaseResponse<List<AutoSceneRecommend>>> continuation) {
        return ((SceneRecommendViewModel$loadAutoScenes$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}