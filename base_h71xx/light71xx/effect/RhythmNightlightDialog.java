package com.govee.base_h71xx.light71xx.effect;

import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.ui.AbsEffectUI;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.BaseDbFgDialog;
import com.govee.base_h71xx.databinding.H71xxDialogNightlightRhythmBinding;
import com.govee.base_h71xx.light71xx.view.CoustomRhythmFragment;
import com.ihoment.base2app.util.AppUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nRhythmNightlightDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RhythmNightlightDialog.kt\ncom/govee/base_h71xx/light71xx/effect/RhythmNightlightDialog\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,91:1\n32#2,8:92\n*S KotlinDebug\n*F\n+ 1 RhythmNightlightDialog.kt\ncom/govee/base_h71xx/light71xx/effect/RhythmNightlightDialog\n*L\n77#1:92,8\n*E\n"})
/* loaded from: classes9.dex */
public final class RhythmNightlightDialog {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f77545a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private final Function1<RhyRule, Unit> f77546b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f77547c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private CoustomRhythmFragment f77548d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f77549e;

    /* JADX WARN: Multi-variable type inference failed */
    public RhythmNightlightDialog(@NotNull FragmentActivity activity, @NotNull Function1<? super RhyRule, Unit> onRuleCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onRuleCallback, "onRuleCallback");
        this.f77545a = activity;
        this.f77546b = onRuleCallback;
        this.f77547c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.effect.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RhythmNightlightDialog.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseDbFgDialog f() {
        BaseDbFgDialog baseDbFgDialogNewInstance$default = BaseDbFgDialog.Companion.newInstance$default(BaseDbFgDialog.B, R.layout.h71xx_dialog_nightlight_rhythm, false, new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RhythmNightlightDialog.g((WindowManager.LayoutParams) obj);
            }
        }, null, 10, null);
        baseDbFgDialogNewInstance$default.y(R.style.sysThemDialog);
        baseDbFgDialogNewInstance$default.x(true);
        return baseDbFgDialogNewInstance$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(WindowManager.LayoutParams newInstance) {
        Intrinsics.checkNotNullParameter(newInstance, "$this$newInstance");
        newInstance.gravity = 80;
        newInstance.width = -1;
        newInstance.height = AppUtil.getPhoneRealScreenHeight() - Ext4NumberKt.getDp4Int(160);
        return Unit.f141676a;
    }

    private final BaseDbFgDialog<H71xxDialogNightlightRhythmBinding> j() {
        return (BaseDbFgDialog) this.f77547c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(final RhythmNightlightDialog rhythmNightlightDialog, AbsEffectUI absEffectUI, DeviceModel deviceModel, final RhyRule rhyRule, boolean z2, List list, H71xxDialogNightlightRhythmBinding h71xxDialogNightlightRhythmBinding) {
        Intrinsics.checkNotNullParameter(h71xxDialogNightlightRhythmBinding, "<this>");
        h71xxDialogNightlightRhythmBinding.f77078g.setVisibility(0);
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogNightlightRhythmBinding.f77078g, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RhythmNightlightDialog.q(this.f77564c, rhyRule, (ImageView) obj);
            }
        }, 1, null);
        CoustomRhythmFragment coustomRhythmFragmentA = CoustomRhythmFragment.G.a(absEffectUI, deviceModel, rhyRule, z2, list);
        rhythmNightlightDialog.f77548d = coustomRhythmFragmentA;
        if (coustomRhythmFragmentA != null) {
            FragmentManager childFragmentManager = rhythmNightlightDialog.j().getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(h71xxDialogNightlightRhythmBinding.f.getId(), coustomRhythmFragmentA);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Ext4ViewKt.clickWithTrigger$default(h71xxDialogNightlightRhythmBinding.f77079p, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RhythmNightlightDialog.r(this.f77566c, (TextView) obj);
            }
        }, 1, null);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(RhythmNightlightDialog rhythmNightlightDialog, RhyRule rhyRule, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        rhythmNightlightDialog.j().dismiss();
        rhythmNightlightDialog.f77546b.invoke(rhyRule);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(RhythmNightlightDialog rhythmNightlightDialog, TextView it2) {
        RhyRule rhyRuleS;
        Intrinsics.checkNotNullParameter(it2, "it");
        CoustomRhythmFragment coustomRhythmFragment = rhythmNightlightDialog.f77548d;
        if (coustomRhythmFragment != null && (rhyRuleS = coustomRhythmFragment.S()) != null) {
            rhythmNightlightDialog.j().dismiss();
            rhythmNightlightDialog.f77546b.invoke(rhyRuleS);
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void show$default(RhythmNightlightDialog rhythmNightlightDialog, FragmentActivity fragmentActivity, AbsEffectUI absEffectUI, DeviceModel deviceModel, RhyRule rhyRule, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        boolean z5 = z2;
        if ((i2 & 32) != 0) {
            list = null;
        }
        rhythmNightlightDialog.o(fragmentActivity, absEffectUI, deviceModel, rhyRule, z5, list);
    }

    public final void h() {
        j().dismiss();
    }

    @NotNull
    public final FragmentActivity i() {
        return this.f77545a;
    }

    @Nullable
    public final CoustomRhythmFragment k() {
        return this.f77548d;
    }

    @Nullable
    public final Function0<Unit> l() {
        return this.f77549e;
    }

    public final void m(@Nullable CoustomRhythmFragment coustomRhythmFragment) {
        this.f77548d = coustomRhythmFragment;
    }

    public final void n(@Nullable Function0<Unit> function0) {
        this.f77549e = function0;
    }

    public final void o(@NotNull FragmentActivity activity, @NotNull final AbsEffectUI effectUI, @NotNull final DeviceModel deviceModel, @NotNull final RhyRule rhyRule, final boolean z2, @Nullable final List<? extends Class<?>> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(effectUI, "effectUI");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(rhyRule, "rhyRule");
        j().setCancelable(false);
        j().v(this.f77549e);
        if (j().p()) {
            j().dismiss();
        }
        j().u(new Function1() { // from class: com.govee.base_h71xx.light71xx.effect.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RhythmNightlightDialog.p(this.f77559c, effectUI, deviceModel, rhyRule, z2, list, (H71xxDialogNightlightRhythmBinding) obj);
            }
        });
        BaseDbFgDialog<H71xxDialogNightlightRhythmBinding> baseDbFgDialogJ = j();
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        baseDbFgDialogJ.z(supportFragmentManager);
    }
}