package com.govee.base_h71xx.base.vm;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2light.ble.controller.AbsMultipleControllerV1;
import com.govee.base2light.ble.controller.AbsSingleController;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.ble.AbsBleOp;
import com.govee.base2light.pact.iot.AbsIotOpV1;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.vm.BaseRepository;
import com.govee.base_h71xx.sku_base.adjust.BaseCommandOp;
import com.govee.base_h71xx.sku_base.adjust.IPlugOpCallbackAdapter;
import com.govee.base_h71xx.sku_base.adjust.PlugOpCallbackManager;
import com.govee.base_h71xx.sku_base.iot.CmdMultiSync;
import com.govee.base_h71xx.sku_base.iot.CmdPtReal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public class PluginOpViewModel<T extends BaseRepository> extends BaseViewModel71xx {

    @Nullable
    private Integer A;

    @Nullable
    private BleIotInfo B;

    @Nullable
    private IPlugOpCallbackAdapter G;

    @Nullable
    private PlugOpCallbackManager H;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76871g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f76872p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f76873v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private BaseCommandOp f76874w;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private AbsBleOp f76875x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private AbsIotOpV1 f76876y;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private String f76877z;

    public PluginOpViewModel() {
        b();
        this.f76871g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.vm.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PluginOpViewModel.y(this.f76879c);
            }
        });
        this.f76872p = new MutableLiveData<>();
        this.f76873v = new MutableLiveData<>();
    }

    public static /* synthetic */ void excuMulti$default(PluginOpViewModel pluginOpViewModel, AbsMultipleControllerV1 absMultipleControllerV1, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: excuMulti");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        pluginOpViewModel.j(absMultipleControllerV1, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void excuSingle$default(PluginOpViewModel pluginOpViewModel, AbsSingleController absSingleController, boolean z2, Function0 function0, Function0 function02, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: excuSingle");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        if ((i2 & 8) != 0) {
            function02 = null;
        }
        pluginOpViewModel.k(absSingleController, z2, function0, function02);
    }

    public static /* synthetic */ void showLoading$default(PluginOpViewModel pluginOpViewModel, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i2 & 1) != 0) {
            j2 = 60000;
        }
        pluginOpViewModel.F(j2);
    }

    private final boolean x() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseRepository y(PluginOpViewModel pluginOpViewModel) {
        return (BaseRepository) KtExKt.getClass(pluginOpViewModel).newInstance();
    }

    public final void A(@Nullable Integer num) {
        this.A = num;
    }

    public void B(@Nullable IPlugOpCallbackAdapter iPlugOpCallbackAdapter) {
        this.G = iPlugOpCallbackAdapter;
    }

    public final void C(@Nullable BleIotInfo bleIotInfo) {
        this.B = bleIotInfo;
    }

    public final void D(@Nullable AbsIotOpV1 absIotOpV1) {
        this.f76876y = absIotOpV1;
    }

    public final void E(@Nullable String str) {
        this.f76877z = str;
    }

    public final void F(long j2) {
        BaseCommandOp baseCommandOp;
        if (g().e().hasObservers()) {
            g().e().postValue(Long.valueOf(j2));
        } else {
            if (!x() || (baseCommandOp = this.f76874w) == null) {
                return;
            }
            BaseCommandOp.showLoading$default(baseCommandOp, 0L, 1, null);
        }
    }

    public void G(boolean z2) {
        this.f76872p.postValue(Boolean.valueOf(z2));
    }

    public void H(boolean z2) {
        this.f76873v.postValue(Boolean.valueOf(z2));
    }

    public final void j(@NotNull AbsMultipleControllerV1 controller, boolean z2) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        AbsBleOp absBleOp = this.f76875x;
        if (absBleOp != null && absBleOp.isOpCommEnable()) {
            showLoading$default(this, 0L, 1, null);
            AbsBleOp absBleOp2 = this.f76875x;
            if (absBleOp2 != null) {
                absBleOp2.executeMultiOpV1(controller);
                return;
            }
            return;
        }
        AbsIotOpV1 absIotOpV1 = this.f76876y;
        if (absIotOpV1 == null || !absIotOpV1.isOpCommEnable()) {
            return;
        }
        showLoading$default(this, 0L, 1, null);
        if (z2) {
            AbsIotOpV1 absIotOpV12 = this.f76876y;
            if (absIotOpV12 != null) {
                absIotOpV12.writeCmd(CmdMultiSync.Companion.a(controller));
                return;
            }
            return;
        }
        AbsIotOpV1 absIotOpV13 = this.f76876y;
        if (absIotOpV13 != null) {
            absIotOpV13.writeCmd(CmdPtReal.Companion.a(controller));
        }
    }

    public void k(@NotNull AbsSingleController controller, boolean z2, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        AbsBleOp absBleOp = this.f76875x;
        if (absBleOp == null || !absBleOp.isOpCommEnable()) {
            AbsIotOpV1 absIotOpV1 = this.f76876y;
            if (absIotOpV1 == null || !absIotOpV1.isOpCommEnable()) {
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            showLoading$default(this, 0L, 1, null);
            if (z2) {
                AbsIotOpV1 absIotOpV12 = this.f76876y;
                if (absIotOpV12 != null) {
                    absIotOpV12.writeCmd(new CmdMultiSync(controller));
                }
            } else {
                AbsIotOpV1 absIotOpV13 = this.f76876y;
                if (absIotOpV13 != null) {
                    absIotOpV13.writeCmd(new CmdPtReal(controller));
                }
            }
        } else {
            showLoading$default(this, 0L, 1, null);
            AbsBleOp absBleOp2 = this.f76875x;
            if (absBleOp2 != null) {
                absBleOp2.e(controller);
            }
        }
        if (function02 != null) {
            function02.invoke();
        }
    }

    @Nullable
    public final AbsBleOp l() {
        return this.f76875x;
    }

    @NotNull
    public final MutableLiveData<Boolean> m() {
        return this.f76872p;
    }

    @Nullable
    public final Integer n() {
        return this.A;
    }

    @Nullable
    public IPlugOpCallbackAdapter o() {
        return this.G;
    }

    @Override // com.govee.base2home.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        PlugOpCallbackManager plugOpCallbackManager = this.H;
        if (plugOpCallbackManager != null) {
            plugOpCallbackManager.c(o());
        }
        e();
    }

    @Nullable
    public final BleIotInfo p() {
        return this.B;
    }

    @Nullable
    public final AbsIotOpV1 q() {
        return this.f76876y;
    }

    protected final T r() {
        return (T) this.f76871g.getValue();
    }

    @Nullable
    public final String s() {
        return this.f76877z;
    }

    @NotNull
    public final MutableLiveData<Boolean> t() {
        return this.f76873v;
    }

    @NotNull
    public AbsSingleController[] u() {
        return new AbsSingleController[0];
    }

    public final void v() {
        if (g().e().hasObservers()) {
            g().d().postValue(Boolean.TRUE);
            return;
        }
        BaseCommandOp baseCommandOp = this.f76874w;
        if (baseCommandOp != null) {
            baseCommandOp.E();
        }
    }

    public void w(@NotNull BaseCommandOp baseCommandOp) {
        PlugOpCallbackManager plugOpCallbackManager;
        AbsSingleController[] absSingleControllerArr;
        Intrinsics.checkNotNullParameter(baseCommandOp, "baseCommandOp");
        this.f76874w = baseCommandOp;
        this.f76875x = baseCommandOp.s();
        this.f76876y = baseCommandOp.x();
        this.f76877z = baseCommandOp.w().sku;
        this.A = Integer.valueOf(baseCommandOp.w().goodsType);
        this.B = baseCommandOp.w();
        AbsBleOp absBleOp = this.f76875x;
        if (absBleOp != null) {
            absBleOp.f60797m = (absBleOp == null || (absSingleControllerArr = absBleOp.f60797m) == null) ? null : (AbsSingleController[]) ArraysKt.plus((Object[]) absSingleControllerArr, (Object[]) u());
        }
        this.H = baseCommandOp.Z();
        IPlugOpCallbackAdapter iPlugOpCallbackAdapterO = o();
        if (iPlugOpCallbackAdapterO == null || (plugOpCallbackManager = this.H) == null) {
            return;
        }
        plugOpCallbackManager.a(iPlugOpCallbackAdapterO);
    }

    public final void z(@Nullable AbsBleOp absBleOp) {
        this.f76875x = absBleOp;
    }
}