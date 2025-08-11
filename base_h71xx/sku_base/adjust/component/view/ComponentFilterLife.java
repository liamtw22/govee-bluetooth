package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.view.AbsComponentContainer;
import com.govee.base_h71xx.sku_base.adjust.component.bean.AirQualityInfo;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentFilterLife extends AbsComponentContainer {

    @Nullable
    private TextView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ImageView f78265g;

    /* renamed from: h, reason: collision with root package name */
    @NotNull
    private AirQualityInfo f78266h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentFilterLife(@NotNull Context context, @Nullable View view) {
        super(context, view);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f78266h = new AirQualityInfo(0, 0, 0, 7, null);
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public int f() {
        return R.id.container_filter_life;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public boolean i() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.view.AbsComponentContainer
    public void j() {
        View viewE = e();
        this.f = viewE != null ? (TextView) viewE.findViewById(R.id.tv_filter_life_hint) : null;
        View viewE2 = e();
        this.f78265g = viewE2 != null ? (ImageView) viewE2.findViewById(R.id.iv_filter_life_icon) : null;
    }

    public final void r(int i2) {
        if (i2 > 0) {
            if (1 > i2 || i2 >= 6) {
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_100_1_textColor));
                }
            } else {
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_15_6_textColor));
                }
            }
            ImageView imageView = this.f78265g;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_control_icon_mini_filter_life));
            }
        } else {
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_100_2_textColor));
            }
            ImageView imageView2 = this.f78265g;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_control_icon_mini_filter_life_over));
            }
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setText(ResUtil.getStringFormat(com.govee.ui.R.string.h7122_auto_filter_life_leave, i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT));
        }
    }

    public final void s(@NotNull AirQualityInfo airQualityInfo) {
        Intrinsics.checkNotNullParameter(airQualityInfo, "airQualityInfo");
        this.f78266h = airQualityInfo;
        if (airQualityInfo.g() > 0) {
            int iG = airQualityInfo.g();
            if (1 > iG || iG >= 6) {
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_100_1_textColor));
                }
            } else {
                TextView textView2 = this.f;
                if (textView2 != null) {
                    textView2.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_15_6_textColor));
                }
            }
            ImageView imageView = this.f78265g;
            if (imageView != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_control_icon_mini_filter_life));
            }
        } else {
            TextView textView3 = this.f;
            if (textView3 != null) {
                textView3.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_100_2_textColor));
            }
            ImageView imageView2 = this.f78265g;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(com.govee.ui.R.mipmap.new_control_icon_mini_filter_life_over));
            }
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setText(ResUtil.getStringFormat(com.govee.ui.R.string.h7122_auto_filter_life_leave, airQualityInfo.g() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT));
        }
    }
}