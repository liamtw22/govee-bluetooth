package com.govee.base_h71xx.base.dialog;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.govee.base2home.Constant;
import com.govee.base2home.util.EditTextWatcherImp;
import com.govee.base2home.util.InputUtil;
import com.govee.base2home.util.StrUtil;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ai4picture.SquareAiRefreshHelper;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.databinding.H71xxFragmentRecommendFeedbackBinding;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.mvvm.BaseFragment;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.govee.mvvm.network.NetworkUtil;
import com.govee.ui.R;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class BaseFeedBackFragment extends BaseFragment<BaseViewModel, H71xxFragmentRecommendFeedbackBinding> {

    @NotNull
    public static final Companion N = new Companion(null);

    @Nullable
    private EditTextWatcherImp G;
    private int H;

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.dialog.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseFeedBackFragment.r0(this.f76450c);
        }
    });

    @Nullable
    private ISubmitListener M;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BaseFeedBackFragment a(@NotNull String hint, @NotNull ISubmitListener submitListener) {
            Intrinsics.checkNotNullParameter(hint, "hint");
            Intrinsics.checkNotNullParameter(submitListener, "submitListener");
            Bundle bundle = new Bundle();
            bundle.putString(Constant.J, hint);
            BaseFeedBackFragment baseFeedBackFragment = new BaseFeedBackFragment();
            baseFeedBackFragment.setArguments(bundle);
            baseFeedBackFragment.D0(submitListener);
            return baseFeedBackFragment;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A0(int i2) {
        this.H = 0;
        H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding = (H71xxFragmentRecommendFeedbackBinding) W();
        ImageView ivStart0 = h71xxFragmentRecommendFeedbackBinding.f77155d;
        Intrinsics.checkNotNullExpressionValue(ivStart0, "ivStart0");
        C0(ivStart0, i2 > 0);
        ImageView ivStart1 = h71xxFragmentRecommendFeedbackBinding.f;
        Intrinsics.checkNotNullExpressionValue(ivStart1, "ivStart1");
        C0(ivStart1, i2 > 1);
        ImageView ivStart2 = h71xxFragmentRecommendFeedbackBinding.f77156g;
        Intrinsics.checkNotNullExpressionValue(ivStart2, "ivStart2");
        C0(ivStart2, i2 > 2);
        ImageView ivStart3 = h71xxFragmentRecommendFeedbackBinding.f77157p;
        Intrinsics.checkNotNullExpressionValue(ivStart3, "ivStart3");
        C0(ivStart3, i2 > 3);
        ImageView ivStart4 = h71xxFragmentRecommendFeedbackBinding.f77158v;
        Intrinsics.checkNotNullExpressionValue(ivStart4, "ivStart4");
        C0(ivStart4, i2 > 4);
    }

    private final void B0(EditText editText) {
        if (editText != null) {
            EditTextWatcherImp editTextWatcherImp = this.G;
            if (editTextWatcherImp != null) {
                editText.removeTextChangedListener(editTextWatcherImp);
            }
            editText.setOnFocusChangeListener(null);
        }
    }

    private final void C0(ImageView imageView, boolean z2) {
        if (z2) {
            imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.wenjuan_icon_star_press));
        } else {
            imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.wenjuan_icon_star));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void n0() {
        if (SquareAiRefreshHelper.f44714c.isDestroy()) {
            return;
        }
        o0(!TextUtils.isEmpty(StrUtil.trim4String(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w.getText().toString())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0(boolean z2) {
        ((H71xxFragmentRecommendFeedbackBinding) W()).f77161y.setAlpha(z2 ? 1.0f : 0.3f);
        ((H71xxFragmentRecommendFeedbackBinding) W()).f77161y.setEnabled(z2);
    }

    private final String p0() {
        return (String) this.L.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q0() {
        InputUtil.hideInputMethod(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r0(BaseFeedBackFragment baseFeedBackFragment) {
        Bundle arguments = baseFeedBackFragment.getArguments();
        if (arguments != null) {
            return arguments.getString(Constant.J);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding) {
        ViewGroup.LayoutParams layoutParams = h71xxFragmentRecommendFeedbackBinding.f77161y.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = Math.min(((int) (AppUtil.getPhoneRealScreenHeight() * 0.68f)) - Ext4NumberKt.getDp4Int(460), Ext4NumberKt.getDp4Int(75));
        h71xxFragmentRecommendFeedbackBinding.f77161y.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(BaseFeedBackFragment baseFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedBackFragment.A0(1);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(BaseFeedBackFragment baseFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedBackFragment.A0(2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(BaseFeedBackFragment baseFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedBackFragment.A0(3);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(BaseFeedBackFragment baseFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedBackFragment.A0(4);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(BaseFeedBackFragment baseFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        baseFeedBackFragment.A0(5);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding, EditText it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        h71xxFragmentRecommendFeedbackBinding.f77159w.setFocusable(true);
        h71xxFragmentRecommendFeedbackBinding.f77159w.setFocusableInTouchMode(true);
        h71xxFragmentRecommendFeedbackBinding.f77159w.requestFocus();
        InputUtil.showInputMethod(h71xxFragmentRecommendFeedbackBinding.f77159w);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(BaseFeedBackFragment baseFeedBackFragment, H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (NetworkUtil.isNetworkAvailable(KtExKt.getAppContext())) {
            ISubmitListener iSubmitListener = baseFeedBackFragment.M;
            if (iSubmitListener != null) {
                iSubmitListener.applySubmit(h71xxFragmentRecommendFeedbackBinding.f77159w.getText().toString(), baseFeedBackFragment.H);
            }
            return Unit.f141676a;
        }
        String string = ResUtil.getString(R.string.submit_fail_and_retry);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        UtlisKt.toast(string);
        return Unit.f141676a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void B(@Nullable Bundle bundle) {
        this.H = 0;
        final H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding = (H71xxFragmentRecommendFeedbackBinding) W();
        h71xxFragmentRecommendFeedbackBinding.f77159w.setHint(p0());
        h71xxFragmentRecommendFeedbackBinding.f77161y.post(new Runnable() { // from class: com.govee.base_h71xx.base.dialog.f
            @Override // java.lang.Runnable
            public final void run() {
                BaseFeedBackFragment.s0(h71xxFragmentRecommendFeedbackBinding);
            }
        });
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77155d, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.t0(this.f76434c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.u0(this.f76436c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77156g, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.v0(this.f76438c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77157p, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.w0(this.f76440c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77158v, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.x0(this.f76443c, (ImageView) obj);
            }
        }, 1, null);
        n0();
        EditTextWatcherImp editTextWatcherImp = new EditTextWatcherImp() { // from class: com.govee.base_h71xx.base.dialog.BaseFeedBackFragment$initView$1$7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Intrinsics.checkNotNullParameter(s2, "s");
                if (SquareAiRefreshHelper.f44714c.isDestroy()) {
                    return;
                }
                this.f76318c.n0();
            }
        };
        this.G = editTextWatcherImp;
        h71xxFragmentRecommendFeedbackBinding.f77159w.addTextChangedListener(editTextWatcherImp);
        StrUtil.setInputMax(h71xxFragmentRecommendFeedbackBinding.f77159w, 500);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77159w, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.y0(h71xxFragmentRecommendFeedbackBinding, (EditText) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77161y, 0L, new Function1() { // from class: com.govee.base_h71xx.base.dialog.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseFeedBackFragment.z0(this.f76447c, h71xxFragmentRecommendFeedbackBinding, (TextView) obj);
            }
        }, 1, null);
    }

    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmDbFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public int C() {
        return com.govee.base_h71xx.R.layout.h71xx_fragment_recommend_feedback;
    }

    public final void D0(@NotNull ISubmitListener submitListener) {
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        this.M = submitListener;
    }

    @Override // com.govee.mvvm.base.fragment.BaseVmFragment
    protected boolean V() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        q0();
        B0(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w);
        super.onDestroyView();
    }
}