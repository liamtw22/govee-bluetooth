package com.govee.base_h71xx.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class BaseFragment extends Fragment {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f76477c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f76478d;

    @Nullable
    private View f;

    public BaseFragment() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f76477c = simpleName;
    }

    public abstract int f();

    @Nullable
    public final View g() {
        return this.f;
    }

    @NotNull
    public final String h() {
        return this.f76477c;
    }

    public abstract void i();

    public final void j(@Nullable View view) {
        this.f = view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UtlisKt.logi(this.f76477c, "onAttach", this.f76478d);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        UtlisKt.logi(this.f76477c, "onCreateView", this.f76478d);
        View viewInflate = inflater.inflate(f(), viewGroup, false);
        this.f = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        UtlisKt.logi(this.f76477c, "onStart", this.f76478d);
        i();
    }
}