package com.govee.base_h71xx.base.header;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.govee.base_h71xx.base.view.ConnectStatusUI;
import com.govee.base_h71xx.sku_base.adjust.notify_event.SetSwitchEvent;
import com.govee.base_h71xx.sku_base.constant.BusKey;
import com.liveeventbus.LiveEventBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseHeaderUIV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseHeaderUIV3.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIV3\n+ 2 LiveEventBusUtils.kt\ncom/govee/base_h71xx/utils/LiveEventBusUtilsKt\n*L\n1#1,115:1\n12#2,2:116\n*S KotlinDebug\n*F\n+ 1 BaseHeaderUIV3.kt\ncom/govee/base_h71xx/base/header/BaseHeaderUIV3\n*L\n77#1:116,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseHeaderUIV3 extends AbsHeadUI {

    @NotNull
    private AppCompatActivity f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private String f76569g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    private String f76570h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    private TextView f76571i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    private ConnectStatusUI f76572j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f76573k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    private BaseHeaderInfo f76574l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f76575m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f76576n;

    public /* synthetic */ BaseHeaderUIV3(AppCompatActivity appCompatActivity, String str, int i2, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, str, i2, (i3 & 8) != 0 ? null : str2);
    }

    private final void S() {
        h();
        BaseHeaderInfo baseHeaderInfo = this.f76574l;
        TextView textView = this.f76571i;
        if (textView != null) {
            textView.setText(baseHeaderInfo.a());
        }
        ConnectStatusUI connectStatusUI = this.f76572j;
        if (connectStatusUI != null) {
            connectStatusUI.e(baseHeaderInfo);
        }
    }

    @NotNull
    public final AppCompatActivity A() {
        return this.f;
    }

    @NotNull
    public final BaseHeaderInfo B() {
        return this.f76574l;
    }

    @Nullable
    public final Function1<Integer, Unit> C() {
        return this.f76575m;
    }

    @Nullable
    public final ConnectStatusUI D() {
        return this.f76572j;
    }

    @Nullable
    public final String E() {
        return this.f76570h;
    }

    @Nullable
    public final String F() {
        return this.f76569g;
    }

    @Nullable
    public final TextView G() {
        return this.f76571i;
    }

    @Nullable
    public abstract Integer H();

    public final boolean I() {
        return this.f76573k;
    }

    public final void J(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.f = appCompatActivity;
    }

    public final void K(@NotNull BaseHeaderInfo baseHeaderInfo) {
        Intrinsics.checkNotNullParameter(baseHeaderInfo, "<set-?>");
        this.f76574l = baseHeaderInfo;
    }

    public final void L(@Nullable Function1<? super Integer, Unit> function1) {
        this.f76575m = function1;
    }

    public final void M(@NotNull Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76575m = listener;
    }

    public final void N(@Nullable ConnectStatusUI connectStatusUI) {
        this.f76572j = connectStatusUI;
    }

    public final void O(@Nullable String str) {
        this.f76570h = str;
    }

    public final void P(boolean z2) {
        this.f76573k = z2;
    }

    public final void Q(@Nullable String str) {
        this.f76569g = str;
    }

    public final void R(@Nullable TextView textView) {
        this.f76571i = textView;
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void s() {
        Integer numH;
        View viewE = e();
        if (viewE == null || (numH = H()) == null) {
            return;
        }
        this.f76571i = (TextView) viewE.findViewById(numH.intValue());
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void w(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f76574l.d(title);
        TextView textView = this.f76571i;
        if (textView != null) {
            textView.setText(title);
        }
    }

    @Override // com.govee.base_h71xx.base.header.AbsHeadUI
    public void x(int i2, int i3, boolean z2) {
        String str;
        this.f76574l.f(i3);
        this.f76574l.e(i2);
        if (this.f76573k != z2 && (str = this.f76570h) != null && str.length() > 0) {
            LiveEventBus.get(BusKey.f79069a.a(this.f76569g, this.f76570h), Boolean.class).g(Boolean.valueOf(z2));
        }
        this.f76573k = z2;
        S();
        if (this.f76576n) {
            if (i2 == 1 || i2 == 2) {
                this.f76576n = false;
                z(i3);
            }
        }
    }

    public void y() {
        q();
        BaseHeaderInfo baseHeaderInfo = this.f76574l;
        if (baseHeaderInfo.c() == 3) {
            SetSwitchEvent.f78366b.a(false);
        } else if (baseHeaderInfo.c() == 2) {
            SetSwitchEvent.f78366b.a(true);
        }
    }

    public void z(int i2) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseHeaderUIV3(@NotNull AppCompatActivity ac, @Nullable String str, int i2, @Nullable String str2) {
        super(ac, i2);
        Intrinsics.checkNotNullParameter(ac, "ac");
        this.f = ac;
        this.f76569g = str;
        this.f76570h = str2;
        this.f76574l = new BaseHeaderInfo(1, 0, null, 6, null);
        this.f76576n = true;
    }
}