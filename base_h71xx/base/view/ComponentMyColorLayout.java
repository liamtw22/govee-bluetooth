package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.sku.Colors;
import com.govee.base2home.sku.ColorsM;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.utils.ColorUtils;
import com.govee.base_h71xx.R;
import com.govee.ui.component.ColorItemView;
import com.govee.ui.dialog.ColorDialog;
import com.ihoment.base2app.adapter.BaseListAdapter;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ComponentMyColorLayout extends ConstraintLayout {

    @NotNull
    private final ArrayList<Colors> A;

    @NotNull
    private Colors B;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f76639c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76640d;

    @NotNull
    private final Lazy f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76641g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f76642p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f76643v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private ColorAdapter f76644w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final ArrayList<Colors> f76645x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private OnClickListener f76646y;

    /* renamed from: z, reason: collision with root package name */
    private final int f76647z;

    public static final class ColorAdapter extends BaseListAdapter<Colors> {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private Colors f76648a = new Colors();

        public final class ColorHolder extends BaseListAdapter<Colors>.ListItemViewHolder<Colors> {

            /* renamed from: c, reason: collision with root package name */
            @Nullable
            private ColorItemView f76649c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ ColorAdapter f76650d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ColorHolder(@NotNull ColorAdapter colorAdapter, View v2) {
                super(v2, true, false);
                Intrinsics.checkNotNullParameter(v2, "v");
                this.f76650d = colorAdapter;
                this.f76649c = (ColorItemView) v2.findViewById(R.id.colorItemView);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.ihoment.base2app.adapter.BaseListAdapter.ListItemViewHolder
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NotNull Colors item, int i2) {
                Intrinsics.checkNotNullParameter(item, "item");
                ColorItemView colorItemView = this.f76649c;
                boolean z2 = false;
                if (colorItemView != null) {
                    colorItemView.setInsideColor(item.colorSet[0]);
                }
                int color = ResUtil.getColor(com.govee.ui.R.color.FF88B9FF);
                int i3 = com.govee.ui.R.color.transparent;
                int color2 = ResUtil.getColor(i3);
                boolean z5 = item.colorSet[0] == this.f76650d.f76648a.colorSet[0] && this.f76650d.f76648a.colorSet[0] != 0;
                if (ColorUtils.f35500a.y(item.colorSet[0]) && !z5) {
                    z2 = true;
                }
                ColorItemView colorItemView2 = this.f76649c;
                if (colorItemView2 != null) {
                    if (!z5) {
                        color = color2;
                    }
                    colorItemView2.f(color, z2, z2 ? ResUtil.getColor(com.govee.ui.R.color.ui_color_block_normal_style_2_stroke) : ResUtil.getColor(i3));
                }
            }

            @Nullable
            public final ColorItemView b() {
                return this.f76649c;
            }

            public final void c(@Nullable ColorItemView colorItemView) {
                this.f76649c = colorItemView;
            }
        }

        public final class ColorStripHolder extends BaseListAdapter<Colors>.ListItemViewHolder<Colors> {

            /* renamed from: c, reason: collision with root package name */
            @Nullable
            private ImageView f76651c;

            /* renamed from: d, reason: collision with root package name */
            @Nullable
            private TextView f76652d;

            public ColorStripHolder(@Nullable View view) {
                super(view, true, false);
                this.f76651c = view != null ? (ImageView) view.findViewById(com.govee.base2home.R.id.line_view) : null;
                this.f76652d = view != null ? (TextView) view.findViewById(com.govee.base2home.R.id.effect_name) : null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.ihoment.base2app.adapter.BaseListAdapter.ListItemViewHolder
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NotNull Colors item, int i2) {
                Intrinsics.checkNotNullParameter(item, "item");
                int[] iArr = new int[item.colorSet.length];
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setStroke(ResUtil.getDimensionPixelSize(com.govee.ui.R.dimen.ui_color_block_style_14_stroke), ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_14_color));
                int length = item.colorSet.length;
                for (int i3 = 0; i3 < length; i3++) {
                    int i5 = item.colorSet[i3];
                    ColorUtils.Companion companion = ColorUtils.f35500a;
                    if (companion.H(1, 1, 1) == i5 || i5 == ResUtil.getColor(com.govee.ui.R.color.black_block) || i5 == companion.H(0, 0, 0)) {
                        iArr[i3] = ResUtil.getColor(com.govee.ui.R.color.ui_color_block_style_11);
                    } else {
                        iArr[i3] = i5;
                    }
                }
                gradientDrawable.setColors(iArr);
                float dimensionPixelSize = ResUtil.getDimensionPixelSize(com.govee.ui.R.dimen.ui_color_block_normal_style_1_radius);
                gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize});
                gradientDrawable.setGradientType(0);
                gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                ImageView imageView = this.f76651c;
                if (imageView != null) {
                    imageView.setImageDrawable(gradientDrawable);
                }
                TextView textView = this.f76652d;
                if (textView != null) {
                    textView.setText(item.effectName);
                }
            }

            @Nullable
            public final TextView b() {
                return this.f76652d;
            }

            @Nullable
            public final ImageView c() {
                return this.f76651c;
            }

            public final void d(@Nullable TextView textView) {
                this.f76652d = textView;
            }

            public final void e(@Nullable ImageView imageView) {
                this.f76651c = imageView;
            }
        }

        public final void a(@NotNull Colors selectColor) {
            Intrinsics.checkNotNullParameter(selectColor, "selectColor");
            this.f76648a = selectColor;
        }

        @Override // com.ihoment.base2app.adapter.BaseListAdapter
        @NotNull
        protected RecyclerView.ViewHolder createViewHolder(@NotNull View v2, int i2) {
            Intrinsics.checkNotNullParameter(v2, "v");
            return i2 == 0 ? new ColorHolder(this, v2) : new ColorStripHolder(v2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i2) {
            return getItem(i2).viewType;
        }

        @Override // com.ihoment.base2app.adapter.BaseListAdapter
        protected int getLayout(int i2) {
            return i2 == 0 ? R.layout.h71xx_item_color_select : com.govee.base2home.R.layout.app_item_my_color_v2;
        }
    }

    public interface OnClickListener {
        void onClickColor(@NotNull Colors colors);

        void onClickDetail();

        void onClickSave();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentMyColorLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView A(ComponentMyColorLayout componentMyColorLayout) {
        return (TextView) componentMyColorLayout.findViewById(R.id.tvSaveColor);
    }

    private final View getClickEditor() {
        return (View) this.f76640d.getValue();
    }

    private final ImageView getIvMore() {
        return (ImageView) this.f76642p.getValue();
    }

    private final ImageView getIvMyColor() {
        return (ImageView) this.f.getValue();
    }

    private final RecyclerView getRvColors() {
        return (RecyclerView) this.f76641g.getValue();
    }

    private final TextView getTvSaveColor() {
        return (TextView) this.f76643v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View k(ComponentMyColorLayout componentMyColorLayout) {
        return componentMyColorLayout.findViewById(R.id.clickEditor);
    }

    private final void l() {
        View.inflate(getContext(), R.layout.h71xx_component_mycolor_layout, this);
        ColorAdapter colorAdapter = new ColorAdapter();
        this.f76644w = colorAdapter;
        colorAdapter.setItems(this.f76645x);
        ColorAdapter colorAdapter2 = this.f76644w;
        if (colorAdapter2 != null) {
            colorAdapter2.setClickItemCallback(new BaseListAdapter.OnClickItemCallback() { // from class: com.govee.base_h71xx.base.view.b0
                @Override // com.ihoment.base2app.adapter.BaseListAdapter.OnClickItemCallback
                public final void onClickItem(int i2, Object obj, View view) {
                    ComponentMyColorLayout.m(this.f76786c, i2, (Colors) obj, view);
                }
            });
        }
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.govee.base_h71xx.base.view.ComponentMyColorLayout$init$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i2) {
                if (((Colors) this.f76653a.f76645x.get(i2)).viewType == 0) {
                    return 1;
                }
                return gridLayoutManager.getSpanCount();
            }
        });
        RecyclerView rvColors = getRvColors();
        if (rvColors != null) {
            rvColors.setLayoutManager(gridLayoutManager);
        }
        RecyclerView rvColors2 = getRvColors();
        if (rvColors2 != null) {
            rvColors2.setAdapter(this.f76644w);
        }
        ImageView ivMore = getIvMore();
        if (ivMore != null) {
            Ext4ViewKt.clickWithTrigger$default(ivMore, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentMyColorLayout.n(this.f76790c, (ImageView) obj);
                }
            }, 1, null);
        }
        View clickEditor = getClickEditor();
        if (clickEditor != null) {
            Ext4ViewKt.clickWithTrigger$default(clickEditor, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.d0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentMyColorLayout.p(this.f76794c, (View) obj);
                }
            }, 1, null);
        }
        TextView tvSaveColor = getTvSaveColor();
        if (tvSaveColor != null) {
            Ext4ViewKt.clickWithTrigger$default(tvSaveColor, 0L, new Function1() { // from class: com.govee.base_h71xx.base.view.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComponentMyColorLayout.q(this.f76797c, (TextView) obj);
                }
            }, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ComponentMyColorLayout componentMyColorLayout, int i2, Colors item, View view) {
        Intrinsics.checkNotNullParameter(item, "item");
        OnClickListener onClickListener = componentMyColorLayout.f76646y;
        if (onClickListener != null) {
            if (onClickListener != null) {
                onClickListener.onClickColor(item);
            }
            componentMyColorLayout.w(item.viewType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(final ComponentMyColorLayout componentMyColorLayout, ImageView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ColorDialog.showColorDialog(componentMyColorLayout.getContext(), ColorsM.f34423p.n(componentMyColorLayout.A), componentMyColorLayout.B, new ColorDialog.OnColorChooseListener() { // from class: com.govee.base_h71xx.base.view.a0
            @Override // com.govee.ui.dialog.ColorDialog.OnColorChooseListener
            public final void onChoose(Colors colors) {
                ComponentMyColorLayout.o(this.f76782a, colors);
            }
        });
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(ComponentMyColorLayout componentMyColorLayout, Colors color) {
        Intrinsics.checkNotNullParameter(color, "color");
        OnClickListener onClickListener = componentMyColorLayout.f76646y;
        if (onClickListener != null) {
            if (onClickListener != null) {
                onClickListener.onClickColor(color);
            }
            componentMyColorLayout.w(color.viewType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(ComponentMyColorLayout componentMyColorLayout, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        OnClickListener onClickListener = componentMyColorLayout.f76646y;
        if (onClickListener != null && onClickListener != null) {
            onClickListener.onClickDetail();
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(ComponentMyColorLayout componentMyColorLayout, TextView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        OnClickListener onClickListener = componentMyColorLayout.f76646y;
        if (onClickListener != null && onClickListener != null) {
            onClickListener.onClickSave();
        }
        return Unit.f141676a;
    }

    private final void r(AttributeSet attributeSet, int i2) {
    }

    private final List<Colors> s(List<? extends Colors> list, int i2) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Colors colors = (Colors) it2.next();
            if ((colors != null ? colors.colorSet : null) != null) {
                int[] colorSet = colors.colorSet;
                Intrinsics.checkNotNullExpressionValue(colorSet, "colorSet");
                if (colorSet.length != 0) {
                    if (colors.viewType == 1 && colors.colorSet.length != i2) {
                        it2.remove();
                    }
                }
            }
            it2.remove();
        }
        return arrayList;
    }

    private final List<Colors> t(List<? extends Colors> list, int[] iArr) {
        if (list == null || iArr == null || iArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            arrayList.add(Integer.valueOf(i2));
        }
        ArrayList arrayList2 = new ArrayList(list);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Colors colors = (Colors) it2.next();
            if ((colors != null ? colors.colorSet : null) != null) {
                int[] colorSet = colors.colorSet;
                Intrinsics.checkNotNullExpressionValue(colorSet, "colorSet");
                if (colorSet.length != 0) {
                    if (colors.viewType == 1 && !arrayList.contains(Integer.valueOf(colors.colorSet.length))) {
                        it2.remove();
                    }
                }
            }
            it2.remove();
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView u(ComponentMyColorLayout componentMyColorLayout) {
        return (ImageView) componentMyColorLayout.findViewById(R.id.iv_more);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView v(ComponentMyColorLayout componentMyColorLayout) {
        return (ImageView) componentMyColorLayout.findViewById(R.id.iv_my_color);
    }

    private final void w(int i2) {
        AnalyticsRecorder.getInstance().f("use_count", ParamKey.U0, i2 == 1 ? ParamFixedValue.i3 : ParamFixedValue.j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView x(ComponentMyColorLayout componentMyColorLayout) {
        return (RecyclerView) componentMyColorLayout.findViewById(R.id.rv_colors);
    }

    public final void setColorShow(boolean z2) {
        setVisibility(z2 ? 0 : 8);
    }

    public final void setOnClickListener(@Nullable OnClickListener onClickListener) {
        this.f76646y = onClickListener;
    }

    public final void setSelectColor(int i2) {
        Colors colorsCreateColors4Piece = Colors.createColors4Piece(i2);
        this.B = colorsCreateColors4Piece;
        ColorAdapter colorAdapter = this.f76644w;
        if (colorAdapter != null) {
            colorAdapter.a(colorsCreateColors4Piece);
        }
        ColorAdapter colorAdapter2 = this.f76644w;
        if (colorAdapter2 != null) {
            colorAdapter2.notifyDataSetChanged();
        }
    }

    public final void y(@NotNull List<? extends Colors> wait2SortColors, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(wait2SortColors, "wait2SortColors");
        if (LogInfra.openLog()) {
            LogInfra.Log.d(this.f76639c, "colors.size = " + this.f76645x.size() + " bulbSize =" + i2 + "  wait2SortColors:" + wait2SortColors.size());
        }
        List<Colors> listS = s(wait2SortColors, i2);
        this.f76645x.clear();
        ArrayList arrayList = new ArrayList();
        if (listS != null) {
            int iCoerceAtMost = RangesKt.coerceAtMost(listS.size(), this.f76647z);
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 >= iCoerceAtMost) {
                    break;
                }
                if (i6 != this.f76647z) {
                    if (listS.get(i5).viewType == 0) {
                        i6++;
                        arrayList.add(listS.get(i5));
                    }
                    if (listS.get(i5).viewType == 1 && (i3 = i6 + 5) <= this.f76647z) {
                        arrayList.add(listS.get(i5));
                        i6 = i3;
                    }
                }
                i5++;
            }
            this.f76645x.addAll(ColorsM.f34423p.n(arrayList));
            boolean z2 = listS.size() > this.f76645x.size();
            ImageView ivMore = getIvMore();
            if (ivMore != null) {
                ivMore.setVisibility(z2 ? 0 : 8);
            }
            this.A.clear();
            this.A.addAll(listS);
        }
        ColorAdapter colorAdapter = this.f76644w;
        if (colorAdapter != null) {
            colorAdapter.notifyDataSetChanged();
        }
    }

    public final void z(@Nullable List<? extends Colors> list, @Nullable int[] iArr) {
        int i2;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f76639c, "setColorsWithMultiSupport() supportColorSize = " + Arrays.toString(iArr));
        }
        List<Colors> listT = t(list, iArr);
        this.f76645x.clear();
        ArrayList arrayList = new ArrayList();
        if (listT != null) {
            int iCoerceAtMost = RangesKt.coerceAtMost(listT.size(), this.f76647z);
            int i3 = 0;
            int i5 = 0;
            while (true) {
                if (i3 >= iCoerceAtMost) {
                    break;
                }
                if (i5 != this.f76647z) {
                    if (listT.get(i3).viewType == 0) {
                        i5++;
                        arrayList.add(listT.get(i3));
                    }
                    if (listT.get(i3).viewType == 1 && (i2 = i5 + 5) <= this.f76647z) {
                        arrayList.add(listT.get(i3));
                        i5 = i2;
                    }
                }
                i3++;
            }
            this.f76645x.addAll(ColorsM.f34423p.n(arrayList));
            boolean z2 = listT.size() > this.f76645x.size();
            ImageView ivMore = getIvMore();
            if (ivMore != null) {
                ivMore.setVisibility(z2 ? 0 : 8);
            }
            this.A.clear();
            this.A.addAll(listT);
        }
        ColorAdapter colorAdapter = this.f76644w;
        if (colorAdapter != null) {
            colorAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentMyColorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ComponentMyColorLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ComponentMyColorLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76639c = "ComponentMyColorLayout";
        this.f76640d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentMyColorLayout.k(this.f76802c);
            }
        });
        this.f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentMyColorLayout.v(this.f76805c);
            }
        });
        this.f76641g = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentMyColorLayout.x(this.f76809c);
            }
        });
        this.f76642p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentMyColorLayout.u(this.f76813c);
            }
        });
        this.f76643v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentMyColorLayout.A(this.f76816c);
            }
        });
        this.f76645x = new ArrayList<>();
        this.f76647z = 20;
        this.A = new ArrayList<>();
        this.B = new Colors();
        r(attributeSet, i2);
        l();
    }

    public final void setSelectColor(@NotNull Colors color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.B = color;
        ColorAdapter colorAdapter = this.f76644w;
        if (colorAdapter != null) {
            colorAdapter.a(color);
        }
        ColorAdapter colorAdapter2 = this.f76644w;
        if (colorAdapter2 != null) {
            colorAdapter2.notifyDataSetChanged();
        }
    }
}