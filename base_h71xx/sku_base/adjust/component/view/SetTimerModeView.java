package com.govee.base_h71xx.sku_base.adjust.component.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxLayoutSetTimerModeBinding;
import com.govee.base_h71xx.sku_base.adjust.component.ac.TimerSetV2Ac;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SetTimerModeView extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    public H71xxLayoutSetTimerModeBinding f78322c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private TimerSetV2Ac.ModeAdapter f78323d;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SetTimerModeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void b() {
        RecyclerView recyclerView = getMDatabind().f;
        final Context context = getContext();
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(context) { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.SetTimerModeView$initAdapter$1
            @Override // com.google.android.flexbox.FlexboxLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(0);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        final TimerSetV2Ac.ModeAdapter modeAdapter = new TimerSetV2Ac.ModeAdapter();
        modeAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.view.z
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                SetTimerModeView.c(modeAdapter, this, baseQuickAdapter, view, i2);
            }
        });
        getMDatabind().f.setAdapter(modeAdapter);
        this.f78323d = modeAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(TimerSetV2Ac.ModeAdapter modeAdapter, SetTimerModeView setTimerModeView, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Integer num = (Integer) CollectionsKt.getOrNull(modeAdapter.getData(), i2);
        int iIntValue = num != null ? num.intValue() : 0;
        modeAdapter.d(i2);
        modeAdapter.notifyDataSetChanged();
        Function2<? super Integer, ? super Integer, Unit> function2 = setTimerModeView.f;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(iIntValue), Integer.valueOf(i2));
        }
    }

    private final void d() {
        setMDatabind((H71xxLayoutSetTimerModeBinding) DataBindingUtil.inflate(LayoutInflater.from(getContext()), R.layout.h71xx_layout_set_timer_mode, this, true));
        b();
    }

    public final void e(@NotNull List<Integer> list, int i2, @NotNull Function2<? super Integer, ? super Integer, Unit> itemClickCallback) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(itemClickCallback, "itemClickCallback");
        this.f = itemClickCallback;
        TimerSetV2Ac.ModeAdapter modeAdapter = this.f78323d;
        if (modeAdapter != null) {
            modeAdapter.d(i2);
        }
        TimerSetV2Ac.ModeAdapter modeAdapter2 = this.f78323d;
        if (modeAdapter2 != null) {
            modeAdapter2.setList(list);
        }
    }

    @NotNull
    public final H71xxLayoutSetTimerModeBinding getMDatabind() {
        H71xxLayoutSetTimerModeBinding h71xxLayoutSetTimerModeBinding = this.f78322c;
        if (h71xxLayoutSetTimerModeBinding != null) {
            return h71xxLayoutSetTimerModeBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDatabind");
        return null;
    }

    public final int getModeSelectPosition() {
        TimerSetV2Ac.ModeAdapter modeAdapter = this.f78323d;
        if (modeAdapter != null) {
            return modeAdapter.b();
        }
        return -1;
    }

    public final void setMDatabind(@NotNull H71xxLayoutSetTimerModeBinding h71xxLayoutSetTimerModeBinding) {
        Intrinsics.checkNotNullParameter(h71xxLayoutSetTimerModeBinding, "<set-?>");
        this.f78322c = h71xxLayoutSetTimerModeBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SetTimerModeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SetTimerModeView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SetTimerModeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInEditMode()) {
            View.inflate(context, R.layout.h71xx_layout_set_timer_mode, this);
        } else {
            d();
        }
    }
}