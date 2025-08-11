package com.govee.base_h71xx.sku_base.net.bean;

import androidx.annotation.Keep;
import com.ihoment.base2app.network.BaseResponse;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ResponseSupportSku extends BaseResponse {

    @Nullable
    private Data data;

    @Keep
    public static final class Data {

        @Nullable
        private List<String> support;

        @Nullable
        public final List<String> getSupport() {
            return this.support;
        }

        public final void setSupport(@Nullable List<String> list) {
            this.support = list;
        }
    }

    @Nullable
    public final Data getData() {
        return this.data;
    }

    public final void setData(@Nullable Data data) {
        this.data = data;
    }
}