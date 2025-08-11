package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.sku_base.adjust.component.bean.LightRgbData;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.share.ShareUtilsKt;
import com.govee.ui.component.ColorSeekbarV1;
import com.govee.ui.component.LinearProgressSeekBarV1;
import com.ihoment.base2app.util.ResUtil;
import com.zhy.android.percent.support.PercentLayoutHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nComponentLightRGBV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentLightRGBV2.kt\ncom/govee/base_h71xx/sku_base/adjust/component/view/ComponentLightRGBV2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes9.dex */
public final class ComponentLightRGBV2 {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final View f78273a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private LightRgbData f78274b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private View f78275c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private ImageView f78276d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private Group f78277e;

    @Nullable
    private TextView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private LinearProgressSeekBarV1 f78278g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private Group f78279h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private ColorSeekbarV1 f78280i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private Function1<? super LightRgbData, Unit> f78281j;

    public ComponentLightRGBV2(@NotNull Context context, @Nullable View view, @NotNull LightRgbData lightRGB) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lightRGB, "lightRGB");
        this.f78273a = view;
        this.f78274b = lightRGB;
        c();
    }

    private final void e() {
        ImageView imageView = this.f78276d;
        if (imageView != null) {
            Ext4ViewKt.clickDelay$default(imageView, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComponentLightRGBV2.f(this.f78334c);
                }
            }, 1, null);
        }
        LinearProgressSeekBarV1 linearProgressSeekBarV1 = this.f78278g;
        if (linearProgressSeekBarV1 != null) {
            linearProgressSeekBarV1.setListener(new LinearProgressSeekBarV1.ISeekBarListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.ComponentLightRGBV2$initListener$2
                @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListener
                @SuppressLint({"SetTextI18n"})
                public void onProgressChangeEnd(int i2) {
                    LightRgbData lightRgbDataD = this.f78282c.d();
                    if (i2 == 0) {
                        i2 = 1;
                    }
                    lightRgbDataD.setBrightness(i2);
                    TextView textView = this.f78282c.f;
                    if (textView != null) {
                        textView.setText(this.f78282c.d().getBrightness() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
                    }
                    Function1 function1 = this.f78282c.f78281j;
                    if (function1 != null) {
                        function1.invoke(this.f78282c.d());
                    }
                }

                @Override // com.govee.ui.component.LinearProgressSeekBarV1.ISeekBarListener
                public void onProgressUser(int i2) {
                    String str;
                    TextView textView = this.f78282c.f;
                    if (textView != null) {
                        if (i2 == 0) {
                            str = "1%";
                        } else {
                            str = i2 + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT;
                        }
                        textView.setText(str);
                    }
                }
            });
        }
        ColorSeekbarV1 colorSeekbarV1 = this.f78280i;
        if (colorSeekbarV1 != null) {
            colorSeekbarV1.setListener(new ColorSeekbarV1.ColorSeekBarListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.l
                @Override // com.govee.ui.component.ColorSeekbarV1.ColorSeekBarListener
                public final void onColorChanging(int i2, int i3, int i5) {
                    ComponentLightRGBV2.g(this.f78335a, i2, i3, i5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(ComponentLightRGBV2 componentLightRGBV2) {
        Function1<? super LightRgbData, Unit> function1 = componentLightRGBV2.f78281j;
        if (function1 != null) {
            LightRgbData lightRgbData = componentLightRGBV2.f78274b;
            lightRgbData.setLightOn(!lightRgbData.isLightOn());
            function1.invoke(lightRgbData);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(ComponentLightRGBV2 componentLightRGBV2, int i2, int i3, int i5) {
        if (i5 == 1) {
            componentLightRGBV2.f78274b.setRgbValue(i2);
            Function1<? super LightRgbData, Unit> function1 = componentLightRGBV2.f78281j;
            if (function1 != null) {
                function1.invoke(componentLightRGBV2.f78274b);
            }
        }
    }

    public static /* synthetic */ void setClickAble$default(ComponentLightRGBV2 componentLightRGBV2, boolean z2, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.3f;
        }
        componentLightRGBV2.h(z2, f);
    }

    public final void c() {
        View view = this.f78273a;
        if (view != null) {
            this.f78275c = view.findViewById(R.id.container_light_rgb);
            this.f78276d = (ImageView) view.findViewById(R.id.iv_light_rgb_switch_ext1);
            this.f78277e = (Group) view.findViewById(R.id.group_light_rgb_brightness);
            this.f78279h = (Group) view.findViewById(R.id.group_light_rgb_color);
            this.f = (TextView) view.findViewById(R.id.tv_light_rgb_brightness);
            this.f78278g = (LinearProgressSeekBarV1) view.findViewById(R.id.sb_light_rgb_brightness);
            this.f78280i = (ColorSeekbarV1) view.findViewById(R.id.sb_light_rgb_color);
            e();
        }
    }

    @NotNull
    public final LightRgbData d() {
        return this.f78274b;
    }

    public final void h(boolean z2, float f) {
        Ext4ViewKt.setAlphaClickByBoolean(this.f78275c, z2, f);
    }

    public final void i(@NotNull LightRgbData lightRgbData) {
        Intrinsics.checkNotNullParameter(lightRgbData, "<set-?>");
        this.f78274b = lightRgbData;
    }

    public final void j(@NotNull Function1<? super LightRgbData, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78281j = callback;
    }

    @SuppressLint({"SetTextI18n"})
    public final void k(@NotNull LightRgbData lightRgbData) {
        Intrinsics.checkNotNullParameter(lightRgbData, "lightRgbData");
        UtlisKt.logd(ShareUtilsKt.f131686a, "update " + lightRgbData);
        this.f78274b = lightRgbData;
        LinearProgressSeekBarV1 linearProgressSeekBarV1 = this.f78278g;
        if (linearProgressSeekBarV1 != null) {
            linearProgressSeekBarV1.setProgress(lightRgbData.getBrightness());
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(lightRgbData.getBrightness() + PercentLayoutHelper.PercentLayoutInfo.BASEMODE.PERCENT);
        }
        ColorSeekbarV1 colorSeekbarV1 = this.f78280i;
        if (colorSeekbarV1 != null) {
            colorSeekbarV1.setColor(lightRgbData.getRgbValue());
        }
        Group group = this.f78277e;
        if (group != null) {
            Ext4ViewKt.visibleByBoolean(group, lightRgbData.isLightOn());
        }
        Group group2 = this.f78279h;
        if (group2 != null) {
            Ext4ViewKt.visibleByBoolean(group2, lightRgbData.isLightOn());
        }
        ImageView imageView = this.f78276d;
        if (imageView != null) {
            imageView.setImageDrawable(ResUtil.getDrawable(lightRgbData.isLightOn() ? com.govee.ui.R.mipmap.new_public_btn_switch_on : com.govee.ui.R.mipmap.new_public_btn_switch_off));
        }
    }

    public /* synthetic */ ComponentLightRGBV2(Context context, View view, LightRgbData lightRgbData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, view, (i2 & 4) != 0 ? new LightRgbData(false, 0, 0, false, 15, null) : lightRgbData);
    }
}