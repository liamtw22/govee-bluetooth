package com.govee.base_h71xx.base.header;

import android.content.Context;
import com.govee.base_h71xx.base.view.AbsUIV1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public abstract class AbsHeadUI extends AbsUIV1 {

    /* renamed from: e, reason: collision with root package name */
    private boolean f76507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsHeadUI(@NotNull Context context, int i2) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Subscribe
    public void registerEvent(boolean z2) {
        if (z2) {
            if (EventBus.getDefault().l(this)) {
                return;
            }
            EventBus.getDefault().s(this);
        } else if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    public abstract void s();

    public final boolean t() {
        return this.f76507e;
    }

    public void u() {
        this.f76507e = true;
        registerEvent(false);
    }

    public final void v(boolean z2) {
        this.f76507e = z2;
    }

    public abstract void w(@NotNull String str);

    public abstract void x(int i2, int i3, boolean z2);
}