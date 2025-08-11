package com.govee.base_h71xx.light71xx.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.Glide;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ac.diyNew.config.params.DiyColorParams;
import com.govee.base2light.ac.diyNew.views.colors.DiyNewColorComponentView;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxDelegateDiyModeBinding;
import com.govee.base_h71xx.light71xx.delegate.bean.DiyConfiguration;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiy;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDelegateDiyMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegateDiyMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateDiyMode\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n63#2,4:170\n32#2,4:175\n63#2,4:179\n1#3:174\n295#4,2:183\n*S KotlinDebug\n*F\n+ 1 DelegateDiyMode.kt\ncom/govee/base_h71xx/light71xx/delegate/DelegateDiyMode\n*L\n128#1:170,4\n145#1:175,4\n151#1:179,4\n58#1:183,2\n*E\n"})
/* loaded from: classes9.dex */
public final class DelegateDiyMode extends BaseViewDelegate {

    @NotNull
    private final DiyColorParams A;

    @NotNull
    private final Lazy B;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private final AppCompatActivity f77405w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final ViewGroup f77406x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final BleIotInfo f77407y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private IDiyModeBehavior f77408z;

    public interface IDiyModeBehavior {
        void colorChange(@NotNull int[] iArr);

        void diyModeDialog(@NotNull AppCompatActivity appCompatActivity);

        @NotNull
        DiyConfiguration getConfiguration();

        @Nullable
        MutableLiveData<LightDiy> getLightDiyLiveData();

        @NotNull
        List<LightDiyModeUI> getLightDiyModeList();

        void speedChange(int i2);
    }

