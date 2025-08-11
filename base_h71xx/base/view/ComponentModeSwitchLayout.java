package com.govee.base_h71xx.base.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.model.LightMode;
import com.govee.base_h71xx.light71xx.model.LightSubMode;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentModeSwitchLayout extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    private boolean f76630c;

    /* renamed from: d, reason: collision with root package name */
    private int f76631d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76632g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76633p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function2<? super LightSubMode, ? super Integer, Unit> f76634v;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentModeSwitchLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(LightMode lightMode, int i2) {
        Function2<? super LightSubMode, ? super Integer, Unit> function2 = this.f76634v;
        if (function2 != null) {
            function2.invoke(lightMode.i(), Integer.valueOf(i2));
        }
    }

    private final void d(AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.ComponentModeSwitchLayout, i2, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ComponentModeSwitchLayout_modeItemLayoutId, R.layout.h71xx_item_mode_switch_item);
        this.f76630c = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ComponentModeSwitchLayout_canScroll, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void e() {
        final Context context = getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.govee.base_h71xx.base.view.ComponentModeSwitchLayout$initData$manager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return super.canScrollHorizontally() && this.f76635c.getModeAdapter().getData().size() >= 4;
            }
        };
        RecyclerView rvModeViewpager = getRvModeViewpager();
        if (rvModeViewpager != null) {
            rvModeViewpager.setLayoutManager(linearLayoutManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComponentModeSwitchLayout$modeAdapter$2$1 f(ComponentModeSwitchLayout componentModeSwitchLayout) {
        return new ComponentModeSwitchLayout$modeAdapter$2$1(componentModeSwitchLayout, R.layout.h71xx_item_mode_switch_item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView g(ComponentModeSwitchLayout componentModeSwitchLayout) {
        return (RecyclerView) componentModeSwitchLayout.findViewById(R.id.rvModeViewpager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComponentModeSwitchLayout$modeAdapter$2$1 getModeAdapter() {
        return (ComponentModeSwitchLayout$modeAdapter$2$1) this.f76633p.getValue();
    }

    private final RecyclerView getRvModeViewpager() {
        return (RecyclerView) this.f76632g.getValue();
    }

    public static /* synthetic */ void setModeDatas$default(ComponentModeSwitchLayout componentModeSwitchLayout, List list, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        componentModeSwitchLayout.h(list, i2);
    }

    @Nullable
    public final Function2<LightSubMode, Integer, Unit> getOnChangeModeCallback() {
        return this.f76634v;
    }

    public final void h(@NotNull List<LightMode> list, int i2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f76631d = i2;
        RecyclerView rvModeViewpager = getRvModeViewpager();
        if (rvModeViewpager != null) {
            rvModeViewpager.setAdapter(getModeAdapter());
        }
        getModeAdapter().setNewInstance(list);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void i(@Nullable Integer num) {
        int iIntValue;
        if (num == null || (iIntValue = num.intValue()) > getModeAdapter().getData().size() - 1) {
            return;
        }
        this.f76631d = iIntValue;
        getModeAdapter().notifyDataSetChanged();
    }

    public final void setOnChangeModeCallback(@Nullable Function2<? super LightSubMode, ? super Integer, Unit> function2) {
        this.f76634v = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentModeSwitchLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ComponentModeSwitchLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentModeSwitchLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = R.layout.h71xx_item_mode_switch_item;
        this.f76632g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentModeSwitchLayout.g(this.f76858c);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.h71xx_component_mode_switch_layout, (ViewGroup) this, true);
        d(attributeSet, i2);
        e();
        this.f76633p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentModeSwitchLayout.f(this.f76861c);
            }
        });
    }
}