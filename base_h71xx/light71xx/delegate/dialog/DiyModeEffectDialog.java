package com.govee.base_h71xx.light71xx.delegate.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2home.custom.ShapeImageView;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.R;
import com.govee.base_h71xx.databinding.H71xxDialogLightDiyEffectBinding;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI;
import com.govee.cubeview.ShapeExtKt;
import com.ihoment.base2app.dialog.BaseDialog;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.jessyan.autosize.AutoSizeCompat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDiyModeEffectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiyModeEffectDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/DiyModeEffectDialog\n+ 2 ShapeExt.kt\ncom/govee/cubeview/ShapeExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,192:1\n24#2,2:193\n37#2:195\n1761#3,3:196\n63#4,4:199\n63#4,4:203\n*S KotlinDebug\n*F\n+ 1 DiyModeEffectDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/DiyModeEffectDialog\n*L\n91#1:193,2\n91#1:195\n104#1:196,3\n106#1:199,4\n109#1:203,4\n*E\n"})
/* loaded from: classes9.dex */
public final class DiyModeEffectDialog extends BaseDialog {

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f77476c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final List<LightDiyModeUI> f77477d;
    private int f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Function1<LightDiyModeUI, Unit> f77478g;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f77479p;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f77480v;

    /* renamed from: w, reason: collision with root package name */
    private H71xxDialogLightDiyEffectBinding f77481w;

    public static final class DiyModeAdapter extends BaseQuickAdapter<LightDiyModeUI, BaseViewHolder> {

        /* renamed from: a, reason: collision with root package name */
        private int f77484a;

        /* renamed from: b, reason: collision with root package name */
        private int f77485b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private List<Integer> f77486c;

