package com.govee.base_h71xx.base.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.base.view.FoldNotifyAdapter;
import com.govee.base_h71xx.databinding.H71xxLayoutFoldNotifyBinding;
import com.govee.ui.R;
import com.ihoment.base2app.util.ResUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nFoldNotifyView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FoldNotifyView.kt\ncom/govee/base_h71xx/base/view/FoldNotifyView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,87:1\n1#2:88\n43#3:89\n*S KotlinDebug\n*F\n+ 1 FoldNotifyView.kt\ncom/govee/base_h71xx/base/view/FoldNotifyView\n*L\n81#1:89\n*E\n"})
/* loaded from: classes9.dex */
public final class FoldNotifyView extends LinearLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private H71xxLayoutFoldNotifyBinding f76692c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final Lazy f76693d;

    @Nullable
    private Function2<? super Integer, ? super FoldNotifyAdapter.FoldNotifyBean, Unit> f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f76694g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldNotifyView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static Unit a(FoldNotifyView foldNotifyView) {
        foldNotifyView.f76694g = !foldNotifyView.f76694g;
        foldNotifyView.i();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FoldNotifyAdapter d() {
        return new FoldNotifyAdapter();
    }

    private final void e() {
        RecyclerView recyclerView = this.f76692c.f77256d;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        getFoldNotifyAdapter().setOnItemChildClickListener(new OnItemChildClickListener() { // from class: com.govee.base_h71xx.base.view.c1
            @Override // com.chad.library.adapter.base.listener.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                FoldNotifyView.f(this.f76791a, baseQuickAdapter, view, i2);
            }
        });
        recyclerView.setAdapter(getFoldNotifyAdapter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(FoldNotifyView foldNotifyView, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Function2<? super Integer, ? super FoldNotifyAdapter.FoldNotifyBean, Unit> function2;
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        FoldNotifyAdapter.FoldNotifyBean foldNotifyBean = (FoldNotifyAdapter.FoldNotifyBean) CollectionsKt.getOrNull(foldNotifyView.getFoldNotifyAdapter().getData(), i2);
        if (foldNotifyBean == null || (function2 = foldNotifyView.f) == null) {
            return;
        }
        function2.invoke(Integer.valueOf(i2), foldNotifyBean);
    }

    private final FoldNotifyAdapter getFoldNotifyAdapter() {
        return (FoldNotifyAdapter) this.f76693d.getValue();
    }

    private final void i() {
        H71xxLayoutFoldNotifyBinding h71xxLayoutFoldNotifyBinding = this.f76692c;
        h71xxLayoutFoldNotifyBinding.f77255c.setImageDrawable(ResUtil.getDrawable(this.f76694g ? R.mipmap.new_update_list_arrow_on : R.mipmap.new_update_list_arrow_under));
        RecyclerView recycleView = h71xxLayoutFoldNotifyBinding.f77256d;
        Intrinsics.checkNotNullExpressionValue(recycleView, "recycleView");
        Ext4ViewKt.visibleByBoolean(recycleView, this.f76694g);
    }

    public final void g(int i2, @NotNull FoldNotifyAdapter.FoldNotifyBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        List<FoldNotifyAdapter.FoldNotifyBean> data = getFoldNotifyAdapter().getData();
        if (getChildCount() <= i2) {
            data = null;
        }
        if (data != null) {
            data.set(i2, bean);
        }
        getFoldNotifyAdapter().notifyItemChanged(i2);
    }

    public final void h(@NotNull List<FoldNotifyAdapter.FoldNotifyBean> list, @Nullable Function2<? super Integer, ? super FoldNotifyAdapter.FoldNotifyBean, Unit> function2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f = function2;
        getFoldNotifyAdapter().setList(list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldNotifyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ FoldNotifyView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FoldNotifyView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76693d = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.view.d1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FoldNotifyView.d();
            }
        });
        H71xxLayoutFoldNotifyBinding h71xxLayoutFoldNotifyBinding = (H71xxLayoutFoldNotifyBinding) DataBindingUtil.inflate(LayoutInflater.from(context), com.govee.base_h71xx.R.layout.h71xx_layout_fold_notify, this, true);
        ImageView ivExpand = h71xxLayoutFoldNotifyBinding.f77255c;
        Intrinsics.checkNotNullExpressionValue(ivExpand, "ivExpand");
        Ext4ViewKt.clickDelay$default(ivExpand, 0L, new Function0() { // from class: com.govee.base_h71xx.base.view.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FoldNotifyView.a(this.f76798c);
            }
        }, 1, null);
        this.f76692c = h71xxLayoutFoldNotifyBinding;
        i();
        e();
    }
}