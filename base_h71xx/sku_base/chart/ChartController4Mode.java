package com.govee.base_h71xx.sku_base.chart;

import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.govee.base2home.util.NumberUtil;
import com.govee.base2home.util.TimeFormatM;
import com.govee.base2newth.ThConsV1;
import com.govee.base2newth.chart.BleUtil;
import com.govee.base2newth.chart.IChart;
import com.govee.base2newth.chart.IChart2;
import com.govee.base2newth.chart.IChartOp;
import com.govee.base2newth.chart.IntervalType;
import com.govee.base2newth.chart.Pair4PointMode;
import com.govee.base2newth.chart.ThPoint;
import com.govee.base2newth.chart.TimeLine;
import com.govee.base2newth.chart.TimeUtil;
import com.govee.base2newth.db.TemHum;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nChartController4Mode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartController4Mode.kt\ncom/govee/base_h71xx/sku_base/chart/ChartController4Mode\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1089:1\n32#2,4:1090\n18#2,4:1095\n18#2,4:1099\n1#3:1094\n*S KotlinDebug\n*F\n+ 1 ChartController4Mode.kt\ncom/govee/base_h71xx/sku_base/chart/ChartController4Mode\n*L\n138#1:1090,4\n499#1:1095,4\n971#1:1099,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ChartController4Mode implements IChart, IChart2, IChartOp<TemHum>, ScaleGestureDetector.OnScaleGestureListener {

    @NotNull
    public static final Companion D1 = new Companion(null);

    @NotNull
    private static final String E1 = "ChartController4Mode";
    private static final int F1 = 30;
    private static final int G1 = 50;
    private static final int H1 = 50;
    private static final int I1 = 100;
    private static final int J1 = 100;
    private static final int K1 = 100;
    private static final int L1 = 60000;
    private static final int M1 = 86400000;
    private static final int N1 = 1440;

    @NotNull
    private final List<Pair4PointMode> A;
    private long A1;

    @NotNull
    private final List<Pair4PointMode> B;
    private boolean B1;

    @Nullable
    private UpdateDataListener C1;

    @NotNull
    private final List<Pair4PointMode> G;

    @NotNull
    private final List<Pair4PointMode> H;

    @NotNull
    private final List<DayTemHum> L;

    @Nullable
    private PathPoint[] M;

    @NotNull
    private List<? extends TemHum> N;

    @NotNull
    private final ScaleGestureDetector P;
    private int Q;
    private int R;

    @NotNull
    private final Handler S;
    private float T;
    private float V;
    private float V0;
    private float W;
    private float X;
    private float Y;
    private float Z;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private AppCompatActivity f78643c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private String f78644d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final List<View> f78645g;
    private float j1;

    /* renamed from: k0, reason: collision with root package name */
    private float f78646k0;
    private float k1;
    private float l1;
    private float m1;
    private boolean n1;
    private boolean o1;

    /* renamed from: p, reason: collision with root package name */
    private boolean f78647p;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f78648q1;

    /* renamed from: r1, reason: collision with root package name */
    @Nullable
    private ChartListener f78649r1;

    /* renamed from: s1, reason: collision with root package name */
    private int f78650s1;

    /* renamed from: t1, reason: collision with root package name */
    private int f78651t1;
    private int u1;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Handler f78652v;

    /* renamed from: v1, reason: collision with root package name */
    @Nullable
    private TouchType f78653v1;

    /* renamed from: w, reason: collision with root package name */
    private long f78654w;

    /* renamed from: w1, reason: collision with root package name */
    private boolean f78655w1;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Runnable f78656x;
    private long x1;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final Runnable f78657y;
    private long y1;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final TimeIntervalLines f78658z;
    private long z1;

    public interface ChartListener {
        void beScale();

        void timeChange(long j2, long j3, @Nullable IntervalType intervalType);
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static final class DayTemHum {

        /* renamed from: a, reason: collision with root package name */
        private long f78659a;

        /* renamed from: b, reason: collision with root package name */
        private long f78660b;

        /* renamed from: c, reason: collision with root package name */
        private int f78661c;

        /* renamed from: d, reason: collision with root package name */
        private int f78662d;

        /* renamed from: e, reason: collision with root package name */
        private long f78663e;
        private int f;

        /* renamed from: g, reason: collision with root package name */
        private int f78664g;

        /* renamed from: h, reason: collision with root package name */
        private long f78665h;

        /* renamed from: i, reason: collision with root package name */
        private int f78666i;

        /* renamed from: j, reason: collision with root package name */
        private int f78667j;

        /* renamed from: k, reason: collision with root package name */
        private long f78668k;

        /* renamed from: l, reason: collision with root package name */
        private int f78669l;

        /* renamed from: m, reason: collision with root package name */
        private int f78670m;

        /* renamed from: n, reason: collision with root package name */
        private long f78671n;

        /* renamed from: o, reason: collision with root package name */
        private int f78672o;

        /* renamed from: p, reason: collision with root package name */
        private long f78673p;

        /* renamed from: q, reason: collision with root package name */
        private long f78674q;

        /* renamed from: r, reason: collision with root package name */
        private long f78675r;

        /* renamed from: s, reason: collision with root package name */
        private long f78676s;

        /* renamed from: t, reason: collision with root package name */
        private long f78677t;

        /* renamed from: u, reason: collision with root package name */
        private long f78678u;

        /* renamed from: v, reason: collision with root package name */
        private long f78679v;

        /* renamed from: w, reason: collision with root package name */
        private long f78680w;

        public final void A(int i2) {
            this.f78664g = i2;
        }

        public final void B(long j2) {
            this.f78676s = j2;
        }

        public final void C(int i2) {
            this.f78662d = i2;
        }

        public final void D(long j2) {
            this.f78674q = j2;
        }

        public final void E(int i2) {
            this.f78670m = i2;
        }

        public final void F(long j2) {
            this.f78680w = j2;
        }

        public final void G(int i2) {
            this.f78666i = i2;
        }

        public final void H(long j2) {
            this.f78677t = j2;
        }

        public final void I(int i2) {
            this.f = i2;
        }

        public final void J(long j2) {
            this.f78675r = j2;
        }

        public final void K(int i2) {
            this.f78661c = i2;
        }

        public final void L(long j2) {
            this.f78673p = j2;
        }

        public final void M(int i2) {
            this.f78669l = i2;
        }

        public final void N(long j2) {
            this.f78679v = j2;
        }

        public final void O(long j2) {
            this.f78659a = j2;
        }

        public final void P(long j2) {
            this.f78668k = j2;
        }

        public final void Q(long j2) {
            this.f78665h = j2;
        }

        public final void R(long j2) {
            this.f78663e = j2;
        }

        public final void S(long j2) {
            this.f78671n = j2;
        }

        public final void T(int i2) {
            this.f78672o = i2;
        }

        public final long a() {
            return this.f78660b;
        }

        public final int b() {
            return this.f78667j;
        }

        public final long c() {
            return this.f78678u;
        }

        public final int d() {
            return this.f78664g;
        }

        public final long e() {
            return this.f78676s;
        }

        public final int f() {
            return this.f78662d;
        }

        public final long g() {
            return this.f78674q;
        }

        public final int h() {
            return this.f78670m;
        }

        public final long i() {
            return this.f78680w;
        }

        public final int j() {
            return this.f78666i;
        }

        public final long k() {
            return this.f78677t;
        }

        public final int l() {
            return this.f;
        }

        public final long m() {
            return this.f78675r;
        }

        public final int n() {
            return this.f78661c;
        }

        public final long o() {
            return this.f78673p;
        }

        public final int p() {
            return this.f78669l;
        }

        public final long q() {
            return this.f78679v;
        }

        public final long r() {
            return this.f78659a;
        }

        public final long s() {
            return this.f78668k;
        }

        public final long t() {
            return this.f78665h;
        }

        public final long u() {
            return this.f78663e;
        }

        public final long v() {
            return this.f78671n;
        }

        public final int w() {
            return this.f78672o;
        }

        public final void x(long j2) {
            this.f78660b = j2;
        }

        public final void y(int i2) {
            this.f78667j = i2;
        }

        public final void z(long j2) {
            this.f78678u = j2;
        }
    }

    public static final class PathPoint {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private TemHum f78681a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        private Pair4PointMode f78682b = new Pair4PointMode(new Point(), 0, 0, 4, null);

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        private Pair4PointMode f78683c = new Pair4PointMode(new Point(), 0, 0, 4, null);

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        private Pair4PointMode f78684d = new Pair4PointMode(new Point(), 0, 0, 4, null);

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        private Pair4PointMode f78685e = new Pair4PointMode(new Point(), 0, 0, 4, null);

        @Nullable
        public final TemHum a() {
            return this.f78681a;
        }

        @NotNull
        public final Pair4PointMode b() {
            return this.f78684d;
        }

        @NotNull
        public final Pair4PointMode c() {
            return this.f78683c;
        }

        @NotNull
        public final Pair4PointMode d() {
            return this.f78682b;
        }

        @NotNull
        public final Pair4PointMode e() {
            return this.f78685e;
        }

        public final void f(@Nullable TemHum temHum) {
            this.f78681a = temHum;
        }

        public final void g(@NotNull Pair4PointMode pair4PointMode) {
            Intrinsics.checkNotNullParameter(pair4PointMode, "<set-?>");
            this.f78684d = pair4PointMode;
        }

        public final void h(@NotNull Pair4PointMode pair4PointMode) {
            Intrinsics.checkNotNullParameter(pair4PointMode, "<set-?>");
            this.f78683c = pair4PointMode;
        }

        public final void i(@NotNull Pair4PointMode pair4PointMode) {
            Intrinsics.checkNotNullParameter(pair4PointMode, "<set-?>");
            this.f78682b = pair4PointMode;
        }

        public final void j(@NotNull Pair4PointMode pair4PointMode) {
            Intrinsics.checkNotNullParameter(pair4PointMode, "<set-?>");
            this.f78685e = pair4PointMode;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class TouchType {

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ TouchType[] f78686c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f78687d;
        public static final TouchType POINT_MOVE = new TouchType("POINT_MOVE", 0);
        public static final TouchType CLICK = new TouchType("CLICK", 1);
        public static final TouchType MOVE = new TouchType("MOVE", 2);

        static {
            TouchType[] touchTypeArrC = c();
            f78686c = touchTypeArrC;
            f78687d = EnumEntriesKt.enumEntries(touchTypeArrC);
        }

        private TouchType(String str, int i2) {
        }

        private static final /* synthetic */ TouchType[] c() {
            return new TouchType[]{POINT_MOVE, CLICK, MOVE};
        }

        @NotNull
        public static EnumEntries<TouchType> getEntries() {
            return f78687d;
        }

        public static TouchType valueOf(String str) {
            return (TouchType) Enum.valueOf(TouchType.class, str);
        }

        public static TouchType[] values() {
            return (TouchType[]) f78686c.clone();
        }
    }

    public interface UpdateDataListener {
        void update();
    }

    private static final class ValueItem {

        /* renamed from: a, reason: collision with root package name */
        private int f78688a = Integer.MAX_VALUE;

        /* renamed from: b, reason: collision with root package name */
        private int f78689b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        private int f78690c = Integer.MAX_VALUE;

        /* renamed from: d, reason: collision with root package name */
        private int f78691d = Integer.MIN_VALUE;

        /* renamed from: e, reason: collision with root package name */
        private int f78692e = Integer.MAX_VALUE;
        private int f = Integer.MIN_VALUE;

        /* renamed from: g, reason: collision with root package name */
        private int f78693g = Integer.MAX_VALUE;

        /* renamed from: h, reason: collision with root package name */
        private int f78694h = Integer.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f78695i;

        /* renamed from: j, reason: collision with root package name */
        private long f78696j;

        /* renamed from: k, reason: collision with root package name */
        private long f78697k;

        /* renamed from: l, reason: collision with root package name */
        private long f78698l;

        /* renamed from: m, reason: collision with root package name */
        private long f78699m;

        /* renamed from: n, reason: collision with root package name */
        private long f78700n;

        /* renamed from: o, reason: collision with root package name */
        private long f78701o;

        /* renamed from: p, reason: collision with root package name */
        private long f78702p;

        /* renamed from: q, reason: collision with root package name */
        private long f78703q;

        /* renamed from: r, reason: collision with root package name */
        private long f78704r;

        /* renamed from: s, reason: collision with root package name */
        private long f78705s;

        /* renamed from: t, reason: collision with root package name */
        private long f78706t;

        /* renamed from: u, reason: collision with root package name */
        private int f78707u;

        public final void A(int i2) {
            this.f78689b = i2;
        }

        public final void B(long j2) {
            this.f78700n = j2;
        }

        public final void C(int i2) {
            this.f78694h = i2;
        }

        public final void D(long j2) {
            this.f78706t = j2;
        }

        public final void E(int i2) {
            this.f78692e = i2;
        }

        public final void F(long j2) {
            this.f78703q = j2;
        }

        public final void G(int i2) {
            this.f78690c = i2;
        }

        public final void H(long j2) {
            this.f78701o = j2;
        }

        public final void I(int i2) {
            this.f78688a = i2;
        }

        public final void J(long j2) {
            this.f78699m = j2;
        }

        public final void K(int i2) {
            this.f78693g = i2;
        }

        public final void L(long j2) {
            this.f78705s = j2;
        }

        public final void M(long j2) {
            this.f78697k = j2;
        }

        public final void N(long j2) {
            this.f78696j = j2;
        }

        public final void O(long j2) {
            this.f78695i = j2;
        }

        public final void P(long j2) {
            this.f78698l = j2;
        }

        public final void Q(int i2) {
            this.f78707u = i2;
        }

        public final int a() {
            return this.f;
        }

        public final long b() {
            return this.f78704r;
        }

        public final int c() {
            return this.f78691d;
        }

        public final long d() {
            return this.f78702p;
        }

        public final int e() {
            return this.f78689b;
        }

        public final long f() {
            return this.f78700n;
        }

        public final int g() {
            return this.f78694h;
        }

        public final long h() {
            return this.f78706t;
        }

        public final int i() {
            return this.f78692e;
        }

        public final long j() {
            return this.f78703q;
        }

        public final int k() {
            return this.f78690c;
        }

        public final long l() {
            return this.f78701o;
        }

        public final int m() {
            return this.f78688a;
        }

        public final long n() {
            return this.f78699m;
        }

        public final int o() {
            return this.f78693g;
        }

        public final long p() {
            return this.f78705s;
        }

        public final long q() {
            return this.f78697k;
        }

        public final long r() {
            return this.f78696j;
        }

        public final long s() {
            return this.f78695i;
        }

        public final long t() {
            return this.f78698l;
        }

        public final int u() {
            return this.f78707u;
        }

        public final boolean v() {
            return this.f78688a == Integer.MAX_VALUE || this.f78689b == Integer.MIN_VALUE || this.f78690c == Integer.MAX_VALUE || this.f78691d == Integer.MIN_VALUE;
        }

        public final void w(int i2) {
            this.f = i2;
        }

        public final void x(long j2) {
            this.f78704r = j2;
        }

        public final void y(int i2) {
            this.f78691d = i2;
        }

        public final void z(long j2) {
            this.f78702p = j2;
        }
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78708a;

        static {
            int[] iArr = new int[TemHum.Type.values().length];
            try {
                iArr[TemHum.Type.tem.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemHum.Type.dewP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemHum.Type.vpd.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78708a = iArr;
        }
    }

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.ChartController4Mode$updateRealData$1", f = "ChartController4Mode.kt", i = {}, l = {558}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nChartController4Mode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartController4Mode.kt\ncom/govee/base_h71xx/sku_base/chart/ChartController4Mode$updateRealData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,1089:1\n1869#2:1090\n1870#2:1095\n63#3,4:1091\n70#3,4:1096\n*S KotlinDebug\n*F\n+ 1 ChartController4Mode.kt\ncom/govee/base_h71xx/sku_base/chart/ChartController4Mode$updateRealData$1\n*L\n524#1:1090\n524#1:1095\n525#1:1091,4\n555#1:1096,4\n*E\n"})
    /* renamed from: com.govee.base_h71xx.sku_base.chart.ChartController4Mode$updateRealData$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<TemHum> $dataArray;
        int label;
        final /* synthetic */ ChartController4Mode this$0;

        @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.ChartController4Mode$updateRealData$1$3", f = "ChartController4Mode.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.govee.base_h71xx.sku_base.chart.ChartController4Mode$updateRealData$1$3, reason: invalid class name */
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ChartController4Mode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(ChartController4Mode chartController4Mode, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = chartController4Mode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.G();
                UpdateDataListener updateDataListener = this.this$0.C1;
                if (updateDataListener != null) {
                    updateDataListener.update();
                }
                return Unit.f141676a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends TemHum> list, ChartController4Mode chartController4Mode, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dataArray = list;
            this.this$0 = chartController4Mode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dataArray, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jCurrentTimeMillis;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                List<TemHum> list = this.$dataArray;
                ChartController4Mode chartController4Mode = this.this$0;
                for (TemHum temHum : list) {
                    SafeLog.Companion companion = SafeLog.Companion;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(ChartController4Mode.E1, "updateRealData() 图表数据更新 ： times = " + TimeFormatM.getInstance().r(temHum.getTime()) + " ; time  = " + temHum.getTime() + " tem = " + temHum.getTem() + "  ; hum = " + temHum.getHum() + " ;  pm25 = " + temHum.getPm25() + " ；from = " + temHum.getFrom() + " ");
                    }
                    if (temHum.getHum() < 0 || temHum.getHum() > 9990) {
                        temHum.setFrom(3);
                    }
                    if (H71xxChartCons.f78777a.l(chartController4Mode.m()) && (temHum.getTem() > 10000 || temHum.getTem() < -10000)) {
                        temHum.setFrom(3);
                    }
                    if (temHum.getHum() == 32767 || temHum.getTem() == 32767) {
                        temHum.setFrom(3);
                    }
                }
                this.this$0.c(this.$dataArray);
                this.this$0.N = this.$dataArray;
                this.this$0.f78648q1 = true;
                int size = this.this$0.N.size();
                if (size > 0) {
                    ChartController4Mode chartController4Mode2 = this.this$0;
                    chartController4Mode2.A1 = ((TemHum) chartController4Mode2.N.get(0)).getTime();
                    jCurrentTimeMillis = ((TemHum) this.this$0.N.get(size - 1)).getTime();
                } else {
                    this.this$0.A1 = System.currentTimeMillis();
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                this.this$0.z1 = jCurrentTimeMillis;
                SafeLog.Companion companion2 = SafeLog.Companion;
                ChartController4Mode chartController4Mode3 = this.this$0;
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.e(ChartController4Mode.E1, "dataStartTimeStamp = " + chartController4Mode3.A1 + " ; dataEndTimeStamp = " + chartController4Mode3.z1);
                }
                this.this$0.f78658z.n(jCurrentTimeMillis);
                this.this$0.f78654w = System.currentTimeMillis();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.f141676a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
        }
    }

    public ChartController4Mode(@NotNull AppCompatActivity context, @NotNull String mSku, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mSku, "mSku");
        this.f78643c = context;
        this.f78644d = mSku;
        this.f = i2;
        this.f78645g = new ArrayList();
        final Looper mainLooper = Looper.getMainLooper();
        this.f78652v = new Handler(mainLooper) { // from class: com.govee.base_h71xx.sku_base.chart.ChartController4Mode$handler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (!this.f78709a.f78647p && 100 == msg.what) {
                    this.f78709a.F();
                }
            }
        };
        this.f78656x = new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.a
            @Override // java.lang.Runnable
            public final void run() {
                ChartController4Mode.w(this.f78864c);
            }
        };
        this.f78657y = new Runnable() { // from class: com.govee.base_h71xx.sku_base.chart.b
            @Override // java.lang.Runnable
            public final void run() {
                ChartController4Mode.u(this.f78866c);
            }
        };
        this.f78658z = new TimeIntervalLines(IntervalType.hour_15_min);
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.L = new ArrayList();
        this.N = new ArrayList();
        this.P = new ScaleGestureDetector(this.f78643c, this);
        this.S = new Handler(Looper.getMainLooper());
    }

    private final void C(int i2, TemHum temHum, int[] iArr) {
        boolean z2 = temHum.getHum() >= 9990 || temHum.getHum() < 0 || temHum.getTem() >= 10000 || temHum.getTem() < -10000;
        if (H71xxChartCons.f78777a.l(this.f78644d) && z2) {
            return;
        }
        int tem = temHum.getTem();
        int hum = temHum.getHum();
        int dewPoint = temHum.getDewPoint();
        int vpd = temHum.getVpd();
        int iK = temHum.isValidData() ? k(iArr[1], iArr[0], tem) : -1;
        int iK2 = temHum.isValidData() ? k(iArr[4], iArr[3], hum) : -1;
        int iK3 = temHum.isValidData() ? k(iArr[7], iArr[6], dewPoint) : -1;
        int iK4 = temHum.isValidData() ? k(iArr[10], iArr[9], vpd) : -1;
        PathPoint pathPoint = new PathPoint();
        pathPoint.f(temHum);
        pathPoint.d().f().set(i2, iK);
        pathPoint.d().h(temHum.getModeGear());
        pathPoint.d().j(temHum.getTime());
        pathPoint.c().f().set(i2, iK2);
        pathPoint.c().h(temHum.getModeGear());
        pathPoint.c().j(temHum.getTime());
        pathPoint.b().f().set(i2, iK3);
        pathPoint.b().h(temHum.getModeGear());
        pathPoint.b().j(temHum.getTime());
        pathPoint.e().f().set(i2, iK4);
        pathPoint.e().h(temHum.getModeGear());
        pathPoint.e().j(temHum.getTime());
        PathPoint[] pathPointArr = this.M;
        Intrinsics.checkNotNull(pathPointArr);
        pathPointArr[i2] = pathPoint;
    }

    private final void E() {
        this.A.clear();
        this.B.clear();
        this.G.clear();
        this.H.clear();
        PathPoint[] pathPointArr = this.M;
        Intrinsics.checkNotNull(pathPointArr);
        for (PathPoint pathPoint : pathPointArr) {
            if (pathPoint != null) {
                this.A.add(pathPoint.d());
                this.B.add(pathPoint.c());
                this.G.add(pathPoint.b());
                this.H.add(pathPoint.e());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        if (this.f78647p) {
            return;
        }
        v();
    }

    private final void H() {
        PathPoint[] pathPointArr = this.M;
        if (pathPointArr == null || pathPointArr == null) {
            return;
        }
        Arrays.fill(pathPointArr, (Object) null);
    }

    private final void I(long j2, long j3) {
        int iS;
        TemHum temHumO;
        if (this.n1) {
            if (this.N.size() <= 2) {
                this.o1 = true;
                this.f78652v.removeMessages(100);
                this.f78652v.sendEmptyMessage(100);
                return;
            }
            if (j2 > this.z1 || j3 < this.A1) {
                LogInfra.Log.e(E1, "不在时间范围内");
                this.o1 = true;
                this.f78652v.removeMessages(100);
                this.f78652v.sendEmptyMessage(100);
                return;
            }
            int[] iArr = new int[12];
            long[] jArr = new long[8];
            if (!e(j2, j3, iArr, jArr)) {
                LogInfra.Log.e(E1, "calculateValue() 时间内无有效数据");
                this.o1 = true;
                this.f78652v.removeMessages(100);
                this.f78652v.sendEmptyMessage(100);
                return;
            }
            int i2 = 0;
            this.o1 = false;
            this.T = NumberUtil.toFloatValueBy100(iArr[1]);
            this.V = NumberUtil.toFloatValueBy100(iArr[0]);
            this.W = NumberUtil.toFloatValueBy100(iArr[2]);
            this.X = NumberUtil.toFloatValueBy100(iArr[4]);
            this.Y = NumberUtil.toFloatValueBy100(iArr[3]);
            this.Z = NumberUtil.toFloatValueBy100(iArr[5]);
            this.f78646k0 = NumberUtil.toFloatValueBy100(iArr[7]);
            this.V0 = NumberUtil.toFloatValueBy100(iArr[6]);
            this.j1 = NumberUtil.toFloatValueBy100(iArr[8]);
            this.k1 = NumberUtil.toFloatValueBy100(iArr[10]);
            this.l1 = NumberUtil.toFloatValueBy100(iArr[9]);
            this.m1 = NumberUtil.toFloatValueBy100(iArr[11]);
            int timeStamp = BleUtil.getTimeStamp(j3 - j2);
            boolean z2 = timeStamp <= this.p1;
            LogInfra.Log.i(E1, "canShowAllPoints = " + z2);
            H();
            long jCalibrationTimeByMinutes = TimeUtil.calibrationTimeByMinutes(j2);
            if (z2) {
                float f = this.p1 / (timeStamp + 0.0f);
                int i3 = 0;
                while (i2 <= this.p1) {
                    TemHum temHumO2 = o(jCalibrationTimeByMinutes);
                    if (temHumO2 != null) {
                        C(i2, temHumO2, iArr);
                    }
                    i3++;
                    i2 = (int) (i3 * f);
                    jCalibrationTimeByMinutes += 60000;
                }
            } else {
                for (int i5 = 0; i5 <= this.p1; i5++) {
                    TemHum temHumO3 = o(q(i5, false));
                    if (temHumO3 != null) {
                        C(i5, temHumO3, iArr);
                    }
                }
                while (i2 < 8) {
                    long j5 = jArr[i2];
                    if (j5 != 0 && (iS = s(j5)) >= 0 && iS <= this.p1 && (temHumO = o(j5)) != null && temHumO.isValidData()) {
                        C(iS, temHumO, iArr);
                    }
                    i2++;
                }
            }
            E();
            this.f78652v.removeMessages(100);
            this.f78652v.sendEmptyMessage(100);
        }
    }

    private final boolean J(float f) {
        boolean zD = this.f78658z.d(f);
        G();
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(List<? extends TemHum> list) {
        this.L.clear();
        int size = list.size() / 1440;
        if (size == 0) {
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            ValueItem valueItem = new ValueItem();
            int i3 = i2 * 1440;
            d(i3, i3 + 1440, valueItem, list);
            if (valueItem.i() == 0 && LogInfra.openLog()) {
                LogInfra.Log.i(E1, "valueItem.minDewP == 0");
            }
            DayTemHum dayTemHum = new DayTemHum();
            dayTemHum.O(list.get(i3).getTime());
            dayTemHum.x(list.get(i3 + 1439).getTime());
            dayTemHum.I(valueItem.k());
            dayTemHum.A(valueItem.c());
            dayTemHum.K(valueItem.m());
            dayTemHum.C(valueItem.e());
            dayTemHum.G(valueItem.i());
            dayTemHum.y(valueItem.a());
            dayTemHum.M(valueItem.o());
            dayTemHum.E(valueItem.g());
            dayTemHum.J(valueItem.l());
            dayTemHum.B(valueItem.d());
            dayTemHum.L(valueItem.n());
            dayTemHum.D(valueItem.f());
            dayTemHum.H(valueItem.j());
            dayTemHum.z(valueItem.b());
            dayTemHum.N(valueItem.p());
            dayTemHum.F(valueItem.h());
            dayTemHum.Q(valueItem.r());
            dayTemHum.R(valueItem.s());
            dayTemHum.P(valueItem.q());
            dayTemHum.S(valueItem.t());
            dayTemHum.T(valueItem.u());
            this.L.add(dayTemHum);
        }
    }

    private final void d(int i2, int i3, ValueItem valueItem, List<? extends TemHum> list) {
        if (i2 < 0 || i2 >= list.size()) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(E1, "startPosition return size = " + list.size() + "\t startPosition");
                return;
            }
            return;
        }
        if (i3 > list.size()) {
            i3 = list.size();
        }
        while (i2 < i3) {
            TemHum temHum = list.get(i2);
            if (temHum.isValidData()) {
                if (valueItem.m() > temHum.getTem()) {
                    valueItem.I(temHum.getTem());
                    valueItem.J(temHum.getTime());
                }
                if (valueItem.e() < temHum.getTem()) {
                    valueItem.A(temHum.getTem());
                    valueItem.B(temHum.getTime());
                }
                valueItem.O(valueItem.s() + temHum.getTem());
                if (valueItem.k() > temHum.getHum()) {
                    valueItem.G(temHum.getHum());
                    valueItem.H(temHum.getTime());
                }
                if (valueItem.c() < temHum.getHum()) {
                    valueItem.y(temHum.getHum());
                    valueItem.z(temHum.getTime());
                }
                valueItem.N(valueItem.r() + temHum.getHum());
                if (valueItem.i() > temHum.getDewPoint()) {
                    valueItem.E(temHum.getDewPoint());
                    valueItem.F(temHum.getTime());
                }
                if (valueItem.a() < temHum.getDewPoint()) {
                    valueItem.w(temHum.getDewPoint());
                    valueItem.x(temHum.getTime());
                }
                valueItem.M(valueItem.q() + temHum.getDewPoint());
                if (valueItem.o() > temHum.getVpd()) {
                    valueItem.K(temHum.getVpd());
                    valueItem.L(temHum.getTime());
                }
                if (valueItem.g() < temHum.getVpd()) {
                    valueItem.C(temHum.getVpd());
                    valueItem.D(temHum.getTime());
                }
                valueItem.P(valueItem.t() + temHum.getVpd());
                valueItem.Q(valueItem.u() + 1);
            }
            i2++;
        }
    }

    private final boolean e(long j2, long j3, int[] iArr, long[] jArr) {
        ValueItem valueItem = new ValueItem();
        long j5 = this.A1;
        long j6 = j2 < j5 ? j5 : j2;
        long j7 = this.z1;
        if (j3 <= j7) {
            j7 = j3;
        }
        long j8 = 60000;
        int i2 = (int) ((j6 - j5) / j8);
        int i3 = (int) ((j7 - j5) / j8);
        if (j7 - j6 <= 86400000) {
            d(i2, i3 + 1, valueItem, this.N);
        } else {
            int i5 = i3 % 1440;
            int i6 = i3 / 1440;
            d(i2, (i2 + 1440) - (i2 % 1440), valueItem, this.N);
            for (int i7 = (i2 / 1440) + 1; i7 < i6 && i7 < this.L.size(); i7++) {
                DayTemHum dayTemHum = this.L.get(i7);
                if (dayTemHum.r() >= j6) {
                    if (dayTemHum.r() >= j7) {
                        break;
                    }
                    if (valueItem.m() > dayTemHum.n()) {
                        valueItem.I(dayTemHum.n());
                        valueItem.J(dayTemHum.o());
                    }
                    if (valueItem.e() < dayTemHum.f()) {
                        valueItem.A(dayTemHum.f());
                        valueItem.B(dayTemHum.g());
                    }
                    valueItem.O(valueItem.s() + dayTemHum.u());
                    if (valueItem.k() > dayTemHum.l()) {
                        valueItem.G(dayTemHum.l());
                        valueItem.H(dayTemHum.m());
                    }
                    if (valueItem.c() < dayTemHum.d()) {
                        valueItem.y(dayTemHum.d());
                        valueItem.z(dayTemHum.e());
                    }
                    valueItem.N(valueItem.r() + dayTemHum.t());
                    if (valueItem.i() > dayTemHum.j()) {
                        valueItem.E(dayTemHum.j());
                        valueItem.F(dayTemHum.k());
                    }
                    if (valueItem.a() < dayTemHum.b()) {
                        valueItem.w(dayTemHum.b());
                        valueItem.x(dayTemHum.c());
                    }
                    valueItem.M(valueItem.q() + dayTemHum.s());
                    if (valueItem.o() > dayTemHum.p()) {
                        valueItem.K(dayTemHum.p());
                        valueItem.L(dayTemHum.q());
                    }
                    if (valueItem.g() < dayTemHum.h()) {
                        valueItem.C(dayTemHum.h());
                        valueItem.D(dayTemHum.i());
                    }
                    valueItem.P(valueItem.t() + dayTemHum.v());
                    valueItem.Q(valueItem.u() + dayTemHum.w());
                }
            }
            d(i3 - i5, i3 + 1, valueItem, this.N);
        }
        iArr[0] = valueItem.m();
        iArr[1] = valueItem.e();
        iArr[2] = valueItem.u() == 0 ? 0 : (int) (valueItem.s() / valueItem.u());
        iArr[3] = valueItem.k();
        iArr[4] = valueItem.c();
        iArr[5] = valueItem.u() == 0 ? 0 : (int) (valueItem.r() / valueItem.u());
        iArr[6] = valueItem.i();
        iArr[7] = valueItem.a();
        iArr[8] = valueItem.u() == 0 ? 0 : (int) (valueItem.q() / valueItem.u());
        iArr[9] = valueItem.o();
        iArr[10] = valueItem.g();
        iArr[11] = valueItem.u() == 0 ? 0 : (int) (valueItem.t() / valueItem.u());
        jArr[0] = valueItem.n();
        jArr[1] = valueItem.f();
        jArr[2] = valueItem.l();
        jArr[3] = valueItem.d();
        jArr[4] = valueItem.j();
        jArr[5] = valueItem.b();
        jArr[6] = valueItem.p();
        jArr[7] = valueItem.h();
        return !valueItem.v();
    }

    private final boolean f(int i2, long j2) {
        int iS = s(j2);
        return iS != -1 && Math.abs(iS - i2) <= 30;
    }

    private final void g() {
        this.f78652v.removeCallbacks(this.f78657y);
        this.f78652v.postDelayed(this.f78657y, 100L);
    }

    private final void h() {
        this.f78652v.removeCallbacks(this.f78656x);
        this.f78652v.postDelayed(this.f78656x, 100L);
    }

    private final void i(int i2) {
        int iMin = Math.min(this.p1, Math.max(0, i2));
        int i3 = iMin - this.f78650s1;
        if (i3 == 0) {
            return;
        }
        this.f78650s1 = iMin;
        if (i3 < 0) {
            int iG = this.f78658z.g();
            long jCurrentTimeMillis = System.currentTimeMillis() + BleUtil.getValidTimeStamp(iG * 3);
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(E1, "endTimeStamp:" + this.x1 + " ---------canSeeEndTimeStamp:" + jCurrentTimeMillis + " dataIntervalTimeMinute:" + iG);
            }
            if (this.x1 > jCurrentTimeMillis) {
                return;
            }
        } else {
            if (this.y1 < this.f78654w - ThConsV1.I) {
                String string = ResUtil.getString(R.string.h71xx_toast_chart_limit_day21);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                UtlisKt.toast(string);
                if (LogInfra.openLog()) {
                    LogInfra.Log.i(E1, "----超出最小的时间限制 21天");
                    return;
                }
                return;
            }
        }
        this.f78658z.c(i3);
        G();
    }

    private final int k(int i2, int i3, int i5) {
        return ((int) (((Math.abs(i2 - i5) * 1.0f) / Math.abs(i2 - i3)) * this.Q)) + this.R;
    }

    private final TemHum o(long j2) {
        long j3 = this.A1;
        if (j2 < j3 || j2 > this.z1) {
            return null;
        }
        int i2 = (int) ((j2 - j3) / 60000);
        if (this.N.size() > 2 && i2 < this.N.size()) {
            return this.N.get(i2);
        }
        return null;
    }

    private final long p(int i2) {
        return q(i2, true);
    }

    private final long q(int i2, boolean z2) {
        TemHum temHumO;
        int iMin = Math.min(this.p1, Math.max(0, i2));
        long timeStampByMinute = BleUtil.getTimeStampByMinute(this.x1 - TimeUtil.getMillsF(((BleUtil.getTimeStamp(this.x1 - this.y1) * 1.0f) / this.p1) * (r1 - iMin)));
        if (timeStampByMinute < this.y1 || (temHumO = o(timeStampByMinute)) == null) {
            return -1L;
        }
        if (!z2 || temHumO.isValidData()) {
            return timeStampByMinute;
        }
        return -1L;
    }

    private final long r(int i2) {
        int i3 = 0;
        int iMin = Math.min(this.p1, Math.max(0, i2));
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(iMin));
        for (int i5 = 1; i5 < 31; i5++) {
            int iMax = Math.max(0, iMin - i5);
            if (!arrayList.contains(Integer.valueOf(iMax))) {
                arrayList.add(Integer.valueOf(iMax));
            }
            int iMin2 = Math.min(this.p1, iMin + i5);
            if (!arrayList.contains(Integer.valueOf(iMin2))) {
                arrayList.add(Integer.valueOf(iMin2));
            }
        }
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            long jP = p(((Number) obj).intValue());
            if (jP > 0) {
                return jP;
            }
        }
        return -1L;
    }

    private final int s(long j2) {
        long timeStampByMinute = BleUtil.getTimeStampByMinute(j2);
        if (timeStampByMinute < this.y1) {
            return -1;
        }
        if (timeStampByMinute > this.x1) {
            return -1;
        }
        return (int) (this.p1 - (TimeUtil.getMinutes(this.x1 - timeStampByMinute) * ((this.p1 * 1.0f) / TimeUtil.getMinutes(r2 - r0))));
    }

    private final void t() {
        Iterator<View> it2 = this.f78645g.iterator();
        while (it2.hasNext()) {
            it2.next().invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(ChartController4Mode chartController4Mode) {
        chartController4Mode.B1 = false;
        if (chartController4Mode.f78647p) {
            return;
        }
        chartController4Mode.t();
    }

    private final void v() {
        long[] jArrJ = this.f78658z.j();
        if (jArrJ.length == 0) {
            this.o1 = true;
            return;
        }
        this.y1 = jArrJ[0];
        this.x1 = jArrJ[1];
        ChartListener chartListener = this.f78649r1;
        if (chartListener != null) {
            Intrinsics.checkNotNull(chartListener);
            chartListener.timeChange(jArrJ[0], jArrJ[1], this.f78658z.h());
        }
        LogInfra.Log.e(E1, "startTimeStamp = " + this.y1 + " ; endTimeStamp = " + this.x1);
        I(jArrJ[0], jArrJ[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(ChartController4Mode chartController4Mode) {
        chartController4Mode.B1 = false;
        if (chartController4Mode.f78647p) {
            return;
        }
        chartController4Mode.i(chartController4Mode.f78650s1 + 1);
        chartController4Mode.f78658z.e();
    }

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f78644d = str;
    }

    public final void B(boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.x1;
        if (j2 < jCurrentTimeMillis || !z2) {
            long j3 = j2 - this.y1;
            this.f78658z.n(z2 ? j2 + j3 : j2 - j3);
            G();
        }
    }

    public final void D(@Nullable UpdateDataListener updateDataListener) {
        this.C1 = updateDataListener;
    }

    @Override // com.govee.base2newth.chart.IChart
    public void associatedView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f78645g.add(view);
    }

    @Override // com.govee.base2newth.chart.IChart
    public boolean dataPrepared() {
        return this.f78648q1;
    }

    @Override // com.govee.base2newth.chart.IChartOp
    public void destroy() {
        this.f78652v.removeCallbacksAndMessages(null);
        this.f78647p = true;
        this.f78645g.clear();
        this.B.clear();
        this.A.clear();
    }

    @Override // com.govee.base2newth.chart.IChart
    public int getCenterCurveY() {
        return ((int) (this.Q * 0.5d)) + this.R;
    }

    @Override // com.govee.base2newth.chart.IChart
    @NotNull
    public List<Pair4PointMode> getCurvePathModePoints(@NotNull TemHum.Type chartTemperature) {
        Intrinsics.checkNotNullParameter(chartTemperature, "chartTemperature");
        int i2 = WhenMappings.f78708a[chartTemperature.ordinal()];
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? this.B : this.H : this.G : this.A;
    }

    @Override // com.govee.base2newth.chart.IChart
    @NotNull
    public List<Point> getCurvePathPoints(@NotNull TemHum.Type chartTemperature) {
        Intrinsics.checkNotNullParameter(chartTemperature, "chartTemperature");
        return CollectionsKt.emptyList();
    }

    @Override // com.govee.base2newth.chart.IChart
    @NotNull
    public IntervalType getIntervalType() {
        return this.f78658z.h();
    }

    @Override // com.govee.base2newth.chart.IChart
    public /* bridge */ /* synthetic */ int getModeColor(Integer num) {
        return n(num.intValue());
    }

    @Override // com.govee.base2newth.chart.IChart
    public int getPointInTimeX(long j2) {
        if (j2 < this.A1 || j2 > this.z1 || j2 < this.y1 || j2 > this.x1) {
            return -1;
        }
        return s(j2);
    }

    @Override // com.govee.base2newth.chart.IChart
    @Nullable
    public ThPoint getPointValue(long j2, @NotNull TemHum.Type chartTemperature) {
        Intrinsics.checkNotNullParameter(chartTemperature, "chartTemperature");
        TemHum temHumO = o(BleUtil.getTimeStampByMinute(j2));
        if (temHumO == null) {
            return null;
        }
        ThPoint thPoint = new ThPoint();
        thPoint.f73989a = temHumO.getTime();
        thPoint.f73990b = temHumO.getTem();
        thPoint.f73991c = temHumO.getModeGear();
        if (TemHum.Type.dewP == chartTemperature) {
            thPoint.f73990b = temHumO.getDewPoint();
            return thPoint;
        }
        if (TemHum.Type.vpd == chartTemperature) {
            thPoint.f73990b = temHumO.getVpd();
            return thPoint;
        }
        if (TemHum.Type.hum == chartTemperature) {
            thPoint.f73990b = temHumO.getHum();
        }
        return thPoint;
    }

    @Override // com.govee.base2newth.chart.IChart2
    @NotNull
    public List<TemHum> getReadPoints() {
        return this.N;
    }

    @Override // com.govee.base2newth.chart.IChart
    @NotNull
    public float[] getShowValue(@NotNull TemHum.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type == TemHum.Type.tem ? new float[]{this.T, this.V, this.W} : TemHum.Type.dewP == type ? new float[]{this.f78646k0, this.V0, this.j1} : TemHum.Type.vpd == type ? new float[]{this.k1, this.l1, this.m1} : new float[]{this.X, this.Y, this.Z};
    }

    @Override // com.govee.base2newth.chart.IChart
    @NotNull
    public List<TimeLine> getTimeLineSet() {
        return this.f78658z.i();
    }

    @Override // com.govee.base2newth.chart.IChartOp
    public boolean initChartWidth() {
        return this.n1;
    }

    @Override // com.govee.base2newth.chart.IChartOp
    public boolean isChartMoving() {
        return this.B1;
    }

    @NotNull
    public final AppCompatActivity j() {
        return this.f78643c;
    }

    public final int l() {
        return this.f;
    }

    @NotNull
    public final String m() {
        return this.f78644d;
    }

    public int n(int i2) {
        H71xxChartCons h71xxChartCons = H71xxChartCons.f78777a;
        Integer numH = h71xxChartCons.h(this.f, i2);
        return numH != null ? numH.intValue() : h71xxChartCons.g(this.f78644d, i2);
    }

    @Override // com.govee.base2newth.chart.IChart
    public boolean noData() {
        return this.o1;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        return J(detector.getScaleFactor());
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        LogInfra.Log.i(E1, "onScaleBegin()");
        this.f78652v.removeCallbacks(this.f78656x);
        ChartListener chartListener = this.f78649r1;
        if (chartListener == null) {
            return true;
        }
        Intrinsics.checkNotNull(chartListener);
        chartListener.beScale();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(@NotNull ScaleGestureDetector detector) {
        Intrinsics.checkNotNullParameter(detector, "detector");
        LogInfra.Log.i(E1, "onScaleEnd()");
        this.f78658z.f();
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    @Override // com.govee.base2newth.chart.IChart
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull com.govee.base2newth.chart.IChartView r11, @org.jetbrains.annotations.NotNull android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.ChartController4Mode.onTouchEvent(com.govee.base2newth.chart.IChartView, android.view.MotionEvent):boolean");
    }

    @Override // com.govee.base2newth.chart.IChartOp
    public void setIntervalType(@NotNull IntervalType intervalType) {
        Intrinsics.checkNotNullParameter(intervalType, "intervalType");
        this.f78658z.o(intervalType);
        long j2 = this.x1;
        long j3 = this.z1;
        if (j2 > j3 || j2 < this.A1) {
            this.f78658z.n(j3);
        }
        G();
    }

    @Override // com.govee.base2newth.chart.IChartOp
    public void updateRealData(@NotNull List<TemHum> dataArray) {
        Intrinsics.checkNotNullParameter(dataArray, "dataArray");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f78643c), Dispatchers.getIO(), null, new AnonymousClass1(dataArray, this, null), 2, null);
    }

    public final void x(@Nullable ChartListener chartListener) {
        this.f78649r1 = chartListener;
    }

    public final void y(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.f78643c = appCompatActivity;
    }

    public final void z(int i2) {
        this.f = i2;
    }

    @Override // com.govee.base2newth.chart.IChart
    public void initChartWidth(int i2, int i3, int i5) {
        if (this.n1) {
            return;
        }
        this.n1 = true;
        this.Q = i3;
        this.R = i5;
        this.p1 = i2;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(E1, "图表宽度变化，重新填入宽度数值：" + i2);
        }
        this.f78658z.k(i2);
        this.M = new PathPoint[i2 + 1];
    }
}