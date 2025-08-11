package com.govee.base_h71xx.base.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.govee.base_h71xx.base.fragment.BaseFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class ViewpagerFragAdapter extends FragmentStateAdapter {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private List<BaseFragment> f76143a;

    public /* synthetic */ ViewpagerFragAdapter(FragmentActivity fragmentActivity, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i2 & 2) != 0 ? new ArrayList() : list);
    }

    @NotNull
    public final List<BaseFragment> a() {
        return this.f76143a;
    }

    public final void b(@NotNull List<BaseFragment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f76143a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int i2) {
        return this.f76143a.get(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f76143a.size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewpagerFragAdapter(@NotNull FragmentActivity fragmentActivity, @NotNull List<BaseFragment> list) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(list, "list");
        this.f76143a = list;
    }
}