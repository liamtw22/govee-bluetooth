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

@DebugMetadata(c = "com.govee.base_h71xx.recommend.SceneRecommendViewModel$loadScenes$1", f = "SceneRecommendViewModel.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SceneRecommendViewModel$loadScenes$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends AutoSceneRecommend>>>, Object> {
    final /* synthetic */ String $device;
    final /* synthetic */ String $sku;
    int label;
    final /* synthetic */ SceneRecommendViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SceneRecommendViewModel$loadScenes$1(SceneRecommendViewModel sceneRecommendViewModel, String str, String str2, Continuation<? super SceneRecommendViewModel$loadScenes$1> continuation) {
        super(1, continuation);
        this.this$0 = sceneRecommendViewModel;
        this.$sku = str;
        this.$device = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SceneRecommendViewModel$loadScenes$1(this.this$0, this.$sku, this.$device, continuation);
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
        String str2 = this.$device;
        this.label = 1;
        Object objJ = sceneRecommendRepositoryU.j(str, str2, this);
        return objJ == coroutine_suspended ? coroutine_suspended : objJ;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super BaseResponse<List<AutoSceneRecommend>>> continuation) {
        return ((SceneRecommendViewModel$loadScenes$1) create(continuation)).invokeSuspend(Unit.f141676a);
    }
}