package com.govee.base_h71xx.base.custom_view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.skinv2.ISkinView;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nGearSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GearSeekBar.kt\ncom/govee/base_h71xx/base/custom_view/GearSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,461:1\n1#2:462\n*E\n"})
/* loaded from: classes9.dex */
public final class GearSeekBar extends View implements ISkinView {

    @NotNull
    public static final Companion l1 = new Companion(null);
    public static final int m1 = 1;
    public static final int n1 = 3;
    private int A;
    private int B;
    private int G;
    private int H;
    private int L;

    @NotNull
    private final Paint M;

    @NotNull
    private final Paint N;

    @NotNull
    private final Paint P;

    @NotNull
    private final Paint Q;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> R;

    @Nullable
    private Function1<? super Integer, Unit> S;
    private boolean T;
    private boolean V;
    private int V0;

    @NotNull
    private RectF W;

    /* renamed from: c, reason: collision with root package name */
    private int f76144c;

    /* renamed from: d, reason: collision with root package name */
    private int f76145d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    private int f76146g;

    @NotNull
    private ArrayList<Integer> j1;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    private RectF f76147k0;
    private int k1;

    /* renamed from: p, reason: collision with root package name */
    private int f76148p;

    /* renamed from: v, reason: collision with root package name */
    private int f76149v;

    /* renamed from: w, reason: collision with root package name */
    private int f76150w;

    /* renamed from: x, reason: collision with root package name */
    private int f76151x;

    /* renamed from: y, reason: collision with root package name */
    private int f76152y;

