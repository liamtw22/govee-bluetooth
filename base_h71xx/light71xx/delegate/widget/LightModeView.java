package com.govee.base_h71xx.light71xx.delegate.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutLightModeViewBinding;
import com.govee.base_h71xx.light71xx.delegate.adapter.LightModeAdapter;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUI;
import com.govee.base_h71xx.light71xx.delegate.bean.LightModeUIType;
import com.ihoment.base2app.util.AppUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightModeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightModeView.kt\ncom/govee/base_h71xx/light71xx/delegate/widget/LightModeView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n295#2,2:96\n*S KotlinDebug\n*F\n+ 1 LightModeView.kt\ncom/govee/base_h71xx/light71xx/delegate/widget/LightModeView\n*L\n86#1:96,2\n*E\n"})
/* loaded from: classes9.dex */
public final class LightModeView extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private H71xxLayoutLightModeViewBinding f77536c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f77537d;

    @NotNull
    private GridLayoutManager f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private Function1<? super Integer, Unit> f77538g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightModeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void c() {
        getMyAdapter().setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.widget.b
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                LightModeView.d(this.f77539c, baseQuickAdapter, view, i2);
            }
        });
        RecyclerView recyclerView = this.f77536c.f77279c;
        recyclerView.setLayoutManager(this.f);
        recyclerView.setAdapter(getMyAdapter());
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.govee.base_h71xx.light71xx.delegate.widget.LightModeView$initRv$2$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = (AppUtil.getScreenWidth() * 8) / 375;
                outRect.right = (AppUtil.getScreenWidth() * 8) / 375;
                outRect.bottom = (AppUtil.getScreenWidth() * 10) / 375;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(LightModeView lightModeView, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Function1<? super Integer, Unit> function1 = lightModeView.f77538g;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LightModeAdapter e() {
        return new LightModeAdapter();
    }

    private final LightModeAdapter getMyAdapter() {
        return (LightModeAdapter) this.f77537d.getValue();
    }

    public final void f(@NotNull LightModeUIType curModeType, @NotNull List<LightModeUI> modeBeans) {
        Object next;
        Intrinsics.checkNotNullParameter(curModeType, "curModeType");
        Intrinsics.checkNotNullParameter(modeBeans, "modeBeans");
        if (modeBeans.size() == 1) {
            getMyAdapter().setList(new ArrayList());
            Ext4ViewKt.visibleByBoolean(this, false);
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(1, Math.min(5, modeBeans.size()));
        if (this.f.getSpanCount() != iCoerceAtLeast) {
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), iCoerceAtLeast);
            this.f = gridLayoutManager;
            this.f77536c.f77279c.setLayoutManager(gridLayoutManager);
        }
        getMyAdapter().setList(modeBeans);
        getMyAdapter().c(curModeType);
        TextView textView = this.f77536c.f77280d;
        Iterator<T> it2 = modeBeans.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                if (((LightModeUI) next).getLightModeType() == curModeType) {
                    break;
                }
            }
        }
        LightModeUI lightModeUI = (LightModeUI) next;
        textView.setText(lightModeUI != null ? lightModeUI.getRemindText() : null);
        Ext4ViewKt.visibleByBoolean(this, true);
    }

    @Nullable
    public final Function1<Integer, Unit> getClickPos() {
        return this.f77538g;
    }

    public final void setClickPos(@Nullable Function1<? super Integer, Unit> function1) {
        this.f77538g = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightModeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ LightModeView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LightModeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f77537d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.widget.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LightModeView.e();
            }
        });
        this.f = new GridLayoutManager(context, 5);
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_light_mode_view, this);
        }
        this.f77536c = (H71xxLayoutLightModeViewBinding) DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.h71xx_layout_light_mode_view, this, true);
        c();
    }
}