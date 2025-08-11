package com.govee.base_h71xx.recommend.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
/* loaded from: classes9.dex */
public final class RecommendFeedBackReq {

    @NotNull
    private final String reasonText;
    private final int starLevel;
    private final int type;

    public RecommendFeedBackReq(int i2, @NotNull String reasonText, int i3) {
        Intrinsics.checkNotNullParameter(reasonText, "reasonText");
        this.starLevel = i2;
        this.reasonText = reasonText;
        this.type = i3;
    }

    @NotNull
    public final String getReasonText() {
        return this.reasonText;
    }

    public final int getStarLevel() {
        return this.starLevel;
    }

    public final int getType() {
        return this.type;
    }
}