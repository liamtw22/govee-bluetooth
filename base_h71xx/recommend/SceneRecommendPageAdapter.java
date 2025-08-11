package com.govee.base_h71xx.recommend;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.ihoment.base2app.infra.LogInfra;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nSceneRecommendPageAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneRecommendPageAdapter.kt\ncom/govee/base_h71xx/recommend/SceneRecommendPageAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1869#2,2:66\n*S KotlinDebug\n*F\n+ 1 SceneRecommendPageAdapter.kt\ncom/govee/base_h71xx/recommend/SceneRecommendPageAdapter\n*L\n59#1:66,2\n*E\n"})
/* loaded from: classes9.dex */
public final class SceneRecommendPageAdapter extends FragmentStateAdapter {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private List<AutoSceneRecommend> f77777a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f77778b;

    public /* synthetic */ SceneRecommendPageAdapter(FragmentManager fragmentManager, Lifecycle lifecycle, List list, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentManager, lifecycle, list, (i2 & 8) != 0 ? true : z2);
    }

    @NotNull
    public final List<AutoSceneRecommend> a() {
        return this.f77777a;
    }

    public final boolean b() {
        return this.f77778b;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c(@NotNull List<AutoSceneRecommend> fragmentIdList) {
        Intrinsics.checkNotNullParameter(fragmentIdList, "fragmentIdList");
        this.f77777a.clear();
        this.f77777a.addAll(fragmentIdList);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public boolean containsItem(long j2) {
        Iterator<T> it2 = this.f77777a.iterator();
        while (it2.hasNext()) {
            if (((AutoSceneRecommend) it2.next()).getId() == j2) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NotNull
    public Fragment createFragment(int i2) {
        LogInfra.Log.i("AdapterGroupVP", "createFragment() position = " + i2);
        return AutoSceneListFragment.N.a(this.f77777a.get(i2), i2, this.f77778b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f77777a.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        return this.f77777a.get(i2).getId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneRecommendPageAdapter(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle, @NotNull List<AutoSceneRecommend> fragmentIdList, boolean z2) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(fragmentIdList, "fragmentIdList");
        this.f77777a = fragmentIdList;
        this.f77778b = z2;
    }
}