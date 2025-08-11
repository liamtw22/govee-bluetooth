package com.govee.base_h71xx.base.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.govee.base2home.custom.CodeBanner;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.adapter.ViewpagerFragAdapter;
import com.govee.base_h71xx.base.fragment.BaseFragment;
import com.ihoment.base2app.util.AppUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ViewpagerDialog extends AlertDialog {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f76413c;

    /* renamed from: d, reason: collision with root package name */
    private final int f76414d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f76415g;

    /* renamed from: p, reason: collision with root package name */
    private int f76416p;

    /* renamed from: v, reason: collision with root package name */
    private ViewPager2 f76417v;

    /* renamed from: w, reason: collision with root package name */
    private CodeBanner f76418w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private List<BaseFragment> f76419x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private ViewpagerFragAdapter f76420y;

    public /* synthetic */ ViewpagerDialog(FragmentActivity fragmentActivity, int i2, boolean z2, int i3, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i6 & 2) != 0 ? R.layout.h71xx_dialog_viewpager : i2, (i6 & 4) != 0 ? true : z2, (i6 & 8) != 0 ? AppUtil.getScreenHeight() : i3, (i6 & 16) != 0 ? 80 : i5);
    }

    private final void e(View view) {
        if (view != null) {
            this.f76417v = (ViewPager2) view.findViewById(R.id.dialog_view_pager);
            CodeBanner codeBanner = (CodeBanner) view.findViewById(R.id.dialog_indicator_list);
            this.f76418w = codeBanner;
            ViewPager2 viewPager2 = null;
            if (codeBanner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
                codeBanner = null;
            }
            Ext4ViewKt.visibleByBoolean(codeBanner, this.f);
            this.f76420y = new ViewpagerFragAdapter(this.f76413c, this.f76419x);
            ViewPager2 viewPager22 = this.f76417v;
            if (viewPager22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager22 = null;
            }
            viewPager22.setAdapter(this.f76420y);
            CodeBanner codeBanner2 = this.f76418w;
            if (codeBanner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
                codeBanner2 = null;
            }
            codeBanner2.e(this.f76419x.size());
            ViewPager2 viewPager23 = this.f76417v;
            if (viewPager23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager2 = viewPager23;
            }
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.govee.base_h71xx.base.dialog.ViewpagerDialog$initView$1$1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i2) {
                    super.onPageSelected(i2);
                    CodeBanner codeBanner3 = this.f76421a.f76418w;
                    CodeBanner codeBanner4 = null;
                    if (codeBanner3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
                        codeBanner3 = null;
                    }
                    codeBanner3.f(i2);
                    CodeBanner codeBanner5 = this.f76421a.f76418w;
                    if (codeBanner5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewIndicator");
                    } else {
                        codeBanner4 = codeBanner5;
                    }
                    Ext4ViewKt.visibleByBoolean(codeBanner4, this.f76421a.f76419x.size() - 1 != i2);
                }
            });
        }
    }

    public final void a(int i2) {
        if (i2 < this.f76419x.size()) {
            ViewPager2 viewPager2 = this.f76417v;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(i2, true);
        }
    }

    @NotNull
    public final FragmentActivity b() {
        return this.f76413c;
    }

    public final int c() {
        return this.f76414d;
    }

    public final void d() {
        dismiss();
        ViewPager2 viewPager2 = this.f76417v;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(0);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void f(@NotNull List<BaseFragment> fragmentList) {
        Intrinsics.checkNotNullParameter(fragmentList, "fragmentList");
        this.f76419x = fragmentList;
        ViewpagerFragAdapter viewpagerFragAdapter = this.f76420y;
        if (viewpagerFragAdapter != null) {
            viewpagerFragAdapter.b(fragmentList);
        }
        ViewpagerFragAdapter viewpagerFragAdapter2 = this.f76420y;
        if (viewpagerFragAdapter2 != null) {
            viewpagerFragAdapter2.notifyDataSetChanged();
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(this.f76414d, (ViewGroup) null);
        setContentView(viewInflate);
        e(viewInflate);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = AppUtil.getScreenWidth();
            attributes.height = this.f76415g;
            attributes.gravity = this.f76416p;
            attributes.dimAmount = 0.8f;
            window.setBackgroundDrawableResource(android.R.color.transparent);
            setCanceledOnTouchOutside(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewpagerDialog(@NotNull FragmentActivity activity, int i2, boolean z2, int i3, int i5) {
        super(activity, com.ihoment.base2app.R.style.BottomSheetDialogStyle);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f76413c = activity;
        this.f76414d = i2;
        this.f = z2;
        this.f76415g = i3;
        this.f76416p = i5;
        this.f76419x = new ArrayList();
    }
}