package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.govee.base2home.util.DisplayUtils;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.matisse.internal.utils.ImageUtil;
import com.govee.ui.R;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nProtractorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtractorView.kt\ncom/govee/base_h71xx/base/view/ProtractorView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,634:1\n1869#2,2:635\n32#3,4:637\n63#3,4:641\n63#3,4:645\n63#3,4:649\n63#3,4:654\n63#3,4:658\n63#3,4:662\n63#3,4:666\n63#3,4:670\n32#3,4:674\n63#3,4:678\n63#3,4:682\n63#3,4:686\n63#3,4:690\n63#3,4:694\n32#3,4:698\n63#3,4:702\n63#3,4:706\n63#3,4:710\n63#3,4:714\n63#3,4:718\n63#3,4:722\n63#3,4:726\n32#3,4:730\n32#3,4:734\n32#3,4:738\n63#3,4:742\n1#4:653\n*S KotlinDebug\n*F\n+ 1 ProtractorView.kt\ncom/govee/base_h71xx/base/view/ProtractorView\n*L\n123#1:635,2\n197#1:637,4\n204#1:641,4\n207#1:645,4\n253#1:649,4\n337#1:654,4\n367#1:658,4\n371#1:662,4\n379#1:666,4\n382#1:670,4\n384#1:674,4\n397#1:678,4\n405#1:682,4\n414#1:686,4\n424#1:690,4\n437#1:694,4\n439#1:698,4\n446#1:702,4\n450#1:706,4\n457#1:710,4\n461#1:714,4\n470#1:718,4\n480#1:722,4\n501#1:726,4\n586#1:730,4\n590#1:734,4\n595#1:738,4\n606#1:742,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ProtractorView extends View {

    /* renamed from: s1, reason: collision with root package name */
    @NotNull
    public static final Companion f76747s1 = new Companion(null);

    /* renamed from: t1, reason: collision with root package name */
    @NotNull
    public static final String f76748t1 = "tag_ProtractorView";
    public static final int u1 = 90;
    private float A;

    @NotNull
    private Paint B;
    private float G;
    private float H;
    private float L;

    @NotNull
    private Bitmap M;
    private float N;
    private float P;
    private float Q;
    private int R;
    private int S;
    private int T;
    private boolean V;
    private int V0;
    private boolean W;

    /* renamed from: c, reason: collision with root package name */
    private float f76749c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private Paint f76750d;
    private final int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private Paint f76751g;

    @Nullable
    private OnProtractorViewChangeListener j1;

    /* renamed from: k0, reason: collision with root package name */
    private int f76752k0;

    @NotNull
    private final Paint k1;
    private int l1;
    private int m1;
    private int n1;
    private boolean o1;

    /* renamed from: p, reason: collision with root package name */
    private final float f76753p;
    private int p1;

    /* renamed from: q1, reason: collision with root package name */
    private int f76754q1;

    /* renamed from: r1, reason: collision with root package name */
    private int f76755r1;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final ArrayList<String> f76756v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private Paint f76757w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private List<Float> f76758x;

    /* renamed from: y, reason: collision with root package name */
    private float f76759y;

    /* renamed from: z, reason: collision with root package name */
    private float f76760z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface OnProtractorViewChangeListener {
        void onProgressChanged(@NotNull ProtractorView protractorView, int i2, int i3, int i5);

        void onStopTrackingTouch(@NotNull ProtractorView protractorView, int i2, int i3, int i5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProtractorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final float a(String str) {
        Rect rect = new Rect();
        this.f76757w.getTextBounds(str, 0, str.length(), rect);
        return ((r5 - rect.top) / 2.0f) - rect.bottom;
    }

    private final int b(float f, float f3) {
        float degrees = (float) Math.toDegrees(Math.atan2(f3 - this.Q, f - this.P) + 3.141592653589793d);
        float f4 = 360;
        float f5 = (degrees + f4) % f4;
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(f76748t1, "getTouchDegrees()  获取指定坐标位置角度值 degrees = " + f5);
        }
        return ((int) (f5 / 5)) * 5;
    }

    private final boolean c(float f, float f3) {
        float f4 = f - this.P;
        float f5 = f3 - this.Q;
        float fSqrt = (float) Math.sqrt((f4 * f4) + (f5 * f5));
        SafeLog.Companion companion = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(f76748t1, "ignoreTouch()  touchRadius  = " + fSqrt + " ;  min = " + (this.f76749c - this.H) + " ; max = " + getTextRadius() + " ");
        }
        return fSqrt < this.N / ((float) 2) || fSqrt > getTextRadius();
    }

    private final int f() {
        return Math.abs(this.T - this.S);
    }

    private final int g(int i2) {
        return i2 - 180;
    }

    private final float getOutSideRadius() {
        return this.f76749c + this.f;
    }

    private final float getTextRadius() {
        return getOutSideRadius();
    }

    private final int h(float f) {
        if (0.0f <= f && f <= 2.5f) {
            return 0;
        }
        double d2 = f;
        if (2.5d <= d2 && d2 <= 7.5d) {
            return 5;
        }
        if (7.5d <= d2 && d2 <= 12.5d) {
            return 10;
        }
        if (12.5d <= d2 && d2 <= 17.5d) {
            return 15;
        }
        if (17.5d <= d2 && d2 <= 22.5d) {
            return 20;
        }
        if (22.5d <= d2 && d2 <= 27.5d) {
            return 25;
        }
        if (27.5d <= d2 && d2 <= 32.5d) {
            return 30;
        }
        if (32.5d <= d2 && d2 <= 37.5d) {
            return 35;
        }
        if (37.5d <= d2 && d2 <= 42.5d) {
            return 40;
        }
        if (42.5d <= d2 && d2 <= 47.5d) {
            return 45;
        }
        if (47.5d <= d2 && d2 <= 52.5d) {
            return 50;
        }
        if (52.5d <= d2 && d2 <= 57.5d) {
            return 55;
        }
        if (57.5d <= d2 && d2 <= 62.5d) {
            return 60;
        }
        if (62.5d <= d2 && d2 <= 67.5d) {
            return 65;
        }
        if (67.5d > d2 || d2 > 72.5d) {
            return (72.5d > d2 || d2 > 90.0d) ? -1 : 75;
        }
        return 70;
    }

    private final void k(MotionEvent motionEvent) {
        int i2;
        int iMin;
        OnProtractorViewChangeListener onProtractorViewChangeListener;
        boolean zC = c(motionEvent.getX(), motionEvent.getY());
        if (!c(motionEvent.getX(), motionEvent.getY()) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.i(f76748t1, "updateOnTouch()  ignoreTouch = " + zC + "  ; event = " + motionEvent.getAction() + " ");
            }
            Integer numValueOf = Integer.valueOf(b(motionEvent.getX(), motionEvent.getY()));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                int iG = g(iIntValue);
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(f76748t1, "updateOnTouch()  touchToDrawDegreesValue = " + iG + " ; touchDegrees = " + iIntValue);
                }
                if (this.V) {
                    int iAbs = Math.abs(iG - 90);
                    int i3 = this.f76752k0;
                    int iCoerceIn = RangesKt.coerceIn(iAbs, 90 - (i3 / 2), (i3 / 2) + 90);
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "updateOnTouch()  对称调节 offsetDegrees = " + iCoerceIn + " ");
                    }
                    int iH = h(iCoerceIn);
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "updateOnTouch()  对称调节 changeAngle = " + iH);
                    }
                    if (iH == -1) {
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.w(f76748t1, "updateOnTouch()  对称调节 触摸位置超过角度范围 changeAngle = -1");
                            return;
                        }
                        return;
                    }
                    this.S = 90 - iH;
                    this.T = iH + 90;
                } else {
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 isTranslation = " + this.o1);
                    }
                    if (this.o1) {
                        int i5 = iG - this.p1;
                        int iF = f();
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 -> 平行整体移动  moveAngle = " + iG + " ;  angleDifference  = " + i5 + " ");
                        }
                        if (i5 > 0) {
                            iMin = Math.min(this.T + Math.abs(i5), (this.f76752k0 / 2) + 90);
                            i2 = iMin - iF;
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i(f76748t1, "updateOnTouch()  非对称调节 -> 平行整体移动 -> 左移动  mStartAngle = " + i2 + " ;  mEndAngle = " + iMin + " ");
                            }
                        } else {
                            int iMax = Math.max(this.S - Math.abs(i5), 90 - (this.f76752k0 / 2));
                            int i6 = iF + iMax;
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i(f76748t1, "updateOnTouch()  非对称调节 -> 平行整体移动 -> 右移动  mStartAngle = " + iMax + " ;  mEndAngle = " + i6 + " ");
                            }
                            i2 = iMax;
                            iMin = i6;
                        }
                        this.S = i2;
                        this.T = iMin;
                        this.p1 = iG;
                    } else {
                        int iAbs2 = Math.abs(this.S - iG);
                        int iAbs3 = Math.abs(this.T - iG);
                        int iAbs4 = Math.abs(iG - 90);
                        int iH2 = h(Math.abs(iAbs4));
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.i(f76748t1, "updateOnTouch()  非对称调节 -> 单边移动  startDifference = " + iAbs2 + " ; endDifference = " + iAbs3 + " ; offsetDegrees = " + iAbs4 + " ; half = " + iH2);
                        }
                        if (iH2 == -1) {
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.w(f76748t1, "updateOnTouch()  非对称调节 -> 单边移动 触摸调节范围错误  half = -1");
                                return;
                            }
                            return;
                        }
                        if (iAbs2 > iAbs3) {
                            int i7 = iG > 90 ? iH2 + 90 : 90 - iH2;
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 -> 单边移动 ->移动end  mEndAngle = " + i7 + " ");
                            }
                            int iAbs5 = Math.abs(i7 - this.S);
                            int i8 = this.V0;
                            if (iAbs5 < i8) {
                                i7 = this.S + i8;
                                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                    LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 -> 单边移动 ->移动end   限制范围   mEndAngle = " + i7 + " ; startAngle = " + this.S + " ; minAngle = " + this.V0 + " ");
                                }
                            }
                            this.T = i7;
                        } else {
                            int i9 = iG > 90 ? iH2 + 90 : 90 - iH2;
                            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 -> 单边移动 ->移动start  mStartAngle = " + i9 + " ");
                            }
                            int iAbs6 = Math.abs(this.T - i9);
                            int i10 = this.V0;
                            if (iAbs6 < i10) {
                                i9 = this.T - i10;
                                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                                    LogInfra.Log.i(f76748t1, "updateOnTouch() 非对称调节 -> 单边移动 ->移动start   限制范围   mStartAngle = " + i9 + " ; endAngle = " + this.T + " ; minAngle = " + this.V0 + " ");
                                }
                            }
                            this.S = i9;
                        }
                    }
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "updateOnTouch()  MotionEvent.ACTION_UP MotionEvent.ACTION_CANCEL   startAngle = " + this.S + " ; endAngle = " + this.T);
                    }
                    int i11 = this.f76754q1;
                    int i12 = this.S;
                    if ((i11 != i12 || this.f76755r1 != this.T) && (onProtractorViewChangeListener = this.j1) != null) {
                        onProtractorViewChangeListener.onStopTrackingTouch(this, i12, this.T, f());
                    }
                }
                if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                    LogInfra.Log.i(f76748t1, "updateOnTouch() startAngle = " + this.S + " ; endAngle = " + this.T);
                }
                invalidate();
            }
        }
    }

    public final boolean d() {
        return this.W;
    }

    public final void e(int i2, int i3) {
        this.V0 = i2;
        this.f76752k0 = i3;
        invalidate();
    }

    @Nullable
    public final OnProtractorViewChangeListener getListener() {
        return this.j1;
    }

    public final void i(int i2, int i3) {
        int i5 = i3 - i2;
        if (Math.abs(i5) < this.V0 || Math.abs(i5) > this.f76752k0) {
            SafeLog.Companion companion = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(f76748t1, "updateAngle() 更新角度 -> 当前更新角度超过了限定范围  start = " + i2 + " ; end = " + i3 + " ; minAngle = " + this.V0 + " ; maxAngle = " + this.f76752k0);
                return;
            }
            return;
        }
        if (i2 == this.S && i3 == this.T) {
            SafeLog.Companion companion2 = SafeLog.Companion;
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(f76748t1, "updateAngle() 更新角度 ->  与当前UI显示角度相同不更新  start = " + i2 + " ; end = " + i3);
                return;
            }
            return;
        }
        this.S = i2;
        this.T = i3;
        SafeLog.Companion companion3 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(f76748t1, "updateAngle() 更新角度 ->  startAngle = " + this.S + " ; endAngle = " + this.T + " ");
        }
        invalidate();
    }

    public final void j(boolean z2) {
        this.V = z2;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.P <= 0.0f) {
            this.P = getMeasuredWidth() / 2;
        }
        int i2 = 15;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(15, 165, 15);
        if (15 <= progressionLastElement) {
            int i3 = -1;
            while (true) {
                i3++;
                if (Math.abs(90 - i2) > this.f76752k0 / 2) {
                    SafeLog.Companion companion = SafeLog.Companion;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.w(f76748t1, "onDraw() 文字角度超过约定范围   i = " + i2 + " ");
                    }
                } else {
                    double radians = Math.toRadians(i2);
                    this.f76759y = (float) (this.P + ((getTextRadius() + this.f76753p) * Math.cos(radians)));
                    this.f76760z = (float) (this.Q + ((getTextRadius() + this.f76753p) * Math.sin(radians)));
                    SafeLog.Companion companion2 = SafeLog.Companion;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "onDraw() textX = " + this.f76759y + " ; textY = " + this.f76760z);
                    }
                    String str = this.f76756v.get(i3);
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    float fA = a(str);
                    this.A = fA;
                    this.f76760z += fA;
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(f76748t1, "onDraw() textBaseline = " + this.A + " ; textY = " + this.f76760z);
                    }
                    if (i2 == 90) {
                        this.f76759y -= this.f76758x.get(i3).floatValue() / 2;
                    } else if (i2 > 90) {
                        this.f76759y -= this.f76758x.get(i3).floatValue();
                    }
                    if (this.S == i2 || this.T == i2) {
                        this.f76757w.setColor(ResUtil.getColor(R.color.font_style_199_4_textColor));
                    } else {
                        this.f76757w.setColor(ResUtil.getColor(R.color.font_style_76_4_textColor));
                    }
                    canvas.drawText(this.f76756v.get(i3), this.f76759y, this.f76760z, this.f76757w);
                }
                if (i2 == progressionLastElement) {
                    break;
                } else {
                    i2 += 15;
                }
            }
        }
        OnProtractorViewChangeListener onProtractorViewChangeListener = this.j1;
        if (onProtractorViewChangeListener != null) {
            onProtractorViewChangeListener.onProgressChanged(this, this.S, this.T, f());
        }
        this.f76751g.setColor(ResUtil.getColor(R.color.ui_round_style_arc_4_circle_color));
        canvas.drawArc(this.P - getOutSideRadius(), this.Q - getOutSideRadius(), this.P + getOutSideRadius(), this.Q + getOutSideRadius(), 90 - (r6 / 2), this.f76752k0, true, this.f76751g);
        this.f76750d.setColor(ResUtil.getColor(R.color.ui_round_style_arc_4_progress_color));
        float f = this.P;
        float f3 = this.f76749c;
        float f4 = this.Q;
        canvas.drawArc(f - f3, f4 - f3, f + f3, f3 + f4, 90 - (r4 / 2), this.f76752k0, false, this.f76750d);
        this.f76751g.setColor(ResUtil.getColor(R.color.ui_round_style_arc_4_angle_color));
        SafeLog.Companion companion3 = SafeLog.Companion;
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(f76748t1, "onDraw() startAngle = " + this.S + " ; endAngle = " + this.T + " ;  shapeAngle = " + f());
        }
        canvas.drawArc(this.P - getOutSideRadius(), this.Q - getOutSideRadius(), getOutSideRadius() + this.P, getOutSideRadius() + this.Q, this.S, f(), true, this.f76751g);
        this.f76750d.setColor(ResUtil.getColor(R.color.ui_round_style_arc_4_select_color));
        float f5 = this.P;
        float f6 = this.f76749c;
        float f7 = this.Q;
        canvas.drawArc(f5 - f6, f7 - f6, f5 + f6, f6 + f7, this.S, f(), true, this.f76750d);
        double radians2 = Math.toRadians(this.S);
        float fCos = (float) (this.P + (this.f76749c * Math.cos(radians2)));
        float fSin = (float) (this.Q + (this.f76749c * Math.sin(radians2)));
        double radians3 = Math.toRadians(this.T);
        float fCos2 = (float) (this.P + (this.f76749c * Math.cos(radians3)));
        float fSin2 = (float) (this.Q + (this.f76749c * Math.sin(radians3)));
        this.B.setColor(ResUtil.getColor(R.color.ui_seekbar_btn_style_15_stroke_color));
        canvas.drawCircle(fCos, fSin, this.H, this.B);
        canvas.drawCircle(fCos2, fSin2, this.H, this.B);
        this.B.setColor(ResUtil.getColor(R.color.ui_seekbar_btn_style_15));
        canvas.drawCircle(fCos, fSin, this.G, this.B);
        canvas.drawCircle(fCos2, fSin2, this.G, this.B);
        if (this.V) {
            float f8 = this.P;
            float f9 = this.Q;
            canvas.drawLine(f8, f9, f8, f9 - getOutSideRadius(), this.k1);
        }
        this.B.setColor(ResUtil.getColor(R.color.ui_bg_color_style_2));
        float f10 = this.P;
        float f11 = this.L;
        float f12 = this.Q;
        canvas.drawArc(f10 - f11, f12 - f11, f10 + f11, f11 + f12, 0.0f, 180.0f, true, this.B);
        canvas.drawBitmap(this.M, this.P - (this.N / 2), 0.0f, this.B);
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        this.P = getMeasuredWidth() / 2;
        this.Q = this.R;
        super.onMeasure(i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.isEnabled()
            r1 = 0
            if (r0 == 0) goto Lb8
            android.view.ViewParent r0 = r4.getParent()
            r2 = 1
            r0.requestDisallowInterceptTouchEvent(r2)
            int r0 = r5.getAction()
            if (r0 == 0) goto L37
            if (r0 == r2) goto L29
            r3 = 2
            if (r0 == r3) goto L24
            r3 = 3
            if (r0 == r3) goto L29
            goto Lb7
        L24:
            r4.k(r5)
            goto Lb7
        L29:
            r4.W = r1
            r4.k(r5)
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r1)
            goto Lb7
        L37:
            float r0 = r5.getX()
            float r3 = r5.getY()
            boolean r0 = r4.c(r0, r3)
            if (r0 == 0) goto L46
            return r1
        L46:
            r4.W = r2
            int r0 = r4.S
            r4.f76754q1 = r0
            int r0 = r4.T
            r4.f76755r1 = r0
            float r0 = r5.getX()
            float r5 = r5.getY()
            int r5 = r4.b(r0, r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r0 = r5.intValue()
            r3 = -1
            if (r0 == r3) goto L68
            goto L69
        L68:
            r5 = 0
        L69:
            if (r5 == 0) goto Lb7
            int r5 = r5.intValue()
            int r5 = r4.g(r5)
            r4.p1 = r5
            boolean r0 = r4.V
            if (r0 != 0) goto L82
            int r0 = r4.S
            if (r5 <= r0) goto L82
            int r0 = r4.T
            if (r5 >= r0) goto L82
            r1 = r2
        L82:
            r4.o1 = r1
            com.ihoment.base2app.infra.SafeLog$Companion r5 = com.ihoment.base2app.infra.SafeLog.Companion
            boolean r5 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r5 != 0) goto L90
            boolean r5 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r5 == 0) goto Lb7
        L90:
            int r5 = r4.p1
            boolean r0 = r4.o1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "onTouchEvent() ACTION_DOWN  transStartAngle = "
            r1.append(r3)
            r1.append(r5)
            java.lang.String r5 = " ; isTranslation = "
            r1.append(r5)
            r1.append(r0)
            java.lang.String r5 = " "
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r0 = "tag_ProtractorView"
            com.ihoment.base2app.infra.LogInfra.Log.i(r0, r5)
        Lb7:
            return r2
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.base.view.ProtractorView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setListener(@Nullable OnProtractorViewChangeListener onProtractorViewChangeListener) {
        this.j1 = onProtractorViewChangeListener;
    }

    public final void setOperate(boolean z2) {
        this.W = z2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProtractorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProtractorView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProtractorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76749c = UtlisKt.getDpInt(125.0f);
        Paint paint = new Paint();
        paint.setColor(ResUtil.getColor(R.color.FF00ACE7_30));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        this.f76750d = paint;
        this.f = UtlisKt.getDpInt(30.0f);
        Paint paint2 = new Paint();
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setStrokeWidth(4.0f);
        this.f76751g = paint2;
        this.f76753p = UtlisKt.getDpInt(7.0f);
        ArrayList<String> arrayListArrayListOf = CollectionsKt.arrayListOf("75°", "60°", "45°", "30°", "15°", " 0° ", "15°", "30°", "45°", "60°", "75°");
        this.f76756v = arrayListArrayListOf;
        Paint paint3 = new Paint();
        paint3.setTextSize(UtlisKt.getDpInt(10.0f));
        paint3.setColor(ResUtil.getColor(R.color.FF999999));
        paint3.setStyle(style);
        this.f76757w = paint3;
        this.f76758x = new ArrayList();
        Paint paint4 = new Paint();
        paint4.setStyle(style);
        this.B = paint4;
        this.G = UtlisKt.getDpInt(7.0f);
        this.H = UtlisKt.getDpInt(10.0f);
        this.L = UtlisKt.getDpInt(30.0f);
        this.N = UtlisKt.getDpInt(36.0f);
        this.R = UtlisKt.getDpInt(15.0f);
        this.S = 75;
        this.T = 105;
        this.V = true;
        this.f76752k0 = 150;
        this.V0 = 30;
        this.k1 = new Paint();
        this.l1 = DisplayUtils.dp2px(1);
        this.m1 = ResUtil.getColor(R.color.ui_round_style_arc_4_zero_color);
        this.n1 = DisplayUtils.dp2px(5);
        int size = arrayListArrayListOf.size();
        int i3 = 0;
        while (i3 < size) {
            String str = arrayListArrayListOf.get(i3);
            i3++;
            this.f76758x.add(Float.valueOf(this.f76757w.measureText(str)));
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.mipmap.h7105_pics_yaotou_device);
        float f = this.N;
        this.M = ImageUtil.setScaleAngle(bitmapDecodeResource, f, f);
        Paint paint5 = this.k1;
        paint5.setStrokeWidth(this.l1);
        paint5.setColor(this.m1);
        paint5.setFlags(1);
        paint5.setAntiAlias(true);
        int i5 = this.n1;
        paint5.setPathEffect(new DashPathEffect(new float[]{i5, i5}, i5));
    }
}