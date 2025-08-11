package com.govee.base_h71xx.light71xx.viewModel;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2kt.utils.BleUtils;
import com.govee.base2light.ble.AbsBle;
import com.govee.base2light.ble.BleUtil;
import com.govee.base2light.ble.comm.MultipleBleBytes;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.ble.controller.EventMultipleDiy;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base2light.pact.ble.IBleOpResult;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.vm.PluginOpViewModel;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffController;
import com.govee.base_h71xx.light71xx.controller.BrightnessOnOffEvent;
import com.govee.base_h71xx.light71xx.controller.DiyMultipleControl;
import com.govee.base_h71xx.light71xx.controller.LightModeEvent;
import com.govee.base_h71xx.light71xx.controller.LightRgbController;
import com.govee.base_h71xx.light71xx.model.AbsExpandInfo;
import com.govee.base_h71xx.light71xx.model.BrightnessOnOff;
import com.govee.base_h71xx.light71xx.model.LightModeInfo;
import com.govee.base_h71xx.light71xx.model.LightSubCmd;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import com.govee.base_h71xx.light71xx.model.ModeColor;
import com.govee.base_h71xx.light71xx.model.ModeDiy;
import com.govee.base_h71xx.light71xx.model.ModeScene;
import com.govee.base_h71xx.light71xx.model.SceneItem;
import com.govee.base_h71xx.light71xx.repository.LightRgbRepository;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.data.SkuCons;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nNlCtrShareViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlCtrShareViewModel.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareViewModel\n+ 2 utlis.kt\ncom/govee/base_h71xx/utils/UtlisKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,773:1\n40#2,4:774\n40#2,4:778\n40#2,4:782\n63#3,4:786\n*S KotlinDebug\n*F\n+ 1 NlCtrShareViewModel.kt\ncom/govee/base_h71xx/light71xx/viewModel/NlCtrShareViewModel\n*L\n262#1:774,4\n448#1:778,4\n459#1:782,4\n593#1:786,4\n*E\n"})
/* loaded from: classes9.dex */
public final class NlCtrShareViewModel extends PluginOpViewModel<LightRgbRepository> {

    @NotNull
    public static final Companion X = new Companion(null);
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

    @Nullable
    private IPlugOpCallbackAdapter V;

