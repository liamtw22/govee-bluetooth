package com.govee.base_h71xx.sku_base.adjust.notify_event;

import androidx.annotation.Keep;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

@Keep
/* loaded from: classes9.dex */
public final class UpdateConnectUIEvent {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private UpdateConnectState state;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull UpdateConnectState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            EventBus.getDefault().n(new UpdateConnectUIEvent(state));
        }

        private Companion() {
        }
    }

    public UpdateConnectUIEvent(@NotNull UpdateConnectState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    @JvmStatic
    public static final void toNotify(@NotNull UpdateConnectState updateConnectState) {
        Companion.a(updateConnectState);
    }

    @NotNull
    public final UpdateConnectState getState() {
        return this.state;
    }

    public final void setState(@NotNull UpdateConnectState updateConnectState) {
        Intrinsics.checkNotNullParameter(updateConnectState, "<set-?>");
        this.state = updateConnectState;
    }
}