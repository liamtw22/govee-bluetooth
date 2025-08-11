package com.govee.base_h71xx.base.dialog;

import android.app.Dialog;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDbFgDialog;
import com.govee.base_h71xx.databinding.H71xxDialogHalfScreenBinding;
import com.ihoment.base2app.util.AppUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseFeedbackDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFeedbackDialog.kt\ncom/govee/base_h71xx/base/dialog/BaseFeedbackDialog\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,76:1\n32#2,8:77\n*S KotlinDebug\n*F\n+ 1 BaseFeedbackDialog.kt\ncom/govee/base_h71xx/base/dialog/BaseFeedbackDialog\n*L\n59#1:77,8\n*E\n"})
/* loaded from: classes9.dex */
public final class BaseFeedbackDialog implements DefaultLifecycleObserver {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final FragmentManager f76319c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f76320d;

    @NotNull
    private final Function0<Fragment> f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f76321g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76322p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Fragment f76323v;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseFeedbackDialog(@NotNull FragmentManager fragmentMgr, @NotNull String dialogTitle, @NotNull Function0<? extends Fragment> fragmentBuilderCall, boolean z2) {
        Intrinsics.checkNotNullParameter(fragmentMgr, "fragmentMgr");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(fragmentBuilderCall, "fragmentBuilderCall");
        this.f76319c = fragmentMgr;
        this.f76320d = dialogTitle;
        this.f = fragmentBuilderCall;
        this.f76321g = z2;
        this.f76322p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.dialog.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseFeedbackDialog.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseDbFgDialog e() {
        BaseDbFgDialog baseDbFgDialogNewInstance$default = BaseDbFgDialog.Companion.newInstance$default(BaseDbFgDialog.B, R.layout.h71xx_dialog_half_screen, false, new Function1() { // from class: com.govee.base_h71xx.base.dialog.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedbackDialog.f((WindowManager.LayoutParams) obj);
            }
        }, null, 10, null);
        baseDbFgDialogNewInstance$default.y(R.style.sysThemDialog);
        baseDbFgDialogNewInstance$default.x(true);
        return baseDbFgDialogNewInstance$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(WindowManager.LayoutParams newInstance) {
        Intrinsics.checkNotNullParameter(newInstance, "$this$newInstance");
        newInstance.gravity = 80;
        newInstance.width = -1;
        newInstance.height = (int) (AppUtil.getPhoneRealScreenHeight() * 0.68f);
        newInstance.windowAnimations = com.govee.base2home.R.style.common_bottomPop;
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(final BaseFeedbackDialog baseFeedbackDialog, H71xxDialogHalfScreenBinding h71xxDialogHalfScreenBinding) {
        Intrinsics.checkNotNullParameter(h71xxDialogHalfScreenBinding, "<this>");
        baseFeedbackDialog.h().setCancelable(true);
        h71xxDialogHalfScreenBinding.f77050g.setText(baseFeedbackDialog.f76320d);
        Dialog dialog = baseFeedbackDialog.h().getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Fragment fragmentInvoke = baseFeedbackDialog.f.invoke();
        baseFeedbackDialog.f76323v = fragmentInvoke;
        if (fragmentInvoke != null) {
            FragmentManager childFragmentManager = baseFeedbackDialog.h().getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(h71xxDialogHalfScreenBinding.f77049d.getId(), fragmentInvoke);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogHalfScreenBinding.f, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedbackDialog.k(this.f76452c, (ImageView) obj);
            }
        }, 1, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(BaseFeedbackDialog baseFeedbackDialog, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedbackDialog.h().dismiss();
        return Unit.f141676a;
    }

    public final void g() {
        h().dismiss();
    }

    @NotNull
    public final BaseDbFgDialog<H71xxDialogHalfScreenBinding> h() {
        return (BaseDbFgDialog) this.f76322p.getValue();
    }

    public final void i() {
        if (h().p()) {
            h().dismiss();
        }
        h().u(new Function1() { // from class: com.govee.base_h71xx.base.dialog.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedbackDialog.j(this.f76457c, (H71xxDialogHalfScreenBinding) obj);
            }
        });
        h().z(this.f76319c);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
        g();
    }

    public /* synthetic */ BaseFeedbackDialog(FragmentManager fragmentManager, String str, Function0 function0, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, str, function0, (i2 & 8) != 0 ? true : z2);
    }
}