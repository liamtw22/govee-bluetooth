package com.govee.base_h71xx.sku_base.shop;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.constant.PathBaseHome;
import com.govee.base2home.device.ISkuAccessoryService;
import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.component.SettingItemView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = PathBaseHome.B)
/* loaded from: classes9.dex */
public final class SkuAccessoryService implements ISkuAccessoryService {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private WeakReference<AppCompatActivity> f79118c;

    private final void d(String str, AppCompatActivity appCompatActivity, final SettingItemView settingItemView, final SettingItemView settingItemView2) {
        this.f79118c = new WeakReference<>(appCompatActivity);
        final SkuAccessoryMgr singletonHolder4Arg = SkuAccessoryMgr.f79115g.getInstance(str);
        singletonHolder4Arg.d().observe(appCompatActivity, new SkuAccessoryService$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.sku_base.shop.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkuAccessoryService.f(settingItemView, settingItemView2, (List) obj);
            }
        }));
        settingItemView.setContainerClickListener(new Function1() { // from class: com.govee.base_h71xx.sku_base.shop.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkuAccessoryService.g(singletonHolder4Arg, this, ((Boolean) obj).booleanValue());
            }
        });
        if (settingItemView2 != null) {
            settingItemView2.setContainerClickListener(new Function1() { // from class: com.govee.base_h71xx.sku_base.shop.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkuAccessoryService.h(singletonHolder4Arg, this, ((Boolean) obj).booleanValue());
                }
            });
        }
        singletonHolder4Arg.g();
    }

    static /* synthetic */ void e(SkuAccessoryService skuAccessoryService, String str, AppCompatActivity appCompatActivity, SettingItemView settingItemView, SettingItemView settingItemView2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            settingItemView2 = null;
        }
        skuAccessoryService.d(str, appCompatActivity, settingItemView, settingItemView2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(SettingItemView settingItemView, SettingItemView settingItemView2, List list) {
        if (list == null || list.isEmpty()) {
            settingItemView.setVisibility(8);
            if (settingItemView2 != null) {
                settingItemView2.setVisibility(8);
            }
        } else {
            settingItemView.setVisibility(0);
            if (settingItemView2 != null) {
                settingItemView2.setVisibility(0);
            }
        }
        ViewParent parent = settingItemView.getParent();
        if (parent != null) {
            parent.requestLayout();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(SkuAccessoryMgr skuAccessoryMgr, SkuAccessoryService skuAccessoryService, boolean z2) {
        WeakReference<AppCompatActivity> weakReference;
        AppCompatActivity appCompatActivity;
        List<Accessory> listE = skuAccessoryMgr.e();
        if (listE != null && (weakReference = skuAccessoryService.f79118c) != null && (appCompatActivity = weakReference.get()) != null) {
            new AccessoriesDialog(listE, appCompatActivity).show();
        }
        RecordUtilsKt.recordUseCount(ParamKey.s3, "times");
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(SkuAccessoryMgr skuAccessoryMgr, SkuAccessoryService skuAccessoryService, boolean z2) {
        WeakReference<AppCompatActivity> weakReference;
        AppCompatActivity appCompatActivity;
        List<Accessory> listE = skuAccessoryMgr.e();
        if (listE != null && (weakReference = skuAccessoryService.f79118c) != null && (appCompatActivity = weakReference.get()) != null) {
            new AccessoriesDialog(listE, appCompatActivity).show();
        }
        RecordUtilsKt.recordUseCount(ParamKey.s3, "times");
        return Unit.f141676a;
    }

    @SuppressLint({"ResourceType"})
    private final void i(View view, SettingItemView settingItemView, int i2) {
        WeakReference<AppCompatActivity> weakReference = this.f79118c;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        settingItemView.setId(199);
        settingItemView.setVisibility(8);
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.addView(settingItemView);
        if (viewGroup instanceof RelativeLayout) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = settingItemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.width = layoutParams2.width;
            layoutParams4.setMarginStart(UtlisKt.getDpInt(13.0f));
            layoutParams4.setMarginEnd(UtlisKt.getDpInt(13.0f));
            layoutParams4.topMargin = i2;
            layoutParams4.addRule(3, layoutParams2.getRule(3));
            layoutParams2.addRule(3, settingItemView.getId());
            return;
        }
        if (viewGroup instanceof ConstraintLayout) {
            ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            ViewGroup.LayoutParams layoutParams7 = settingItemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
            ((ViewGroup.MarginLayoutParams) layoutParams8).width = ((ViewGroup.MarginLayoutParams) layoutParams6).width;
            layoutParams8.setMarginStart(UtlisKt.getDpInt(13.0f));
            layoutParams8.setMarginEnd(UtlisKt.getDpInt(13.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = i2;
            layoutParams8.topToTop = layoutParams6.topToTop;
            layoutParams6.topToTop = settingItemView.getId();
        }
    }

    @Override // com.govee.base2home.device.ISkuAccessoryService
    public void attachSkuAccessory(@NotNull String sku, @NotNull SettingItemView skuAccessoryView, @NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(skuAccessoryView, "skuAccessoryView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        e(this, sku, activity, skuAccessoryView, null, 8, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, com.govee.ui.component.SettingItemView] */
    @Override // com.govee.base2home.device.ISkuAccessoryService
    public void insertSkuAccessory(@NotNull String sku, @NotNull View insertView4Top, @NotNull AppCompatActivity activity, boolean z2, boolean z5, @Nullable View view, int i2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(insertView4Top, "insertView4Top");
        Intrinsics.checkNotNullParameter(activity, "activity");
        SettingItemView.Companion companion = SettingItemView.W;
        SettingItemView settingItemViewA = companion.a(activity, z2, z5);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        i(insertView4Top, settingItemViewA, i2);
        if (view != null) {
            ?? A = companion.a(activity, z2, z5);
            i(view, A, i2);
            objectRef.element = A;
        }
        d(sku, activity, settingItemViewA, (SettingItemView) objectRef.element);
    }
}