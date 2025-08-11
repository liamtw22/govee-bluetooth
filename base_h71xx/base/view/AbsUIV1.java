package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.view.View;
import androidx.annotation.LayoutRes;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.ihoment.base2app.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsUIV1.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsUIV1.kt\ncom/govee/base_h71xx/base/view/AbsUIV1\n*L\n1#1,62:1\n45#1,6:63\n*S KotlinDebug\n*F\n+ 1 AbsUIV1.kt\ncom/govee/base_h71xx/base/view/AbsUIV1\n*L\n38#1:63,6\n*E\n"})
/* loaded from: classes9.dex */
public class AbsUIV1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private Context f76599a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f76600b;

    /* renamed from: c, reason: collision with root package name */
    private String f76601c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private View f76602d;

    public AbsUIV1(@NotNull Context context, @LayoutRes int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76599a = context;
        this.f76601c = getClass().getSimpleName();
        this.f76602d = View.inflate(context, i2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(AbsUIV1 absUIV1, Function0 function0) {
        if (!absUIV1.i()) {
            absUIV1.m(true);
            absUIV1.q();
            function0.invoke();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(AbsUIV1 absUIV1) {
        absUIV1.f76600b = false;
    }

    public final void c(@NotNull View view, @NotNull final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Ext4ViewKt.clickDelay$default(view, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsUIV1.d(this.f76800c, action);
            }
        }, 1, null);
    }

    @Nullable
    public final View e() {
        return this.f76602d;
    }

    @NotNull
    public final Context f() {
        return this.f76599a;
    }

    public String g() {
        return this.f76601c;
    }

    public final void h() {
        this.f76600b = false;
        LoadingDialog.hideDialog(g());
    }

    public final boolean i() {
        return this.f76600b;
    }

    public final void j(@NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (i()) {
            return;
        }
        m(true);
        q();
        action.invoke();
    }

    public final void k(@Nullable View view) {
        this.f76602d = view;
    }

    public final void l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.f76599a = context;
    }

    public final void m(boolean z2) {
        this.f76600b = z2;
    }

    public final void n() {
        this.f76600b = false;
    }

    public final void o(@NotNull Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (i()) {
            return;
        }
        m(true);
        action.invoke();
    }

    public void p(String str) {
        this.f76601c = str;
    }

    public final void q() {
        LoadingDialog.createDialog(this.f76599a, R.style.DialogDim, 30000L, new LoadingDialog.AutoCloseListener() { // from class: com.govee.base_h71xx.base.view.e
            @Override // com.govee.base2home.custom.LoadingDialog.AutoCloseListener
            public final void autoClose() {
                AbsUIV1.r(this.f76796a);
            }
        }).setEventKey(g()).show();
    }
}