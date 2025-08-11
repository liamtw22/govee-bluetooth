package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseDelegateMultiAdapter;
import com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.util.NumUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.TimerSupport;
import com.govee.base_h71xx.sku_base.adjust.component.bean.TimerInfoV2;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class TimerShowV2Adapter extends BaseDelegateMultiAdapter<TimerInfoV2, BaseViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final Integer f78141a;

    /* renamed from: b, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f78142b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private String f78143c;

    public TimerShowV2Adapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TimerShowV2Adapter timerShowV2Adapter, BaseViewHolder baseViewHolder, View view) {
        Function1<? super Integer, Unit> function1 = timerShowV2Adapter.f78142b;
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
        textView.setText((!timerSupport.p(this.f78143c) || item.getMode() > 1) ? timerSupport.k(this.f78143c, item.getMode(), item.getModeValue()) : timerSupport.k(this.f78143c, 0, item.getModeValue()));
        Ext4ViewKt.visibleByBoolean(textView, item.getOpen() && !TextUtils.isEmpty(textView.getText()));
        holder.setText(R.id.tv_timer_repeat, NumUtil.getRepeatStr(item.getRepeat()));
        ImageView imageView = (ImageView) holder.getView(R.id.iv_timer_switch);
        imageView.setImageDrawable(ResUtil.getDrawable(item.getEnable() ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerShowV2Adapter.c(this.f78147c, holder, view);
            }
        });
        if (holder.getItemViewType() == 2) {
            holder.setGone(R.id.groupMode, !item.getOpen() || (item.getMode() == 0 && item.getModeValue() <= 0));
        }
        if (holder.getItemViewType() == 1) {
            String string = ResUtil.getString(com.govee.ui.R.string.h7142_light_ambient);
            holder.setText(R.id.tv_nightlight_status, string + "：" + getContext().getString(item.getNightLightSwitch() ? com.govee.ui.R.string.timer_status_cmd_des_open : com.govee.ui.R.string.timer_status_cmd_des_close));
        }
        if (holder.getItemViewType() == 2) {
            String string2 = ResUtil.getString(com.govee.ui.R.string.h7142_light_ambient);
            holder.setText(R.id.tv_nightlight_status, string2 + "：" + getContext().getString(item.getNightLightSwitch() ? com.govee.ui.R.string.timer_status_cmd_des_open : com.govee.ui.R.string.timer_status_cmd_des_close));
            String string3 = ResUtil.getString(com.govee.ui.R.string.h7143_rewu_label);
            holder.setText(R.id.tvRewu, string3 + "：" + getContext().getString(item.getRewuSwitch() ? com.govee.ui.R.string.timer_status_cmd_des_open : com.govee.ui.R.string.timer_status_cmd_des_close));
            holder.setGone(R.id.groupRewu, !item.getOpen() || 2 == item.getMode());
        }
    }

    @Nullable
    public final Integer d() {
        return this.f78141a;
    }

    public final void e(@NotNull Function1<? super Integer, Unit> enableListener) {
        Intrinsics.checkNotNullParameter(enableListener, "enableListener");
        this.f78142b = enableListener;
    }

    public final void f(@Nullable String str) {
        this.f78143c = str;
    }

    public /* synthetic */ TimerShowV2Adapter(Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num);
    }

    public TimerShowV2Adapter(@Nullable Integer num) {
        BaseMultiTypeDelegate<TimerInfoV2> baseMultiTypeDelegateAddItemType;
        BaseMultiTypeDelegate<TimerInfoV2> baseMultiTypeDelegateAddItemType2;
        super(null, 1, null);
        this.f78141a = num;
        setMultiTypeDelegate(new BaseMultiTypeDelegate<TimerInfoV2>() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.TimerShowV2Adapter.1
            {
                super(null, 1, null);
            }

            @Override // com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate
            public int getItemType(List<? extends TimerInfoV2> data, int i2) {
                Intrinsics.checkNotNullParameter(data, "data");
                Integer numD = TimerShowV2Adapter.this.d();
                if (numD != null) {
                    return numD.intValue();
                }
                TimerSupport timerSupport = TimerSupport.f78088a;
                String str = TimerShowV2Adapter.this.f78143c;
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
}