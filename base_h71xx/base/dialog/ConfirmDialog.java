package com.govee.base_h71xx.base.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.ConfirmDialog;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ConfirmDialog extends BaseDialog {

    public interface CancelListener {
        void cancel();
    }

    public interface DoneListener {
        void done();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmDialog(@NotNull Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SourceDebugExtension({"SMAP\nConfirmDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmDialog.kt\ncom/govee/base_h71xx/base/dialog/ConfirmDialog$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public static final class Builder extends BaseDialog.BaseBuilder {

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        private Context f76327l;

        /* renamed from: m, reason: collision with root package name */
        private int f76328m;

        /* renamed from: n, reason: collision with root package name */
        @NotNull
        private CharSequence f76329n;

        /* renamed from: o, reason: collision with root package name */
        @Nullable
        private TextView f76330o;

        /* renamed from: p, reason: collision with root package name */
        @Nullable
        private TextView f76331p;

        /* renamed from: q, reason: collision with root package name */
        @Nullable
        private TextView f76332q;

        /* renamed from: r, reason: collision with root package name */
        private int f76333r;

        /* renamed from: s, reason: collision with root package name */
        private int f76334s;

        /* renamed from: t, reason: collision with root package name */
        private int f76335t;

        /* renamed from: u, reason: collision with root package name */
        @Nullable
        private DoneListener f76336u;

        /* renamed from: v, reason: collision with root package name */
        @Nullable
        private CancelListener f76337v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f76338w;

        /* renamed from: x, reason: collision with root package name */
        private int f76339x;

        /* renamed from: y, reason: collision with root package name */
        private int f76340y;

        public /* synthetic */ Builder(Context context, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? "" : str);
        }

        private final void X(final BaseDialog baseDialog) {
            TextView textView = this.f76330o;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ConfirmDialog.Builder.Y(baseDialog, this, view);
                    }
                });
            }
            TextView textView2 = this.f76331p;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ConfirmDialog.Builder.Z(this.f76465c, baseDialog, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Y(BaseDialog baseDialog, Builder builder, View view) {
            baseDialog.dismiss();
            CancelListener cancelListener = builder.f76337v;
            if (cancelListener != null) {
                cancelListener.cancel();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Z(Builder builder, BaseDialog baseDialog, View view) {
            DoneListener doneListener = builder.f76336u;
            if (doneListener != null) {
                doneListener.done();
            }
            if (builder.f76338w) {
                baseDialog.dismiss();
            }
        }

        @NotNull
        public final CharSequence N() {
            return this.f76329n;
        }

        public final int O() {
            return this.f76328m;
        }

        @NotNull
        public final Builder P(int i2) {
            this.f76333r = i2;
            return this;
        }

        @NotNull
        public final Builder Q(int i2) {
            this.f76334s = i2;
            return this;
        }

        @NotNull
        public final Builder R(@NotNull CancelListener cancelListener) {
            Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
            this.f76337v = cancelListener;
            return this;
        }

        @NotNull
        public final Builder S(int i2) {
            this.f76340y = i2;
            return this;
        }

        public final void T(@NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
            this.f76329n = charSequence;
        }

        public final void U(int i2) {
            this.f76328m = i2;
        }

        @NotNull
        public final Builder V(boolean z2) {
            this.f76338w = z2;
            return this;
        }

        @NotNull
        public final Builder W(@NotNull DoneListener doneListener) {
            Intrinsics.checkNotNullParameter(doneListener, "doneListener");
            this.f76336u = doneListener;
            return this;
        }

        @NotNull
        public final Builder a0(int i2) {
            this.f76339x = i2;
            return this;
        }

        @NotNull
        public final Builder b0(int i2) {
            this.f76335t = i2;
            return this;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void c(@NotNull View rootView, @NotNull BaseDialog dialog) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.f76330o = (TextView) rootView.findViewById(R.id.btn_cancel);
            this.f76331p = (TextView) rootView.findViewById(R.id.btn_done);
            this.f76332q = (TextView) rootView.findViewById(R.id.tvTitle);
            View viewFindViewById = rootView.findViewById(R.id.tvContent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            textView.setMaxLines(this.f76339x);
            textView.setGravity(this.f76340y);
            int i2 = this.f76328m;
            if (-1 != i2) {
                textView.setText(ResUtil.getString(i2));
            } else {
                textView.setText(this.f76329n);
            }
            TextView textView2 = this.f76331p;
            if (textView2 != null) {
                textView2.setText(ResUtil.getString(this.f76334s));
            }
            TextView textView3 = this.f76330o;
            if (textView3 != null) {
                textView3.setText(ResUtil.getString(this.f76333r));
            }
            if (this.f76335t > 0) {
                TextView textView4 = this.f76332q;
                if (textView4 != null) {
                    Ext4ViewKt.visible(textView4);
                }
                TextView textView5 = this.f76332q;
                if (textView5 != null) {
                    textView5.setText(ResUtil.getString(this.f76335t));
                }
            }
            X(dialog);
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        @NotNull
        public Context e() {
            return this.f76327l;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void u(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.f76327l = context;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context, int i2, @NotNull CharSequence contentStr) {
            super(context, 0, 2, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(contentStr, "contentStr");
            this.f76327l = context;
            this.f76328m = i2;
            this.f76329n = contentStr;
            this.f76333r = com.govee.ui.R.string.cancel;
            this.f76334s = com.govee.ui.R.string.confirm;
            this.f76335t = -1;
            this.f76338w = true;
            this.f76339x = 2;
            this.f76340y = 17;
            y(R.layout.h71xx_dialog_confirm);
        }
    }
}