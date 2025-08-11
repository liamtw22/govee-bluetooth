package com.govee.base_h71xx.recommend;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.DraggableModule;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemAutoScenesBinding;
import com.govee.base_h71xx.databinding.H71xxPopupAlertBinding;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.data.SkuCons;
import com.ihoment.base2app.util.ResUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AutoSceneListAdapter extends BaseQuickAdapter<AutoSceneRecommend.Scence, BaseDataBindingHolder<H71xxItemAutoScenesBinding>> implements DraggableModule {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final FragmentActivity f77762a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f77763b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final SceneRecommendViewModel f77764c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private PopupWindow f77765d;

    /* renamed from: e, reason: collision with root package name */
    @Nullable
    private H71xxPopupAlertBinding f77766e;

    public /* synthetic */ AutoSceneListAdapter(FragmentActivity fragmentActivity, boolean z2, SceneRecommendViewModel sceneRecommendViewModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, (i2 & 2) != 0 ? true : z2, sceneRecommendViewModel);
    }

    public static void b(AutoSceneListAdapter autoSceneListAdapter, View view) {
        ImageView imageView;
        H71xxPopupAlertBinding h71xxPopupAlertBinding = autoSceneListAdapter.f77766e;
        if (h71xxPopupAlertBinding == null || (imageView = h71xxPopupAlertBinding.f77349d) == null) {
            return;
        }
        imageView.setX(view.getX() + Ext4NumberKt.getDp(7.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(final AutoSceneListAdapter autoSceneListAdapter, BaseQuickAdapter baseQuickAdapter, final View view, int i2) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "view");
        AutoSceneRecommend.Scence scence = autoSceneListAdapter.getData().get(i2);
        int id = view.getId();
        if (id == R.id.ivRemindScene) {
            PopupWindow popupWindowD = autoSceneListAdapter.d(scence.getName(), scence.getDesc(), view.getX());
            autoSceneListAdapter.f77765d = popupWindowD;
            if (popupWindowD != null) {
                popupWindowD.showAsDropDown(view, -((int) view.getX()), 0);
            }
            H71xxPopupAlertBinding h71xxPopupAlertBinding = autoSceneListAdapter.f77766e;
            if (h71xxPopupAlertBinding != null && (imageView = h71xxPopupAlertBinding.f77349d) != null) {
                imageView.post(new Runnable() { // from class: com.govee.base_h71xx.recommend.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AutoSceneListAdapter.b(this.f77784c, view);
                    }
                });
            }
        } else if (id == R.id.tvApply) {
            autoSceneListAdapter.f77764c.C(scence);
        }
        return Unit.f141676a;
    }

    private final PopupWindow d(String str, String str2, float f) {
        if (this.f77765d != null) {
            H71xxPopupAlertBinding h71xxPopupAlertBinding = this.f77766e;
            if (h71xxPopupAlertBinding != null) {
                h71xxPopupAlertBinding.f77350g.setText(str);
                h71xxPopupAlertBinding.f.setText(str2);
                h71xxPopupAlertBinding.f77349d.setX(f + Ext4NumberKt.getDp(7.0f));
            }
            PopupWindow popupWindow = this.f77765d;
            Intrinsics.checkNotNull(popupWindow);
            return popupWindow;
        }
        H71xxPopupAlertBinding h71xxPopupAlertBinding2 = (H71xxPopupAlertBinding) DataBindingUtil.inflate(LayoutInflater.from(this.f77762a), R.layout.h71xx_popup_alert, null, false);
        this.f77766e = h71xxPopupAlertBinding2;
        if (h71xxPopupAlertBinding2 != null) {
            h71xxPopupAlertBinding2.f77350g.setText(str);
            h71xxPopupAlertBinding2.f.setText(str2);
            h71xxPopupAlertBinding2.f77349d.setX(f + Ext4NumberKt.getDp(7.0f));
        }
        H71xxPopupAlertBinding h71xxPopupAlertBinding3 = this.f77766e;
        Intrinsics.checkNotNull(h71xxPopupAlertBinding3);
        PopupWindow popupWindow2 = new PopupWindow(h71xxPopupAlertBinding3.getRoot(), -2, -2);
        popupWindow2.setFocusable(true);
        popupWindow2.setOutsideTouchable(true);
        return popupWindow2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseDataBindingHolder<H71xxItemAutoScenesBinding> holder, @NotNull AutoSceneRecommend.Scence item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        H71xxItemAutoScenesBinding h71xxItemAutoScenesBinding = (H71xxItemAutoScenesBinding) holder.getDataBinding();
        if (h71xxItemAutoScenesBinding != null) {
            h71xxItemAutoScenesBinding.f77165g.setText(item.getName());
            View viewLineBottom = h71xxItemAutoScenesBinding.f77167v;
            Intrinsics.checkNotNullExpressionValue(viewLineBottom, "viewLineBottom");
            Ext4ViewKt.visibleByBoolean(viewLineBottom, !item.getEndItem());
            String sku = item.getSku();
            int iHashCode = sku.hashCode();
            if (iHashCode != 68180738) {
                if (iHashCode == 68180768) {
                    if (sku.equals(SkuCons.f86319i)) {
                        h71xxItemAutoScenesBinding.f77166p.setText(String.valueOf(item.getVal().getHumidity()));
                        h71xxItemAutoScenesBinding.f77163c.setBackground(ResUtil.getDrawable(com.govee.ui.R.mipmap.h7151_icon_changjing_shidu));
                        return;
                    }
                    return;
                }
                switch (iHashCode) {
                    case 68180798:
                        if (sku.equals(SkuCons.f86316g)) {
                            h71xxItemAutoScenesBinding.f77166p.setText(String.valueOf(item.getVal().getHumidity()));
                            h71xxItemAutoScenesBinding.f77163c.setBackground(ResUtil.getDrawable(com.govee.ui.R.mipmap.h7151_icon_changjing_shidu));
                            return;
                        }
                        return;
                    case 68180799:
                        if (!sku.equals(SkuCons.f86318h)) {
                            return;
                        }
                        break;
                    case 68180800:
                        if (!sku.equals(SkuCons.f86315f0)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                h71xxItemAutoScenesBinding.f77166p.setText(String.valueOf(item.getVal().getHumidity()));
                h71xxItemAutoScenesBinding.f77163c.setBackground(ResUtil.getDrawable(com.govee.ui.R.mipmap.h7151_icon_changjing_shidu));
                return;
            }
            if (sku.equals(SkuCons.f86313e)) {
                if (this.f77763b) {
                    h71xxItemAutoScenesBinding.f77166p.setText(item.getVal().getMinTempFaq() + "℉~" + item.getVal().getMaxTempFaq() + "℉");
                } else {
                    h71xxItemAutoScenesBinding.f77166p.setText(item.getVal().getMinTemp() + "℃~" + item.getVal().getMaxTemp() + "℃");
                }
                h71xxItemAutoScenesBinding.f77163c.setBackground(ResUtil.getDrawable(com.govee.ui.R.mipmap.h7133_icon_changjing_wendu));
            }
        }
    }

    @NotNull
    public final FragmentActivity f() {
        return this.f77762a;
    }

    @NotNull
    public final SceneRecommendViewModel g() {
        return this.f77764c;
    }

    public final boolean h() {
        return this.f77763b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoSceneListAdapter(@NotNull FragmentActivity ac, boolean z2, @NotNull SceneRecommendViewModel viewModel) {
        super(R.layout.h71xx_item_auto_scenes, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f77762a = ac;
        this.f77763b = z2;
        this.f77764c = viewModel;
        getDraggableModule().setDragOnLongPressEnabled(true);
        getDraggableModule().setDragEnabled(true);
        Ext4ViewKt.onItemChildClickTrigger$default(this, 0L, new Function3() { // from class: com.govee.base_h71xx.recommend.a
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AutoSceneListAdapter.c(this.f77782c, (BaseQuickAdapter) obj, (View) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
        addChildClickViewIds(R.id.tvApply);
        addChildClickViewIds(R.id.ivRemindScene);
    }
}