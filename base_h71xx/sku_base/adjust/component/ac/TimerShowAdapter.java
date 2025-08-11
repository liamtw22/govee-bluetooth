package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfo;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerShowAdapter extends BaseQuickAdapter<TimerInfo, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f78137a;

    public TimerShowAdapter() {
        super(R.layout.h71xx_item_component_new_show_timer, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TimerShowAdapter timerShowAdapter, BaseViewHolder baseViewHolder, View view) {
        Function1<? super Integer, Unit> function1 = timerShowAdapter.f78137a;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(baseViewHolder.getBindingAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull final BaseViewHolder holder, @NotNull TimerInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tv_time_num, item.getDisplayTimeStr());
        holder.setText(R.id.tv_time_status, getContext().getString(item.getOpen() ? com.govee.ui.R.string.timer_status_cmd_des_open : com.govee.ui.R.string.timer_status_cmd_des_close));
        holder.setText(R.id.tv_timer_repeat, NumUtil.getRepeatStr(item.getRepeat()));
        ImageView imageView = (ImageView) holder.getView(R.id.iv_timer_switch);
        imageView.setImageDrawable(ResUtil.getDrawable(item.getEnable() ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerShowAdapter.c(this.f78193c, holder, view);
            }
        });
    }

    public final void d(@NotNull Function1<? super Integer, Unit> enableListener) {
        Intrinsics.checkNotNullParameter(enableListener, "enableListener");
        this.f78137a = enableListener;
    }
}