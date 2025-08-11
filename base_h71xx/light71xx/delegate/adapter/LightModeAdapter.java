package com.govee.base_h71xx.light71xx.delegate.adapter;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUI;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUIType;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class LightModeAdapter extends BaseQuickAdapter<LightModeUI, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private LightModeUIType f77431a;

    public LightModeAdapter() {
        super(R.layout.h71xx_item_light_mode, null, 2, 0 == true ? 1 : 0);
        this.f77431a = LightModeUIType.UN_KNOWN;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseViewHolder holder, @NotNull LightModeUI item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) holder.getView(R.id.ivMode);
        TextView textView = (TextView) holder.getView(R.id.tvName);
        Ext4ViewKt.autoSize(imageView);
        Ext4ViewKt.autoSize(textView);
        ResUtil.setImageResource(imageView, item.getLightModeType() == this.f77431a ? item.getSelectedIcon() : item.getUnSelectedIcon());
        Ext4ViewKt.visibleByBoolean(textView, item.getShowName());
        textView.setText(ResUtil.getString(item.getStrRes()));
    }

    @NotNull
    public final LightModeUIType b() {
        return this.f77431a;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c(@NotNull LightModeUIType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f77431a = value;
        notifyDataSetChanged();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    protected BaseViewHolder createBaseViewHolder(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Ext4ViewKt.autoSize(view);
        return super.createBaseViewHolder(view);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    protected BaseViewHolder onCreateDefViewHolder(@NotNull ViewGroup parent, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Ext4ViewKt.autoSize(parent);
        return super.onCreateDefViewHolder(parent, i2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BaseViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Ext4ViewKt.autoSize(parent);
        return super.onCreateViewHolder(parent, i2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    protected BaseViewHolder createBaseViewHolder(@NotNull ViewGroup parent, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Ext4ViewKt.autoSize(parent);
        return super.createBaseViewHolder(parent, i2);
    }
}