        public DiyModeAdapter(int i2) {
            super(i2, null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void convert(@NotNull BaseViewHolder holder, @NotNull LightDiyModeUI item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            ShapeImageView shapeImageView = (ShapeImageView) holder.getView(R.id.ivGif);
            TextView textView = (TextView) holder.getView(R.id.tvEffectName);
            TextView textView2 = (TextView) holder.getView(R.id.viewBg1);
            Ext4ViewKt.autoSize(textView);
            Ext4ViewKt.autoSize(shapeImageView);
            Ext4ViewKt.autoSize(textView2);
            boolean z2 = this.f77484a == item.e();
            if (z2) {
                this.f77485b = holder.getLayoutPosition();
            }
            textView.setSelected(z2);
            Glide.with(getContext()).p(item.f()).u1(shapeImageView);
            List<Integer> list = this.f77486c;
            if (list != null) {
                boolean zContains = list.contains(Integer.valueOf(item.e()));
                textView2.setAlpha(!zContains ? 1.0f : 0.5f);
                shapeImageView.setAlpha(zContains ? 0.5f : 1.0f);
            }
            Ext4ViewKt.setVisibility(textView2, z2);
            textView.setText(item.g());
        }

        public final int b() {
            return this.f77485b;
        }

        @Nullable
        public final List<Integer> c() {
            return this.f77486c;
        }

        public final int d() {
            return this.f77484a;
        }

        public final void e(int i2) {
            this.f77485b = i2;
        }

        public final void f(@Nullable List<Integer> list) {
            this.f77486c = list;
        }

        public final void g(int i2) {
            this.f77484a = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiyModeEffectDialog(@NotNull Context context, @Nullable String str, @NotNull List<LightDiyModeUI> effectList, int i2, @NotNull Function1<? super LightDiyModeUI, Unit> applyEffect) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(applyEffect, "applyEffect");
        this.f77476c = str;
        this.f77477d = effectList;
        this.f = i2;
        this.f77478g = applyEffect;
        this.f77479p = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DiyModeEffectDialog.x0();
            }
        });
        this.f77480v = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DiyModeEffectDialog.Y();
            }
        });
        AutoSizeCompat.autoConvertDensityBaseOnWidth(context.getResources(), 375.0f);
        t0();
        u0();
    }

    private final void A0(RecyclerView recyclerView) {
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.DiyModeEffectDialog$setItemDecoration$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.top = Ext4NumberKt.getDp4Int(20);
            }
        });
    }

    private final void C0(int i2) {
        int iB = f0().b();
        f0().g(this.f);
        f0().notifyItemChanged(iB);
        f0().notifyItemChanged(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Y() {
        return new ArrayList();
    }

    private final List<Integer> d0() {
        return (List) this.f77480v.getValue();
    }

    private final DiyModeAdapter f0() {
        return (DiyModeAdapter) this.f77479p.getValue();
    }

    private final void t0() {
        fullScreen();
        changeDialogOutside(true);
    }

    private final void u0() {
        H71xxDialogLightDiyEffectBinding h71xxDialogLightDiyEffectBinding = this.f77481w;
        if (h71xxDialogLightDiyEffectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            h71xxDialogLightDiyEffectBinding = null;
        }
        ImageView ivClose = h71xxDialogLightDiyEffectBinding.f;
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        final long j2 = 500;
        ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.DiyModeEffectDialog$initRecycleView$lambda$7$$inlined$clickNoRepeat$default$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ShapeExtKt.getLastClickTime() == 0 || jCurrentTimeMillis - ShapeExtKt.getLastClickTime() >= j2) {
                        ShapeExtKt.setLastClickTime(jCurrentTimeMillis);
                        Intrinsics.checkNotNull(view);
                        this.hide();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });
        RecyclerView diyModeRecyclerView = h71xxDialogLightDiyEffectBinding.f77055d;
        Intrinsics.checkNotNullExpressionValue(diyModeRecyclerView, "diyModeRecyclerView");
        Ext4ViewKt.autoSize(diyModeRecyclerView);
        h71xxDialogLightDiyEffectBinding.f77055d.setAdapter(f0());
        RecyclerView diyModeRecyclerView2 = h71xxDialogLightDiyEffectBinding.f77055d;
        Intrinsics.checkNotNullExpressionValue(diyModeRecyclerView2, "diyModeRecyclerView");
        A0(diyModeRecyclerView2);
        h71xxDialogLightDiyEffectBinding.f77055d.setLayoutManager(new GridLayoutManager(this.context, 3));
        h71xxDialogLightDiyEffectBinding.f77055d.setClipToPadding(false);
        h71xxDialogLightDiyEffectBinding.f77055d.setPadding(0, 0, 0, Ext4NumberKt.getDp4Int(50));
        f0().setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.light71xx.delegate.dialog.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                DiyModeEffectDialog.w0(this.f77497c, baseQuickAdapter, view, i2);
            }
        });
        f0().setList(this.f77477d);
        C0(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w0(DiyModeEffectDialog diyModeEffectDialog, BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        LightDiyModeUI lightDiyModeUI = diyModeEffectDialog.f77477d.get(i2);
        List<Integer> listD0 = diyModeEffectDialog.d0();
        if (!(listD0 instanceof Collection) || !listD0.isEmpty()) {
            Iterator<T> it2 = listD0.iterator();
            while (it2.hasNext()) {
                if (((Number) it2.next()).intValue() == lightDiyModeUI.e()) {
                    String string = ResUtil.getString(com.govee.ui.R.string.b2light_diy_not_effect_select_hint);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ExtKt.toast(string);
                    SafeLog.Companion companion = SafeLog.Companion;
                    String TAG = diyModeEffectDialog.TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.i(TAG, "initRecycleView() 此效果被无法点击了");
                        return;
                    }
                    return;
                }
            }
        }
        SafeLog.Companion companion2 = SafeLog.Companion;
        String TAG2 = diyModeEffectDialog.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.i(TAG2, "initRecycleView() diyEffectGif = " + lightDiyModeUI);
        }
        diyModeEffectDialog.f = lightDiyModeUI.e();
        diyModeEffectDialog.C0(i2);
        diyModeEffectDialog.f77478g.invoke(lightDiyModeUI);
        AnalyticsRecorder.getInstance().g(diyModeEffectDialog.f77476c, ParamFixedValue.Ul + lightDiyModeUI.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiyModeAdapter x0() {
        return new DiyModeAdapter(R.layout.b2light_item_diy_new_effect_mode);
    }

    public final void B0(boolean z2) {
        H71xxDialogLightDiyEffectBinding h71xxDialogLightDiyEffectBinding = this.f77481w;
        if (h71xxDialogLightDiyEffectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            h71xxDialogLightDiyEffectBinding = null;
        }
        TextView tvTitleHint = h71xxDialogLightDiyEffectBinding.f77057p;
        Intrinsics.checkNotNullExpressionValue(tvTitleHint, "tvTitleHint");
        Ext4ViewKt.visibleByBoolean(tvTitleHint, z2);
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected void dialogOnShow() {
        super.dialogOnShow();
        AnalyticsRecorder analyticsRecorder = AnalyticsRecorder.getInstance();
        String str = this.f77476c;
        if (str == null) {
            str = "";
        }
        analyticsRecorder.g(str, ParamFixedValue.Tl);
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getDialogStyle() {
        return com.ihoment.base2app.R.style.DialogInputMethodsBottom;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getHeight() {
        return -1;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getLayout() {
        return com.govee.base_h71xx.R.layout.h71xx_dialog_light_diy_effect;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getWidth() {
        return AppUtil.getScreenWidth();
    }

    @Nullable
    public final String m0() {
        return this.f77476c;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    @NotNull
    protected ViewDataBinding useDataBinding() {
        H71xxDialogLightDiyEffectBinding h71xxDialogLightDiyEffectBinding = (H71xxDialogLightDiyEffectBinding) DataBindingUtil.inflate(LayoutInflater.from(this.context), getLayout(), null, false);
        this.f77481w = h71xxDialogLightDiyEffectBinding;
        if (h71xxDialogLightDiyEffectBinding != null) {
            return h71xxDialogLightDiyEffectBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBinding");
        return null;
    }

    public final void y0(int i2) {
        H71xxDialogLightDiyEffectBinding h71xxDialogLightDiyEffectBinding = this.f77481w;
        if (h71xxDialogLightDiyEffectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBinding");
            h71xxDialogLightDiyEffectBinding = null;
        }
        h71xxDialogLightDiyEffectBinding.f.setImageDrawable(ResUtil.getDrawable(i2));
    }

    public final void z0(@NotNull List<Integer> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        d0().clear();
        d0().addAll(items);
        f0().f(d0());
    }
}