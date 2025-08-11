package com.govee.base_h71xx.base.dialog;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.govee.base_h71xx.base.dialog.BaseDbFgDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseDbFgDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDbFgDialog.kt\ncom/govee/base_h71xx/base/dialog/BaseDbFgDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,192:1\n1#2:193\n28#3,12:194\n*S KotlinDebug\n*F\n+ 1 BaseDbFgDialog.kt\ncom/govee/base_h71xx/base/dialog/BaseDbFgDialog\n*L\n159#1:194,12\n*E\n"})
/* loaded from: classes9.dex */
public class BaseDbFgDialog<T extends ViewDataBinding> extends DialogFragment {

    @NotNull
    public static final Companion B = new Companion(null);

    @NotNull
    private static final String G = "ARG_LAYOUT_ID";

    @NotNull
    private static final String H = "ARG_IS_CANCELED";

    @Nullable
    private Function1<? super T, Unit> A;

    /* renamed from: c, reason: collision with root package name */
    public T f76294c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private Function1<? super T, Unit> f76295d;

    @Nullable
    private Function0<Unit> f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f76296g;

    /* renamed from: p, reason: collision with root package name */
    private boolean f76297p;

    /* renamed from: v, reason: collision with root package name */
    private int f76298v = 16;

    /* renamed from: w, reason: collision with root package name */
    private int f76299w = R.color.transparent;

    /* renamed from: x, reason: collision with root package name */
    private int f76300x = com.govee.base2home.R.style.commonDialog;

    /* renamed from: y, reason: collision with root package name */
    private boolean f76301y;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private Function1<? super WindowManager.LayoutParams, Unit> f76302z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(WindowManager.LayoutParams layoutParams) {
            Intrinsics.checkNotNullParameter(layoutParams, "<this>");
            layoutParams.gravity = 80;
            layoutParams.width = -1;
            layoutParams.windowAnimations = com.govee.base2home.R.style.common_bottomPop;
            return Unit.f141676a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BaseDbFgDialog newInstance$default(Companion companion, int i2, boolean z2, Function1 function1, Function1 function12, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                z2 = false;
            }
            if ((i3 & 4) != 0) {
                function1 = new Function1() { // from class: com.govee.base_h71xx.base.dialog.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BaseDbFgDialog.Companion.c((WindowManager.LayoutParams) obj2);
                    }
                };
            }
            if ((i3 & 8) != 0) {
                function12 = null;
            }
            return companion.b(i2, z2, function1, function12);
        }

        @NotNull
        public final <T extends ViewDataBinding> BaseDbFgDialog<T> b(int i2, boolean z2, @Nullable Function1<? super WindowManager.LayoutParams, Unit> function1, @Nullable Function1<? super T, Unit> function12) {
            BaseDbFgDialog<T> baseDbFgDialog = new BaseDbFgDialog<>();
            Bundle bundle = new Bundle();
            bundle.putInt(BaseDbFgDialog.G, i2);
            bundle.putBoolean(BaseDbFgDialog.H, z2);
            baseDbFgDialog.setArguments(bundle);
            ((BaseDbFgDialog) baseDbFgDialog).f76302z = function1;
            baseDbFgDialog.s(function12);
            return baseDbFgDialog;
        }

        private Companion() {
        }
    }

    private static /* synthetic */ void j() {
    }

    private final int k() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt(G, 0);
        }
        return 0;
    }

    private final boolean o() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean(H, false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat q(View v2, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v2, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v2.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
        return insets;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (this.f76297p) {
            this.f76297p = false;
            super.dismiss();
        }
    }

    @NotNull
    public final T g() {
        T t2 = this.f76294c;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Nullable
    public final Function1<T, Unit> h() {
        return this.A;
    }

    @Nullable
    public final Function1<T, Unit> i() {
        return this.f76295d;
    }

    @Nullable
    public final Function0<Unit> l() {
        return this.f;
    }

    public final boolean m() {
        return this.f76296g;
    }

    public final int n() {
        return this.f76300x;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (this.f76296g) {
            setStyle(0, this.f76300x);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(o());
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(this.f76299w);
        }
        if (window != null) {
            window.setSoftInputMode(this.f76298v);
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (k() != 0) {
            r(DataBindingUtil.inflate(inflater, k(), viewGroup, false));
            return g().getRoot();
        }
        this.f76297p = true;
        dismiss();
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.f76297p = false;
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Function1<? super WindowManager.LayoutParams, Unit> function1 = this.f76302z;
            if (function1 != null) {
                Intrinsics.checkNotNull(attributes);
                function1.invoke(attributes);
            }
            if (this.f76301y) {
                attributes.dimAmount = 0.0f;
            }
            window.setAttributes(attributes);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.govee.base_h71xx.base.dialog.c
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return BaseDbFgDialog.q(view2, windowInsetsCompat);
            }
        });
        Function1<? super T, Unit> function1 = this.A;
        if (function1 != null) {
            function1.invoke(g());
        }
        Function1<? super T, Unit> function12 = this.f76295d;
        if (function12 != null) {
            function12.invoke(g());
        }
    }

    public final boolean p() {
        return this.f76297p;
    }

    public final void r(@NotNull T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.f76294c = t2;
    }

    public final void s(@Nullable Function1<? super T, Unit> function1) {
        this.A = function1;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(@NotNull FragmentManager manager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.f76297p) {
            return;
        }
        this.f76297p = true;
        if (isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
        }
        super.show(manager, str);
    }

    public final void t(int i2) {
        Dialog dialog = getDialog();
        Window window = dialog != null ? dialog.getWindow() : null;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.height = i2;
            window.setAttributes(attributes);
        }
    }

    public final void u(@Nullable Function1<? super T, Unit> function1) {
        this.f76295d = function1;
    }

    public final void v(@Nullable Function0<Unit> function0) {
        this.f = function0;
    }

    public final void w(boolean z2) {
        this.f76297p = z2;
    }

    public final void x(boolean z2) {
        this.f76296g = z2;
    }

    public final void y(int i2) {
        this.f76300x = i2;
    }

    public final void z(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        show(fragmentManager, "");
    }
}