    @Nullable
    private ModeDiy W;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ NlCtrShareViewModel produceInstance$default(Companion companion, ComponentActivity componentActivity, boolean z2, boolean z5, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                z2 = false;
            }
            if ((i2 & 4) != 0) {
                z5 = true;
            }
            return companion.a(componentActivity, z2, z5);
        }

        @NotNull
        public final NlCtrShareViewModel a(@NotNull ComponentActivity activity, boolean z2, boolean z5) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            NlCtrShareViewModel nlCtrShareViewModel = (NlCtrShareViewModel) new ViewModelProvider(activity).get(NlCtrShareViewModel.class);
            nlCtrShareViewModel.y0(z2);
            NlCtrShareViewModel.access$getMRepo(nlCtrShareViewModel).o(z5);
            nlCtrShareViewModel.i0();
            return nlCtrShareViewModel;
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77699a;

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
            f77699a = iArr;
        }
    }

    public NlCtrShareViewModel() {
        this.f25844c = "NightLight";
        this.M = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.t0();
            }
        });
        this.N = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.s0();
            }
        });
        this.P = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.o0();
            }
        });
        this.Q = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.n0();
            }
        });
        this.R = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.q0();
            }
        });
        this.S = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.r0();
            }
        });
        this.T = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.viewModel.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NlCtrShareViewModel.p0(this.f77706c);
            }
        });
        this.V = new NlCtrShareViewModel$mIPlugOpCallbackAdapter$1(this);
    }

    private final void C0(boolean z2, String str) {
        AbsIotOpV1 absIotOpV1Q;
        if (b0().c() != null) {
            ModeDiy modeDiyC = b0().c();
            List<Integer> listF = modeDiyC != null ? modeDiyC.f() : null;
            if (listF != null && !listF.isEmpty()) {
                return;
            }
        }
        if (z2) {
            b0().g(LightRgbRepository.loadLocalDiyParams$default(r(), s(), null, 2, null));
            return;
        }
        AbsBleOp absBleOpL = l();
        if (((absBleOpL == null || !absBleOpL.isOpCommEnable()) && ((absIotOpV1Q = q()) == null || !absIotOpV1Q.isOpCommEnable())) || b0().a().f() != 1) {
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            UtlisKt.logd(TAG, "------------------------from:" + str + " ,ctl set failed , wait for updateUiVisible");
            f0().set(true);
            return;
        }
        f0().set(false);
        String TAG2 = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        UtlisKt.logd(TAG2, "-------syncCurrentDiyParams loadDiyParams from: " + str + " ");
        k0();
    }

    private final void D0() {
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "更新亮度或者开关写失败ui");
        Z().postValue(b0().a());
    }

    private final void E0() {
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "更新diy写失败ui");
        c0().postValue(b0().b());
        a0().postValue(b0().c());
    }

    private final void F0() {
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "更新场景或者颜色模式写失败ui");
        c0().postValue(b0().b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(byte[] bArr) {
        if (bArr == null || bArr.length != 20) {
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            UtlisKt.loge(TAG, "dealFailBytes() ble协议不完整");
            return;
        }
        if (LogInfra.openLog()) {
            String TAG2 = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            UtlisKt.loge(TAG2, "dealFailBytes cmd: " + BleUtils.f35496a.j(bArr[1]));
        }
        if (BleProtocolConstants.f77953a.b0() != bArr[1]) {
            if (-93 == bArr[0]) {
                v();
                E0();
                return;
            }
            return;
        }
        v();
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        Intrinsics.checkNotNullExpressionValue(validBleBytes, "parseValidBleBytes(...)");
        int unsignedByte = BleUtil.getUnsignedByte(validBleBytes[0]);
        LightSubCmd.Companion companion = LightSubCmd.f77585b;
        if (unsignedByte == companion.b()) {
            D0();
        } else if (unsignedByte == companion.a()) {
            F0();
        }
    }

    private final void X(DiyMultipleControl diyMultipleControl) {
        if (LogInfra.openLog()) {
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            AbsBleOp absBleOpL = l();
            Boolean boolValueOf = absBleOpL != null ? Boolean.valueOf(absBleOpL.isOpCommEnable()) : null;
            AbsIotOpV1 absIotOpV1Q = q();
            Boolean boolValueOf2 = absIotOpV1Q != null ? Boolean.valueOf(absIotOpV1Q.isOpCommEnable()) : null;
            UtlisKt.logd(TAG, "excuDiyMulti :" + boolValueOf + "--" + boolValueOf2 + "  " + BleUtil.bytesToHexString(diyMultipleControl.getValue()));
        }
        if (this.L) {
            T(LightSubMode.DIY, false);
            return;
        }
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 != null && absBleOpL2.isOpCommEnable()) {
            PluginOpViewModel.showLoading$default(this, 0L, 1, null);
            AbsBleOp absBleOpL3 = l();
            if (absBleOpL3 != null) {
                absBleOpL3.executeMultiOpV1(diyMultipleControl);
                return;
            }
            return;
        }
        AbsIotOpV1 absIotOpV1Q2 = q();
        if (absIotOpV1Q2 == null || !absIotOpV1Q2.isOpCommEnable()) {
            return;
        }
        PluginOpViewModel.showLoading$default(this, 0L, 1, null);
        AbsIotOpV1 absIotOpV1Q3 = q();
        if (absIotOpV1Q3 != null) {
            absIotOpV1Q3.writeCmd(Y(diyMultipleControl));
        }
    }

    public static final /* synthetic */ LightRgbRepository access$getMRepo(NlCtrShareViewModel nlCtrShareViewModel) {
        return nlCtrShareViewModel.r();
    }

    public static /* synthetic */ void changeMode$default(NlCtrShareViewModel nlCtrShareViewModel, LightSubMode lightSubMode, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        nlCtrShareViewModel.T(lightSubMode, z2);
    }

    private final AtomicBoolean f0() {
        return (AtomicBoolean) this.N.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        Z().postValue(b0().a());
        c0().postValue(b0().b());
    }

    private final void k0() {
        if (b0().c() == null) {
            this.W = LightRgbRepository.loadLocalDiyParams$default(r(), s(), null, 2, null);
            b0().g(this.W);
        } else {
            this.W = b0().c();
        }
        if (LogInfra.openLog()) {
            String TAG = this.f25844c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            ModeDiy modeDiy = this.W;
            UtlisKt.logd(TAG, "loadDiyParams: " + (modeDiy != null ? KtExKt.toJson(modeDiy) : null));
        }
        ModeDiy modeDiy2 = this.W;
        if (modeDiy2 != null) {
            X(new DiyMultipleControl(modeDiy2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData n0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData o0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.govee.base_h71xx.light71xx.viewModel.NlCtrShareViewModel$mExtInfo$2$1] */
    public static final NlCtrShareViewModel$mExtInfo$2$1 p0(final NlCtrShareViewModel nlCtrShareViewModel) {
        return new AbsExpandInfo() { // from class: com.govee.base_h71xx.light71xx.viewModel.NlCtrShareViewModel$mExtInfo$2$1
            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onBrightnessOnOffChange(BrightnessOnOff brightnessOnOff) {
                Intrinsics.checkNotNullParameter(brightnessOnOff, "brightnessOnOff");
                if (brightnessOnOff.e()) {
                    NlCtrShareViewModel.access$getMRepo(this.f77700e).k(this.f77700e.s(), brightnessOnOff.d());
                }
                this.f77700e.Z().postValue(brightnessOnOff.c());
            }

            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onDiyParamsChange(ModeDiy modeDiy) {
                if (modeDiy != null) {
                    this.f77700e.a0().postValue(modeDiy);
                }
            }

            @Override // com.govee.base_h71xx.light71xx.model.NotifyChangePoint
            public void onSubModeInfoChange(LightModeInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                this.f77700e.c0().postValue(info);
                if (info.k() == LightSubMode.COLOR) {
                    NlCtrShareViewModel.access$getMRepo(this.f77700e).l(this.f77700e.s(), info.i());
                } else if (info.k() == LightSubMode.SCENE) {
                    NlCtrShareViewModel.access$getMRepo(this.f77700e).m(this.f77700e.s(), info.j());
                }
                NlCtrShareViewModel.access$getMRepo(this.f77700e).n(this.f77700e.s(), info.k().getByteValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData q0() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData r0() {
        return new MutableLiveData(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AtomicBoolean s0() {
        return new AtomicBoolean(false);
    }

    public static /* synthetic */ void setLightModeInfo$default(NlCtrShareViewModel nlCtrShareViewModel, LightModeInfo lightModeInfo, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        nlCtrShareViewModel.z0(lightModeInfo, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelProvider t0() {
        return new ModelProvider();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(boolean z2, byte[] bArr) {
        if (bArr[1] != BleProtocolConstants.f77953a.b0()) {
            if (-93 == bArr[0] && z2) {
                v();
                return;
            }
            return;
        }
        v();
        byte[] validBleBytes = BleUtil.parseValidBleBytes(bArr);
        int unsignedByte = BleUtil.getUnsignedByte(validBleBytes[0]);
        LightSubCmd.Companion companion = LightSubCmd.f77585b;
        if (unsignedByte == companion.b()) {
            if (this.L) {
                return;
            }
            BrightnessOnOff.Companion companion2 = BrightnessOnOff.f77571h;
            Intrinsics.checkNotNull(validBleBytes);
            b0().e(companion2.b(validBleBytes, 1));
            return;
        }
        if (unsignedByte != companion.a() || this.L) {
            return;
        }
        LightModeInfo.Companion companion3 = LightModeInfo.f77579i;
        Intrinsics.checkNotNull(validBleBytes);
        b0().f(companion3.b(validBleBytes, 1));
        if (b0().b().k() == LightSubMode.DIY) {
            C0(z2, ParamFixedValue.Wa);
        }
    }

    private final void w0(BrightnessOnOff brightnessOnOff) {
        b0().e(brightnessOnOff);
    }

    public final void A0(@Nullable ModeDiy modeDiy) {
        this.W = modeDiy;
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void B(@Nullable IPlugOpCallbackAdapter iPlugOpCallbackAdapter) {
        this.V = iPlugOpCallbackAdapter;
    }

    public final void B0(boolean z2) {
        b0().a().i(z2 ? 1 : 0);
        b0().a().h(false);
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void G(boolean z2) {
        if (m().getValue() != null && !Intrinsics.areEqual(m().getValue(), Boolean.valueOf(z2)) && !z2 && !Intrinsics.areEqual(s(), SkuCons.f86324n)) {
            AbsExpandInfo absExpandInfoB0 = b0();
            BrightnessOnOff brightnessOnOffC = b0().a().c();
            brightnessOnOffC.i(0);
            absExpandInfoB0.e(brightnessOnOffC);
        }
        m().postValue(Boolean.valueOf(z2));
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    public void H(boolean z2) {
        super.H(z2);
        if (z2 && f0().get() && b0().a().f() == 1) {
            f0().set(false);
            C0(false, "updateUiVisible");
        }
    }

    public final void P() {
        changeMode$default(this, b0().b().k(), false, 2, null);
    }

    public final void Q(int i2, int i3, int i5, @NotNull List<Integer> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ModeDiy modeDiy = this.W;
        if (modeDiy == null) {
            this.W = new ModeDiy(i2, i5, data);
        } else if (modeDiy != null) {
            modeDiy.l(i2);
            modeDiy.j(i3);
            modeDiy.m(i5);
            modeDiy.k(data);
        }
        ModeDiy modeDiy2 = this.W;
        if (modeDiy2 != null) {
            X(new DiyMultipleControl(modeDiy2));
        }
    }

    public final void R(int i2) {
        BrightnessOnOff brightnessOnOffC = b0().a().c();
        brightnessOnOffC.h(true);
        brightnessOnOffC.g(i2);
        String strS = s();
        if (strS != null) {
            RecordUtilsKt.recordUseCount(strS, ParamFixedValue.y5);
        }
        if (!this.L) {
            PluginOpViewModel.excuSingle$default(this, new BrightnessOnOffController(brightnessOnOffC), true, null, null, 12, null);
            return;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG, "changeBrightness()  " + brightnessOnOffC);
        }
        w0(brightnessOnOffC);
    }

    public final void S(int i2, int i3) {
        LightModeInfo lightModeInfo = new LightModeInfo(null, new ModeColor(i3, 0, 2, null), null, null, 13, null);
        if (this.L) {
            setLightModeInfo$default(this, lightModeInfo, false, 2, null);
            return;
        }
        ModeColor.Companion companion = ModeColor.f77592c;
        byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(i3, true);
        Intrinsics.checkNotNullExpressionValue(signedBytesFor3, "getSignedBytesFor3(...)");
        int iB = companion.b(signedBytesFor3, 0);
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logd(TAG, "changeLightRgb colorInt: " + i3 + " color: " + iB + "   colorFromTypeMyColors:" + i2);
        PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo), true, null, null, 12, null);
    }

    public final void T(@NotNull LightSubMode lightSubMode, boolean z2) {
        Intrinsics.checkNotNullParameter(lightSubMode, "lightSubMode");
        int i2 = WhenMappings.f77699a[lightSubMode.ordinal()];
        if (i2 == 1) {
            ModeColor modeColorI = b0().b().i();
            if (modeColorI == null) {
                modeColorI = LightRgbRepository.loadLocalModeColor$default(r(), s(), null, 2, null);
            }
            LightModeInfo lightModeInfo = new LightModeInfo(lightSubMode, modeColorI, null, null, 12, null);
            String strS = s();
            if (strS != null) {
                RecordUtilsKt.recordUseCount(strS, ParamFixedValue.z5);
            }
            if (this.L) {
                setLightModeInfo$default(this, lightModeInfo, false, 2, null);
                return;
            } else {
                PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo), true, null, null, 12, null);
                return;
            }
        }
        if (i2 == 2) {
            ModeScene modeSceneJ = b0().b().j();
            if (modeSceneJ == null) {
                modeSceneJ = LightRgbRepository.loadLocalModeScene$default(r(), s(), null, 2, null);
            }
            LightModeInfo lightModeInfo2 = new LightModeInfo(lightSubMode, null, modeSceneJ, null, 10, null);
            String strS2 = s();
            if (strS2 != null) {
                RecordUtilsKt.recordUseCount(strS2, "night_light_mode_scenes_use");
            }
            if (this.L) {
                setLightModeInfo$default(this, lightModeInfo2, false, 2, null);
                return;
            } else {
                PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo2), true, null, null, 12, null);
                return;
            }
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            LightModeInfo lightModeInfo3 = new LightModeInfo(lightSubMode, null, null, null, 14, null);
            String strS3 = s();
            if (strS3 != null) {
                RecordUtilsKt.recordUseCount(strS3, ParamFixedValue.B5);
            }
            if (this.L) {
                setLightModeInfo$default(this, lightModeInfo3, false, 2, null);
                return;
            } else {
                PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo3), true, null, null, 12, null);
                return;
            }
        }
        if (z2) {
            String strS4 = s();
            if (strS4 != null) {
                RecordUtilsKt.recordUseCount(strS4, "night_light_mode_diy_use");
            }
            k0();
            return;
        }
        LightModeInfo lightModeInfo4 = new LightModeInfo(LightSubMode.DIY, null, null, null, 14, null);
        if (this.L) {
            b0().f(lightModeInfo4);
            b0().g(this.W);
            return;
        }
        ModeDiy modeDiy = this.W;
        if (modeDiy != null) {
            b0().g(modeDiy);
            r().j(s(), modeDiy);
        }
        PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo4), true, null, null, 12, null);
    }

    public final void U() {
        int i2 = b0().a().f() == 1 ? 0 : 1;
        String strS = s();
        if (strS != null) {
            String str = i2 == 1 ? ParamFixedValue.L4 : ParamFixedValue.M4;
            Intrinsics.checkNotNull(str);
            RecordUtilsKt.recordUseCount(strS, str);
        }
        BrightnessOnOff brightnessOnOffC = b0().a().c();
        brightnessOnOffC.i(i2);
        brightnessOnOffC.h(false);
        PluginOpViewModel.excuSingle$default(this, new BrightnessOnOffController(brightnessOnOffC), true, null, null, 12, null);
    }

    public final void V(@NotNull SceneItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LightModeInfo lightModeInfo = new LightModeInfo(LightSubMode.SCENE, null, new ModeScene(item.g()), null, 10, null);
        String strS = s();
        if (strS != null) {
            RecordUtilsKt.recordUseCount(strS, ParamFixedValue.C5 + ResUtil.getString4English(item.f()));
        }
        if (this.L) {
            setLightModeInfo$default(this, lightModeInfo, false, 2, null);
        } else {
            PluginOpViewModel.excuSingle$default(this, new LightRgbController(lightModeInfo), true, null, null, 12, null);
        }
    }

    @NotNull
    public final CmdMultiSync Y(@NotNull DiyMultipleControl multipleControl) {
        Intrinsics.checkNotNullParameter(multipleControl, "multipleControl");
        ModeDiy modeDiy = this.W;
        if (modeDiy != null) {
            b0().g(modeDiy);
            r().j(s(), modeDiy);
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
    public final MutableLiveData<BrightnessOnOff> Z() {
        return (MutableLiveData) this.Q.getValue();
    }

    @NotNull
    public final MutableLiveData<ModeDiy> a0() {
        return (MutableLiveData) this.P.getValue();
    }

    @NotNull
    public final AbsExpandInfo b0() {
        return (AbsExpandInfo) this.T.getValue();
    }

    @NotNull
    public final MutableLiveData<LightModeInfo> c0() {
        return (MutableLiveData) this.R.getValue();
    }

    @Nullable
    public final ModeDiy d0() {
        return this.W;
    }

    @NotNull
    public final MutableLiveData<Boolean> e0() {
        return (MutableLiveData) this.S.getValue();
    }

    @NotNull
    public final ModelProvider g0() {
        return (ModelProvider) this.M.getValue();
    }

    public final int h0(@Nullable Integer num) {
        ModelProvider modelProviderG0 = g0();
        String strS = s();
        if (strS == null) {
            strS = "";
        }
        return ModelProvider.chooseItemScenesLabelResId$default(modelProviderG0, strS, num, 0, 4, null);
    }

    public final boolean j0() {
        return this.L;
    }

    public final void l0() {
        v0(r().d(s(), 100));
    }

    public final void m0() {
        AbsExpandInfo absExpandInfoB0 = b0();
        LightModeInfo lightModeInfo = new LightModeInfo(null, null, null, null, 15, null);
        LightSubMode.Companion companion = LightSubMode.Companion;
        lightModeInfo.o(companion.a(LightRgbRepository.loadLocalSubMode$default(r(), s(), 0, 2, null)));
        int i2 = WhenMappings.f77699a[lightModeInfo.k().ordinal()];
        if (i2 == 1) {
            lightModeInfo.m(LightRgbRepository.loadLocalModeColor$default(r(), s(), null, 2, null));
        } else if (i2 == 2) {
            lightModeInfo.n(LightRgbRepository.loadLocalModeScene$default(r(), s(), null, 2, null));
        } else if (i2 == 3) {
            b0().g(LightRgbRepository.loadLocalDiyParams$default(r(), s(), null, 2, null));
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        absExpandInfoB0.f(lightModeInfo);
        b0().b().o(companion.a(LightRgbRepository.loadLocalSubMode$default(r(), s(), 0, 2, null)));
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @Nullable
    public IPlugOpCallbackAdapter o() {
        return this.V;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventBrightness(@NotNull BrightnessOnOffEvent event) {
        AbsBle ble;
        AbsBleOp absBleOpL;
        IBleOpResult iBleOpResultX;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        boolean zE = event.e();
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "onEventBrightness() write = " + zE + " ; result = " + zD);
        if (zD) {
            b0().e(event.h());
        } else if (zE) {
            D0();
        }
        if (event.i()) {
            return;
        }
        v();
        if (zE && (absBleOpL = l()) != null && (iBleOpResultX = absBleOpL.x()) != null) {
            iBleOpResultX.bleWrite(event.b(), zD);
        }
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 == null || (ble = absBleOpL2.getBle()) == null) {
            return;
        }
        ble.n(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventColorUpdate(@Nullable ColorsM.EventColorUpdate eventColorUpdate) {
        e0().postValue(Boolean.TRUE);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventLightMode(@NotNull LightModeEvent event) {
        AbsBle ble;
        AbsBleOp absBleOpL;
        IBleOpResult iBleOpResultX;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        boolean zE = event.e();
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "onEventLightMode() write = " + zE + " ; result = " + zD);
        if (zD) {
            LightModeInfo lightModeInfoI = event.i();
            if (lightModeInfoI != null) {
                b0().f(lightModeInfoI);
                if (b0().b().k() == LightSubMode.DIY) {
                    C0(zE, ParamFixedValue.f27042c0);
                }
            }
        } else if (zE) {
            F0();
        }
        if (event.h()) {
            return;
        }
        v();
        if (zE && (absBleOpL = l()) != null && (iBleOpResultX = absBleOpL.x()) != null) {
            iBleOpResultX.bleWrite(event.b(), zD);
        }
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 == null || (ble = absBleOpL2.getBle()) == null) {
            return;
        }
        ble.n(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onEventMultipleDiy(@NotNull EventMultipleDiy event) {
        AbsBle ble;
        AbsBleOp absBleOpL;
        IBleOpResult iBleOpResultX;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zD = event.d();
        boolean zE = event.e();
        v();
        String TAG = this.f25844c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        UtlisKt.logi(TAG, "onEventMultipleDiy() write = " + zE + " ; result = " + zD);
        if (zE && (absBleOpL = l()) != null && (iBleOpResultX = absBleOpL.x()) != null) {
            iBleOpResultX.bleWrite(event.b(), zD);
        }
        AbsBleOp absBleOpL2 = l();
        if (absBleOpL2 != null && (ble = absBleOpL2.getBle()) != null) {
            ble.n(event);
        }
        if (zE) {
            if (zD) {
                T(LightSubMode.DIY, false);
            } else {
                E0();
            }
        }
    }

    @Override // com.govee.base_h71xx.base.vm.PluginOpViewModel
    @NotNull
    public AbsSingleController[] u() {
        int i2 = 1;
        return new AbsSingleController[]{new BrightnessOnOffController(null, i2, 0 == true ? 1 : 0), new LightRgbController(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)};
    }

    public final void v0(int i2) {
        b0().a().g(i2);
    }

    public final void x0() {
        AbsExpandInfo absExpandInfoB0 = b0();
        LightModeInfo lightModeInfo = new LightModeInfo(null, null, null, null, 15, null);
        int i2 = 0;
        lightModeInfo.m(new ModeColor(i2, i2, 3, 0 == true ? 1 : 0));
        absExpandInfoB0.f(lightModeInfo);
        b0().b().o(LightSubMode.Companion.a(LightRgbRepository.loadLocalSubMode$default(r(), s(), 0, 2, null)));
    }

    public final void y0(boolean z2) {
        this.L = z2;
    }

    public final void z0(@Nullable LightModeInfo lightModeInfo, boolean z2) {
        if (lightModeInfo != null) {
            b0().f(lightModeInfo);
            if (b0().b().k() == LightSubMode.DIY) {
                C0(z2, ParamFixedValue.f27042c0);
            }
        }
    }
}