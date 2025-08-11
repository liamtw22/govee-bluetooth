package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.govee.base_h71xx.base.header.BaseHeaderInfo;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.Con4FontSize;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ConnectStatusUI extends LinearLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f76665c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76666d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView c(Context context) {
        return new ImageView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView d(Context context) {
        return new TextView(context);
    }

    private final TextView getTvBleStatus() {
        return (TextView) this.f76666d.getValue();
    }

    public final void e(@NotNull BaseHeaderInfo baseHeaderInfo) {
        Intrinsics.checkNotNullParameter(baseHeaderInfo, "baseHeaderInfo");
        if (baseHeaderInfo.c() == 1) {
            getIvBleStatus().setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_loose_red));
            getTvBleStatus().setTextColor(ResUtil.getColor(R.color.font_style_189_3_textColor));
            getTvBleStatus().setText(ResUtil.getString(R.string.bbq_connect_status_disconnect));
            return;
        }
        getTvBleStatus().setTextColor(ResUtil.getColor(R.color.font_style_189_2_textColor));
        getTvBleStatus().setText(ResUtil.getString(R.string.bbq_connect_status_connected));
        int iB = baseHeaderInfo.b();
        if (iB == 1) {
            getIvBleStatus().setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_bluetooth_white));
        } else {
            if (iB != 2) {
                return;
            }
            getIvBleStatus().setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_wifi_white));
        }
    }

    @NotNull
    public final ImageView getIvBleStatus() {
        return (ImageView) this.f76665c.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ConnectStatusUI(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConnectStatusUI(@NotNull final Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76665c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.o0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectStatusUI.c(context);
            }
        });
        this.f76666d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.p0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectStatusUI.d(context);
            }
        });
        setOrientation(0);
        setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtlisKt.getDpInt(14.0f), UtlisKt.getDpInt(14.0f));
        layoutParams.setMarginEnd(UtlisKt.getDpInt(4.0f));
        ResUtil.setImageResource(getIvBleStatus(), R.mipmap.new_control_icon_loose_red);
        getIvBleStatus().setLayoutParams(layoutParams);
        addView(getIvBleStatus());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        getTvBleStatus().setTextColor(ResUtil.getColor(R.color.font_style_189_3_textColor));
        getTvBleStatus().setTextSize(2, Con4FontSize.Companion.calculateFontSizeSp(R.dimen.font_style_189_3_textSize));
        getTvBleStatus().setLayoutParams(layoutParams2);
        addView(getTvBleStatus());
    }
}