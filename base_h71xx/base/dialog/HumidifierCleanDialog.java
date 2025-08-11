package com.govee.base_h71xx.base.dialog;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base2home.h5.WebActivity;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.HumidifierCleanDialog;
import com.govee.base_h71xx.config.H71xxConstant;
import com.govee.data.SkuCons;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class HumidifierCleanDialog extends BaseDialog {

    public static final class Builder extends BaseDialog.BaseBuilder {

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        private final String f76369l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        private Context f76370m;

        /* renamed from: n, reason: collision with root package name */
        private TextView f76371n;

        /* renamed from: o, reason: collision with root package name */
        private TextView f76372o;

        /* renamed from: p, reason: collision with root package name */
        private TextView f76373p;

        /* renamed from: q, reason: collision with root package name */
        private ImageView f76374q;

        /* renamed from: r, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76375r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull String sku, @NotNull Context context) {
            super(context, 0, 2, null);
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f76369l = sku;
            this.f76370m = context;
            y(R.layout.h71xx_dialog_hum_clean);
        }

        private final void Q(final BaseDialog baseDialog) {
            TextView textView;
            TextView textView2;
            TextView textView3;
            TextView textView4 = this.f76371n;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDone");
                textView = null;
            } else {
                textView = textView4;
            }
            Ext4ViewKt.clickDelay$default(textView, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.b0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HumidifierCleanDialog.Builder.R(this.f76427c, baseDialog);
                }
            }, 1, null);
            TextView textView5 = this.f76372o;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDescalLink");
                textView2 = null;
            } else {
                textView2 = textView5;
            }
            Ext4ViewKt.clickDelay$default(textView2, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.c0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HumidifierCleanDialog.Builder.S(this.f76429c);
                }
            }, 1, null);
            TextView textView6 = this.f76373p;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCleanLink");
                textView3 = null;
            } else {
                textView3 = textView6;
            }
            Ext4ViewKt.clickDelay$default(textView3, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HumidifierCleanDialog.Builder.T(this.f76430c);
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit R(Builder builder, BaseDialog baseDialog) {
            Function0<Unit> function0 = builder.f76375r;
            if (function0 != null) {
                function0.invoke();
            }
            baseDialog.dismiss();
            return Unit.f141676a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit S(Builder builder) {
            WebActivity.jump2WebAc(builder.e(), "", H71xxConstant.f76896a.b(builder.f76369l));
            return Unit.f141676a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit T(Builder builder) {
            WebActivity.jump2WebAc(builder.e(), "", H71xxConstant.f76896a.a(builder.f76369l));
            return Unit.f141676a;
        }

        @NotNull
        public final String O() {
            return this.f76369l;
        }

        @NotNull
        public final Builder P(@NotNull Function0<Unit> doneListener) {
            Intrinsics.checkNotNullParameter(doneListener, "doneListener");
            this.f76375r = doneListener;
            return this;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void c(@NotNull View rootView, @NotNull BaseDialog dialog) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.f76371n = (TextView) rootView.findViewById(R.id.dialog_done);
            this.f76372o = (TextView) rootView.findViewById(R.id.tvDescalLink);
            this.f76373p = (TextView) rootView.findViewById(R.id.tvCleanLink);
            this.f76374q = (ImageView) rootView.findViewById(R.id.ivDescalLink);
            if (Intrinsics.areEqual(this.f76369l, SkuCons.f86319i) || Intrinsics.areEqual(this.f76369l, SkuCons.T) || Intrinsics.areEqual(this.f76369l, SkuCons.f86309c) || Intrinsics.areEqual(this.f76369l, SkuCons.f86311d) || Intrinsics.areEqual(this.f76369l, SkuCons.V) || Intrinsics.areEqual(this.f76369l, SkuCons.W)) {
                ImageView imageView = this.f76374q;
                TextView textView = null;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivDescalLink");
                    imageView = null;
                }
                Ext4ViewKt.gone(imageView);
                TextView textView2 = this.f76372o;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDescalLink");
                } else {
                    textView = textView2;
                }
                Ext4ViewKt.gone(textView);
            }
            Q(dialog);
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        @NotNull
        public Context e() {
            return this.f76370m;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void u(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.f76370m = context;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HumidifierCleanDialog(@NotNull Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}