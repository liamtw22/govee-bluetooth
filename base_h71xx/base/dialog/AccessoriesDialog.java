package com.govee.base_h71xx.base.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ac.club.Goods;
import com.govee.base2light.ac.club.Site;
import com.govee.base2light.ac.club.SiteListDialog;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.AccessoriesDialog;
import com.govee.base_h71xx.sku_base.adjust.component.bean.NotDisturbInfo;
import com.govee.base_h71xx.sku_base.shop.Accessory;
import com.govee.base_h71xx.sku_base.shop.Shopping;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.ihoment.base2app.util.AppUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class AccessoriesDialog extends AlertDialog {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final Companion f76287p = new Companion(null);

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public static final String f76288v = "AccessoriesDialog";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private List<Accessory> f76289c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private Function1<? super NotDisturbInfo, Unit> f76290d;
    private RecyclerView f;

    /* renamed from: g, reason: collision with root package name */
    private AccessoryAdapter f76291g;

    public static final class AccessoryAdapter extends BaseQuickAdapter<Accessory, BaseViewHolder> {
        public AccessoryAdapter() {
            super(R.layout.h71xx_item_accessories, null, 2, 0 == true ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(AccessoryAdapter accessoryAdapter, Accessory accessory) {
            Goods goodsD = accessoryAdapter.d(accessory);
            SiteListDialog.showDialog(accessoryAdapter.getContext(), -1, goodsD, AccessoriesDialog.f76288v);
            RecordUtilsKt.recordUseCount(ParamKey.u3, "times");
            RecordUtilsKt.recordUseCount(ParamKey.u3, String.valueOf(goodsD.goodsId));
            return Unit.f141676a;
        }

        private final Goods d(Accessory accessory) {
            Goods goods = new Goods();
            goods.goodsId = accessory.getGoodsId();
            goods.iconUrl = accessory.getIconUrl();
            goods.goodsContent = accessory.getGoodsContent();
            ArrayList arrayList = new ArrayList();
            Iterator<Shopping> it2 = accessory.getSites().iterator();
            while (it2.hasNext()) {
                arrayList.add(e(it2.next()));
            }
            goods.sites = arrayList;
            return goods;
        }

        private final Site e(Shopping shopping) {
            Site site = new Site();
            site.market = shopping.getSite();
            site.country = shopping.getCountry();
            site.iconUrl = shopping.getIconUrl();
            site.listingUrl = shopping.getListingUrl();
            return site;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void convert(@NotNull BaseViewHolder holder, @NotNull final Accessory item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            holder.setText(R.id.tv_title, item.getGoodsContent());
            Ext4ViewKt.clickDelay$default(holder.getView(R.id.iv_shopping), 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessoriesDialog.AccessoryAdapter.c(this.f76425c, item);
                }
            }, 1, null);
            Ext4ViewKt.loadImage$default((ImageView) holder.getView(R.id.iv_icon), getContext(), item.getIconUrl(), 0, 4, (Object) null);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessoriesDialog(@NotNull List<Accessory> accessories, @NotNull Context context) {
        super(context, com.ihoment.base2app.R.style.BottomSheetDialogStyle);
        Intrinsics.checkNotNullParameter(accessories, "accessories");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f76289c = accessories;
    }

    private final void c(View view) {
        if (view != null) {
            View viewFindViewById = view.findViewById(R.id.dialog_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Ext4ViewKt.clickDelay$default(viewFindViewById, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessoriesDialog.d(this.f76422c);
                }
            }, 1, null);
            this.f = (RecyclerView) view.findViewById(R.id.rv_content);
            this.f76291g = new AccessoryAdapter();
            RecyclerView recyclerView = this.f;
            AccessoryAdapter accessoryAdapter = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContent");
                recyclerView = null;
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            RecyclerView recyclerView2 = this.f;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContent");
                recyclerView2 = null;
            }
            AccessoryAdapter accessoryAdapter2 = this.f76291g;
            if (accessoryAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                accessoryAdapter = accessoryAdapter2;
            }
            recyclerView2.setAdapter(accessoryAdapter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(AccessoriesDialog accessoriesDialog) {
        accessoriesDialog.dismiss();
        return Unit.f141676a;
    }

    @NotNull
    public final List<Accessory> b() {
        return this.f76289c;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        SiteListDialog.hideDialog(f76288v);
    }

    public final void e(@NotNull List<Accessory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f76289c = list;
    }

    public final void f(@NotNull Function1<? super NotDisturbInfo, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f76290d = listener;
    }

    @Override // android.app.Dialog
    public void hide() {
        super.hide();
        SiteListDialog.hideDialog(f76288v);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    @SuppressLint({"InflateParams"})
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.h71xx_dialog_accessories, (ViewGroup) null);
        setContentView(viewInflate);
        c(viewInflate);
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = AppUtil.getScreenWidth();
            attributes.height = UtlisKt.toScreenW(328);
            attributes.gravity = 80;
            attributes.dimAmount = 0.3f;
            window.setBackgroundDrawableResource(android.R.color.transparent);
            setCanceledOnTouchOutside(true);
            AccessoryAdapter accessoryAdapter = this.f76291g;
            if (accessoryAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                accessoryAdapter = null;
            }
            accessoryAdapter.setList(this.f76289c);
        }
    }
}