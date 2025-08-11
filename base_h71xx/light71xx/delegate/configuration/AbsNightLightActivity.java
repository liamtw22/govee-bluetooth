package com.govee.base_h71xx.light71xx.delegate.configuration;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2kt.ac.AbsAc;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base2light.pact.BleIotInfo;
import com.govee.base2light.pact.newdetail.BaseViewDelegate;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxActivityLightBinding;
import com.govee.base_h71xx.light71xx.delegate.bean.LightBasicInfo;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUI;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUIType;
import com.govee.base_h71xx.light71xx.delegate.bean.NightLightCons;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsNightLightActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsNightLightActivity.kt\ncom/govee/base_h71xx/light71xx/delegate/configuration/AbsNightLightActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,169:1\n1869#2,2:170\n216#3,2:172\n32#4,4:174\n63#4,4:178\n*S KotlinDebug\n*F\n+ 1 AbsNightLightActivity.kt\ncom/govee/base_h71xx/light71xx/delegate/configuration/AbsNightLightActivity\n*L\n72#1:170,2\n151#1:172,2\n50#1:174,4\n53#1:178,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsNightLightActivity extends AbsAc<H71xxActivityLightBinding> {

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private LightModeUIType f77453z = LightModeUIType.UN_KNOWN;

    @NotNull
    private Map<LightModeUIType, BaseViewDelegate> A = new LinkedHashMap();

    @NotNull
    private final List<LightModeUI> B = new ArrayList();

    public interface INightLightAcBehavior {
        void changeBrightness(int i2);

        void changeMode(@NotNull LightModeUIType lightModeUIType);

        @NotNull
        BleIotInfo getBleIotInfo();

        @Nullable
        MutableLiveData<LightBasicInfo> getLightBasicInfoLiveData();

        @NotNull
        List<LightModeUIType> supportMode();
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77454a;

        static {
            int[] iArr = new int[LightModeUIType.values().length];
            try {
                iArr[LightModeUIType.STATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightModeUIType.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightModeUIType.SCENE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LightModeUIType.DIY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f77454a = iArr;
        }
    }

    private final void initDelegate() {
        for (LightModeUIType lightModeUIType : q1().supportMode()) {
            LightModeUI lightModeUI = NightLightCons.f77450a.a().get(lightModeUIType);
            if (lightModeUI != null) {
                this.B.add(lightModeUI);
            }
            int i2 = WhenMappings.f77454a[lightModeUIType.ordinal()];
            if (i2 == 1) {
                NightLightConfig nightLightConfigP1 = p1();
                FrameLayout fgContainer = V0().f76938d;
                Intrinsics.checkNotNullExpressionValue(fgContainer, "fgContainer");
                BaseViewDelegate baseViewDelegateK = nightLightConfigP1.k(this, fgContainer, q1().getBleIotInfo());
                if (baseViewDelegateK != null) {
                    this.A.put(lightModeUIType, baseViewDelegateK);
                    baseViewDelegateK.a();
                }
            } else if (i2 == 2) {
                NightLightConfig nightLightConfigP12 = p1();
                FrameLayout fgContainer2 = V0().f76938d;
                Intrinsics.checkNotNullExpressionValue(fgContainer2, "fgContainer");
                BaseViewDelegate baseViewDelegateG = nightLightConfigP12.g(this, fgContainer2, q1().getBleIotInfo());
                if (baseViewDelegateG != null) {
                    this.A.put(LightModeUIType.COLOR, baseViewDelegateG);
                    baseViewDelegateG.a();
                }
            } else if (i2 == 3) {
                NightLightConfig nightLightConfigP13 = p1();
                FrameLayout fgContainer3 = V0().f76938d;
                Intrinsics.checkNotNullExpressionValue(fgContainer3, "fgContainer");
                BaseViewDelegate baseViewDelegateJ = nightLightConfigP13.j(this, fgContainer3, q1().getBleIotInfo());
                if (baseViewDelegateJ != null) {
                    this.A.put(LightModeUIType.SCENE, baseViewDelegateJ);
                    baseViewDelegateJ.a();
                }
            } else if (i2 == 4) {
                NightLightConfig nightLightConfigP14 = p1();
                FrameLayout fgContainer4 = V0().f76938d;
                Intrinsics.checkNotNullExpressionValue(fgContainer4, "fgContainer");
                BaseViewDelegate baseViewDelegateH = nightLightConfigP14.h(this, fgContainer4, q1().getBleIotInfo());
                if (baseViewDelegateH != null) {
                    this.A.put(LightModeUIType.DIY, baseViewDelegateH);
                    baseViewDelegateH.a();
                }
            }
        }
    }

    private final void o1() {
        for (Map.Entry<LightModeUIType, BaseViewDelegate> entry : this.A.entrySet()) {
            LightModeUIType key = entry.getKey();
            BaseViewDelegate value = entry.getValue();
            if (key == this.f77453z) {
                value.y();
            } else {
                value.k();
            }
        }
        V0().f76940p.f(this.f77453z, this.B);
    }

    private final void r1() {
        H71xxActivityLightBinding h71xxActivityLightBindingV0 = V0();
        Ext4ViewKt.clickWithTrigger$default(h71xxActivityLightBindingV0.f76939g, 0L, new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.configuration.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbsNightLightActivity.s1(this.f77471c, (ImageView) obj);
            }
        }, 1, null);
        h71xxActivityLightBindingV0.f76940p.setClickPos(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.configuration.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbsNightLightActivity.t1(this.f77472c, ((Integer) obj).intValue());
            }
        });
        h71xxActivityLightBindingV0.f76944y.setClickListener(new Function2() { // from class: com.govee.base_h71xx.light71xx.delegate.configuration.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbsNightLightActivity.u1(this.f77473c, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s1(AbsNightLightActivity absNightLightActivity, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        absNightLightActivity.finish();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t1(AbsNightLightActivity absNightLightActivity, int i2) {
        LightModeUI lightModeUI = (LightModeUI) CollectionsKt.getOrNull(absNightLightActivity.B, i2);
        if (lightModeUI != null) {
            absNightLightActivity.f77453z = lightModeUI.getLightModeType();
            absNightLightActivity.q1().changeMode(absNightLightActivity.f77453z);
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u1(AbsNightLightActivity absNightLightActivity, int i2, boolean z2) {
        if (z2) {
            absNightLightActivity.q1().changeBrightness(i2);
        }
        return Unit.f141676a;
    }

    private final void v1() {
        V0();
        initDelegate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w1(AbsNightLightActivity absNightLightActivity, LightBasicInfo lightBasicInfo) {
        LightModeUIType lightModeUIType;
        if (absNightLightActivity.A.containsKey(lightBasicInfo.getLightModeUIType())) {
            lightModeUIType = lightBasicInfo.getLightModeUIType();
        } else {
            SafeLog.Companion companion = SafeLog.Companion;
            String strU0 = absNightLightActivity.U0();
            Intrinsics.checkNotNullExpressionValue(strU0, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LightModeUIType lightModeUIType2 = lightBasicInfo.getLightModeUIType();
                Intrinsics.checkNotNull(lightBasicInfo);
                LogInfra.Log.w(strU0, "observe()  未添加" + lightModeUIType2 + "对应的模式UI注册 ,lightBasicInfo = " + KtExtKt.toJson(lightBasicInfo));
            }
            LightModeUI lightModeUI = (LightModeUI) CollectionsKt.firstOrNull((List) absNightLightActivity.B);
            if (lightModeUI == null || (lightModeUIType = lightModeUI.getLightModeType()) == null) {
                lightModeUIType = lightBasicInfo.getLightModeUIType();
            }
        }
        absNightLightActivity.f77453z = lightModeUIType;
        SafeLog.Companion companion2 = SafeLog.Companion;
        String strU02 = absNightLightActivity.U0();
        Intrinsics.checkNotNullExpressionValue(strU02, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LightModeUIType lightModeUIType3 = absNightLightActivity.f77453z;
            Intrinsics.checkNotNull(lightBasicInfo);
            LogInfra.Log.i(strU02, "initDelegate() curModeType = " + lightModeUIType3 + " ;  lightBasicInfo = " + KtExtKt.toJson(lightBasicInfo));
        }
        absNightLightActivity.V0().f76944y.setProgress(lightBasicInfo.getBrightness());
        absNightLightActivity.o1();
        return Unit.f141676a;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int C0() {
        return R.id.top_flag;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int R0() {
        return R.id.cl_container;
    }

    @Override // com.govee.base2kt.ac.AbsAc
    protected int b1() {
        return R.layout.h71xx_activity_light;
    }

    @Override // com.govee.base2kt.ac.AbsAc, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        p1();
        v1();
        r1();
        MutableLiveData<LightBasicInfo> lightBasicInfoLiveData = q1().getLightBasicInfoLiveData();
        if (lightBasicInfoLiveData != null) {
            lightBasicInfoLiveData.observe(this, new AbsNightLightActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.light71xx.delegate.configuration.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AbsNightLightActivity.w1(this.f77474c, (LightBasicInfo) obj);
                }
            }));
        }
    }

    @NotNull
    public abstract NightLightConfig p1();

    @NotNull
    public abstract INightLightAcBehavior q1();
}