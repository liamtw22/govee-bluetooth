package com.govee.base_h71xx.base.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.LayoutRes;
import com.govee.base2home.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public class BaseDialog extends Dialog {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f76303c = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    private static final String f76304d = BaseDialog.class.getSimpleName();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return BaseDialog.f76304d;
        }

        private Companion() {
        }
    }

    public /* synthetic */ BaseDialog(Context context, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? R.style.commonDialog : i2);
    }

    private final Activity a(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDialog(@NotNull Context context, int i2) {
        super(context, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static abstract class BaseBuilder {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private Context f76305a;

        /* renamed from: b, reason: collision with root package name */
        private int f76306b;

        /* renamed from: c, reason: collision with root package name */
        private int f76307c;

        /* renamed from: d, reason: collision with root package name */
        private int f76308d;

        /* renamed from: e, reason: collision with root package name */
        private float f76309e;
        private int f;

        /* renamed from: g, reason: collision with root package name */
        private int f76310g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f76311h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f76312i;

        /* renamed from: j, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76313j;

        /* renamed from: k, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76314k;

        public BaseBuilder(@NotNull Context context, @LayoutRes int i2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.f76305a = context;
            this.f76306b = i2;
            this.f76307c = 17;
            this.f76309e = 0.3f;
            this.f = UtlisKt.toScreenW(335);
            this.f76310g = -2;
            this.f76312i = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean q(DialogInterface dialogInterface, int i2, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return i2 == 4 && event.getRepeatCount() == 0;
        }

        private final void r(Dialog dialog) {
            Window window = dialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = this.f;
                attributes.height = this.f76310g;
                attributes.gravity = this.f76307c;
                attributes.y = this.f76308d;
                attributes.dimAmount = ResUtil.curLightMode() ? this.f76309e : 1 - this.f76309e;
                window.setBackgroundDrawableResource(com.govee.ui.R.color.transparent);
                dialog.setCanceledOnTouchOutside(this.f76311h);
            }
        }

        public static /* synthetic */ BaseBuilder setDialogGravity$default(BaseBuilder baseBuilder, int i2, int i3, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDialogGravity");
            }
            if ((i5 & 2) != 0) {
                i3 = 0;
            }
            return baseBuilder.v(i2, i3);
        }

        public final void A(int i2) {
            this.f = i2;
        }

        @NotNull
        public final BaseBuilder B(float f) {
            this.f76309e = f;
            return this;
        }

        public final void C(float f) {
            this.f76309e = f;
        }

        @NotNull
        public final BaseBuilder D(@NotNull Function0<Unit> okClickListener) {
            Intrinsics.checkNotNullParameter(okClickListener, "okClickListener");
            this.f76314k = okClickListener;
            return this;
        }

        public final void E(@Nullable Function0<Unit> function0) {
            this.f76314k = function0;
        }

        public final void F(int i2) {
            this.f76307c = i2;
        }

        public final void G(int i2) {
            this.f76308d = i2;
        }

        @NotNull
        public final BaseBuilder H(boolean z2) {
            this.f76312i = z2;
            return this;
        }

        public final void I(boolean z2) {
            this.f76312i = z2;
        }

        public final void J(boolean z2) {
            this.f76311h = z2;
        }

        @NotNull
        public final BaseBuilder K(boolean z2) {
            this.f76311h = z2;
            return this;
        }

        @NotNull
        public final BaseDialog b() {
            BaseDialog baseDialog = new BaseDialog(e(), h());
            View viewInflate = LayoutInflater.from(e()).inflate(this.f76306b, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate);
            c(viewInflate, baseDialog);
            if (this.f76312i) {
                p(baseDialog);
            }
            baseDialog.setContentView(viewInflate);
            r(baseDialog);
            return baseDialog;
        }

        public abstract void c(@NotNull View view, @NotNull BaseDialog baseDialog);

        @Nullable
        public final Function0<Unit> d() {
            return this.f76313j;
        }

        @NotNull
        public Context e() {
            return this.f76305a;
        }

        public final int f() {
            return this.f76310g;
        }

        public final int g() {
            return this.f76306b;
        }

        protected int h() {
            return R.style.commonDialog;
        }

        public final int i() {
            return this.f;
        }

        public final float j() {
            return this.f76309e;
        }

        @Nullable
        public final Function0<Unit> k() {
            return this.f76314k;
        }

        public final int l() {
            return this.f76307c;
        }

        public final int m() {
            return this.f76308d;
        }

        public final boolean n() {
            return this.f76312i;
        }

        public final boolean o() {
            return this.f76311h;
        }

        public final void p(@NotNull Dialog dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.govee.base_h71xx.base.dialog.e
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                    return BaseDialog.BaseBuilder.q(dialogInterface, i2, keyEvent);
                }
            });
        }

        @NotNull
        public final BaseBuilder s(@NotNull Function0<Unit> cancelClickListener) {
            Intrinsics.checkNotNullParameter(cancelClickListener, "cancelClickListener");
            this.f76313j = cancelClickListener;
            return this;
        }

        public final void t(@Nullable Function0<Unit> function0) {
            this.f76313j = function0;
        }

        public void u(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.f76305a = context;
        }

        @NotNull
        public final BaseBuilder v(int i2, int i3) {
            this.f76307c = i2;
            this.f76308d = i3;
            return this;
        }

        public final void w(int i2) {
            this.f76310g = i2;
        }

        @NotNull
        public final BaseBuilder x(@LayoutRes int i2) {
            this.f76306b = i2;
            return this;
        }

        public final void y(int i2) {
            this.f76306b = i2;
        }

        @NotNull
        public final BaseBuilder z(int i2) {
            this.f = i2;
            return this;
        }

        public /* synthetic */ BaseBuilder(Context context, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i3 & 2) != 0 ? R.layout.dialog_confirm_dialog_v1 : i2);
        }
    }
}