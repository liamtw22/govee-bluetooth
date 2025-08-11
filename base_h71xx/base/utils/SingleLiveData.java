package com.govee.base_h71xx.base.utils;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.govee.base_h71xx.utils.UtlisKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class SingleLiveData<T> extends MutableLiveData<T> {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f76580b = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String f76581c = "SingleLiveData";

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final AtomicBoolean f76582a = new AtomicBoolean(false);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(SingleLiveData singleLiveData, Observer observer, Object obj) {
        if (singleLiveData.f76582a.compareAndSet(true, false)) {
            observer.onChanged(obj);
        }
        return Unit.f141676a;
    }

    @MainThread
    public final void b() {
        setValue(null);
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void observe(@NotNull LifecycleOwner owner, @NotNull final Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (hasActiveObservers()) {
            UtlisKt.logd(f76581c, "Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(owner, new SingleLiveData$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.utils.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SingleLiveData.c(this.f76585c, observer, obj);
            }
        }));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    @MainThread
    public void setValue(@Nullable @SuppressLint({"KotlinNullnessAnnotation"}) @org.jetbrains.annotations.Nullable T t2) {
        this.f76582a.set(true);
        super.setValue(t2);
    }
}