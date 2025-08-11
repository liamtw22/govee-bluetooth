package com.govee.base_h71xx.deviceitem;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.databinding.DeviceItemLayout4BigBinding;
import com.govee.base2home.databinding.DeviceItemLayout4SmallBinding;
import com.govee.base2home.databinding.DeviceItemLayout4SmallNewBinding;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.utils.RvUtilsKt;
import com.govee.kt.ExtKt;
import com.govee.kt.ui.adapter.AdapterAbnormal;
import com.govee.kt.ui.device.Adapter4DeviceList;
import com.govee.kt.ui.device.CardStyle;
import com.govee.kt.ui.device.CommonViewResId;
import com.govee.kt.ui.device.IDeviceHolder;
import com.govee.kt.ui.device.IDeviceItem;
import com.govee.kt.ui.device.IItem;
import com.govee.kt.ui.device.ItemType;
import com.govee.kt.ui.device.SpanSize;
import com.govee.kt.ui.device.util.DeviceItemOfflineUtils;
import com.govee.kt.ui.device.util.DeviceListEditManager;
import com.govee.ui.R;
import com.govee.utils.GlobalStateUtils;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.NetUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Holder.kt\ncom/govee/base_h71xx/deviceitem/Holder4H7170\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,302:1\n70#2,4:303\n*S KotlinDebug\n*F\n+ 1 Holder.kt\ncom/govee/base_h71xx/deviceitem/Holder4H7170\n*L\n84#1:303,4\n*E\n"})
/* loaded from: classes9.dex */
public final class Holder4H7170 implements IDeviceHolder {
    private final void c(Context context, IDeviceItem iDeviceItem, Item4 item4, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView2, ImageView imageView6) {
        Drawable drawable;
        Ext4ViewKt.visibleByBoolean(imageView, iDeviceItem.m());
        constraintLayout.setBackground(ResUtil.getDrawable((item4.s() && item4.A()) ? R.drawable.component_bg_devices_item_turn_on_no_padding : R.drawable.component_bg_devices_item_turn_off_no_padding));
        imageView2.setAlpha((item4.s() || DeviceListEditManager.f119572a.j()) ? 1.0f : ResUtil.getInt(R.integer.ui_switch_style_1_2_alpha) / 100.0f);
        textView.setText(item4.c());
        Ext4ViewKt.visibleByBoolean(imageView3, item4.p() && GlobalStateUtils.f139557a.a());
        boolean z2 = item4.C() || (!item4.C() && DeviceItemOfflineUtils.f119567a.a());
        Ext4ViewKt.visibleByBoolean(imageView4, z2);
        if (z2) {
            imageView4.setImageDrawable(ResUtil.getDrawable((item4.C() && NetUtil.networkAvailable) ? R.mipmap.new_home_icon_wifi_04 : R.mipmap.new_home_icon_wifi_un));
        }
        boolean z5 = item4.z();
        Ext4ViewKt.visibleByBoolean(imageView5, z5);
        if (z5) {
            imageView5.setImageDrawable(ResUtil.getDrawable(item4.q()));
        }
        boolean zY = item4.y();
        Ext4ViewKt.visibleByBoolean(imageView6, zY);
        if (zY) {
            imageView6.setImageDrawable(ResUtil.getDrawable(item4.r()));
        }
        ExtKt.loadSkuIcon$default(imageView2, context, item4.g(), item4.h(), 0, null, 24, null);
        boolean zF = item4.F();
        Ext4ViewKt.visibleByBoolean(textView2, item4.A() && zF);
        if (zF) {
            textView2.setText(item4.w());
            textView2.setTextColor(item4.x());
            textView2.setBackground(ResUtil.getDrawable(item4.u()));
            if (item4.E()) {
                drawable = ResUtil.getDrawable(item4.v());
                int dp4Int = Ext4NumberKt.getDp4Int(17);
                if (drawable != null) {
                    drawable.setBounds(0, 0, dp4Int, dp4Int);
                }
            } else {
                drawable = null;
            }
            textView2.setCompoundDrawables(drawable, null, null, null);
        }
    }

