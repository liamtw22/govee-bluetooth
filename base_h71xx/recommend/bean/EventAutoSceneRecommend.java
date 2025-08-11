package com.govee.base_h71xx.recommend.bean;

import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class EventAutoSceneRecommend {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f77787b = new Companion(null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final AutoSceneRecommend.PairVal f77788a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull AutoSceneRecommend.PairVal pair) {
            Intrinsics.checkNotNullParameter(pair, "pair");
            EventBus.getDefault().n(new EventAutoSceneRecommend(pair));
        }

        private Companion() {
        }
    }

    public EventAutoSceneRecommend(@NotNull AutoSceneRecommend.PairVal pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.f77788a = pair;
    }

    @NotNull
    public final AutoSceneRecommend.PairVal a() {
        return this.f77788a;
    }
}