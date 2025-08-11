package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseDelegateMultiAdapter;
import com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.component.TimerSupport;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerShowAdapterV2 extends BaseDelegateMultiAdapter<TimerInfoV2, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f78138a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private String f78139b;

    public TimerShowAdapterV2() {
        BaseMultiTypeDelegate<TimerInfoV2> baseMultiTypeDelegateAddItemType;
        BaseMultiTypeDelegate<TimerInfoV2> baseMultiTypeDelegateAddItemType2;
        super(null, 1, null);
        setMultiTypeDelegate(new BaseMultiTypeDelegate<TimerInfoV2>() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.TimerShowAdapterV2.1
            {
                super(null, 1, null);
            }

            @Override // com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate
            public int getItemType(List<? extends TimerInfoV2> data, int i2) {
                Intrinsics.checkNotNullParameter(data, "data");
                TimerSupport timerSupport = TimerSupport.f78088a;
                String str = TimerShowAdapterV2.this.f78139b;
                if (str == null) {
                    str = "";
                }
                return timerSupport.n(str);
            }
        });
        BaseMultiTypeDelegate<TimerInfoV2> multiTypeDelegate = getMultiTypeDelegate();
        if (multiTypeDelegate == null || (baseMultiTypeDelegateAddItemType = multiTypeDelegate.addItemType(0, R.layout.h71xx_item_component_new_show_timer_v2)) == null || (baseMultiTypeDelegateAddItemType2 = baseMultiTypeDelegateAddItemType.addItemType(1, R.layout.h71xx_item_component_showtimer_nightlight)) == null) {
            return;
        }
        baseMultiTypeDelegateAddItemType2.addItemType(2, R.layout.h71xx_item_showtimer_night_rewu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TimerShowAdapterV2 timerShowAdapterV2, BaseViewHolder baseViewHolder, View view) {
        Function1<? super Integer, Unit> function1 = timerShowAdapterV2.f78138a;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(baseViewHolder.getBindingAdapterPosition()));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull final BaseViewHolder holder, @NotNull TimerInfoV2 item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setText(R.id.tv_time_num, item.getDisplayTimeStr());
        holder.setText(R.id.tv_time_status, getContext().getString(item.getOpen() ? com.govee.ui.R.string.timer_status_cmd_des_open : com.govee.ui.R.string.timer_status_cmd_des_close));
        TextView textView = (TextView) holder.getView(R.id.tv_mode);
        TimerSupport timerSupport = TimerSupport.f78088a;
        textView.setText((!timerSupport.p(this.f78139b) || item.getMode() > 1) ? item.getMode() == BleProtocolConstants.f77953a.f0() ? ResUtil.getString(com.govee.ui.R.string.humidity_4_h7141_auto) : timerSupport.i((item.getMode() * 1000) + item.getModeValue()) : timerSupport.i(item.getModeValue()));
        Ext4ViewKt.visibleByBoolean(textView, item.getOpen());
        holder.setText(R.id.tv_timer_repeat, NumUtil.getRepeatStr(item.getRepeat()));
        ImageView imageView = (ImageView) holder.getView(R.id.iv_timer_switch);
        imageView.setImageDrawable(ResUtil.getDrawable(item.getEnable() ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerShowAdapterV2.c(this.f78196c, holder, view);
            }
        });
    }

    public final void d(@NotNull Function1<? super Integer, Unit> enableListener) {
        Intrinsics.checkNotNullParameter(enableListener, "enableListener");
        this.f78138a = enableListener;
    }

    public final void e(@Nullable String str) {
        this.f78139b = str;
    }
}