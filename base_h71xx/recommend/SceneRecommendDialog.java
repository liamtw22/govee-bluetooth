package com.govee.base_h71xx.recommend;

import android.app.Dialog;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.dialog.BaseDbFgDialog;
import com.govee.base_h71xx.databinding.H71xxDialogHalfScreenBinding;
import com.govee.base_h71xx.recommend.bean.EventTriggerDialogDismiss;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSceneRecommendDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneRecommendDialog.kt\ncom/govee/base_h71xx/recommend/SceneRecommendDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,135:1\n1#2:136\n32#3,4:137\n18#3,4:141\n32#4,8:145\n*S KotlinDebug\n*F\n+ 1 SceneRecommendDialog.kt\ncom/govee/base_h71xx/recommend/SceneRecommendDialog\n*L\n77#1:137,4\n66#1:141,4\n102#1:145,8\n*E\n"})
/* loaded from: classes9.dex */
public final class SceneRecommendDialog implements DefaultLifecycleObserver {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final FragmentManager f77767c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f77768d;

    @NotNull
    private final Function0<Fragment> f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f77769g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f77770p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private SceneRecommendViewModel f77771v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private Fragment f77772w;

    /* JADX WARN: Multi-variable type inference failed */
    public SceneRecommendDialog(@NotNull FragmentActivity activity, @NotNull FragmentManager fragmentMgr, @NotNull String dialogTitle, @NotNull Function0<? extends Fragment> fragmentBuilderCall, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentMgr, "fragmentMgr");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(fragmentBuilderCall, "fragmentBuilderCall");
        this.f77767c = fragmentMgr;
        this.f77768d = dialogTitle;
        this.f = fragmentBuilderCall;
        this.f77769g = z2;
        this.f77770p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SceneRecommendDialog.g();
            }
        });
        SceneRecommendViewModel sceneRecommendViewModel = (SceneRecommendViewModel) new ViewModelProvider(activity).get(SceneRecommendViewModel.class);
        sceneRecommendViewModel.T(true);
        this.f77771v = sceneRecommendViewModel;
        EventBus eventBus = EventBus.getDefault();
        eventBus = eventBus.l(this) ? null : eventBus;
        if (eventBus != null) {
            eventBus.s(this);
        }
        this.f77771v.J().observe(activity, new SceneRecommendDialog$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.recommend.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendDialog.f(this.f77816c, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(SceneRecommendDialog sceneRecommendDialog, Boolean bool) {
        if (bool.booleanValue()) {
            String string = ResUtil.getString(R.string.submit_success);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UtlisKt.toast(string);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d("Felix", "-------------------feedBackResultLD ");
            }
            sceneRecommendDialog.i();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseDbFgDialog g() {
        BaseDbFgDialog baseDbFgDialogNewInstance$default = BaseDbFgDialog.Companion.newInstance$default(BaseDbFgDialog.B, com.govee.base_h71xx.R.layout.h71xx_dialog_half_screen, false, new Function1() { // from class: com.govee.base_h71xx.recommend.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendDialog.h((WindowManager.LayoutParams) obj);
            }
        }, null, 10, null);
        baseDbFgDialogNewInstance$default.y(com.govee.base_h71xx.R.style.sysThemDialog);
        baseDbFgDialogNewInstance$default.x(true);
        return baseDbFgDialogNewInstance$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(WindowManager.LayoutParams newInstance) {
        Intrinsics.checkNotNullParameter(newInstance, "$this$newInstance");
        newInstance.gravity = 80;
        newInstance.width = -1;
        newInstance.height = (int) (AppUtil.getPhoneRealScreenHeight() * 0.68f);
        newInstance.windowAnimations = com.govee.base2home.R.style.common_bottomPop;
        return Unit.f141676a;
    }

    private final BaseDbFgDialog<H71xxDialogHalfScreenBinding> j() {
        return (BaseDbFgDialog) this.f77770p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(final SceneRecommendDialog sceneRecommendDialog, final String str, H71xxDialogHalfScreenBinding h71xxDialogHalfScreenBinding) {
        Intrinsics.checkNotNullParameter(h71xxDialogHalfScreenBinding, "<this>");
        sceneRecommendDialog.j().setCancelable(true);
        h71xxDialogHalfScreenBinding.f77050g.setText(sceneRecommendDialog.f77768d);
        Dialog dialog = sceneRecommendDialog.j().getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        Fragment fragmentInvoke = sceneRecommendDialog.f.invoke();
        sceneRecommendDialog.f77772w = fragmentInvoke;
        if (fragmentInvoke != null) {
            FragmentManager childFragmentManager = sceneRecommendDialog.j().getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(h71xxDialogHalfScreenBinding.f77049d.getId(), fragmentInvoke);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogHalfScreenBinding.f, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendDialog.n(this.f77817c, str, (ImageView) obj);
            }
        }, 1, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(SceneRecommendDialog sceneRecommendDialog, String str, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Fragment fragment = sceneRecommendDialog.f77772w;
        if (fragment instanceof SceneRecommendFragment) {
            if (str != null) {
                RecordUtilsKt.recordUseCount(str, ParamFixedValue.qj);
            }
        } else if ((fragment instanceof RecommendFeedBackFragment) && str != null) {
            RecordUtilsKt.recordUseCount(str, ParamFixedValue.vj);
        }
        sceneRecommendDialog.j().dismiss();
        return Unit.f141676a;
    }

    public final void i() {
        j().dismiss();
    }

    public final void k() {
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.l(this)) {
            eventBus = null;
        }
        if (eventBus != null) {
            eventBus.x(this);
        }
    }

    public final void l(@Nullable final String str) {
        if (j().p()) {
            j().dismiss();
        }
        j().u(new Function1() { // from class: com.govee.base_h71xx.recommend.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendDialog.m(this.f77819c, str, (H71xxDialogHalfScreenBinding) obj);
            }
        });
        j().z(this.f77767c);
        this.f77771v.T(true);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        this.f77771v.T(false);
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.l(this)) {
            eventBus = null;
        }
        if (eventBus != null) {
            eventBus.x(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventTriggerDialogDismiss(@NotNull EventTriggerDialogDismiss event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f77769g && j().p() && event.a()) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w("Felix", "dismiss");
            }
            j().dismiss();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
        i();
    }

    public /* synthetic */ SceneRecommendDialog(FragmentActivity fragmentActivity, FragmentManager fragmentManager, String str, Function0 function0, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, fragmentManager, str, function0, (i2 & 16) != 0 ? true : z2);
    }
}