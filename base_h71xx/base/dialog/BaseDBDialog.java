package com.govee.base_h71xx.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.StyleRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.govee.base2home.R;
import com.govee.base_h71xx.utils.UtlisKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class BaseDBDialog<DB extends ViewDataBinding> extends Dialog {

    /* renamed from: c, reason: collision with root package name */
    public DB f76292c;

    /* renamed from: d, reason: collision with root package name */
    public View f76293d;
    private final String f;

    public /* synthetic */ BaseDBDialog(Context context, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.style.commonDialog : i2);
    }

    private final void a() {
        i(DataBindingUtil.inflate(LayoutInflater.from(getContext()), b(), null, false));
        h(d().getRoot());
        setContentView(c());
    }

    public static /* synthetic */ void initNormalWindow$default(BaseDBDialog baseDBDialog, int i2, float f, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initNormalWindow");
        }
        if ((i3 & 1) != 0) {
            i2 = UtlisKt.toScreenW(335);
        }
        if ((i3 & 2) != 0) {
            f = 0.3f;
        }
        baseDBDialog.f(i2, f);
    }

    public abstract int b();

    @NotNull
    public final View c() {
        View view = this.f76293d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerView");
        return null;
    }

    @NotNull
    public final DB d() {
        DB db = this.f76292c;
        if (db != null) {
            return db;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        return null;
    }

    protected final String e() {
        return this.f;
    }

    public void f(int i2, float f) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = i2;
            attributes.height = -2;
            attributes.gravity = 17;
            attributes.dimAmount = f;
            window.clearFlags(131080);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            setCanceledOnTouchOutside(true);
        }
    }

    public abstract void g();

    public final void h(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f76293d = view;
    }

    public final void i(@NotNull DB db) {
        Intrinsics.checkNotNullParameter(db, "<set-?>");
        this.f76292c = db;
    }

    @Override // android.app.Dialog
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        a();
        g();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        if (isShowing()) {
            return;
        }
        show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDBDialog(@NotNull Context context, @StyleRes int i2) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = getClass().getSimpleName();
    }
}