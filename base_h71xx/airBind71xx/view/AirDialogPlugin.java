package com.govee.base_h71xx.airBind71xx.view;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.govee.base_h71xx.airBind71xx.config.IAirBindConfig;
import com.govee.base_h71xx.airBind71xx.model.AirExpandInfo;
import com.govee.ui.R;
import com.govee.ui.dialog.ConfirmDialogV5;
import com.ihoment.base2app.dialog.BaseDialog;
import com.ihoment.base2app.ext.MainThreadLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes8.dex */
public final class AirDialogPlugin implements LifecycleEventObserver {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private ComponentActivity f76060c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private IAirDialogPlugin f76061d;
    private IAirBindConfig f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private ConfirmDialogV5 f76062g;

    private final void c() {
        IAirDialogPlugin iAirDialogPlugin;
        final AirExpandInfo airExpandInfo;
        ComponentActivity componentActivity = this.f76060c;
        if (componentActivity == null || (iAirDialogPlugin = this.f76061d) == null || (airExpandInfo = iAirDialogPlugin.getAirExpandInfo()) == null) {
            return;
        }
        airExpandInfo.E().observe(componentActivity, new AirDialogPlugin$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirDialogPlugin.d(airExpandInfo, this, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(AirExpandInfo airExpandInfo, AirDialogPlugin airDialogPlugin, Boolean bool) {
        if (bool.booleanValue()) {
            airExpandInfo.E().setValue(Boolean.FALSE);
            airDialogPlugin.f();
        }
        return Unit.f141676a;
    }

    private final void f() {
        ComponentActivity componentActivity;
        String string;
        ConfirmDialogV5 confirmDialogV5 = this.f76062g;
        if ((confirmDialogV5 == null || !confirmDialogV5.isShowing()) && (componentActivity = this.f76060c) != null) {
            ConfirmDialogV5 confirmDialogV5CreateConfirmDialog = this.f76062g;
            if (confirmDialogV5CreateConfirmDialog == null) {
                String string2 = componentActivity != null ? componentActivity.getString(R.string.humidity_4_h7141_unbind_dialog_title) : null;
                ComponentActivity componentActivity2 = this.f76060c;
                if (componentActivity2 != null) {
                    IAirBindConfig iAirBindConfig = this.f;
                    if (iAirBindConfig == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkuConfig");
                        iAirBindConfig = null;
                    }
                    string = componentActivity2.getString(iAirBindConfig.unBindHintContentResId());
                } else {
                    string = null;
                }
                ComponentActivity componentActivity3 = this.f76060c;
                confirmDialogV5CreateConfirmDialog = ConfirmDialogV5.createConfirmDialog(componentActivity, string2, string, componentActivity3 != null ? componentActivity3.getString(R.string.hint_done_got_it) : null, new ConfirmDialogV5.DoneListener() { // from class: com.govee.base_h71xx.airBind71xx.view.w
                    @Override // com.govee.ui.dialog.ConfirmDialogV5.DoneListener
                    public final void doDone() {
                        AirDialogPlugin.g();
                    }
                });
            }
            this.f76062g = confirmDialogV5CreateConfirmDialog;
            if (confirmDialogV5CreateConfirmDialog != null) {
                confirmDialogV5CreateConfirmDialog.setLifeCycle(new BaseDialog.DialogLifeCycle() { // from class: com.govee.base_h71xx.airBind71xx.view.AirDialogPlugin$showUnBindDialog$2
                    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
                    public void onDialogDismiss(String str) {
                        AirExpandInfo airExpandInfo;
                        MainThreadLiveData<Boolean> mainThreadLiveDataE;
                        IAirDialogPlugin iAirDialogPlugin = this.f76064c.f76061d;
                        if (iAirDialogPlugin != null) {
                            iAirDialogPlugin.rmBindDevSp();
                        }
                        IAirDialogPlugin iAirDialogPlugin2 = this.f76064c.f76061d;
                        if (iAirDialogPlugin2 == null || (airExpandInfo = iAirDialogPlugin2.getAirExpandInfo()) == null || (mainThreadLiveDataE = airExpandInfo.E()) == null) {
                            return;
                        }
                        mainThreadLiveDataE.postValue(Boolean.FALSE);
                    }

                    @Override // com.ihoment.base2app.dialog.BaseDialog.DialogLifeCycle
                    public void onDialogShow(String str) {
                    }
                });
            }
            ConfirmDialogV5 confirmDialogV52 = this.f76062g;
            if (confirmDialogV52 != null) {
                confirmDialogV52.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
    }

    public final void e(@NotNull ComponentActivity activity, @NotNull IAirDialogPlugin airDialogPlugin, @NotNull IAirBindConfig skuConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(airDialogPlugin, "airDialogPlugin");
        Intrinsics.checkNotNullParameter(skuConfig, "skuConfig");
        this.f76060c = activity;
        this.f76061d = airDialogPlugin;
        this.f = skuConfig;
        c();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_STOP) {
            ConfirmDialogV5 confirmDialogV5 = this.f76062g;
            if (confirmDialogV5 != null) {
                confirmDialogV5.hide();
            }
            this.f76062g = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f76060c = null;
        }
    }
}