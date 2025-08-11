package com.govee.base_h71xx.recommend;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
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
public final class RecommendFeedBackFragment extends BaseFragment<SceneRecommendViewModel, H71xxFragmentRecommendFeedbackBinding> {

    @NotNull
    public static final Companion N = new Companion(null);

    @NotNull
    public static final String P = "feedback_type";

    @Nullable
    private EditTextWatcherImp G;

    @NotNull
    private final Lazy H = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendFeedBackFragment.B0(this.f77814c);
        }
    });

    @NotNull
    private final Lazy L = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.recommend.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(RecommendFeedBackFragment.F0(this.f77815c));
        }
    });
    private int M;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RecommendFeedBackFragment newInstance$default(Companion companion, String str, int i2, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = 1;
            }
            return companion.a(str, i2);
        }

        @NotNull
        public final RecommendFeedBackFragment a(@NotNull String sku, int i2) {
            Intrinsics.checkNotNullParameter(sku, "sku");
            Bundle bundle = new Bundle();
            bundle.putString("intent_ac_key_sku", sku);
            bundle.putInt(RecommendFeedBackFragment.P, i2);
            RecommendFeedBackFragment recommendFeedBackFragment = new RecommendFeedBackFragment();
            recommendFeedBackFragment.setArguments(bundle);
            return recommendFeedBackFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit A0(H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding, RecommendFeedBackFragment recommendFeedBackFragment, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!NetworkUtil.isNetworkAvailable(KtExKt.getAppContext())) {
            String string = ResUtil.getString(R.string.submit_fail_and_retry);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UtlisKt.toast(string);
            return Unit.f141676a;
        }
        String string2 = h71xxFragmentRecommendFeedbackBinding.f77159w.getText().toString();
        SceneRecommendViewModel sceneRecommendViewModel = (SceneRecommendViewModel) recommendFeedBackFragment.y();
        String strQ0 = recommendFeedBackFragment.q0();
        Intrinsics.checkNotNull(strQ0);
        sceneRecommendViewModel.D(strQ0, string2, recommendFeedBackFragment.M, recommendFeedBackFragment.r0());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String B0(RecommendFeedBackFragment recommendFeedBackFragment) {
        Bundle arguments = recommendFeedBackFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("intent_ac_key_sku");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void C0(int i2) {
        this.M = i2;
        H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding = (H71xxFragmentRecommendFeedbackBinding) W();
        ImageView ivStart0 = h71xxFragmentRecommendFeedbackBinding.f77155d;
        Intrinsics.checkNotNullExpressionValue(ivStart0, "ivStart0");
        E0(ivStart0, i2 > 0);
        ImageView ivStart1 = h71xxFragmentRecommendFeedbackBinding.f;
        Intrinsics.checkNotNullExpressionValue(ivStart1, "ivStart1");
        E0(ivStart1, i2 > 1);
        ImageView ivStart2 = h71xxFragmentRecommendFeedbackBinding.f77156g;
        Intrinsics.checkNotNullExpressionValue(ivStart2, "ivStart2");
        E0(ivStart2, i2 > 2);
        ImageView ivStart3 = h71xxFragmentRecommendFeedbackBinding.f77157p;
        Intrinsics.checkNotNullExpressionValue(ivStart3, "ivStart3");
        E0(ivStart3, i2 > 3);
        ImageView ivStart4 = h71xxFragmentRecommendFeedbackBinding.f77158v;
        Intrinsics.checkNotNullExpressionValue(ivStart4, "ivStart4");
        E0(ivStart4, i2 > 4);
        p0(i2 != 0);
    }

    private final void D0(EditText editText) {
        if (editText != null) {
            EditTextWatcherImp editTextWatcherImp = this.G;
            if (editTextWatcherImp != null) {
                editText.removeTextChangedListener(editTextWatcherImp);
            }
            editText.setOnFocusChangeListener(null);
        }
    }

    private final void E0(ImageView imageView, boolean z2) {
        if (z2) {
            imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.wenjuan_icon_star_press));
        } else {
            imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.wenjuan_icon_star));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F0(RecommendFeedBackFragment recommendFeedBackFragment) {
        Bundle arguments = recommendFeedBackFragment.getArguments();
        if (arguments != null) {
            return arguments.getInt(P, 1);
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0() {
        if (SquareAiRefreshHelper.f44714c.isDestroy()) {
            return;
        }
        p0(!TextUtils.isEmpty(StrUtil.trim4String(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w.getText().toString())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p0(boolean z2) {
        ((H71xxFragmentRecommendFeedbackBinding) W()).f77161y.setAlpha(z2 ? 1.0f : 0.3f);
        ((H71xxFragmentRecommendFeedbackBinding) W()).f77161y.setEnabled(z2);
    }

    private final String q0() {
        return (String) this.H.getValue();
    }

    private final int r0() {
        return ((Number) this.L.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s0() {
        InputUtil.hideInputMethod(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding) {
        ViewGroup.LayoutParams layoutParams = h71xxFragmentRecommendFeedbackBinding.f77161y.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = Math.min(((int) (AppUtil.getPhoneRealScreenHeight() * 0.68f)) - Ext4NumberKt.getDp4Int(460), Ext4NumberKt.getDp4Int(75));
        h71xxFragmentRecommendFeedbackBinding.f77161y.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(RecommendFeedBackFragment recommendFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        recommendFeedBackFragment.C0(1);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(RecommendFeedBackFragment recommendFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        recommendFeedBackFragment.C0(2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(RecommendFeedBackFragment recommendFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        recommendFeedBackFragment.C0(3);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(RecommendFeedBackFragment recommendFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        recommendFeedBackFragment.C0(4);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(RecommendFeedBackFragment recommendFeedBackFragment, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        recommendFeedBackFragment.C0(5);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding, EditText it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        h71xxFragmentRecommendFeedbackBinding.f77159w.setFocusable(true);
        h71xxFragmentRecommendFeedbackBinding.f77159w.setFocusableInTouchMode(true);
        h71xxFragmentRecommendFeedbackBinding.f77159w.requestFocus();
        InputUtil.showInputMethod(h71xxFragmentRecommendFeedbackBinding.f77159w);
        return Unit.f141676a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public void B(@Nullable Bundle bundle) {
        this.M = 0;
        final H71xxFragmentRecommendFeedbackBinding h71xxFragmentRecommendFeedbackBinding = (H71xxFragmentRecommendFeedbackBinding) W();
        h71xxFragmentRecommendFeedbackBinding.f77161y.post(new Runnable() { // from class: com.govee.base_h71xx.recommend.g
            @Override // java.lang.Runnable
            public final void run() {
                RecommendFeedBackFragment.t0(h71xxFragmentRecommendFeedbackBinding);
            }
        });
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77155d, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.u0(this.f77801c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.v0(this.f77803c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77156g, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.w0(this.f77805c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77157p, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.x0(this.f77807c, (ImageView) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77158v, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.y0(this.f77809c, (ImageView) obj);
            }
        }, 1, null);
        o0();
        EditTextWatcherImp editTextWatcherImp = new EditTextWatcherImp() { // from class: com.govee.base_h71xx.recommend.RecommendFeedBackFragment$initView$1$7
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Intrinsics.checkNotNullParameter(s2, "s");
                SquareAiRefreshHelper.f44714c.isDestroy();
            }
        };
        this.G = editTextWatcherImp;
        h71xxFragmentRecommendFeedbackBinding.f77159w.addTextChangedListener(editTextWatcherImp);
        StrUtil.setInputMax(h71xxFragmentRecommendFeedbackBinding.f77159w, 500);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77159w, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.z0(h71xxFragmentRecommendFeedbackBinding, (EditText) obj);
            }
        }, 1, null);
        Ext4ViewKt.clickWithTrigger$default(h71xxFragmentRecommendFeedbackBinding.f77161y, 0L, new Function1() { // from class: com.govee.base_h71xx.recommend.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RecommendFeedBackFragment.A0(h71xxFragmentRecommendFeedbackBinding, this, (TextView) obj);
            }
        }, 1, null);
    }

    @Override // com.govee.mvvm.BaseFragment, com.govee.mvvm.base.fragment.BaseVmDbFragment, com.govee.mvvm.base.fragment.BaseVmFragment
    public int C() {
        return com.govee.base_h71xx.R.layout.h71xx_fragment_recommend_feedback;
    }

    @Override // com.govee.mvvm.base.fragment.BaseVmFragment
    protected boolean V() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.mvvm.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        s0();
        D0(((H71xxFragmentRecommendFeedbackBinding) W()).f77159w);
        super.onDestroyView();
    }
}