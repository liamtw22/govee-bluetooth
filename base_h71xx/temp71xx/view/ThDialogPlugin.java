package com.govee.base_h71xx.temp71xx.view;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.govee.base_h71xx.temp71xx.config.ITempConfig;
import com.govee.base_h71xx.temp71xx.model.ThermExpandInfo;
import com.govee.base_h71xx.temp71xx.viewModel.TempCtrShareVm;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialogV5;
import com.ihoment.base2app.dialog.BaseDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThDialogPlugin implements LifecycleEventObserver {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private ComponentActivity f79223c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private TempCtrShareVm f79224d;
    private ITempConfig f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ConfirmDialogV5 f79225g;

    private final void e(final TempCtrShareVm tempCtrShareVm) {
        ComponentActivity componentActivity = this.f79223c;
        if (componentActivity != null) {
            tempCtrShareVm.d0().x().observe(componentActivity, new ThDialogPlugin$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.temp71xx.view.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ThDialogPlugin.f(tempCtrShareVm, this, (Boolean) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(TempCtrShareVm tempCtrShareVm, ThDialogPlugin thDialogPlugin, Boolean bool) {
        if (bool.booleanValue()) {
            tempCtrShareVm.d0().x().setValue(Boolean.FALSE);
            thDialogPlugin.j();
        }
        return Unit.f141676a;
    }

    private final void j() {
        ComponentActivity componentActivity;
        String string;
        ConfirmDialogV5 confirmDialogV5 = this.f79225g;
        if ((confirmDialogV5 == null || !confirmDialogV5.isShowing()) && (componentActivity = this.f79223c) != null) {
            ConfirmDialogV5 confirmDialogV5CreateConfirmDialog = this.f79225g;
            if (confirmDialogV5CreateConfirmDialog == null) {
                String string2 = componentActivity != null ? componentActivity.getString(R.string.humidity_4_h7141_unbind_dialog_title) : null;
                ComponentActivity componentActivity2 = this.f79223c;
                if (componentActivity2 != null) {
                    ITempConfig iTempConfig = this.f;
                    if (iTempConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                        iTempConfig = null;
                    }
                    string = componentActivity2.getString(iTempConfig.unBindHintContentResId());
                } else {
                    string = null;
                }
                ComponentActivity componentActivity3 = this.f79223c;
                confirmDialogV5CreateConfirmDialog = ConfirmDialogV5.createConfirmDialog(componentActivity, string2, string, componentActivity3 != null ? componentActivity3.getString(R.string.hint_done_got_it) : null, new ConfirmDialogV5.DoneListener() { // from class: com.govee.base_h71xx.temp71xx.view.j
                    @Override // com.govee.ui.dialog.ConfirmDialogV5.DoneListener
                    public final void doDone() {
                        ThDialogPlugin.k();
                    }
                });
            }
            this.f79225g = confirmDialogV5CreateConfirmDialog;
            if (confirmDialogV5CreateConfirmDialog != null) {
                confirmDialogV5CreateConfirmDialog.setLifeCycle(new BaseDialog.DialogLifeCycle() { // from class: com.govee.base_h71xx.temp71xx.view.ThDialogPlugin$showUnBindDialog$2
                    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
                    public void onDialogDismiss(String str) {
                        ThermExpandInfo thermExpandInfoD0;
                        MutableLiveData<Boolean> mutableLiveDataX;
                        TempCtrShareVm tempCtrShareVmD = this.f79227c.d();
                        if (tempCtrShareVmD != null) {
                            tempCtrShareVmD.rmBindDevSp();
                        }
                        TempCtrShareVm tempCtrShareVmD2 = this.f79227c.d();
                        if (tempCtrShareVmD2 == null || (thermExpandInfoD0 = tempCtrShareVmD2.d0()) == null || (mutableLiveDataX = thermExpandInfoD0.x()) == null) {
                            return;
                        }
                        mutableLiveDataX.postValue(Boolean.FALSE);
                    }

                    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
                    public void onDialogShow(String str) {
                    }
                });
            }
            ConfirmDialogV5 confirmDialogV52 = this.f79225g;
            if (confirmDialogV52 != null) {
                confirmDialogV52.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k() {
    }

    @Nullable
    public final ConfirmDialogV5 c() {
        return this.f79225g;
    }

    @Nullable
    public final TempCtrShareVm d() {
        return this.f79224d;
    }

    public final void g(@NotNull ComponentActivity activity, @NotNull TempCtrShareVm vm, @NotNull ITempConfig skuConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        this.f79223c = activity;
        this.f79224d = vm;
        this.f = skuConfig;
        e(vm);
    }

    public final void h(@Nullable ConfirmDialogV5 confirmDialogV5) {
        this.f79225g = confirmDialogV5;
    }

    public final void i(@Nullable TempCtrShareVm tempCtrShareVm) {
        this.f79224d = tempCtrShareVm;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            ConfirmDialogV5 confirmDialogV5 = this.f79225g;
            if (confirmDialogV5 != null) {
                confirmDialogV5.hide();
            }
            this.f79225g = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f79223c = null;
        }
    }
}