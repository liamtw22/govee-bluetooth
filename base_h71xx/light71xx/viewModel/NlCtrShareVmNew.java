package com.govee.base_h71xx.light71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.comm.MultipleBleBytes;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.controller.DiyMultipleControl;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.AbsExpandInfo;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.govee.base_h71xx.light71xx.repository.LightRgbRepository;
import com.govee.base_h71xx.light71xx.repository.LightRgbShareRepo;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ctlchannel.core.SourceType;
import com.govee.ctlchannel.req.IReq;
import com.govee.ctlchannel.resp.ApiResponse;
import com.govee.data.SkuCons;
import com.govee.mvvm.base.viewmodel.BaseViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSharedViewModel;
import com.govee.skubusiness.viewmodel.BaseSkuSubViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNlCtrShareVmNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlCtrShareVmNew.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareVmNew\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n*L\n1#1,601:1\n18#2,4:602\n18#2,4:606\n46#2,4:610\n18#2,4:618\n70#2,4:622\n18#2,4:626\n63#2,4:630\n18#2,4:634\n18#2,4:638\n18#2,4:642\n18#2,4:646\n40#3,4:614\n*S KotlinDebug\n*F\n+ 1 NlCtrShareVmNew.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareVmNew\n*L\n204#1:602,4\n208#1:606,4\n309#1:610,4\n349#1:618,4\n378#1:622,4\n441#1:626,4\n483#1:630,4\n312#1:634,4\n365#1:638,4\n464#1:642,4\n489#1:646,4\n338#1:614,4\n*E\n"})
/* loaded from: classes9.dex */
public final class NlCtrShareVmNew extends BaseSkuSubViewModel<LightRgbShareRepo> {

    @NotNull
    public static final Companion V = new Companion(null);

    @NotNull
    private final LightRgbRepository B;

    @Nullable
    private ModeDiy G;
    private boolean H;
    private boolean L;

    @NotNull
    private final Lazy M;

    @NotNull
    private final Lazy N;

    @NotNull
    private final Lazy P;

    @NotNull
    private final Lazy Q;

    @NotNull
    private final Lazy R;

    @NotNull
    private final Lazy S;

    @NotNull
    private final Lazy T;

    @SourceDebugExtension({"SMAP\nNlCtrShareVmNew.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlCtrShareVmNew.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareVmNew$Companion\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,601:1\n18#2,4:602\n*S KotlinDebug\n*F\n+ 1 NlCtrShareVmNew.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareVmNew$Companion\n*L\n66#1:602,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ NlCtrShareVmNew createControlVm$default(Companion companion, BaseSkuSharedViewModel baseSkuSharedViewModel, ComponentActivity componentActivity, boolean z2, boolean z5, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            if ((i2 & 8) != 0) {
                z5 = true;
            }
            return companion.a(baseSkuSharedViewModel, componentActivity, z2, z5);
        }