    public DelegateDiyMode(@NotNull AppCompatActivity ac, @NotNull ViewGroup container, @NotNull BleIotInfo bleIotInfo, @NotNull IDiyModeBehavior behavior) {
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bleIotInfo, "bleIotInfo");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.f77405w = ac;
        this.f77406x = container;
        this.f77407y = bleIotInfo;
        this.f77408z = behavior;
        DiyColorParams diyColorParams = new DiyColorParams();
        diyColorParams.l().clear();
        diyColorParams.k().clear();
        diyColorParams.w(this.f77408z.getConfiguration().getBgSupportNoColor());
        diyColorParams.H(true);
        diyColorParams.F(1, new int[0]);
        diyColorParams.C(new int[]{1, this.f77408z.getConfiguration().getMaxColorCount()});
        this.A = diyColorParams;
        this.B = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DelegateDiyMode.E(this.f77514c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxDelegateDiyModeBinding E(DelegateDiyMode delegateDiyMode) {
        return H71xxDelegateDiyModeBinding.bind(LayoutInflater.from(delegateDiyMode.f77405w).inflate(R.layout.h71xx_delegate_diy_mode, (ViewGroup) null));
    }

    private final H71xxDelegateDiyModeBinding F() {
        return (H71xxDelegateDiyModeBinding) this.B.getValue();
    }

    private final void G() {
        H71xxDelegateDiyModeBinding h71xxDelegateDiyModeBindingF = F();
        h71xxDelegateDiyModeBindingF.f77027c.setMainValueChangeCallback(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateDiyMode.H(this.f77438c, (int[]) obj);
            }
        });
        Ext4ViewKt.clickWithTrigger(h71xxDelegateDiyModeBindingF.f77028d.getRoot(), 1500L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DelegateDiyMode.I(this.f77452c, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(DelegateDiyMode delegateDiyMode, int[] it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        delegateDiyMode.f77408z.colorChange(it2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(DelegateDiyMode delegateDiyMode, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        delegateDiyMode.f77408z.diyModeDialog(delegateDiyMode.f77405w);
        return Unit.f141676a;
    }

    private final void J() {
        H71xxDelegateDiyModeBinding h71xxDelegateDiyModeBindingF = F();
        h71xxDelegateDiyModeBindingF.f77029g.setProgressRange(new int[]{this.f77408z.getConfiguration().getMinSpeed(), this.f77408z.getConfiguration().getMaxSpeed()});
        h71xxDelegateDiyModeBindingF.f77029g.setStartIconId(-1);
        h71xxDelegateDiyModeBindingF.f77029g.setBubbleIconId(-1);
        h71xxDelegateDiyModeBindingF.f77029g.l(false);
        h71xxDelegateDiyModeBindingF.f77029g.setEndIconId(com.govee.ui.R.mipmap.slider_btn_speed);
        h71xxDelegateDiyModeBindingF.f77029g.setProgressColor(com.govee.ui.R.color.ui_seekbar_style_27_1);
        h71xxDelegateDiyModeBindingF.f77029g.setClickListener(new Function2() { // from class: com.govee.base_h71xx.light71xx.delegate.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DelegateDiyMode.K(this.f77475c, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(DelegateDiyMode delegateDiyMode, int i2, boolean z2) {
        if (z2) {
            delegateDiyMode.f77408z.speedChange(i2);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(DelegateDiyMode delegateDiyMode, LightDiy lightDiy) {
        Object next;
        Iterator<T> it2 = delegateDiyMode.f77408z.getLightDiyModeList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((LightDiyModeUI) next).e() == lightDiy.getDiyMode()) {
                break;
            }
        }
        LightDiyModeUI lightDiyModeUI = (LightDiyModeUI) next;
        if (lightDiyModeUI == null) {
            lightDiyModeUI = (LightDiyModeUI) CollectionsKt.first((List) delegateDiyMode.f77408z.getLightDiyModeList());
        }
        DiyConfiguration configuration = delegateDiyMode.f77408z.getConfiguration();
        delegateDiyMode.N(configuration.getMaxColorCountMap().getOrDefault(Integer.valueOf(lightDiyModeUI.e()), Integer.valueOf(configuration.getMaxColorCount())).intValue(), lightDiyModeUI.f(), lightDiyModeUI.g());
        delegateDiyMode.O(lightDiy.getSpeed());
        delegateDiyMode.M(lightDiy.getDiyColorList());
        return Unit.f141676a;
    }

    public final void M(@NotNull List<Integer> colorList) {
        Integer orNull;
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        int[] iArr = (int[]) CollectionsKt.firstOrNull((List) this.A.k());
        if (iArr != null && (orNull = ArraysKt.getOrNull(iArr, 1)) != null) {
            if (orNull.intValue() >= colorList.size()) {
                orNull = null;
            }
            if (orNull != null) {
                int iIntValue = orNull.intValue();
                SafeLog.Companion companion = SafeLog.Companion;
                String strE = e();
                Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.w(strE, "updateColorList() colorList超过最大长度，自动截取。 colorList.size = " + colorList.size() + " ; maxColorCount = " + iIntValue + " ; colorList = " + KtExtKt.toJson(colorList));
                }
                DiyNewColorComponentView diyNewColorComponentView = F().f77027c;
                DiyColorParams diyColorParams = this.A;
                diyColorParams.F(1, CollectionsKt.toIntArray(CollectionsKt.take(colorList, iIntValue)));
                diyNewColorComponentView.B(diyColorParams);
                return;
            }
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strE2 = e();
        Intrinsics.checkNotNullExpressionValue(strE2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE2, "updateColorList() colorList = " + colorList.size());
        }
        DiyNewColorComponentView diyNewColorComponentView2 = F().f77027c;
        DiyColorParams diyColorParams2 = this.A;
        diyColorParams2.F(1, CollectionsKt.toIntArray(colorList));
        diyNewColorComponentView2.B(diyColorParams2);
    }

    public final void N(int i2, @NotNull String diyModeImg, @NotNull String diyModeName) {
        Intrinsics.checkNotNullParameter(diyModeImg, "diyModeImg");
        Intrinsics.checkNotNullParameter(diyModeName, "diyModeName");
        H71xxDelegateDiyModeBinding h71xxDelegateDiyModeBindingF = F();
        SafeLog.Companion companion = SafeLog.Companion;
        String strE = e();
        Intrinsics.checkNotNullExpressionValue(strE, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strE, "updateMaxColorCount() diyModeName = " + diyModeName + " ; maxCount = " + i2);
        }
        this.A.C(new int[]{1, i2});
        Glide.with((FragmentActivity) this.f77405w).p(diyModeImg).u1(h71xxDelegateDiyModeBindingF.f77028d.f54272d);
        h71xxDelegateDiyModeBindingF.f77028d.f54274p.setText(ResUtil.getString(com.govee.ui.R.string.effect_hint));
        h71xxDelegateDiyModeBindingF.f77028d.f54273g.setText(diyModeName);
    }

    public final void O(int i2) {
        F().f77029g.setProgress(i2);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void m() {
        super.m();
        this.f77406x.addView(F().getRoot());
        DiyNewColorComponentView diyNewColorComponentView = F().f77027c;
        AppCompatActivity appCompatActivity = this.f77405w;
        DiyColorParams diyColorParams = this.A;
        String sku = this.f77407y.sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        diyNewColorComponentView.r(appCompatActivity, diyColorParams, sku);
        J();
        G();
        MutableLiveData<LightDiy> lightDiyLiveData = this.f77408z.getLightDiyLiveData();
        if (lightDiyLiveData != null) {
            lightDiyLiveData.observe(this.f77405w, new DelegateDiyMode$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DelegateDiyMode.L(this.f77513c, (LightDiy) obj);
                }
            }));
        }
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void n() {
        super.n();
        View root = F().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, false);
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void o() {
        super.o();
        this.f77406x.removeView(F().getRoot());
    }

    @Override // com.govee.base2light.pact.newdetail.BaseViewDelegate
    protected void p() {
        super.p();
        View root = F().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, true);
    }
}