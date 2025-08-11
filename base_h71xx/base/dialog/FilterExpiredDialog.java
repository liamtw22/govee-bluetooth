package com.govee.base_h71xx.base.dialog;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.FilterExpiredDialog;
import com.govee.base_h71xx.sku_base.shop.Accessory;
import com.govee.base_h71xx.sku_base.shop.SkuAccessoryMgr;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated(message = "当前dialog废弃使用，由于动态模块指定查找id会出现报错")
/* loaded from: classes9.dex */
public final class FilterExpiredDialog extends BaseDialog {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterExpiredDialog(@NotNull AppCompatActivity activity) {
        super(activity, 0, 2, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static final class Builder extends BaseDialog.BaseBuilder {

        @Nullable
        private Function1<? super List<Accessory>, Unit> A;

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        private FragmentActivity f76341l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        private String f76342m;

        /* renamed from: n, reason: collision with root package name */
        private TextView f76343n;

        /* renamed from: o, reason: collision with root package name */
        private TextView f76344o;

        /* renamed from: p, reason: collision with root package name */
        private TextView f76345p;

        /* renamed from: q, reason: collision with root package name */
        private TextView f76346q;

        /* renamed from: r, reason: collision with root package name */
        private ImageView f76347r;

        /* renamed from: s, reason: collision with root package name */
        private View f76348s;

        /* renamed from: t, reason: collision with root package name */
        private String f76349t;

        /* renamed from: u, reason: collision with root package name */
        private String f76350u;

        /* renamed from: v, reason: collision with root package name */
        @Nullable
        private Pair<Float, Float> f76351v;

        /* renamed from: w, reason: collision with root package name */
        @NotNull
        private String f76352w;

        /* renamed from: x, reason: collision with root package name */
        private int f76353x;

        /* renamed from: y, reason: collision with root package name */
        @NotNull
        private final SkuAccessoryMgr f76354y;

        /* renamed from: z, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76355z;

        public /* synthetic */ Builder(FragmentActivity fragmentActivity, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(fragmentActivity, str, (i3 & 4) != 0 ? R.layout.h71xx_dialog_filter_expired : i2);
        }

        private final void V(final BaseDialog baseDialog) {
            View view;
            this.f76354y.d().observe(this.f76341l, new FilterExpiredDialog$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.dialog.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FilterExpiredDialog.Builder.W(this.f76467c, baseDialog, (List) obj);
                }
            }));
            TextView textView = this.f76343n;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDone");
                textView = null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FilterExpiredDialog.Builder.X(this.f76469c, baseDialog, view2);
                }
            });
            View view2 = this.f76348s;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAccessories");
                view = null;
            } else {
                view = view2;
            }
            Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FilterExpiredDialog.Builder.Y(this.f76471c, baseDialog);
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit W(Builder builder, BaseDialog baseDialog, List list) {
            if (builder.f76348s != null && baseDialog.isShowing()) {
                View view = builder.f76348s;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clAccessories");
                    view = null;
                }
                List list2 = list;
                Ext4ViewKt.visibleByBoolean(view, true ^ (list2 == null || list2.isEmpty()));
            }
            return Unit.f141676a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void X(Builder builder, BaseDialog baseDialog, View view) {
            Function0<Unit> function0 = builder.f76355z;
            if (function0 != null) {
                function0.invoke();
            }
            baseDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit Y(Builder builder, BaseDialog baseDialog) {
            Function1<? super List<Accessory>, Unit> function1 = builder.A;
            if (function1 != null) {
                function1.invoke(builder.f76354y.e());
            }
            baseDialog.dismiss();
            return Unit.f141676a;
        }

        @NotNull
        public final FragmentActivity O() {
            return this.f76341l;
        }

        @NotNull
        public final String P() {
            return this.f76342m;
        }

        @NotNull
        public final Builder Q(@NotNull Function1<? super List<Accessory>, Unit> accessoryListener) {
            Intrinsics.checkNotNullParameter(accessoryListener, "accessoryListener");
            this.A = accessoryListener;
            return this;
        }

        public final void R(@NotNull FragmentActivity fragmentActivity) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
            this.f76341l = fragmentActivity;
        }

        @NotNull
        public final Builder S(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.f76349t = content;
            return this;
        }

        @NotNull
        public final Builder T(@NotNull Function0<Unit> doneListener) {
            Intrinsics.checkNotNullParameter(doneListener, "doneListener");
            this.f76355z = doneListener;
            return this;
        }

        @NotNull
        public final Builder U(int i2) {
            this.f76353x = i2;
            return this;
        }

        public final void Z(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f76342m = str;
        }

        @NotNull
        public final Builder a0(@NotNull String tipStr) {
            Intrinsics.checkNotNullParameter(tipStr, "tipStr");
            this.f76352w = tipStr;
            return this;
        }

        @NotNull
        public final Builder b0(@NotNull Pair<Float, Float> tipMargin4Pic) {
            Intrinsics.checkNotNullParameter(tipMargin4Pic, "tipMargin4Pic");
            this.f76351v = tipMargin4Pic;
            return this;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void c(@NotNull View rootView, @NotNull BaseDialog dialog) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.f76354y.g();
            this.f76343n = (TextView) rootView.findViewById(R.id.dialog_done);
            this.f76345p = (TextView) rootView.findViewById(R.id.dialog_tv_title);
            this.f76346q = (TextView) rootView.findViewById(R.id.tvTip);
            this.f76344o = (TextView) rootView.findViewById(R.id.dialog_tv_content);
            this.f76347r = (ImageView) rootView.findViewById(R.id.dialog_iv_pic);
            this.f76348s = rootView.findViewById(R.id.cl_accessories_container);
            V(dialog);
            TextView textView = this.f76344o;
            ImageView imageView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                textView = null;
            }
            String str = this.f76349t;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentStr");
                str = null;
            }
            textView.setText(str);
            TextView textView2 = this.f76345p;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            String str2 = this.f76350u;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleStr");
                str2 = null;
            }
            textView2.setText(str2);
            TextView textView3 = this.f76346q;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                textView3 = null;
            }
            textView3.setText(this.f76352w);
            Pair<Float, Float> pair = this.f76351v;
            if (pair != null) {
                TextView textView4 = this.f76346q;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                    textView4 = null;
                }
                ViewGroup.LayoutParams layoutParams = textView4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = Ext4NumberKt.getDp4Int(pair.getFirst().floatValue());
                layoutParams2.setMarginStart(Ext4NumberKt.getDp4Int(pair.getSecond().floatValue()));
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
                TextView textView5 = this.f76346q;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                    textView5 = null;
                }
                textView5.setLayoutParams(layoutParams2);
            }
            ImageView imageView2 = this.f76347r;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPic");
            } else {
                imageView = imageView2;
            }
            imageView.setImageDrawable(ResUtil.getDrawable(this.f76353x));
        }

        @NotNull
        public final Builder c0(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f76350u = title;
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull FragmentActivity activity, @NotNull String sku, int i2) {
            super(activity, 0, 2, null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sku, "sku");
            this.f76341l = activity;
            this.f76342m = sku;
            String string = ResUtil.getString(com.govee.ui.R.string.app_tip_3s);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.f76352w = string;
            this.f76353x = com.govee.ui.R.mipmap.new_popup_attention_7122;
            this.f76354y = SkuAccessoryMgr.f79115g.getInstance(this.f76342m);
            y(i2);
        }
    }
}