        @NotNull
        public final NlCtrShareVmNew a(@Nullable BaseSkuSharedViewModel<?, ?> baseSkuSharedViewModel, @NotNull ComponentActivity activity, boolean z2, boolean z5) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NlCtrShareVmNew nlCtrShareVmNew = (NlCtrShareVmNew) new ViewModelProvider(activity).get(NlCtrShareVmNew.class);
            nlCtrShareVmNew.I0(z2);
            nlCtrShareVmNew.p0().o(z5);
            nlCtrShareVmNew.s0();
            nlCtrShareVmNew.A(baseSkuSharedViewModel);
            SafeLog.Companion companion = SafeLog.Companion;
            if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
                return nlCtrShareVmNew;
            }
            LogInfra.Log.d("NlCtrShareVmNew", "注册NlCtrShareVmNew到共享vm");
            return nlCtrShareVmNew;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77702a;

        static {
            int[] iArr = new int[LightSubMode.values().length];
            try {
                iArr[LightSubMode.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightSubMode.SCENE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightSubMode.DIY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightSubMode.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f77702a = iArr;
        }
    }

    public NlCtrShareVmNew() {
        l(true);
        this.B = new LightRgbRepository();
        this.M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.D0();
            }
        });
        this.N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.C0();
            }
        });
        this.P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.y0();
            }
        });
        this.Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.x0();
            }
        });
        this.R = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.A0();
            }
        });
        this.S = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.B0();
            }
        });
        this.T = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareVmNew.z0(this.f77721c);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData A0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData B0() {
        return new MutableLiveData(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicBoolean C0() {
        return new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelProvider D0() {
        return new ModelProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(NlCtrShareVmNew nlCtrShareVmNew, boolean z2, SourceType sendType) {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        nlCtrShareVmNew.M0(z2, sendType.name());
        return Unit.f141676a;
    }

    private final void G0(BrightnessOnOff brightnessOnOff) {
        l0().e(brightnessOnOff);
    }

    private final void J0(LightModeInfo lightModeInfo, boolean z2) {
        if (lightModeInfo != null) {
            l0().f(lightModeInfo);
            if (l0().b().k() == LightSubMode.DIY) {
                M0(z2, ParamFixedValue.f27042c0);
            }
        }
    }

    static /* synthetic */ void K0(NlCtrShareVmNew nlCtrShareVmNew, LightModeInfo lightModeInfo, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        nlCtrShareVmNew.J0(lightModeInfo, z2);
    }

    private final void M0(boolean z2, String str) {
        if (l0().c() != null) {
            ModeDiy modeDiyC = l0().c();
            List<Integer> listF = modeDiyC != null ? modeDiyC.f() : null;
            if (listF != null && !listF.isEmpty()) {
                return;
            }
        }
        if (z2) {
            l0().g(LightRgbRepository.loadLocalDiyParams$default(this.B, w().sku, null, 2, null));
            return;
        }
        if (!u().F().isConnect() || l0().a().f() != 1 || (!u().I().q() && w().goodsType != 208)) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strG, "------------------------from:" + str + " ,ctl set failed , wait for updateUiVisible");
            }
            o0().set(true);
            return;
        }
        o0().set(false);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strG2 = g();
        Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG2, "-------syncCurrentDiyParams loadDiyParams from: " + str + " ");
        }
        u0();
    }

    private final void N0() {
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        UtlisKt.logi(strG, "更新亮度或者开关写失败ui");
        j0().postValue(l0().a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0(boolean z2) {
        if (this.H != z2 && !z2 && !Intrinsics.areEqual(w().sku, SkuCons.f86324n)) {
            NlCtrShareVmNew$mExtInfo$2$1 nlCtrShareVmNew$mExtInfo$2$1L0 = l0();
            BrightnessOnOff brightnessOnOffC = l0().a().c();
            brightnessOnOffC.i(0);
            nlCtrShareVmNew$mExtInfo$2$1L0.e(brightnessOnOffC);
        }
        this.H = z2;
    }

    private final void P0() {
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        UtlisKt.logi(strG, "更新diy写失败ui");
        m0().postValue(l0().b());
        k0().postValue(l0().c());
    }

    private final void Q0() {
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        UtlisKt.logi(strG, "更新场景或者颜色模式写失败ui");
        m0().postValue(l0().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(boolean z2) {
        if (z2 && o0().get() && l0().a().f() == 1) {
            o0().set(false);
            M0(false, "updateUiVisible");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(NlCtrShareVmNew nlCtrShareVmNew, BrightnessOnOff brightnessOnOff, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = nlCtrShareVmNew.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "write BrightnessOnOffController , result = " + z2);
        }
        if (z2) {
            nlCtrShareVmNew.l0().e(brightnessOnOff);
        } else {
            nlCtrShareVmNew.N0();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(NlCtrShareVmNew nlCtrShareVmNew, BrightnessOnOff brightnessOnOff, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = nlCtrShareVmNew.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "write changeOnOff , result = " + z2);
        }
        if (z2) {
            nlCtrShareVmNew.l0().e(brightnessOnOff);
        } else {
            nlCtrShareVmNew.N0();
        }
        return Unit.f141676a;
    }

    public static /* synthetic */ void changeLightRgb$default(NlCtrShareVmNew nlCtrShareVmNew, int i2, int i3, Byte b3, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            b3 = null;
        }
        nlCtrShareVmNew.Z(i2, i3, b3);
    }

    public static /* synthetic */ void changeMode$default(NlCtrShareVmNew nlCtrShareVmNew, LightSubMode lightSubMode, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        nlCtrShareVmNew.a0(lightSubMode, z2);
    }

    private final void e0(final LightModeInfo lightModeInfo) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.v(strG, "设置rgb颜色信息:" + KtExtKt.toJson(lightModeInfo));
        }
        BaseSkuSubViewModel.sendController$default(this, new LightRgbController(lightModeInfo), true, null, null, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareVmNew.f0(this.f77718c, lightModeInfo, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        }, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(NlCtrShareVmNew nlCtrShareVmNew, LightModeInfo lightModeInfo, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = nlCtrShareVmNew.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "controlLightRgbModeInfo , result = " + z2 + ", lightModeInfo:" + KtExtKt.toJson(lightModeInfo));
        }
        if (z2) {
            nlCtrShareVmNew.l0().f(lightModeInfo);
            if (nlCtrShareVmNew.l0().b().k() == LightSubMode.DIY) {
                nlCtrShareVmNew.M0(true, ParamFixedValue.f27042c0);
            }
        } else {
            nlCtrShareVmNew.Q0();
        }
        return Unit.f141676a;
    }

    private final void g0(DiyMultipleControl diyMultipleControl) {
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "excuDiyMulti :" + u().hasBleConnected() + "--" + u().hasIotConnected() + "  " + BleUtil.bytesToHexString(diyMultipleControl.getValue()));
        }
        if (this.L) {
            a0(LightSubMode.DIY, false);
            return;
        }
        if (u().hasBleConnected()) {
            BaseViewModel.showLoading$default(this, null, 1, null);
            BaseSkuSharedViewModel.sendController$default(u(), diyMultipleControl, false, IReq.SendType.ONLYBLE, null, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NlCtrShareVmNew.h0(this.f77713c, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
                }
            }, 10, null);
            return;
        }
        if (u().hasIotConnected()) {
            BaseViewModel.showLoading$default(this, null, 1, null);
            BaseSkuSharedViewModel.sendIotCmd$default(u(), i0(diyMultipleControl), true, null, null, null, 28, null);
        } else {
            String strG2 = g();
            Intrinsics.checkNotNullExpressionValue(strG2, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.e(strG2, "excuDiyMulti :连接状态全部断开，指令控制失败");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(NlCtrShareVmNew nlCtrShareVmNew, boolean z2, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "<unused var>");
        nlCtrShareVmNew.i();
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = nlCtrShareVmNew.g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "excuDiyMulti result = " + z2);
        }
        if (z2) {
            nlCtrShareVmNew.a0(LightSubMode.DIY, false);
        } else {
            nlCtrShareVmNew.P0();
        }
        return Unit.f141676a;
    }

    private final NlCtrShareVmNew$mExtInfo$2$1 l0() {
        return (NlCtrShareVmNew$mExtInfo$2$1) this.T.getValue();
    }

    private final AtomicBoolean o0() {
        return (AtomicBoolean) this.N.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        j0().postValue(l0().a());
        m0().postValue(l0().b());
    }

    private final void u0() {
        if (l0().c() == null) {
            this.G = LightRgbRepository.loadLocalDiyParams$default(this.B, w().sku, null, 2, null);
            l0().g(this.G);
        } else {
            this.G = l0().c();
        }
        if (LogInfra.openLog()) {
            String strG = g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            ModeDiy modeDiy = this.G;
            UtlisKt.logd(strG, "loadDiyParams: " + (modeDiy != null ? KtExtKt.toJson(modeDiy) : null));
        }
        ModeDiy modeDiy2 = this.G;
        if (modeDiy2 != null) {
            g0(new DiyMultipleControl(modeDiy2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData x0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData y0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$mExtInfo$2$1] */
    public static final NlCtrShareVmNew$mExtInfo$2$1 z0(final NlCtrShareVmNew nlCtrShareVmNew) {
        return new AbsExpandInfo() { // from class: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareVmNew$mExtInfo$2$1
            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onBrightnessOnOffChange(BrightnessOnOff brightnessOnOff) {
                Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
                if (brightnessOnOff.e()) {
                    this.f77705e.p0().k(this.f77705e.w().sku, brightnessOnOff.d());
                }
                this.f77705e.j0().postValue(brightnessOnOff.c());
            }

            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onDiyParamsChange(ModeDiy modeDiy) {
                if (modeDiy != null) {
                    this.f77705e.k0().postValue(modeDiy);
                }
            }

            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onSubModeInfoChange(LightModeInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                this.f77705e.m0().postValue(info);
                if (info.k() == LightSubMode.COLOR) {
                    this.f77705e.p0().l(this.f77705e.w().sku, info.i());
                } else if (info.k() == LightSubMode.SCENE) {
                    this.f77705e.p0().m(this.f77705e.w().sku, info.j());
                }
                this.f77705e.p0().n(this.f77705e.w().sku, info.k().getByteValue());
            }
        };
    }

    @Override // com.govee.skubusiness.viewmodel.BaseSkuSubViewModel
    public void D() {
        super.D();
        x().i(l0(), this.L, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareVmNew.E0(this.f77720c, ((Boolean) obj).booleanValue(), (SourceType) obj2);
            }
        });
    }

    public final void F0(int i2) {
        l0().a().g(i2);
    }

    public final void H0() {
        NlCtrShareVmNew$mExtInfo$2$1 nlCtrShareVmNew$mExtInfo$2$1L0 = l0();
        LightModeInfo lightModeInfo = new LightModeInfo(null, null, null, null, 15, null);
        int i2 = 0;
        lightModeInfo.m(new ModeColor(i2, i2, 3, 0 == true ? 1 : 0));
        nlCtrShareVmNew$mExtInfo$2$1L0.f(lightModeInfo);
        l0().b().o(LightSubMode.Companion.a(LightRgbRepository.loadLocalSubMode$default(this.B, w().sku, 0, 2, null)));
    }

    public final void I0(boolean z2) {
        this.L = z2;
    }

    public final void L0(boolean z2) {
        l0().a().i(z2 ? 1 : 0);
        l0().a().h(false);
    }

    public final void U() {
        changeMode$default(this, l0().b().k(), false, 2, null);
    }

    public final void V(int i2, int i3, int i5, @NotNull List<Integer> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ModeDiy modeDiy = this.G;
        if (modeDiy == null) {
            this.G = new ModeDiy(i2, i5, data);
        } else if (modeDiy != null) {
            modeDiy.l(i2);
            modeDiy.j(i3);
            modeDiy.m(i5);
            modeDiy.k(data);
        }
        ModeDiy modeDiy2 = this.G;
        if (modeDiy2 != null) {
            g0(new DiyMultipleControl(modeDiy2));
        }
    }

    public final void W() {
        onCleared();
    }

    public final void X(int i2) {
        final BrightnessOnOff brightnessOnOffC = l0().a().c();
        brightnessOnOffC.h(true);
        brightnessOnOffC.g(i2);
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        RecordUtilsKt.recordUseCount(sku, ParamFixedValue.y5);
        if (!this.L) {
            BaseSkuSharedViewModel.sendController$default(u(), new BrightnessOnOffController(brightnessOnOffC), true, null, null, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NlCtrShareVmNew.Y(this.f77716c, brightnessOnOffC, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
                }
            }, 12, null);
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(strG, "changeBrightness()  " + brightnessOnOffC);
        }
        G0(brightnessOnOffC);
    }

    public final void Z(int i2, int i3, @Nullable Byte b3) {
        LightModeInfo lightModeInfo = new LightModeInfo(null, new ModeColor(i3, 0, 2, null), null, b3, 5, null);
        if (this.L) {
            K0(this, lightModeInfo, false, 2, null);
            return;
        }
        ModeColor.Companion companion = ModeColor.f77592c;
        byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(i3, true);
        Intrinsics.checkNotNullExpressionValue(signedBytesFor3, "getSignedBytesFor3(...)");
        int iB = companion.b(signedBytesFor3, 0);
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "changeLightRgb colorInt: " + i3 + " color: " + iB + "   colorFromTypeMyColors:" + i2);
        }
        e0(lightModeInfo);
    }

    public final void a0(@NotNull LightSubMode lightSubMode, boolean z2) {
        Intrinsics.checkNotNullParameter(lightSubMode, "lightSubMode");
        int i2 = WhenMappings.f77702a[lightSubMode.ordinal()];
        if (i2 == 1) {
            ModeColor modeColorI = l0().b().i();
            if (modeColorI == null) {
                modeColorI = LightRgbRepository.loadLocalModeColor$default(this.B, w().sku, null, 2, null);
            }
            LightModeInfo lightModeInfo = new LightModeInfo(lightSubMode, modeColorI, null, null, 12, null);
            String sku = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku, "sku");
            RecordUtilsKt.recordUseCount(sku, ParamFixedValue.z5);
            if (this.L) {
                K0(this, lightModeInfo, false, 2, null);
                return;
            } else {
                e0(lightModeInfo);
                return;
            }
        }
        if (i2 == 2) {
            ModeScene modeSceneJ = l0().b().j();
            if (modeSceneJ == null) {
                modeSceneJ = LightRgbRepository.loadLocalModeScene$default(this.B, w().sku, null, 2, null);
            }
            LightModeInfo lightModeInfo2 = new LightModeInfo(lightSubMode, null, modeSceneJ, null, 10, null);
            String sku2 = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku2, "sku");
            RecordUtilsKt.recordUseCount(sku2, "night_light_mode_scenes_use");
            if (this.L) {
                K0(this, lightModeInfo2, false, 2, null);
                return;
            } else {
                e0(lightModeInfo2);
                return;
            }
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            LightModeInfo lightModeInfo3 = new LightModeInfo(lightSubMode, null, null, null, 14, null);
            String sku3 = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku3, "sku");
            RecordUtilsKt.recordUseCount(sku3, ParamFixedValue.B5);
            if (this.L) {
                K0(this, lightModeInfo3, false, 2, null);
                return;
            } else {
                e0(lightModeInfo3);
                return;
            }
        }
        if (z2) {
            String sku4 = w().sku;
            Intrinsics.checkNotNullExpressionValue(sku4, "sku");
            RecordUtilsKt.recordUseCount(sku4, "night_light_mode_diy_use");
            u0();
            return;
        }
        LightModeInfo lightModeInfo4 = new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null);
        if (this.L) {
            l0().f(lightModeInfo4);
            l0().g(this.G);
            return;
        }
        ModeDiy modeDiy = this.G;
        if (modeDiy != null) {
            l0().g(modeDiy);
            this.B.j(w().sku, modeDiy);
        }
        e0(lightModeInfo4);
    }

    public final void b0() {
        int i2 = l0().a().f() == 1 ? 0 : 1;
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        String str = i2 == 1 ? ParamFixedValue.L4 : ParamFixedValue.M4;
        Intrinsics.checkNotNull(str);
        RecordUtilsKt.recordUseCount(sku, str);
        final BrightnessOnOff brightnessOnOffC = l0().a().c();
        brightnessOnOffC.i(i2);
        brightnessOnOffC.h(false);
        BaseSkuSharedViewModel.sendController$default(u(), new BrightnessOnOffController(brightnessOnOffC), true, null, null, new Function2() { // from class: com.govee.base_h71xx.light71xx.viewModel.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NlCtrShareVmNew.c0(this.f77714c, brightnessOnOffC, ((Boolean) obj).booleanValue(), (ApiResponse) obj2);
            }
        }, 12, null);
    }

    public final void d0(@NotNull SceneItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LightModeInfo lightModeInfo = new LightModeInfo(LightSubMode.SCENE, null, new ModeScene(item.g()), null, 10, null);
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        RecordUtilsKt.recordUseCount(sku, ParamFixedValue.C5 + ResUtil.getString4English(item.f()));
        if (this.L) {
            K0(this, lightModeInfo, false, 2, null);
        } else {
            e0(lightModeInfo);
        }
    }

    @NotNull
    public final CmdMultiSync i0(@NotNull DiyMultipleControl multipleControl) {
        Intrinsics.checkNotNullParameter(multipleControl, "multipleControl");
        ModeDiy modeDiy = this.G;
        if (modeDiy != null) {
            l0().g(modeDiy);
            this.B.j(w().sku, modeDiy);
        }
        List<byte[]> multipleWriteBytesV1 = MultipleBleBytes.getMultipleWriteBytesV1(multipleControl);
        LightRgbController lightRgbController = new LightRgbController(new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null));
        if (multipleWriteBytesV1 != null) {
            multipleWriteBytesV1.add(lightRgbController.getValue());
        }
        Intrinsics.checkNotNull(multipleWriteBytesV1);
        return new CmdMultiSync(multipleWriteBytesV1);
    }

    @NotNull
    public final MutableLiveData<BrightnessOnOff> j0() {
        return (MutableLiveData) this.Q.getValue();
    }

    @NotNull
    public final MutableLiveData<ModeDiy> k0() {
        return (MutableLiveData) this.P.getValue();
    }

    @NotNull
    public final MutableLiveData<LightModeInfo> m0() {
        return (MutableLiveData) this.R.getValue();
    }

    @NotNull
    public final MutableLiveData<Boolean> n0() {
        return (MutableLiveData) this.S.getValue();
    }

    @Override // com.govee.mvvm.base.viewmodel.BaseViewModel, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        if (EventBus.getDefault().l(this)) {
            EventBus.getDefault().x(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventColorUpdate(@Nullable ColorsM.EventColorUpdate eventColorUpdate) {
        n0().postValue(Boolean.TRUE);
    }

    @NotNull
    public final LightRgbRepository p0() {
        return this.B;
    }

    @NotNull
    public final ModelProvider q0() {
        return (ModelProvider) this.M.getValue();
    }

    public final int r0(@Nullable Integer num) {
        ModelProvider modelProviderQ0 = q0();
        String sku = w().sku;
        Intrinsics.checkNotNullExpressionValue(sku, "sku");
        return ModelProvider.chooseItemScenesLabelResId$default(modelProviderQ0, sku, num, 0, 4, null);
    }

    public final boolean t0() {
        return this.L;
    }

    public final void v0() {
        F0(this.B.d(w().sku, 100));
    }

    public final void w0() {
        NlCtrShareVmNew$mExtInfo$2$1 nlCtrShareVmNew$mExtInfo$2$1L0 = l0();
        LightModeInfo lightModeInfo = new LightModeInfo(null, null, null, null, 15, null);
        LightSubMode.Companion companion = LightSubMode.Companion;
        lightModeInfo.o(companion.a(LightRgbRepository.loadLocalSubMode$default(this.B, w().sku, 0, 2, null)));
        int i2 = WhenMappings.f77702a[lightModeInfo.k().ordinal()];
        if (i2 == 1) {
            lightModeInfo.m(LightRgbRepository.loadLocalModeColor$default(this.B, w().sku, null, 2, null));
        } else if (i2 == 2) {
            lightModeInfo.n(LightRgbRepository.loadLocalModeScene$default(this.B, w().sku, null, 2, null));
        } else if (i2 == 3) {
            l0().g(LightRgbRepository.loadLocalDiyParams$default(this.B, w().sku, null, 2, null));
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        nlCtrShareVmNew$mExtInfo$2$1L0.f(lightModeInfo);
        l0().b().o(companion.a(LightRgbRepository.loadLocalSubMode$default(this.B, w().sku, 0, 2, null)));
    }

    @Override // com.govee.skubusiness.viewmodel.BaseSkuSubViewModel
    public void z() {
        super.z();
        BaseViewModel.scopeLaunch$default(this, null, new NlCtrShareVmNew$initObserver$1(this, null), 1, null);
    }
}