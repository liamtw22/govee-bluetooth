package com.govee.base_h71xx.light71xx;

import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDbFgDialog;
import com.govee.base_h71xx.databinding.H71xxDialogNightlightDetailBinding;
import com.govee.base_h71xx.light71xx.CommonFgDialog;
import com.govee.base_h71xx.light71xx.view.NightLightDetailFragment;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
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

@SourceDebugExtension({"SMAP\nCommonFgDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonFgDialog.kt\ncom/govee/base_h71xx/light71xx/CommonFgDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,58:1\n1#2:59\n32#3,8:60\n*S KotlinDebug\n*F\n+ 1 CommonFgDialog.kt\ncom/govee/base_h71xx/light71xx/CommonFgDialog\n*L\n49#1:60,8\n*E\n"})
/* loaded from: classes9.dex */
public final class CommonFgDialog {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f77388a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private final BaseSkuSharedViewModel<?, ?> f77389b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f77390c;

    public CommonFgDialog(@NotNull FragmentActivity activity, @Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f77388a = activity;
        this.f77389b = baseSkuSharedViewModel;
        this.f77390c = LazyKt.lazy(new Function0() { // from class: c0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonFgDialog.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseDbFgDialog f() {
        return BaseDbFgDialog.Companion.newInstance$default(BaseDbFgDialog.B, R.layout.h71xx_dialog_nightlight_detail, false, new Function1() { // from class: c0.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommonFgDialog.g((WindowManager.LayoutParams) obj);
            }
        }, null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(WindowManager.LayoutParams newInstance) {
        Intrinsics.checkNotNullParameter(newInstance, "$this$newInstance");
        newInstance.gravity = 80;
        newInstance.width = -1;
        newInstance.height = (int) (AppUtil.getPhoneRealScreenHeight() - UtlisKt.getDp(160));
        return Unit.f141676a;
    }

    private final BaseDbFgDialog<H71xxDialogNightlightDetailBinding> j() {
        return (BaseDbFgDialog) this.f77390c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, final CommonFgDialog commonFgDialog, H71xxDialogNightlightDetailBinding h71xxDialogNightlightDetailBinding) {
        Intrinsics.checkNotNullParameter(h71xxDialogNightlightDetailBinding, "<this>");
        if (str != null) {
            h71xxDialogNightlightDetailBinding.f77072g.setText(str);
        }
        ImageView ivClose = h71xxDialogNightlightDetailBinding.f;
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        Ext4ViewKt.clickDelay$default(ivClose, 0L, new Function0() { // from class: c0.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonFgDialog.m(this.f1845c);
            }
        }, 1, null);
        FragmentManager childFragmentManager = commonFgDialog.j().getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(h71xxDialogNightlightDetailBinding.f77071d.getId(), NightLightDetailFragment.L.a(commonFgDialog.f77389b));
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(CommonFgDialog commonFgDialog) {
        commonFgDialog.j().dismiss();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n() {
        return Unit.f141676a;
    }

    public static /* synthetic */ void show$default(CommonFgDialog commonFgDialog, FragmentActivity fragmentActivity, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        commonFgDialog.k(fragmentActivity, str);
    }

    public final void h() {
        j().dismiss();
    }

    @NotNull
    public final FragmentActivity i() {
        return this.f77388a;
    }

    public final void k(@NotNull FragmentActivity activity, @Nullable final String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        j().setCancelable(false);
        if (j().p()) {
            j().dismiss();
        }
        j().u(new Function1() { // from class: c0.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CommonFgDialog.l(str, this, (H71xxDialogNightlightDetailBinding) obj);
            }
        });
        j().v(new Function0() { // from class: c0.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CommonFgDialog.n();
            }
        });
        BaseDbFgDialog<H71xxDialogNightlightDetailBinding> baseDbFgDialogJ = j();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        baseDbFgDialogJ.z(supportFragmentManager);
    }

    public /* synthetic */ CommonFgDialog(FragmentActivity fragmentActivity, BaseSkuSharedViewModel baseSkuSharedViewModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i2 & 2) != 0 ? null : baseSkuSharedViewModel);
    }
}