    private final boolean d(Context context, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout4BigBinding deviceItemLayout4BigBinding;
        IItem iItemL = iDeviceItem.l();
        Item4 item4 = iItemL instanceof Item4 ? (Item4) iItemL : null;
        boolean z2 = false;
        if (item4 == null || (deviceItemLayout4BigBinding = (DeviceItemLayout4BigBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        ConstraintLayout normalContainer = deviceItemLayout4BigBinding.B;
        Intrinsics.checkNotNullExpressionValue(normalContainer, "normalContainer");
        Ext4ViewKt.visibleByBoolean(normalContainer, !zJ);
        View root = deviceItemLayout4BigBinding.f.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (item4.f() == 1 && !zJ) {
            z2 = true;
        }
        Ext4ViewKt.visibleByBoolean(root, z2);
        ConstraintLayout container = deviceItemLayout4BigBinding.f31022c;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        ImageView ivQa = deviceItemLayout4BigBinding.f31029y;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        ImageView ivIcon = deviceItemLayout4BigBinding.f31028x;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        TextView tvName = deviceItemLayout4BigBinding.G;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ImageView ivBT = deviceItemLayout4BigBinding.f31024g;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        ImageView ivWifi = deviceItemLayout4BigBinding.A;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        ImageView ivHintIcon = deviceItemLayout4BigBinding.f31026v;
        Intrinsics.checkNotNullExpressionValue(ivHintIcon, "ivHintIcon");
        TextView tvStatus = deviceItemLayout4BigBinding.H;
        Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
        ImageView ivHintStateIcon = deviceItemLayout4BigBinding.f31027w;
        Intrinsics.checkNotNullExpressionValue(ivHintStateIcon, "ivHintStateIcon");
        c(context, iDeviceItem, item4, container, ivQa, ivIcon, tvName, ivBT, ivWifi, ivHintIcon, tvStatus, ivHintStateIcon);
        return true;
    }

    private final boolean e(Context context, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout4SmallBinding deviceItemLayout4SmallBinding;
        IItem iItemL = iDeviceItem.l();
        Item4 item4 = iItemL instanceof Item4 ? (Item4) iItemL : null;
        if (item4 == null || (deviceItemLayout4SmallBinding = (DeviceItemLayout4SmallBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        ConstraintLayout normalContainer = deviceItemLayout4SmallBinding.G;
        Intrinsics.checkNotNullExpressionValue(normalContainer, "normalContainer");
        Ext4ViewKt.visibleByBoolean(normalContainer, !zJ);
        View root = deviceItemLayout4SmallBinding.f31033g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, item4.f() == 1 && !zJ);
        ConstraintLayout container = deviceItemLayout4SmallBinding.f31031c;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        ImageView ivQa = deviceItemLayout4SmallBinding.f31039z;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        ImageView ivIcon = deviceItemLayout4SmallBinding.f31038y;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        TextView tvName = deviceItemLayout4SmallBinding.H;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ImageView ivBT = deviceItemLayout4SmallBinding.f31034p;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        ImageView ivWifi = deviceItemLayout4SmallBinding.B;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        ImageView ivHintIcon = deviceItemLayout4SmallBinding.f31036w;
        Intrinsics.checkNotNullExpressionValue(ivHintIcon, "ivHintIcon");
        TextView tvStatus = deviceItemLayout4SmallBinding.L;
        Intrinsics.checkNotNullExpressionValue(tvStatus, "tvStatus");
        ImageView ivHintStateIcon = deviceItemLayout4SmallBinding.f31037x;
        Intrinsics.checkNotNullExpressionValue(ivHintStateIcon, "ivHintStateIcon");
        c(context, iDeviceItem, item4, container, ivQa, ivIcon, tvName, ivBT, ivWifi, ivHintIcon, tvStatus, ivHintStateIcon);
        ViewGroup.LayoutParams layoutParams = deviceItemLayout4SmallBinding.f31038y.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            boolean zF = item4.F();
            layoutParams2.bottomToBottom = zF ? -1 : 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = zF ? Ext4NumberKt.getDp4Int(24) : 0;
        }
        return true;
    }

    private final boolean f(Context context, final Adapter4DeviceList adapter4DeviceList, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout4SmallNewBinding deviceItemLayout4SmallNewBinding;
        IItem iItemL = iDeviceItem.l();
        Item4 item4 = iItemL instanceof Item4 ? (Item4) iItemL : null;
        final int absoluteAdapterPosition = baseViewHolder.getAbsoluteAdapterPosition();
        boolean z2 = false;
        if (item4 == null || (deviceItemLayout4SmallNewBinding = (DeviceItemLayout4SmallNewBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        View root = deviceItemLayout4SmallNewBinding.f31041d.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, iDeviceItem.h() && !zJ);
        View root2 = deviceItemLayout4SmallNewBinding.f31042g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root2, !zJ && item4.f() == 1);
        ImageView ivBT = deviceItemLayout4SmallNewBinding.f31043p;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        Ext4ViewKt.visibleByBoolean(ivBT, !zJ && item4.p() && GlobalStateUtils.f139557a.a());
        boolean z5 = item4.C() || (!item4.C() && DeviceItemOfflineUtils.f119567a.a());
        ImageView ivWifi = deviceItemLayout4SmallNewBinding.B;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        Ext4ViewKt.visibleByBoolean(ivWifi, !zJ && z5);
        ImageView ivQa = deviceItemLayout4SmallNewBinding.f31047y;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        Ext4ViewKt.visibleByBoolean(ivQa, !zJ && iDeviceItem.m());
        ImageView ivIcon = deviceItemLayout4SmallNewBinding.f31046x;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        ExtKt.loadSkuIcon$default(ivIcon, context, item4.g(), item4.h(), 0, null, 24, null);
        deviceItemLayout4SmallNewBinding.H.setText(item4.c());
        boolean z6 = item4.A() || zJ;
        deviceItemLayout4SmallNewBinding.B.setImageDrawable(ResUtil.getDrawable((item4.C() && NetUtil.networkAvailable) ? R.mipmap.new_home_icon_wifi_04 : R.mipmap.new_home_icon_wifi_un));
        TextView tvOffLine = deviceItemLayout4SmallNewBinding.L;
        Intrinsics.checkNotNullExpressionValue(tvOffLine, "tvOffLine");
        Ext4ViewKt.visibleByBoolean(tvOffLine, !z6 && DeviceItemOfflineUtils.f119567a.a());
        TextView tvOffLine2 = deviceItemLayout4SmallNewBinding.L;
        Intrinsics.checkNotNullExpressionValue(tvOffLine2, "tvOffLine");
        if (Ext4ViewKt.isVisible(tvOffLine2)) {
            ImageView ivWifi2 = deviceItemLayout4SmallNewBinding.B;
            Intrinsics.checkNotNullExpressionValue(ivWifi2, "ivWifi");
            Ext4ViewKt.gone(ivWifi2);
            ImageView ivBT2 = deviceItemLayout4SmallNewBinding.f31043p;
            Intrinsics.checkNotNullExpressionValue(ivBT2, "ivBT");
            Ext4ViewKt.gone(ivBT2);
        }
        boolean z7 = item4.z();
        boolean zY = item4.y();
        if (z7 || zY) {
            ArrayList arrayList = new ArrayList();
            if (z7) {
                arrayList.add(ResUtil.getDrawable(item4.q()));
            }
            if (zY) {
                arrayList.add(ResUtil.getDrawable(item4.r()));
            }
            RecyclerView recyclerView = deviceItemLayout4SmallNewBinding.G;
            recyclerView.setHasFixedSize(true);
            RvUtilsKt.closeAnimator(recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            AdapterAbnormal adapterAbnormal = new AdapterAbnormal(arrayList);
            adapterAbnormal.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.deviceitem.q
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    Holder4H7170.g(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
                }
            });
            adapterAbnormal.setOnItemLongClickListener(new OnItemLongClickListener() { // from class: com.govee.base_h71xx.deviceitem.r
                @Override // com.chad.library.adapter.base.listener.OnItemLongClickListener
                public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    return Holder4H7170.h(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
                }
            });
            recyclerView.setAdapter(adapterAbnormal);
        }
        LinearLayout viewAbnormal = deviceItemLayout4SmallNewBinding.Q;
        Intrinsics.checkNotNullExpressionValue(viewAbnormal, "viewAbnormal");
        Ext4ViewKt.visibleByBoolean(viewAbnormal, z6 && (z7 || zY));
        boolean zF = item4.F();
        TextView tvRunState = deviceItemLayout4SmallNewBinding.M;
        Intrinsics.checkNotNullExpressionValue(tvRunState, "tvRunState");
        if (item4.A() && zF) {
            z2 = true;
        }
        Ext4ViewKt.visibleByBoolean(tvRunState, z2);
        if (zF) {
            deviceItemLayout4SmallNewBinding.M.setText(item4.w());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Adapter4DeviceList adapter4DeviceList, int i2, BaseQuickAdapter baseQuickAdapter, View view, int i3) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "view");
        adapter4DeviceList.o(view, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(Adapter4DeviceList adapter4DeviceList, int i2, BaseQuickAdapter baseQuickAdapter, View view, int i3) {
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<unused var>");
        Intrinsics.checkNotNullParameter(view, "view");
        return adapter4DeviceList.p(view, i2);
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    @NotNull
    public List<Integer> childClickIds() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(com.govee.base2home.R.id.ivQa));
        return arrayList;
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    public boolean covert(@Nullable Context context, @NotNull Adapter4DeviceList adapterDeviceList, @NotNull BaseViewHolder holder, @NotNull IDeviceItem item) {
        Intrinsics.checkNotNullParameter(adapterDeviceList, "adapterDeviceList");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 8) {
            return e(context, holder, item);
        }
        if (itemViewType == 9) {
            return d(context, holder, item);
        }
        if (itemViewType == 96) {
            return f(context, adapterDeviceList, holder, item);
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return false;
        }
        LogInfra.Log.e("Holder4H7170", "covert() itemType = " + item.getItemType() + " 未匹配到");
        return false;
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    @NotNull
    public CommonViewResId getCommonViewResId(@NotNull BaseViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return new CommonViewResId(Integer.valueOf(com.govee.base2home.R.id.ivChangeSize), Integer.valueOf(com.govee.base2home.R.id.ivRemove));
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    public boolean isSameItemType(int i2) {
        return IDeviceHolder.DefaultImpls.isSameItemType(this, i2);
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    @NotNull
    public List<ItemType> itemTypes() {
        int i2 = com.govee.base2home.R.layout.device_item_layout_4_small;
        CardStyle cardStyle = CardStyle.CLASSICS;
        SpanSize spanSize = SpanSize.SMALL;
        return CollectionsKt.mutableListOf(new ItemType(8, i2, cardStyle, spanSize), new ItemType(9, com.govee.base2home.R.layout.device_item_layout_4_big, cardStyle, SpanSize.BIG), new ItemType(96, com.govee.base2home.R.layout.device_item_layout_4_small_new, CardStyle.NEWS, spanSize));
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    public void onAfterConvert(@Nullable Context context, @NotNull BaseViewHolder baseViewHolder, @NotNull IDeviceItem iDeviceItem) {
        IDeviceHolder.DefaultImpls.onAfterConvert(this, context, baseViewHolder, iDeviceItem);
    }
}