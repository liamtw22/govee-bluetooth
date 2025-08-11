package com.govee.base_h71xx.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SafeMainHandler extends Handler {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private Function1<? super Message, Unit> f79260a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final WeakReference<Context> f79261b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeMainHandler(@NotNull Context context) {
        super(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(context, "context");
        this.f79261b = new WeakReference<>(context);
    }

    public final void a(@NotNull Function1<? super Message, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f79260a = callback;
    }

    @Override // android.os.Handler
    public void handleMessage(@NotNull Message msg) {
        Function1<? super Message, Unit> function1;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.f79261b.get() == null || (function1 = this.f79260a) == null) {
            return;
        }
        function1.invoke(msg);
    }
}