package com.govee.base_h71xx.recommend;

import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.base_h71xx.recommend.bean.RecommendFeedBackReq;
import com.govee.mvvm.BaseRepository;
import com.govee.mvvm.network.BaseStatusResponse;
import com.govee.skubusiness.repo.api.SkuDetailApiKt;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SceneRecommendRepository extends BaseRepository {
    public static /* synthetic */ Object applyRecommendFeedBack$default(SceneRecommendRepository sceneRecommendRepository, String str, String str2, int i2, int i3, Continuation continuation, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 1;
        }
        return sceneRecommendRepository.h(str, str2, i2, i3, continuation);
    }

    @Nullable
    public final Object h(@NotNull String str, @NotNull String str2, int i2, int i3, @NotNull Continuation<? super BaseStatusResponse<Object>> continuation) {
        return SkuDetailApiKt.getSkuDetailApi().applyRecommendFeedBack(str, new RecommendFeedBackReq(i2, str2, i3), continuation);
    }

    @Nullable
    public final Object i(@NotNull String str, @NotNull Continuation<? super BaseStatusResponse<List<AutoSceneRecommend>>> continuation) {
        return SkuDetailApiKt.getSkuDetailApi().listAutoSceneRecommends(str, continuation);
    }

    @Nullable
    public final Object j(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super BaseStatusResponse<List<AutoSceneRecommend>>> continuation) {
        return SkuDetailApiKt.getSkuDetailApi().listSceneRecommends(str, str2, continuation);
    }
}