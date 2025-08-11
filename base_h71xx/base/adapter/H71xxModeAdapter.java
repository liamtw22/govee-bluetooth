package com.govee.base_h71xx.base.adapter;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemModeBinding;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxModeAdapter extends BaseQuickAdapter<ModeData, BaseDataBindingHolder<H71xxItemModeBinding>> {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f76138c = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f76139d = 3;

    /* renamed from: e, reason: collision with root package name */
    public static final int f76140e = 4;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private GridLayoutManager f76141a;

    /* renamed from: b, reason: collision with root package name */
    private int f76142b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H71xxModeAdapter(@NotNull GridLayoutManager gridManager) {
        super(R.layout.h71xx_item_mode, null, 2, null);
        Intrinsics.checkNotNullParameter(gridManager, "gridManager");
        this.f76141a = gridManager;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseDataBindingHolder<H71xxItemModeBinding> holder, @NotNull ModeData item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        H71xxItemModeBinding h71xxItemModeBinding = (H71xxItemModeBinding) holder.getDataBinding();
        if (h71xxItemModeBinding != null) {
            int spanCount = this.f76141a.getSpanCount();
            ViewGroup.LayoutParams layoutParams = h71xxItemModeBinding.f77200g.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.LayoutParams layoutParams2 = (GridLayoutManager.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = Ext4NumberKt.getDp4Int(spanCount == 3 ? 90 : 70);
            if (spanCount == 4) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = Ext4NumberKt.getDp4Int(6.5f);
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = Ext4NumberKt.getDp4Int(6.5f);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = Ext4NumberKt.getDp4Int(12);
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = Ext4NumberKt.getDp4Int(12);
            }
            h71xxItemModeBinding.f77200g.setLayoutParams(layoutParams2);
            h71xxItemModeBinding.f77199d.setImageDrawable(ResUtil.getDrawable(item.getImg()));
            h71xxItemModeBinding.f.setText(ResUtil.getString(item.getContent()));
            boolean z2 = item.getMode() == this.f76142b;
            h71xxItemModeBinding.f77199d.setSelected(z2);
            h71xxItemModeBinding.f.setSelected(z2);
            h71xxItemModeBinding.f77198c.setSelected(z2);
            Ext4ViewKt.setAlphaClickByBoolean$default(h71xxItemModeBinding.getRoot(), item.isClick(), 0.0f, 4, (Object) null);
        }
    }

    public final int b() {
        return this.f76142b;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c(int i2) {
        this.f76142b = i2;
        notifyDataSetChanged();
    }
}