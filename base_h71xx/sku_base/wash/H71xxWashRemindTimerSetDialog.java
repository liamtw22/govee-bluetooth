package com.govee.base_h71xx.sku_base.wash;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import cn.carbswang.android.numberpickerview.library.NumberPickerView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.databinding.H71xxDialogWashRemindTimerSetBinding;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nH71xxWashRemindTimerSetDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxWashRemindTimerSetDialog.kt\ncom/govee/base_h71xx/sku_base/wash/H71xxWashRemindTimerSetDialog\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,97:1\n18#2,4:98\n37#3:102\n36#3,3:103\n*S KotlinDebug\n*F\n+ 1 H71xxWashRemindTimerSetDialog.kt\ncom/govee/base_h71xx/sku_base/wash/H71xxWashRemindTimerSetDialog\n*L\n72#1:98,4\n73#1:102\n73#1:103,3\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxWashRemindTimerSetDialog extends Dialog {

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public static final Companion f79144v = new Companion(null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public static final String f79145w = "RemindTimerDialog";

    /* renamed from: c, reason: collision with root package name */
    private int f79146c;

    /* renamed from: d, reason: collision with root package name */
    private final int f79147d;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Function1<Integer, Unit> f79148g;

    /* renamed from: p, reason: collision with root package name */
    private H71xxDialogWashRemindTimerSetBinding f79149p;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ H71xxWashRemindTimerSetDialog(Context context, int i2, int i3, int i5, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i2, (i6 & 4) != 0 ? 8 : i3, (i6 & 8) != 0 ? 72 : i5, function1);
    }

    private final void h() {
        final H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding = this.f79149p;
        if (h71xxDialogWashRemindTimerSetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            h71xxDialogWashRemindTimerSetBinding = null;
        }
        TextView btnCancel = h71xxDialogWashRemindTimerSetBinding.f77100c;
        Intrinsics.checkNotNullExpressionValue(btnCancel, "btnCancel");
        Ext4ViewKt.clickDelay$default(btnCancel, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.wash.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxWashRemindTimerSetDialog.i(this.f79150c);
            }
        }, 1, null);
        TextView btnDone = h71xxDialogWashRemindTimerSetBinding.f77101d;
        Intrinsics.checkNotNullExpressionValue(btnDone, "btnDone");
        Ext4ViewKt.clickDelay$default(btnDone, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.wash.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxWashRemindTimerSetDialog.j(this.f79151c, h71xxDialogWashRemindTimerSetBinding);
            }
        }, 1, null);
        TextView btnCancel2 = h71xxDialogWashRemindTimerSetBinding.f77100c;
        Intrinsics.checkNotNullExpressionValue(btnCancel2, "btnCancel");
        Ext4ViewKt.clickDelay$default(btnCancel2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.wash.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxWashRemindTimerSetDialog.k(this.f79153c);
            }
        }, 1, null);
        TextView btnDone2 = h71xxDialogWashRemindTimerSetBinding.f77101d;
        Intrinsics.checkNotNullExpressionValue(btnDone2, "btnDone");
        Ext4ViewKt.clickDelay$default(btnDone2, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.wash.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return H71xxWashRemindTimerSetDialog.l(this.f79154c, h71xxDialogWashRemindTimerSetBinding);
            }
        }, 1, null);
        ArrayList arrayList = new ArrayList();
        int i2 = this.f79147d;
        int i3 = this.f;
        if (i2 <= i3) {
            while (true) {
                arrayList.add(String.valueOf(i2));
                if (i2 == i3) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        int i5 = this.f79146c;
        int i6 = this.f;
        if (i5 > i6) {
            this.f79146c = i6;
        } else {
            int i7 = this.f79147d;
            if (i5 < i7) {
                this.f79146c = i7;
            }
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(f79145w, "strArrList:" + KtExtKt.toJson(arrayList) + ", curHour: " + this.f79146c);
        }
        h71xxDialogWashRemindTimerSetBinding.f.W((String[]) arrayList.toArray(new String[0]), false);
        h71xxDialogWashRemindTimerSetBinding.f.setMinValue(this.f79147d);
        h71xxDialogWashRemindTimerSetBinding.f.setMaxValue(this.f);
        h71xxDialogWashRemindTimerSetBinding.f.setValue(this.f79146c);
        h71xxDialogWashRemindTimerSetBinding.f.setOnValueChangedListener(new NumberPickerView.OnValueChangeListener() { // from class: com.govee.base_h71xx.sku_base.wash.e
            @Override // cn.carbswang.android.numberpickerview.library.NumberPickerView.OnValueChangeListener
            public final void a(NumberPickerView numberPickerView, int i8, int i9) {
                H71xxWashRemindTimerSetDialog.m(h71xxDialogWashRemindTimerSetBinding, numberPickerView, i8, i9);
            }
        });
        h71xxDialogWashRemindTimerSetBinding.f77102g.setText(Html.fromHtml(ResUtil.getStringFormat(R.string.h7140_content_remind_time_s, String.valueOf(this.f79146c))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(H71xxWashRemindTimerSetDialog h71xxWashRemindTimerSetDialog) {
        h71xxWashRemindTimerSetDialog.hide();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(H71xxWashRemindTimerSetDialog h71xxWashRemindTimerSetDialog, H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding) {
        h71xxWashRemindTimerSetDialog.f79148g.invoke(Integer.valueOf(h71xxDialogWashRemindTimerSetBinding.f.getValue()));
        h71xxWashRemindTimerSetDialog.hide();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(H71xxWashRemindTimerSetDialog h71xxWashRemindTimerSetDialog) {
        h71xxWashRemindTimerSetDialog.hide();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(H71xxWashRemindTimerSetDialog h71xxWashRemindTimerSetDialog, H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding) {
        h71xxWashRemindTimerSetDialog.f79148g.invoke(Integer.valueOf(h71xxDialogWashRemindTimerSetBinding.f.getValue()));
        h71xxWashRemindTimerSetDialog.hide();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding, NumberPickerView numberPickerView, int i2, int i3) {
        h71xxDialogWashRemindTimerSetBinding.f77102g.setText(Html.fromHtml(ResUtil.getStringFormat(R.string.h7140_content_remind_time_s, String.valueOf(i3))));
    }

    @NotNull
    public final Function1<Integer, Unit> f() {
        return this.f79148g;
    }

    public final int g() {
        return this.f79146c;
    }

    public final void n(int i2) {
        this.f79146c = i2;
    }

    @Override // android.app.Dialog
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding = null;
        this.f79149p = (H71xxDialogWashRemindTimerSetBinding) DataBindingUtil.inflate(getLayoutInflater(), com.govee.base_h71xx.R.layout.h71xx_dialog_wash_remind_timer_set, null, false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = (AppUtil.getScreenWidth() * 335) / 375;
        layoutParams.height = -2;
        H71xxDialogWashRemindTimerSetBinding h71xxDialogWashRemindTimerSetBinding2 = this.f79149p;
        if (h71xxDialogWashRemindTimerSetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            h71xxDialogWashRemindTimerSetBinding = h71xxDialogWashRemindTimerSetBinding2;
        }
        setContentView(h71xxDialogWashRemindTimerSetBinding.getRoot(), layoutParams);
        setCanceledOnTouchOutside(false);
        h();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public H71xxWashRemindTimerSetDialog(@NotNull Context context, int i2, int i3, int i5, @NotNull Function1<? super Integer, Unit> block) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f79146c = i2;
        this.f79147d = i3;
        this.f = i5;
        this.f79148g = block;
    }
}