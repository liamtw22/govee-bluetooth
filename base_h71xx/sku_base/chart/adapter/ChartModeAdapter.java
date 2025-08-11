package com.govee.base_h71xx.sku_base.chart.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemChartModeBinding;
import com.govee.base_h71xx.sku_base.chart.bean.ChartModeBean;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ChartModeAdapter extends BaseQuickAdapter<ChartModeBean, BaseDataBindingHolder<H71xxItemChartModeBinding>> {
    public ChartModeAdapter(@Nullable List<ChartModeBean> list) {
        super(R.layout.h71xx_item_chart_mode, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseDataBindingHolder<H71xxItemChartModeBinding> holder, @NotNull ChartModeBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        H71xxItemChartModeBinding h71xxItemChartModeBinding = (H71xxItemChartModeBinding) holder.getDataBinding();
        if (h71xxItemChartModeBinding != null) {
            ResUtil.setBackgroundColor(h71xxItemChartModeBinding.f77172c, item.getColorResId());
            h71xxItemChartModeBinding.f77173d.setText(item.getName());
        }
    }
}