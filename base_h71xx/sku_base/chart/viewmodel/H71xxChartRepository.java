package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.net.RequestUploadData;
import com.govee.base2newth.net.RequestUploadModeInfo;
import com.govee.mvvm.BaseRepository;
import com.govee.mvvm.network.BaseStatusResponse;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class H71xxChartRepository extends BaseRepository {
    @Nullable
    public final Object h(@NotNull RequestUploadData requestUploadData, @NotNull Continuation<? super BaseStatusResponse<String>> continuation) {
        return H71xxChartApiKt.getH71xxChartApi().uploadData(requestUploadData, continuation);
    }

    @Nullable
    public final Object i(@NotNull RequestUploadModeInfo requestUploadModeInfo, @NotNull Continuation<? super BaseStatusResponse<String>> continuation) {
        return H71xxChartApiKt.getH71xxChartApi().uploadModeRecordData(requestUploadModeInfo, continuation);
    }
}