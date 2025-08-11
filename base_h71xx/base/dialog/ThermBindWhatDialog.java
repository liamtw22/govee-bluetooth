package com.govee.base_h71xx.base.dialog;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.govee.base2home.util.StrUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.ThermBindWhatDialog;
import com.ihoment.base2app.Con4FontSize;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermBindWhatDialog extends BaseDialog {

    public static final class Builder extends BaseDialog.BaseBuilder {

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        private Context f76407l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        private String f76408m;

        /* renamed from: n, reason: collision with root package name */
        @NotNull
        private String f76409n;

        /* renamed from: o, reason: collision with root package name */
        private TextView f76410o;

        /* renamed from: p, reason: collision with root package name */
        private TextView f76411p;

        /* renamed from: q, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76412q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context, @NotNull String allStr, @NotNull String keyStr) {
            super(context, 0, 2, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(allStr, "allStr");
            Intrinsics.checkNotNullParameter(keyStr, "keyStr");
            this.f76407l = context;
            this.f76408m = allStr;
            this.f76409n = keyStr;
            y(R.layout.h71xx_dialog_thermbind_what);
        }

        private final void N(final BaseDialog baseDialog) {
            TextView textView = this.f76410o;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDone");
                textView = null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.t0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ThermBindWhatDialog.Builder.O(this.f76463c, baseDialog, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void O(Builder builder, BaseDialog baseDialog, View view) {
            Function0<Unit> function0 = builder.f76412q;
            if (function0 != null) {
                function0.invoke();
            }
            baseDialog.dismiss();
        }

        @NotNull
        public final Builder M(@NotNull Function0<Unit> doneListener) {
            Intrinsics.checkNotNullParameter(doneListener, "doneListener");
            this.f76412q = doneListener;
            return this;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void c(@NotNull View rootView, @NotNull BaseDialog dialog) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.f76410o = (TextView) rootView.findViewById(R.id.btn_done);
            TextView textView = (TextView) rootView.findViewById(R.id.tv_content);
            this.f76411p = textView;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                textView = null;
            }
            textView.setMovementMethod(ScrollingMovementMethod.getInstance());
            TextView textView3 = this.f76411p;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
            } else {
                textView2 = textView3;
            }
            StrUtil.setDifferColor(textView2, this.f76408m, this.f76409n, ResUtil.getColor(com.govee.ui.R.color.font_style_44_3_textColor), (int) Con4FontSize.Companion.calculateFontSizeSp(com.govee.ui.R.dimen.font_style_44_3_textSize));
            N(dialog);
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        @NotNull
        public Context e() {
            return this.f76407l;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void u(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.f76407l = context;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThermBindWhatDialog(@NotNull Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}