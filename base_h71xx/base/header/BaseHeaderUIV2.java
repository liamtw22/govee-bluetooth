package com.govee.base_h71xx.base.header;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.sku_base.adjust.notify_event.SetSwitchEvent;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import com.liveeventbus.LiveEventBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseHeaderUIV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseHeaderUIV2.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIV2\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,203:1\n12#2,2:204\n*S KotlinDebug\n*F\n+ 1 BaseHeaderUIV2.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIV2\n*L\n101#1:204,2\n*E\n"})
/* loaded from: classes9.dex */
public class BaseHeaderUIV2 extends AbsHeadUI {

    @NotNull
    private AppCompatActivity f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private String f76552g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private String f76553h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private ConstraintLayout f76554i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private ImageView f76555j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private TextView f76556k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private ImageView f76557l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private TextView f76558m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private Group f76559n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f76560o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private ImageView f76561p;

    /* renamed from: q, reason: collision with root package name */
    @Nullable
    private ImageView f76562q;

    /* renamed from: r, reason: collision with root package name */
    @Nullable
    private ImageView f76563r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f76564s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private int[] f76565t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private BaseHeaderInfo f76566u;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f76567v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f76568w;

    public /* synthetic */ BaseHeaderUIV2(AppCompatActivity appCompatActivity, String str, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, str, i2, (i3 & 8) != 0 ? null : str2);
    }

    private final void f0(boolean z2) {
        if (z2) {
            ImageView imageView = this.f76561p;
            if (imageView != null) {
                Ext4ViewKt.visible(imageView);
            }
            ImageView imageView2 = this.f76562q;
            if (imageView2 != null) {
                Ext4ViewKt.visible(imageView2);
            }
            ImageView imageView3 = this.f76562q;
            if (imageView3 != null) {
                imageView3.setImageDrawable(ResUtil.getDrawable(this.f76565t[0]));
                return;
            }
            return;
        }
        ImageView imageView4 = this.f76561p;
        if (imageView4 != null) {
            Ext4ViewKt.visible(imageView4);
        }
        ImageView imageView5 = this.f76562q;
        if (imageView5 != null) {
            Ext4ViewKt.visible(imageView5);
        }
        ImageView imageView6 = this.f76562q;
        if (imageView6 != null) {
            imageView6.setImageDrawable(ResUtil.getDrawable(this.f76565t[1]));
        }
    }

    private final void g0() {
        h();
        BaseHeaderInfo baseHeaderInfo = this.f76566u;
        h0();
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        UtlisKt.logv(strG, "updateStatusUI () -> status : " + baseHeaderInfo.c() + " 》》opType : " + baseHeaderInfo.b());
        int iC = baseHeaderInfo.c();
        if (iC == 2) {
            f0(false);
            return;
        }
        if (iC == 3) {
            f0(true);
            return;
        }
        ImageView imageView = this.f76561p;
        if (imageView != null) {
            Ext4ViewKt.gone(imageView);
        }
        ImageView imageView2 = this.f76562q;
        if (imageView2 != null) {
            Ext4ViewKt.gone(imageView2);
        }
    }

    private final void h0() {
        ImageView imageView;
        BaseHeaderInfo baseHeaderInfo = this.f76566u;
        TextView textView = this.f76556k;
        if (textView != null) {
            textView.setText(baseHeaderInfo.a());
        }
        if (baseHeaderInfo.c() == 1) {
            ImageView imageView2 = this.f76557l;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_loose_red));
            }
            TextView textView2 = this.f76558m;
            if (textView2 != null) {
                textView2.setTextColor(ResUtil.getColor(R.color.font_style_189_3_textColor));
            }
            TextView textView3 = this.f76558m;
            if (textView3 != null) {
                textView3.setText(this.f.getString(R.string.bbq_connect_status_disconnect));
                return;
            }
            return;
        }
        TextView textView4 = this.f76558m;
        if (textView4 != null) {
            textView4.setTextColor(ResUtil.getColor(R.color.font_style_189_2_textColor));
        }
        TextView textView5 = this.f76558m;
        if (textView5 != null) {
            textView5.setText(this.f.getString(R.string.bbq_connect_status_connected));
        }
        int iB = baseHeaderInfo.b();
        if (iB != 1) {
            if (iB == 2 && (imageView = this.f76557l) != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_wifi_white));
                return;
            }
            return;
        }
        ImageView imageView3 = this.f76557l;
        if (imageView3 != null) {
            imageView3.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_bluetooth_white));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(BaseHeaderUIV2 baseHeaderUIV2) {
        baseHeaderUIV2.A();
        return Unit.f141676a;
    }

    public void A() {
        q();
        BaseHeaderInfo baseHeaderInfo = this.f76566u;
        if (baseHeaderInfo.c() == 3) {
            SetSwitchEvent.f78366b.a(false);
        } else if (baseHeaderInfo.c() == 2) {
            SetSwitchEvent.f78366b.a(true);
        }
    }

    public void B(int i2) {
    }

    @NotNull
    public final AppCompatActivity C() {
        return this.f;
    }

    @NotNull
    public final BaseHeaderInfo D() {
        return this.f76566u;
    }

    @Nullable
    public final Function1<Integer, Unit> E() {
        return this.f76567v;
    }

    @Nullable
    public final String F() {
        return this.f76553h;
    }

    @Nullable
    public final Group G() {
        return this.f76559n;
    }

    @Nullable
    public final ConstraintLayout H() {
        return this.f76554i;
    }

    public final boolean I() {
        return this.f76560o;
    }

    @Nullable
    public final ImageView J() {
        return this.f76562q;
    }

    @Nullable
    public final ImageView K() {
        return this.f76561p;
    }

    @Nullable
    public final ImageView L() {
        return this.f76563r;
    }

    @Nullable
    public final String M() {
        return this.f76552g;
    }

    @NotNull
    public final int[] N() {
        return this.f76565t;
    }

    @Nullable
    public final ImageView O() {
        return this.f76555j;
    }

    public final boolean P() {
        return this.f76564s;
    }

    public final void Q(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.f = appCompatActivity;
    }

    public final void R(@NotNull BaseHeaderInfo baseHeaderInfo) {
        Intrinsics.checkNotNullParameter(baseHeaderInfo, "<set-?>");
        this.f76566u = baseHeaderInfo;
    }

    public final void S(@Nullable Function1<? super Integer, Unit> function1) {
        this.f76567v = function1;
    }

    public final void T(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76567v = listener;
    }

    public final void U(@Nullable String str) {
        this.f76553h = str;
    }

    public final void V(@Nullable Group group) {
        this.f76559n = group;
    }

    public final void W(@Nullable ConstraintLayout constraintLayout) {
        this.f76554i = constraintLayout;
    }

    public final void X(boolean z2) {
        this.f76560o = z2;
    }

    public final void Y(@Nullable ImageView imageView) {
        this.f76562q = imageView;
    }

    public final void Z(@Nullable ImageView imageView) {
        this.f76561p = imageView;
    }

    public final void a0(@Nullable ImageView imageView) {
        this.f76563r = imageView;
    }

    public final void b0(boolean z2) {
        this.f76564s = z2;
    }

    public final void c0(@Nullable String str) {
        this.f76552g = str;
    }

    public final void d0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f76565t = iArr;
    }

    public final void e0(@Nullable ImageView imageView) {
        this.f76555j = imageView;
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void s() {
        View viewE = e();
        if (viewE != null) {
            this.f76554i = (ConstraintLayout) viewE.findViewById(com.govee.base_h71xx.R.id.header_container);
            this.f76555j = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.top_bg);
            this.f76556k = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_header_title);
            this.f76557l = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_ble_status);
            this.f76558m = (TextView) viewE.findViewById(com.govee.base_h71xx.R.id.tv_ble_status);
            this.f76559n = (Group) viewE.findViewById(com.govee.base_h71xx.R.id.group_normal_work);
            this.f76561p = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_switch_bg);
            this.f76563r = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_uiv1_bg);
            ImageView imageView = (ImageView) viewE.findViewById(com.govee.base_h71xx.R.id.iv_switch);
            this.f76562q = imageView;
            if (imageView != null) {
                Ext4ViewKt.clickDelay(imageView, 600L, new Function0() { // from class: com.govee.base_h71xx.base.header.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BaseHeaderUIV2.z(this.f76578c);
                    }
                });
            }
        }
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void w(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f76566u.d(title);
        TextView textView = this.f76556k;
        if (textView != null) {
            textView.setText(title);
        }
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void x(int i2, int i3, boolean z2) {
        String str;
        this.f76566u.f(i3);
        this.f76566u.e(i2);
        if (this.f76564s != z2 && (str = this.f76553h) != null && str.length() > 0) {
            LiveEventBus.get(BusKey.f79069a.a(this.f76552g, this.f76553h), Boolean.class).g(Boolean.valueOf(z2));
        }
        this.f76564s = z2;
        g0();
        if (this.f76568w) {
            if (i2 == 1 || i2 == 2) {
                this.f76568w = false;
                B(i3);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHeaderUIV2(@NotNull AppCompatActivity ac, @Nullable String str, int i2, @Nullable String str2) {
        super(ac, i2);
        Intrinsics.checkNotNullParameter(ac, "ac");
        this.f = ac;
        this.f76552g = str;
        this.f76553h = str2;
        this.f76565t = new int[]{R.mipmap.new_h7121_icon_swtich_on, R.mipmap.new_h7130_icon_swtich_off};
        this.f76566u = new BaseHeaderInfo(1, 0, null, 6, null);
        this.f76568w = true;
    }
}