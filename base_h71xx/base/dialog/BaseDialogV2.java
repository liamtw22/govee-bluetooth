package com.govee.base_h71xx.base.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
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
public abstract class BaseDialogV2<DB extends ViewDataBinding> extends Dialog {

    /* renamed from: c, reason: collision with root package name */
    private final boolean f76315c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f76316d;
    public DB f;

    /* renamed from: g, reason: collision with root package name */
    private final String f76317g;

    public /* synthetic */ BaseDialogV2(Context context, boolean z2, boolean z5, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? false : z5, (i3 & 8) != 0 ? R.style.commonDialog : i2);
    }

    public static /* synthetic */ void initNormalWindow$default(BaseDialogV2 baseDialogV2, int i2, float f, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initNormalWindow");
        }
        if ((i3 & 1) != 0) {
            i2 = UtlisKt.toScreenW(335);
        }
        if ((i3 & 2) != 0) {
            f = 0.3f;
        }
        baseDialogV2.e(i2, f);
    }

    @NotNull
    public final DB a() {
        DB db = this.f;
        if (db != null) {
            return db;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public abstract int b();

    protected final String c() {
        return this.f76317g;
    }

    public int d() {
        return UtlisKt.toScreenW(335);
    }

    public void e(int i2, float f) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = i2;
            attributes.height = -2;
            attributes.gravity = 17;
            attributes.dimAmount = f;
            window.clearFlags(131080);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    public abstract void f();

    public final void g(@NotNull DB db) {
        Intrinsics.checkNotNullParameter(db, "<set-?>");
        this.f = db;
    }

    @Override // android.app.Dialog
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        g(DataBindingUtil.inflate(LayoutInflater.from(getContext()), b(), null, false));
        setContentView(a().getRoot());
        initNormalWindow$default(this, d(), 0.0f, 2, null);
        f();
        setCanceledOnTouchOutside(this.f76316d);
        setCancelable(this.f76315c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialogV2(@NotNull Context context, boolean z2, boolean z5, @StyleRes int i2) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76315c = z2;
        this.f76316d = z5;
        this.f76317g = getClass().getSimpleName();
    }
}