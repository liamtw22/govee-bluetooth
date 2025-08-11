package com.govee.base_h71xx.network;

import com.govee.base2home.UrlConstants;
import com.govee.base_h71xx.network.bean.AtmosphereListResponse;
import com.govee.base_h71xx.network.bean.RequestAtmosphereList;
import com.govee.mvvm.network.BaseStatusResponse;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes9.dex */
public interface H71xxEcologyApiService {
    @POST(UrlConstants.F0)
    @Nullable
    Object getAtmosphereList(@Body @NotNull RequestAtmosphereList requestAtmosphereList, @NotNull Continuation<? super BaseStatusResponse<List<AtmosphereListResponse.Data>>> continuation);
}