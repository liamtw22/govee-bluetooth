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

@SourceDebugExtension({"SMAP\nBaseHeaderUIDynamics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseHeaderUIDynamics.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIDynamics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,290:1\n1#2:291\n12#3,2:292\n*S KotlinDebug\n*F\n+ 1 BaseHeaderUIDynamics.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIDynamics\n*L\n187#1:292,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseHeaderUIDynamics extends AbsHeadUI {

    @NotNull
    private AppCompatActivity f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private String f76517g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private String f76518h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private ConstraintLayout f76519i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private ImageView f76520j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    private TextView f76521k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    private ImageView f76522l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private TextView f76523m;

    /* renamed from: n, reason: collision with root package name */
    @Nullable
    private Group f76524n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f76525o;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private ImageView f76526p;

    /* renamed from: q, reason: collision with root package name */
    @Nullable
    private ImageView f76527q;

    /* renamed from: r, reason: collision with root package name */
    @Nullable
    private ImageView f76528r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f76529s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    private int[] f76530t;

    /* renamed from: u, reason: collision with root package name */
    @NotNull
    private BaseHeaderInfo f76531u;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f76532v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f76533w;

    public static final class IdsChain {

        /* renamed from: j, reason: collision with root package name */
        @NotNull
        public static final Companion f76534j = new Companion(null);

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private Integer f76535a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private Integer f76536b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private Integer f76537c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        private Integer f76538d;

        /* renamed from: e, reason: collision with root package name */
        @Nullable
        private Integer f76539e;

        @Nullable
        private Integer f;

        /* renamed from: g, reason: collision with root package name */
        @Nullable
        private Integer f76540g;

        /* renamed from: h, reason: collision with root package name */
        @Nullable
        private Integer f76541h;

        /* renamed from: i, reason: collision with root package name */
        @Nullable
        private Integer f76542i;

        public static final class BleIv {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76543a;

            public BleIv(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76543a = builder;
            }

            @NotNull
            public final BleTv a(@Nullable Integer num) {
                this.f76543a.j(num);
                return new BleTv(this.f76543a);
            }
        }

        public static final class BleTv {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76544a;

            public BleTv(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76544a = builder;
            }

            @NotNull
            public final GroupNormalWork a(@Nullable Integer num) {
                this.f76544a.k(num);
                return new GroupNormalWork(this.f76544a);
            }
        }

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final HeaderContainer a() {
                return new HeaderContainer(new IdsChain(null));
            }

            private Companion() {
            }
        }

        public static final class GroupNormalWork {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76545a;

            public GroupNormalWork(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76545a = builder;
            }

            @NotNull
            public final SwitchBg a(@Nullable Integer num) {
                this.f76545a.l(num);
                return new SwitchBg(this.f76545a);
            }
        }

        public static final class HeaderContainer {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76546a;

            public HeaderContainer(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76546a = builder;
            }

            @NotNull
            public final TopBg a(@Nullable Integer num) {
                this.f76546a.m(num);
                return new TopBg(this.f76546a);
            }
        }

        public static final class Switch {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76547a;

            public Switch(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76547a = builder;
            }

            @NotNull
            public final UiV1Bg a(@Nullable Integer num) {
                this.f76547a.o(num);
                return new UiV1Bg(this.f76547a);
            }
        }

        public static final class SwitchBg {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76548a;

            public SwitchBg(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76548a = builder;
            }

            @NotNull
            public final Switch a(@Nullable Integer num) {
                this.f76548a.n(num);
                return new Switch(this.f76548a);
            }
        }

        public static final class Title {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76549a;

            public Title(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76549a = builder;
            }

            @NotNull
            public final BleIv a(@Nullable Integer num) {
                this.f76549a.p(num);
                return new BleIv(this.f76549a);
            }
        }

        public static final class TopBg {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76550a;

            public TopBg(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76550a = builder;
            }

            @NotNull
            public final Title a(@Nullable Integer num) {
                this.f76550a.q(num);
                return new Title(this.f76550a);
            }
        }

        public static final class UiV1Bg {

            /* renamed from: a, reason: collision with root package name */
            @NotNull
            private final IdsChain f76551a;

            public UiV1Bg(@NotNull IdsChain builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.f76551a = builder;
            }

            @NotNull
            public final IdsChain a(@Nullable Integer num) {
                this.f76551a.r(num);
                return this.f76551a;
            }
        }

        public /* synthetic */ IdsChain(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final Integer a() {
            return this.f76538d;
        }

        @Nullable
        public final Integer b() {
            return this.f76539e;
        }

        @Nullable
        public final Integer c() {
            return this.f;
        }

        @Nullable
        public final Integer d() {
            return this.f76535a;
        }

        @Nullable
        public final Integer e() {
            return this.f76540g;
        }

        @Nullable
        public final Integer f() {
            return this.f76541h;
        }

        @Nullable
        public final Integer g() {
            return this.f76537c;
        }

        @Nullable
        public final Integer h() {
            return this.f76536b;
        }

        @Nullable
        public final Integer i() {
            return this.f76542i;
        }

        public final void j(@Nullable Integer num) {
            this.f76538d = num;
        }

        public final void k(@Nullable Integer num) {
            this.f76539e = num;
        }

        public final void l(@Nullable Integer num) {
            this.f = num;
        }

        public final void m(@Nullable Integer num) {
            this.f76535a = num;
        }

        public final void n(@Nullable Integer num) {
            this.f76540g = num;
        }

        public final void o(@Nullable Integer num) {
            this.f76541h = num;
        }

        public final void p(@Nullable Integer num) {
            this.f76537c = num;
        }

        public final void q(@Nullable Integer num) {
            this.f76536b = num;
        }

        public final void r(@Nullable Integer num) {
            this.f76542i = num;
        }

        private IdsChain() {
        }
    }

    public /* synthetic */ BaseHeaderUIDynamics(AppCompatActivity appCompatActivity, String str, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, str, i2, (i3 & 8) != 0 ? null : str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(BaseHeaderUIDynamics baseHeaderUIDynamics) {
        baseHeaderUIDynamics.B();
        return Unit.f141676a;
    }

    private final void S() {
        IdsChain idsChainZ = z();
        View viewE = e();
        if (viewE != null) {
            Integer numD = idsChainZ.d();
            if (numD != null) {
                this.f76519i = (ConstraintLayout) viewE.findViewById(numD.intValue());
            }
            Integer numH = idsChainZ.h();
            if (numH != null) {
                this.f76520j = (ImageView) viewE.findViewById(numH.intValue());
            }
            Integer numG = idsChainZ.g();
            if (numG != null) {
                this.f76521k = (TextView) viewE.findViewById(numG.intValue());
            }
            Integer numA = idsChainZ.a();
            if (numA != null) {
                this.f76522l = (ImageView) viewE.findViewById(numA.intValue());
            }
            Integer numB = idsChainZ.b();
            if (numB != null) {
                this.f76523m = (TextView) viewE.findViewById(numB.intValue());
            }
            Integer numC = idsChainZ.c();
            if (numC != null) {
                this.f76524n = (Group) viewE.findViewById(numC.intValue());
            }
            Integer numE = idsChainZ.e();
            if (numE != null) {
                this.f76526p = (ImageView) viewE.findViewById(numE.intValue());
            }
            Integer numI = idsChainZ.i();
            if (numI != null) {
                this.f76528r = (ImageView) viewE.findViewById(numI.intValue());
            }
            Integer numF = idsChainZ.f();
            if (numF != null) {
                this.f76527q = (ImageView) viewE.findViewById(numF.intValue());
            }
        }
    }

    private final void l0(boolean z2) {
        if (z2) {
            ImageView imageView = this.f76526p;
            if (imageView != null) {
                Ext4ViewKt.visible(imageView);
            }
            ImageView imageView2 = this.f76527q;
            if (imageView2 != null) {
                Ext4ViewKt.visible(imageView2);
            }
            ImageView imageView3 = this.f76527q;
            if (imageView3 != null) {
                imageView3.setImageDrawable(ResUtil.getDrawable(this.f76530t[0]));
                return;
            }
            return;
        }
        ImageView imageView4 = this.f76526p;
        if (imageView4 != null) {
            Ext4ViewKt.visible(imageView4);
        }
        ImageView imageView5 = this.f76527q;
        if (imageView5 != null) {
            Ext4ViewKt.visible(imageView5);
        }
        ImageView imageView6 = this.f76527q;
        if (imageView6 != null) {
            imageView6.setImageDrawable(ResUtil.getDrawable(this.f76530t[1]));
        }
    }

    private final void m0() {
        h();
        BaseHeaderInfo baseHeaderInfo = this.f76531u;
        n0();
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        UtlisKt.logv(strG, "updateStatusUI () -> status : " + baseHeaderInfo.c() + " 》》opType : " + baseHeaderInfo.b());
        int iC = baseHeaderInfo.c();
        if (iC == 2) {
            l0(false);
            return;
        }
        if (iC == 3) {
            l0(true);
            return;
        }
        ImageView imageView = this.f76526p;
        if (imageView != null) {
            Ext4ViewKt.gone(imageView);
        }
        ImageView imageView2 = this.f76527q;
        if (imageView2 != null) {
            Ext4ViewKt.gone(imageView2);
        }
    }

    private final void n0() {
        ImageView imageView;
        BaseHeaderInfo baseHeaderInfo = this.f76531u;
        TextView textView = this.f76521k;
        if (textView != null) {
            textView.setText(baseHeaderInfo.a());
        }
        if (baseHeaderInfo.c() == 1) {
            ImageView imageView2 = this.f76522l;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_loose_red));
            }
            TextView textView2 = this.f76523m;
            if (textView2 != null) {
                textView2.setTextColor(ResUtil.getColor(R.color.font_style_189_3_textColor));
            }
            TextView textView3 = this.f76523m;
            if (textView3 != null) {
                textView3.setText(this.f.getString(R.string.bbq_connect_status_disconnect));
                return;
            }
            return;
        }
        TextView textView4 = this.f76523m;
        if (textView4 != null) {
            textView4.setTextColor(ResUtil.getColor(R.color.font_style_189_2_textColor));
        }
        TextView textView5 = this.f76523m;
        if (textView5 != null) {
            textView5.setText(this.f.getString(R.string.bbq_connect_status_connected));
        }
        int iB = baseHeaderInfo.b();
        if (iB != 1) {
            if (iB == 2 && (imageView = this.f76522l) != null) {
                imageView.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_wifi_white));
                return;
            }
            return;
        }
        ImageView imageView3 = this.f76522l;
        if (imageView3 != null) {
            imageView3.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_control_icon_bluetooth_white));
        }
    }

    public void B() {
        q();
        BaseHeaderInfo baseHeaderInfo = this.f76531u;
        if (baseHeaderInfo.c() == 3) {
            SetSwitchEvent.f78366b.a(false);
        } else if (baseHeaderInfo.c() == 2) {
            SetSwitchEvent.f78366b.a(true);
        }
    }

    public void C(int i2) {
    }

    @NotNull
    public final AppCompatActivity D() {
        return this.f;
    }

    @NotNull
    public final BaseHeaderInfo E() {
        return this.f76531u;
    }

    @Nullable
    public final Function1<Integer, Unit> F() {
        return this.f76532v;
    }

    @Nullable
    public final String G() {
        return this.f76518h;
    }

    @Nullable
    public final Group H() {
        return this.f76524n;
    }

    @Nullable
    public final ConstraintLayout I() {
        return this.f76519i;
    }

    public final boolean J() {
        return this.f76525o;
    }

    @Nullable
    protected final ImageView K() {
        return this.f76522l;
    }

    @Nullable
    public final ImageView L() {
        return this.f76527q;
    }

    @Nullable
    public final ImageView M() {
        return this.f76526p;
    }

    @Nullable
    public final ImageView N() {
        return this.f76528r;
    }

    @Nullable
    public final String O() {
        return this.f76517g;
    }

    @NotNull
    public final int[] P() {
        return this.f76530t;
    }

    @Nullable
    public final ImageView Q() {
        return this.f76520j;
    }

    @Nullable
    protected final TextView R() {
        return this.f76521k;
    }

    public final boolean T() {
        return this.f76529s;
    }

    public final void U(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.f = appCompatActivity;
    }

    public final void V(@NotNull BaseHeaderInfo baseHeaderInfo) {
        Intrinsics.checkNotNullParameter(baseHeaderInfo, "<set-?>");
        this.f76531u = baseHeaderInfo;
    }

    public final void W(@Nullable Function1<? super Integer, Unit> function1) {
        this.f76532v = function1;
    }

    public final void X(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76532v = listener;
    }

    public final void Y(@Nullable String str) {
        this.f76518h = str;
    }

    public final void Z(@Nullable Group group) {
        this.f76524n = group;
    }

    public final void a0(@Nullable ConstraintLayout constraintLayout) {
        this.f76519i = constraintLayout;
    }

    public final void b0(boolean z2) {
        this.f76525o = z2;
    }

    protected final void c0(@Nullable ImageView imageView) {
        this.f76522l = imageView;
    }

    public final void d0(@Nullable ImageView imageView) {
        this.f76527q = imageView;
    }

    public final void e0(@Nullable ImageView imageView) {
        this.f76526p = imageView;
    }

    public final void f0(@Nullable ImageView imageView) {
        this.f76528r = imageView;
    }

    public final void g0(boolean z2) {
        this.f76529s = z2;
    }

    public final void h0(@Nullable String str) {
        this.f76517g = str;
    }

    public final void i0(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.f76530t = iArr;
    }

    public final void j0(@Nullable ImageView imageView) {
        this.f76520j = imageView;
    }

    protected final void k0(@Nullable TextView textView) {
        this.f76521k = textView;
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void s() {
        if (e() != null) {
            S();
            ImageView imageView = this.f76527q;
            if (imageView != null) {
                Ext4ViewKt.clickDelay(imageView, 600L, new Function0() { // from class: com.govee.base_h71xx.base.header.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BaseHeaderUIDynamics.A(this.f76577c);
                    }
                });
            }
        }
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void w(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f76531u.d(title);
        TextView textView = this.f76521k;
        if (textView != null) {
            textView.setText(title);
        }
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void x(int i2, int i3, boolean z2) {
        String str;
        this.f76531u.f(i3);
        this.f76531u.e(i2);
        if (this.f76529s != z2 && (str = this.f76518h) != null && str.length() > 0) {
            LiveEventBus.get(BusKey.f79069a.a(this.f76517g, this.f76518h), Boolean.class).g(Boolean.valueOf(z2));
        }
        this.f76529s = z2;
        m0();
        if (this.f76533w) {
            if (i2 == 1 || i2 == 2) {
                this.f76533w = false;
                C(i3);
            }
        }
    }

    @NotNull
    public abstract IdsChain z();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHeaderUIDynamics(@NotNull AppCompatActivity ac, @Nullable String str, int i2, @Nullable String str2) {
        super(ac, i2);
        Intrinsics.checkNotNullParameter(ac, "ac");
        this.f = ac;
        this.f76517g = str;
        this.f76518h = str2;
        this.f76530t = new int[]{R.mipmap.new_h7121_icon_swtich_on, R.mipmap.new_h7130_icon_swtich_off};
        this.f76531u = new BaseHeaderInfo(1, 0, null, 6, null);
        this.f76533w = true;
    }
}