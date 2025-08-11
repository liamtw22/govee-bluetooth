package com.govee.base_h71xx.base.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.FilterExpiringDialog;
import com.govee.base_h71xx.sku_base.shop.Accessory;
import com.govee.base_h71xx.sku_base.shop.SkuAccessoryMgr;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class FilterExpiringDialog extends BaseDialog {

    public static final class Builder extends BaseDialog.BaseBuilder {

        /* renamed from: l, reason: collision with root package name */
        @NotNull
        private FragmentActivity f76357l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        private final String f76358m;

        /* renamed from: n, reason: collision with root package name */
        private TextView f76359n;

        /* renamed from: o, reason: collision with root package name */
        private TextView f76360o;

        /* renamed from: p, reason: collision with root package name */
        private TextView f76361p;

        /* renamed from: q, reason: collision with root package name */
        private View f76362q;

        /* renamed from: r, reason: collision with root package name */
        @NotNull
        private final SkuAccessoryMgr f76363r;

        /* renamed from: s, reason: collision with root package name */
        private String f76364s;

        /* renamed from: t, reason: collision with root package name */
        private String f76365t;

        /* renamed from: u, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76366u;

        /* renamed from: v, reason: collision with root package name */
        @Nullable
        private Function1<? super List<Accessory>, Unit> f76367v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull FragmentActivity activity, @NotNull String sku) {
            super(activity, 0, 2, null);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sku, "sku");
            this.f76357l = activity;
            this.f76358m = sku;
            this.f76363r = SkuAccessoryMgr.f79115g.getInstance(sku);
            y(R.layout.h71xx_dialog_filter_expiring);
        }

        private final void U(final BaseDialog baseDialog) {
            View view;
            this.f76363r.d().observe(this.f76357l, new FilterExpiringDialog$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.dialog.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FilterExpiringDialog.Builder.V(this.f76473c, baseDialog, (List) obj);
                }
            }));
            TextView textView = this.f76359n;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDone");
                textView = null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FilterExpiringDialog.Builder.W(this.f76475c, baseDialog, view2);
                }
            });
            View view2 = this.f76362q;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAccessories");
                view = null;
            } else {
                view = view2;
            }
            Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.a0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FilterExpiringDialog.Builder.X(this.f76423c, baseDialog);
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit V(Builder builder, BaseDialog baseDialog, List list) {
            if (builder.f76362q != null && baseDialog.isShowing()) {
                View view = builder.f76362q;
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
        public static final void W(Builder builder, BaseDialog baseDialog, View view) {
            Function0<Unit> function0 = builder.f76366u;
            if (function0 != null) {
                function0.invoke();
            }
            baseDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit X(Builder builder, BaseDialog baseDialog) {
            Function1<? super List<Accessory>, Unit> function1 = builder.f76367v;
            if (function1 != null) {
                function1.invoke(builder.f76363r.e());
            }
            baseDialog.dismiss();
            return Unit.f141676a;
        }

        @NotNull
        public final FragmentActivity O() {
            return this.f76357l;
        }

        @NotNull
        public final String P() {
            return this.f76358m;
        }

        @NotNull
        public final Builder Q(@NotNull Function1<? super List<Accessory>, Unit> accessoryListener) {
            Intrinsics.checkNotNullParameter(accessoryListener, "accessoryListener");
            this.f76367v = accessoryListener;
            return this;
        }

        public final void R(@NotNull FragmentActivity fragmentActivity) {
            Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
            this.f76357l = fragmentActivity;
        }

        @NotNull
        public final Builder S(@NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.f76364s = content;
            return this;
        }

        @NotNull
        public final Builder T(@NotNull Function0<Unit> doneListener) {
            Intrinsics.checkNotNullParameter(doneListener, "doneListener");
            this.f76366u = doneListener;
            return this;
        }

        @NotNull
        public final Builder Y(@NotNull String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f76365t = title;
            return this;
        }

        @Override // com.govee.base_h71xx.base.dialog.BaseDialog.BaseBuilder
        public void c(@NotNull View rootView, @NotNull BaseDialog dialog) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            this.f76363r.g();
            this.f76359n = (TextView) rootView.findViewById(R.id.dialog_done);
            this.f76361p = (TextView) rootView.findViewById(R.id.dialog_tv_title);
            this.f76360o = (TextView) rootView.findViewById(R.id.dialog_tv_content);
            this.f76362q = rootView.findViewById(R.id.cl_accessories_container);
            U(dialog);
            TextView textView = this.f76360o;
            String str = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContent");
                textView = null;
            }
            String str2 = this.f76364s;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentStr");
                str2 = null;
            }
            textView.setText(str2);
            TextView textView2 = this.f76361p;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            String str3 = this.f76365t;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleStr");
            } else {
                str = str3;
            }
            textView2.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterExpiringDialog(@NotNull Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}