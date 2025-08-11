package com.govee.base_h71xx.light71xx.delegate;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base2light.pact.newdetail.content.color.Color;
import com.govee.base2light.pact.newdetail.content.color.MyColorDialog;
import com.govee.base2light.pact.newdetail.view.ViewColor;
import com.govee.base_h71xx.light71xx.delegate.bean.LightColor;
import com.govee.ui.ac.MyColorEditAc;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class DelegateColorMode extends BaseViewDelegate {

    @NotNull
    private ViewColor A;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AppCompatActivity f77398w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final ViewGroup f77399x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final BleIotInfo f77400y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final IColorModeBehavior f77401z;

    public interface IColorModeBehavior {
        void changeLightColor(@NotNull LightColor lightColor);

        @NotNull
        MutableLiveData<LightColor> getLightColorLiveData();
    }

    public DelegateColorMode(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo, @NotNull IColorModeBehavior behavior) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.f77398w = ac;
        this.f77399x = container;
        this.f77400y = bleIotInfo;
        this.f77401z = behavior;
        final ViewColor viewColor = new ViewColor(ac, null, 0, 6, null);
        viewColor.setSupportNoColor(true);
        viewColor.setListener(new ViewColor.Listener() { // from class: com.govee.base_h71xx.light71xx.delegate.DelegateColorMode$viewColor$1$1
            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public boolean canClickColorPlate() {
                return true;
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public boolean canClickMyColorDialogColor(Color color) {
                Intrinsics.checkNotNullParameter(color, "color");
                Integer orNull = ArraysKt.getOrNull(color.g(), 0);
                if (orNull != null) {
                    DelegateColorMode delegateColorMode = this.f77403a;
                    int iIntValue = orNull.intValue();
                    LightColor value = delegateColorMode.B().getLightColorLiveData().getValue();
                    if (value != null) {
                        delegateColorMode.B().changeLightColor(value.copy(iIntValue));
                    }
                }
                MyColorDialog myColorDialog = viewColor.getMyColorDialog();
                if (myColorDialog != null) {
                    myColorDialog.hide();
                }
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    return true;
                }
                LogInfra.Log.i(strE, "canClickMyColorDialogColor() color = " + color);
                return true;
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void clickColor(Color color) {
                Intrinsics.checkNotNullParameter(color, "color");
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void clickEditColor() {
                MyColorEditAc.jump2MyColorEditAc(viewColor.getContext(), this.f77403a.C().sku, false);
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void clickSaveColor() {
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "clickSaveColor() ");
                }
                DelegateColorMode delegateColorMode = this.f77403a;
                LightColor value = delegateColorMode.B().getLightColorLiveData().getValue();
                delegateColorMode.F(value != null ? Integer.valueOf(value.getColor()) : null);
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void clickShowMoreColor() {
                ViewColor.Listener.DefaultImpls.clickShowMoreColor(this);
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "clickShowMoreColor() ");
                }
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void clickSingleColor(int i2, int i3) {
                LightColor value = this.f77403a.B().getLightColorLiveData().getValue();
                if (value != null) {
                    this.f77403a.B().changeLightColor(value.copy(i2));
                }
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "clickSingleColor()  color = " + i2 + " ; colorFrom = " + i3);
                }
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void onSelectedPlatePos(int i2, String str, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                ViewColor.Listener.DefaultImpls.onSelectedPlatePos(this, i2, str, tag);
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "onSelectedPlatePos() called with: pos = " + i2 + ", name = " + str + ", tag = " + tag);
                }
            }

            @Override // com.govee.base2light.pact.newdetail.view.ViewColor.Listener
            public void realTimeColor(int i2, int i3, boolean z2) {
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = this.f77403a.e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(strE, "realTimeColor() called with: color = " + i2 + ", colorFrom = " + i3 + ", isFirstDown = " + z2);
                }
            }
        });
        viewColor.Q();
        this.A = viewColor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(DelegateColorMode delegateColorMode, LightColor lightColor) {
        delegateColorMode.G(lightColor.getColor());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(Integer num) {
        if (num != null) {
            ColorsM.f34423p.v(this.f77398w, CollectionsKt.mutableListOf(Integer.valueOf(num.intValue())), null);
        }
    }

    @NotNull
    public final AppCompatActivity A() {
        return this.f77398w;
    }

    @NotNull
    public final IColorModeBehavior B() {
        return this.f77401z;
    }

    @NotNull
    public final BleIotInfo C() {
        return this.f77400y;
    }

    @NotNull
    public final ViewGroup D() {
        return this.f77399x;
    }

    public final void G(int i2) {
        this.A.setCurColor(i2);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void m() {
        super.m();
        this.A.O(0);
        this.f77399x.addView(this.A);
        this.f77401z.getLightColorLiveData().observe(this.f77398w, new DelegateColorMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateColorMode.E(this.f77429c, (LightColor) obj);
            }
        }));
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void n() {
        super.n();
        Ext4ViewKt.visibleByBoolean(this.A, false);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void o() {
        super.o();
        this.f77399x.removeView(this.A);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void p() {
        super.p();
        Ext4ViewKt.visibleByBoolean(this.A, true);
    }
}