    /* renamed from: z, reason: collision with root package name */
    private int f76153z;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ GearSeekBar(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final int a(int i2) {
        int i3;
        int i5 = 1;
        if (this.j1.isEmpty()) {
            return 1;
        }
        int size = this.j1.size();
        UtlisKt.logi(AccessoriesDialog.f76288v, "calculateGearNum: size: " + size);
        float f = f(this.f76152y / 2);
        if (i2 >= this.j1.get(0).intValue()) {
            int i6 = 1;
            while (true) {
                if (i6 >= size) {
                    i3 = 1;
                    i5 = -1;
                    break;
                }
                if (i2 < this.j1.get(i6).intValue()) {
                    i3 = ((float) i2) > this.j1.get(i6).floatValue() - f ? i6 + 2 : i6 + 1;
                    i5 = i6;
                } else {
                    i6++;
                }
            }
        } else {
            i3 = 1;
        }
        return i5 == -1 ? ((float) i2) < ((float) getWidth()) - f ? 7 : 8 : i3;
    }

    private final void c(int i2, Canvas canvas) {
        boolean zIsEmpty = this.j1.isEmpty();
        float f = f(10);
        float f3 = f(10);
        float f4 = f(10);
        float f5 = i2 - (3 * f3);
        int iF = (int) f(20);
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76145d);
        Bitmap bitmapJ = bitmapWithTheme != null ? j(bitmapWithTheme, iF, iF) : null;
        if (bitmapJ != null) {
            canvas.drawBitmap(bitmapJ, f3, f, this.M);
        }
        Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f);
        Bitmap bitmapJ2 = bitmapWithTheme2 != null ? j(bitmapWithTheme2, iF, iF) : null;
        if (bitmapJ2 != null) {
            canvas.drawBitmap(bitmapJ2, f5, f4, this.M);
        }
        UtlisKt.logi(AccessoriesDialog.f76288v, "drawRectList: lastGearX>" + f5 + "/firstGearX>" + f3);
        this.M.setColor(this.H);
        float f6 = f(15);
        float f7 = f(25);
        for (int i3 = 0; i3 < 6; i3++) {
            int paddingStart = (this.f76152y * i3) + getPaddingStart();
            if (zIsEmpty) {
                this.j1.add(Integer.valueOf((int) f(this.f76153z + paddingStart)));
            }
            canvas.drawRoundRect(new RectF(f(this.f76153z + paddingStart), f6, f(this.f76153z + 2 + paddingStart), f7), f(1), f(1), this.M);
        }
    }

    private final void d(int i2, Canvas canvas) {
        boolean zIsEmpty = this.j1.isEmpty();
        float f = f(10);
        float f3 = f(10);
        float f4 = f(10);
        float f5 = i2 - (3 * f3);
        int iF = (int) f(20);
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76146g);
        Bitmap bitmapJ = bitmapWithTheme != null ? j(bitmapWithTheme, iF, iF) : null;
        if (this.k1 >= 1 && bitmapJ != null) {
            canvas.drawBitmap(bitmapJ, f3, f, this.M);
        }
        Bitmap bitmapWithTheme2 = ResUtil.getBitmapWithTheme(this.f76148p);
        Bitmap bitmapJ2 = bitmapWithTheme2 != null ? j(bitmapWithTheme2, iF, iF) : null;
        if (this.k1 == 8 && bitmapJ2 != null) {
            canvas.drawBitmap(bitmapJ2, f5, f4, this.M);
        }
        UtlisKt.logi(AccessoriesDialog.f76288v, "drawRectList: lastGearX>" + f5 + "/firstGearX>" + f3);
        this.M.setColor(this.L);
        this.N.setColor(this.L);
        this.N.setAlpha(60);
        float f6 = f(15);
        float f7 = f(25);
        int i3 = this.k1 - 3;
        if (i3 < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            int paddingStart = (this.f76152y * i5) + getPaddingStart();
            if (zIsEmpty) {
                this.j1.add(Integer.valueOf((int) f(this.f76153z + paddingStart)));
            }
            canvas.drawRoundRect(new RectF(f(this.f76153z + paddingStart), f6, f(this.f76153z + 2 + paddingStart), f7), f(1), f(1), this.N);
            if (i5 == i3) {
                return;
            } else {
                i5++;
            }
        }
    }

    private final void e(int i2, Canvas canvas) {
        int iF = (int) f(36);
        int i3 = (i2 - iF) / 2;
        float f = this.k1 == 1 ? f(2) : (this.V0 - iF) - f(2);
        Bitmap bitmapWithTheme = ResUtil.getBitmapWithTheme(this.f76149v);
        Bitmap bitmapJ = bitmapWithTheme != null ? j(bitmapWithTheme, iF, iF) : null;
        if (bitmapJ != null) {
            canvas.drawBitmap(bitmapJ, f, i3, this.M);
        }
        UtlisKt.logi(AccessoriesDialog.f76288v, "drawThumb: x = " + f + " height: " + getHeight() + " / bgH: " + i2 + " / bitmapLast: " + (bitmapJ != null ? Integer.valueOf(bitmapJ.getHeight()) : null));
    }

    private final float f(int i2) {
        return (AppUtil.getScreenWidth() * i2) / this.A;
    }

    private final boolean g(int i2) {
        return i2 >= getPaddingLeft() + (this.B * 2) && i2 <= getWidth() - getPaddingRight();
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void h(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PicSeekBar);
        this.f76150w = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_h, this.f76150w);
        this.f76151x = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_bg_w, this.f76151x);
        this.A = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_design_width, this.A);
        this.B = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_thumb_inside_radius, this.B);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.PicSeekBar_picSeekBar_color_thumb_inside_radius, this.G);
        this.f76152y = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_slide_distance, this.f76152y);
        this.f76153z = typedArrayObtainStyledAttributes.getInt(R.styleable.PicSeekBar_picSeekBar_dimen_first_distance, this.f76153z);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final int i(int i2) {
        return i2 <= 1 ? (int) f(36) : i2 >= 8 ? getWidth() : ((int) f(this.f76152y * (i2 - 1))) + ((int) f(36));
    }

    private final void k(int i2) {
        int i3 = i(i2);
        this.V0 = i3;
        UtlisKt.logi(AccessoriesDialog.f76288v, "updateGearNum: progressRightX: " + i3 + "/ gearNum: " + i2);
    }

    private final void l(int i2) {
        int iCoerceAtMost = RangesKt.coerceAtMost(getWidth() - getPaddingRight(), RangesKt.coerceAtLeast((int) f(38), i2));
        this.V0 = iCoerceAtMost;
        int iA = a(iCoerceAtMost);
        this.k1 = iA;
        UtlisKt.logi(AccessoriesDialog.f76288v, "updateProgress: eventX: " + i2 + " gearNum = " + iA + " progressRightX = " + this.V0);
        invalidate();
    }

    @Override // com.ihoment.base2app.skinv2.ISkinView
    public void applySkin(@NotNull HashMap<String, Integer> attrMap) {
        Intrinsics.checkNotNullParameter(attrMap, "attrMap");
        for (String str : attrMap.keySet()) {
            Integer num = attrMap.get(str);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (Intrinsics.areEqual(str, "picSeekBar_color_thumb_inside_radius")) {
                this.G = ResUtil.getColor(iIntValue);
            }
        }
        invalidate();
    }

    public final void b(boolean z2) {
        this.P.setColor(z2 ? ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_9_2) : ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_9_7));
        invalidate();
    }

    public final int getThumbDraw() {
        return this.f76149v;
    }

    @NotNull
    public final Bitmap j(@NotNull Bitmap bitmap, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i2 / width, i3 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final void m(int i2) {
        if (i2 == 1) {
            this.V0 = (int) ((this.B * 2) + f(2));
        }
        this.V0 = i2 == 8 ? (int) f(this.f76151x) : ((i2 - 2) * ((int) f(this.f76152y))) + ((int) f(this.B + this.f76153z));
        this.k1 = i2;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iF = (int) f(this.f76150w);
        int iF2 = (int) f(this.f76151x);
        this.f76147k0.set(0.0f, 0.0f, iF2, iF);
        this.Q.setColor(ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_9_1));
        float f = iF / 2;
        canvas.drawRoundRect(this.f76147k0, f, f, this.Q);
        this.P.setStyle(Paint.Style.FILL);
        c(iF2, canvas);
        this.W.set(0.0f, 0.0f, this.k1 == 1 ? this.V0 + f(3) : this.V0, f(40));
        canvas.drawRoundRect(this.W, f, f, this.P);
        d(iF2, canvas);
        e(iF, canvas);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return super.onTouchEvent(event);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        int x2 = (int) event.getX();
        int action = event.getAction();
        UtlisKt.logi(AccessoriesDialog.f76288v, "onTouchEvent: action + " + action + " + x = " + x2);
        if (action == 0) {
            this.V = g(x2);
            if (!g(x2)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            l(x2);
        } else if (action == 1) {
            if (this.V) {
                l(x2);
                k(this.k1);
                Function2<? super Integer, ? super Integer, Unit> function2 = this.R;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(this.k1), 3);
                }
                Function1<? super Integer, Unit> function1 = this.S;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(this.k1));
                }
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            this.T = false;
        } else if (action != 2) {
            if (action == 3) {
                if (this.V) {
                    l(x2);
                    k(this.k1);
                    Function2<? super Integer, ? super Integer, Unit> function22 = this.R;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(this.k1), 3);
                    }
                }
                this.T = false;
            }
        } else if (this.V && g(x2)) {
            l(x2);
        }
        return true;
    }

    public final void setGearNumListener(@NotNull Function1<? super Integer, Unit> setGearNumListener) {
        Intrinsics.checkNotNullParameter(setGearNumListener, "setGearNumListener");
        this.S = setGearNumListener;
    }

    public final void setListener(@NotNull Function2<? super Integer, ? super Integer, Unit> seeBarListener) {
        Intrinsics.checkNotNullParameter(seeBarListener, "seeBarListener");
        this.R = seeBarListener;
    }

    public final void setThumbDraw(int i2) {
        this.f76149v = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GearSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76144c = -1;
        this.f76145d = com.govee.ui.R.mipmap.new_h7111_icon_huagan_1_unchoose;
        this.f = com.govee.ui.R.mipmap.new_h7111_icon_huagan_8_unchoose;
        this.f76146g = com.govee.ui.R.mipmap.new_h7111_icon_huagan_1_choose;
        this.f76148p = com.govee.ui.R.mipmap.new_h7111_icon_huagan_8_choose;
        this.f76149v = com.govee.ui.R.mipmap.new_h7111_icon_gear_round_blue;
        this.f76150w = 40;
        this.f76151x = 236;
        this.f76152y = 28;
        this.f76153z = 47;
        this.A = 375;
        this.B = 18;
        int i3 = com.govee.ui.R.color.ui_seekbar_style_9_5;
        this.G = ResUtil.getColor(i3);
        this.H = ResUtil.getColor(com.govee.ui.R.color.ui_seekbar_style_9_4);
        this.L = ResUtil.getColor(i3);
        this.M = new Paint(1);
        this.N = new Paint(1);
        this.P = new Paint(1);
        this.Q = new Paint(1);
        this.W = new RectF();
        this.f76147k0 = new RectF();
        this.V0 = (int) f(this.B * 2);
        this.j1 = new ArrayList<>();
        this.k1 = 1;
        if (attributeSet != null) {
            h(attributeSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GearSeekBar(@NotNull Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GearSeekBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GearSeekBar(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}