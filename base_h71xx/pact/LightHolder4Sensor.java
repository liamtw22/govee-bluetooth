package com.govee.base_h71xx.pact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.databinding.DeviceItemLayout23BigBinding;
import com.govee.base2home.databinding.DeviceItemLayout23SmallBinding;
import com.govee.base2home.databinding.DeviceItemLayout23SmallNewBinding;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2kt.utils.RvUtilsKt;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.utils.UtlisKt;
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
import com.ihoment.base2app.Con4FontSize;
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

@SourceDebugExtension({"SMAP\nLightHolder4Sensor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightHolder4Sensor.kt\ncom/govee/base_h71xx/pact/LightHolder4Sensor\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,504:1\n70#2,4:505\n46#2,4:509\n*S KotlinDebug\n*F\n+ 1 LightHolder4Sensor.kt\ncom/govee/base_h71xx/pact/LightHolder4Sensor\n*L\n107#1:505,4\n302#1:509,4\n*E\n"})
/* loaded from: classes9.dex */
public final class LightHolder4Sensor implements IDeviceHolder {
    private final void c(Item4H71xx item4H71xx, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        SensorData sensorDataW = item4H71xx.W();
        if (sensorDataW != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = item4H71xx.g();
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.v(strG, "freshSensor:" + KtExKt.toJson(sensorDataW));
            }
            if (sensorDataW.n()) {
                Ext4ViewKt.gone(imageView);
                Ext4ViewKt.gone(textView);
                j(sensorDataW, textView3);
            } else {
                Ext4ViewKt.gone(textView3);
                imageView.setImageDrawable(ResUtil.getDrawable(sensorDataW.j()));
                textView.setText(sensorDataW.h());
                Ext4ViewKt.visible(imageView);
                Ext4ViewKt.visible(textView);
            }
            imageView2.setImageDrawable(ResUtil.getDrawable(R.mipmap.new_home_icon_humidity_syb));
            Ext4ViewKt.visibleByBoolean(textView2, !sensorDataW.m());
            if (sensorDataW.m()) {
                return;
            }
            textView2.setText(sensorDataW.d());
        }
    }

    private final void d(Context context, IDeviceItem iDeviceItem, Item4H71xx item4H71xx, ImageView imageView, ConstraintLayout constraintLayout, ImageView imageView2, TextView textView, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8) {
        Ext4ViewKt.visibleByBoolean(imageView, iDeviceItem.m());
        constraintLayout.setBackground(ResUtil.getDrawable((item4H71xx.D() && item4H71xx.G()) ? R.drawable.component_bg_devices_item_turn_on_no_padding : R.drawable.component_bg_devices_item_turn_off_no_padding));
        imageView2.setAlpha((item4H71xx.D() || DeviceListEditManager.f119572a.j()) ? 1.0f : ResUtil.getInt(R.integer.ui_switch_style_1_2_alpha) / 100.0f);
        textView.setText(item4H71xx.c());
        boolean z2 = false;
        Ext4ViewKt.visibleByBoolean(imageView3, item4H71xx.w() && GlobalStateUtils.f139557a.a());
        Ext4ViewKt.visibleByBoolean(imageView4, item4H71xx.A());
        if (item4H71xx.S() || (!item4H71xx.S() && DeviceItemOfflineUtils.f119567a.a())) {
            z2 = true;
        }
        Ext4ViewKt.visibleByBoolean(imageView5, z2);
        if (z2) {
            imageView5.setImageDrawable(ResUtil.getDrawable((item4H71xx.S() && NetUtil.networkAvailable) ? R.mipmap.new_home_icon_wifi_04 : R.mipmap.new_home_icon_wifi_un));
        }
        boolean zP = item4H71xx.p();
        Ext4ViewKt.visibleByBoolean(imageView6, zP);
        if (zP) {
            imageView6.setImageDrawable(ResUtil.getDrawable(item4H71xx.v()));
        }
        boolean zF = item4H71xx.F();
        Ext4ViewKt.visibleByBoolean(imageView7, zF);
        if (zF) {
            imageView7.setImageDrawable(ResUtil.getDrawable(item4H71xx.z()));
        }
        boolean zR = item4H71xx.R();
        Ext4ViewKt.visibleByBoolean(imageView8, zR);
        if (zR) {
            imageView8.setImageDrawable(ResUtil.getDrawable(item4H71xx.C()));
        }
        ExtKt.loadSkuIcon$default(imageView2, context, item4H71xx.g(), item4H71xx.h(), 0, null, 24, null);
    }

    private final boolean e(Context context, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout23BigBinding deviceItemLayout23BigBinding;
        IItem iItemL = iDeviceItem.l();
        Item4H71xx item4H71xx = iItemL instanceof Item4H71xx ? (Item4H71xx) iItemL : null;
        if (item4H71xx == null || (deviceItemLayout23BigBinding = (DeviceItemLayout23BigBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        ConstraintLayout normalContainer = deviceItemLayout23BigBinding.Q;
        Intrinsics.checkNotNullExpressionValue(normalContainer, "normalContainer");
        Ext4ViewKt.visibleByBoolean(normalContainer, !zJ);
        View root = deviceItemLayout23BigBinding.f30916g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, item4H71xx.f() == 1 && !zJ);
        ViewGroup.LayoutParams layoutParams = deviceItemLayout23BigBinding.S.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (com.ihoment.base2app.ext.ExtKt.isTrue(item4H71xx.X())) {
            ImageView ivTimeIcon = deviceItemLayout23BigBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon, "ivTimeIcon");
            Ext4ViewKt.visible(ivTimeIcon);
            if (deviceItemLayout23BigBinding.S.getMaxLines() != 1) {
                deviceItemLayout23BigBinding.S.setLines(1);
                layoutParams2.topToTop = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) UtlisKt.getDp(32.5f);
                layoutParams2.bottomToBottom = -1;
                deviceItemLayout23BigBinding.S.setLayoutParams(layoutParams2);
            }
            ImageView ivSensorIcon = deviceItemLayout23BigBinding.G;
            Intrinsics.checkNotNullExpressionValue(ivSensorIcon, "ivSensorIcon");
            ImageView ivTimeIcon2 = deviceItemLayout23BigBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon2, "ivTimeIcon");
            TextView tvSensorStr = deviceItemLayout23BigBinding.T;
            Intrinsics.checkNotNullExpressionValue(tvSensorStr, "tvSensorStr");
            TextView tvTimeStr = deviceItemLayout23BigBinding.V;
            Intrinsics.checkNotNullExpressionValue(tvTimeStr, "tvTimeStr");
            TextView tvAqi = deviceItemLayout23BigBinding.R;
            Intrinsics.checkNotNullExpressionValue(tvAqi, "tvAqi");
            c(item4H71xx, ivSensorIcon, ivTimeIcon2, tvSensorStr, tvTimeStr, tvAqi);
        } else {
            ImageView ivSensorIcon2 = deviceItemLayout23BigBinding.G;
            Intrinsics.checkNotNullExpressionValue(ivSensorIcon2, "ivSensorIcon");
            Ext4ViewKt.gone(ivSensorIcon2);
            ImageView ivTimeIcon3 = deviceItemLayout23BigBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon3, "ivTimeIcon");
            Ext4ViewKt.gone(ivTimeIcon3);
            TextView tvSensorStr2 = deviceItemLayout23BigBinding.T;
            Intrinsics.checkNotNullExpressionValue(tvSensorStr2, "tvSensorStr");
            Ext4ViewKt.gone(tvSensorStr2);
            TextView tvTimeStr2 = deviceItemLayout23BigBinding.V;
            Intrinsics.checkNotNullExpressionValue(tvTimeStr2, "tvTimeStr");
            Ext4ViewKt.gone(tvTimeStr2);
            TextView tvAqi2 = deviceItemLayout23BigBinding.R;
            Intrinsics.checkNotNullExpressionValue(tvAqi2, "tvAqi");
            Ext4ViewKt.gone(tvAqi2);
            if (deviceItemLayout23BigBinding.S.getMaxLines() != 2) {
                deviceItemLayout23BigBinding.S.setLines(2);
                layoutParams2.topToTop = deviceItemLayout23BigBinding.f30922z.getId();
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                layoutParams2.bottomToBottom = deviceItemLayout23BigBinding.f30922z.getId();
                deviceItemLayout23BigBinding.S.setLayoutParams(layoutParams2);
            }
        }
        ImageView ivQa = deviceItemLayout23BigBinding.A;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        ConstraintLayout container = deviceItemLayout23BigBinding.f30915d;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        ImageView ivIcon = deviceItemLayout23BigBinding.f30922z;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        TextView tvName = deviceItemLayout23BigBinding.S;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ImageView ivBT = deviceItemLayout23BigBinding.f30918v;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        ImageView ivAutoPlay = deviceItemLayout23BigBinding.f30917p;
        Intrinsics.checkNotNullExpressionValue(ivAutoPlay, "ivAutoPlay");
        ImageView ivWifi = deviceItemLayout23BigBinding.P;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        ImageView ivBattery = deviceItemLayout23BigBinding.f30919w;
        Intrinsics.checkNotNullExpressionValue(ivBattery, "ivBattery");
        ImageView ivHintIcon = deviceItemLayout23BigBinding.f30921y;
        Intrinsics.checkNotNullExpressionValue(ivHintIcon, "ivHintIcon");
        ImageView ivStatusIcon = deviceItemLayout23BigBinding.H;
        Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
        d(context, iDeviceItem, item4H71xx, ivQa, container, ivIcon, tvName, ivBT, ivAutoPlay, ivWifi, ivBattery, ivHintIcon, ivStatusIcon);
        View root2 = deviceItemLayout23BigBinding.f30916g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root2, item4H71xx.f() == 1);
        return true;
    }

    private final boolean f(Context context, final Adapter4DeviceList adapter4DeviceList, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout23SmallNewBinding deviceItemLayout23SmallNewBinding;
        final int absoluteAdapterPosition = baseViewHolder.getAbsoluteAdapterPosition();
        IItem iItemL = iDeviceItem.l();
        Item4H71xx item4H71xx = iItemL instanceof Item4H71xx ? (Item4H71xx) iItemL : null;
        if (item4H71xx == null || (deviceItemLayout23SmallNewBinding = (DeviceItemLayout23SmallNewBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        boolean z2 = item4H71xx.G() || zJ;
        View root = deviceItemLayout23SmallNewBinding.f30933d.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, iDeviceItem.h() && !zJ);
        View root2 = deviceItemLayout23SmallNewBinding.f30934g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root2, !zJ && item4H71xx.f() == 1);
        ImageView ivBT = deviceItemLayout23SmallNewBinding.f30935p;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        Ext4ViewKt.visibleByBoolean(ivBT, !zJ && item4H71xx.w() && GlobalStateUtils.f139557a.a());
        boolean z5 = item4H71xx.S() || (!item4H71xx.S() && DeviceItemOfflineUtils.f119567a.a());
        ImageView ivWifi = deviceItemLayout23SmallNewBinding.G;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        Ext4ViewKt.visibleByBoolean(ivWifi, !zJ && z5);
        ImageView ivBattery = deviceItemLayout23SmallNewBinding.f30936v;
        Intrinsics.checkNotNullExpressionValue(ivBattery, "ivBattery");
        Ext4ViewKt.visibleByBoolean(ivBattery, !zJ && item4H71xx.p() && item4H71xx.G());
        ImageView ivQa = deviceItemLayout23SmallNewBinding.f30939y;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        Ext4ViewKt.visibleByBoolean(ivQa, !zJ && iDeviceItem.m());
        ImageView ivIcon = deviceItemLayout23SmallNewBinding.f30938x;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        ExtKt.loadSkuIcon$default(ivIcon, context, item4H71xx.g(), item4H71xx.h(), 0, null, 24, null);
        deviceItemLayout23SmallNewBinding.L.setText(item4H71xx.c());
        ResUtil.setImageResource(deviceItemLayout23SmallNewBinding.B, (item4H71xx.G() && item4H71xx.D()) ? R.mipmap.control_btn_home_on : R.mipmap.control_btn_home_off);
        deviceItemLayout23SmallNewBinding.B.setAlpha(z2 ? 1.0f : 0.1f);
        deviceItemLayout23SmallNewBinding.G.setImageDrawable(ResUtil.getDrawable((item4H71xx.S() && NetUtil.networkAvailable) ? R.mipmap.new_home_icon_wifi_04 : R.mipmap.new_home_icon_wifi_un));
        deviceItemLayout23SmallNewBinding.f30936v.setImageDrawable(ResUtil.getDrawable(item4H71xx.v()));
        TextView tvOffLine = deviceItemLayout23SmallNewBinding.M;
        Intrinsics.checkNotNullExpressionValue(tvOffLine, "tvOffLine");
        Ext4ViewKt.visibleByBoolean(tvOffLine, !z2 && DeviceItemOfflineUtils.f119567a.a());
        TextView tvOffLine2 = deviceItemLayout23SmallNewBinding.M;
        Intrinsics.checkNotNullExpressionValue(tvOffLine2, "tvOffLine");
        if (Ext4ViewKt.isVisible(tvOffLine2)) {
            ImageView ivWifi2 = deviceItemLayout23SmallNewBinding.G;
            Intrinsics.checkNotNullExpressionValue(ivWifi2, "ivWifi");
            Ext4ViewKt.gone(ivWifi2);
            ImageView ivBT2 = deviceItemLayout23SmallNewBinding.f30935p;
            Intrinsics.checkNotNullExpressionValue(ivBT2, "ivBT");
            Ext4ViewKt.gone(ivBT2);
        }
        boolean zF = item4H71xx.F();
        boolean zR = item4H71xx.R();
        boolean z6 = item4H71xx.G() && (zF || zR);
        if (zF || zR) {
            ArrayList arrayList = new ArrayList();
            if (zF) {
                arrayList.add(ResUtil.getDrawable(item4H71xx.z()));
            }
            if (zR) {
                arrayList.add(ResUtil.getDrawable(item4H71xx.C()));
            }
            RecyclerView recyclerView = deviceItemLayout23SmallNewBinding.H;
            recyclerView.setHasFixedSize(true);
            RvUtilsKt.closeAnimator(recyclerView);
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            AdapterAbnormal adapterAbnormal = new AdapterAbnormal(arrayList);
            adapterAbnormal.setOnItemClickListener(new OnItemClickListener() { // from class: com.govee.base_h71xx.pact.b
                @Override // com.chad.library.adapter.base.listener.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    LightHolder4Sensor.g(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
                }
            });
            adapterAbnormal.setOnItemLongClickListener(new OnItemLongClickListener() { // from class: com.govee.base_h71xx.pact.c
                @Override // com.chad.library.adapter.base.listener.OnItemLongClickListener
                public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    return LightHolder4Sensor.h(adapter4DeviceList, absoluteAdapterPosition, baseQuickAdapter, view, i2);
                }
            });
            recyclerView.setAdapter(adapterAbnormal);
        }
        LinearLayout viewAbnormal = deviceItemLayout23SmallNewBinding.Q;
        Intrinsics.checkNotNullExpressionValue(viewAbnormal, "viewAbnormal");
        Ext4ViewKt.visibleByBoolean(viewAbnormal, z6);
        if (z2 && com.ihoment.base2app.ext.ExtKt.isTrue(item4H71xx.X()) && !z6) {
            SensorData sensorDataW = item4H71xx.W();
            if (sensorDataW != null) {
                if (sensorDataW.n()) {
                    ImageView ivSensorIcon = deviceItemLayout23SmallNewBinding.A;
                    Intrinsics.checkNotNullExpressionValue(ivSensorIcon, "ivSensorIcon");
                    Ext4ViewKt.gone(ivSensorIcon);
                    TextView tvSensorStr = deviceItemLayout23SmallNewBinding.N;
                    Intrinsics.checkNotNullExpressionValue(tvSensorStr, "tvSensorStr");
                    j(sensorDataW, tvSensorStr);
                } else {
                    deviceItemLayout23SmallNewBinding.A.setImageDrawable(ResUtil.getDrawable(sensorDataW.j()));
                    deviceItemLayout23SmallNewBinding.N.setText(sensorDataW.h());
                    deviceItemLayout23SmallNewBinding.N.setBackground(null);
                    deviceItemLayout23SmallNewBinding.N.setTextColor(ResUtil.getColor(R.color.font_style_24_4_textColor));
                    deviceItemLayout23SmallNewBinding.N.setTextSize(2, Con4FontSize.Companion.calculateFontSizeSp(R.dimen.font_style_24_4_textSize));
                    ImageView ivSensorIcon2 = deviceItemLayout23SmallNewBinding.A;
                    Intrinsics.checkNotNullExpressionValue(ivSensorIcon2, "ivSensorIcon");
                    Ext4ViewKt.visible(ivSensorIcon2);
                }
                if (!sensorDataW.m()) {
                    deviceItemLayout23SmallNewBinding.P.setText(sensorDataW.d());
                }
                TextView tvTimeStr = deviceItemLayout23SmallNewBinding.P;
                Intrinsics.checkNotNullExpressionValue(tvTimeStr, "tvTimeStr");
                Ext4ViewKt.visibleByBoolean(tvTimeStr, !sensorDataW.m());
                TextView tvSensorStr2 = deviceItemLayout23SmallNewBinding.N;
                Intrinsics.checkNotNullExpressionValue(tvSensorStr2, "tvSensorStr");
                Ext4ViewKt.visible(tvSensorStr2);
            }
        } else {
            TextView tvTimeStr2 = deviceItemLayout23SmallNewBinding.P;
            Intrinsics.checkNotNullExpressionValue(tvTimeStr2, "tvTimeStr");
            Ext4ViewKt.gone(tvTimeStr2);
            ImageView ivSensorIcon3 = deviceItemLayout23SmallNewBinding.A;
            Intrinsics.checkNotNullExpressionValue(ivSensorIcon3, "ivSensorIcon");
            Ext4ViewKt.gone(ivSensorIcon3);
            TextView tvSensorStr3 = deviceItemLayout23SmallNewBinding.N;
            Intrinsics.checkNotNullExpressionValue(tvSensorStr3, "tvSensorStr");
            Ext4ViewKt.gone(tvSensorStr3);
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

    private final boolean i(Context context, BaseViewHolder baseViewHolder, IDeviceItem iDeviceItem) {
        DeviceItemLayout23SmallBinding deviceItemLayout23SmallBinding;
        IItem iItemL = iDeviceItem.l();
        Item4H71xx item4H71xx = iItemL instanceof Item4H71xx ? (Item4H71xx) iItemL : null;
        if (item4H71xx == null || (deviceItemLayout23SmallBinding = (DeviceItemLayout23SmallBinding) DataBindingUtil.bind(baseViewHolder.itemView)) == null) {
            return false;
        }
        boolean zJ = DeviceListEditManager.f119572a.j();
        ConstraintLayout normalContainer = deviceItemLayout23SmallBinding.Q;
        Intrinsics.checkNotNullExpressionValue(normalContainer, "normalContainer");
        Ext4ViewKt.visibleByBoolean(normalContainer, !zJ);
        View root = deviceItemLayout23SmallBinding.f30925g.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Ext4ViewKt.visibleByBoolean(root, item4H71xx.f() == 1 && !zJ);
        ViewGroup.LayoutParams layoutParams = deviceItemLayout23SmallBinding.S.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (com.ihoment.base2app.ext.ExtKt.isTrue(item4H71xx.X())) {
            ImageView ivTimeIcon = deviceItemLayout23SmallBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon, "ivTimeIcon");
            Ext4ViewKt.visible(ivTimeIcon);
            if (deviceItemLayout23SmallBinding.S.getMaxLines() != 1) {
                deviceItemLayout23SmallBinding.S.setLines(1);
                layoutParams2.topToTop = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) UtlisKt.getDp(32.5f);
                layoutParams2.bottomToBottom = -1;
                deviceItemLayout23SmallBinding.S.setLayoutParams(layoutParams2);
            }
            ImageView ivSensorIcon = deviceItemLayout23SmallBinding.G;
            Intrinsics.checkNotNullExpressionValue(ivSensorIcon, "ivSensorIcon");
            ImageView ivTimeIcon2 = deviceItemLayout23SmallBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon2, "ivTimeIcon");
            TextView tvSensorStr = deviceItemLayout23SmallBinding.T;
            Intrinsics.checkNotNullExpressionValue(tvSensorStr, "tvSensorStr");
            TextView tvTimeStr = deviceItemLayout23SmallBinding.V;
            Intrinsics.checkNotNullExpressionValue(tvTimeStr, "tvTimeStr");
            TextView tvAqi = deviceItemLayout23SmallBinding.R;
            Intrinsics.checkNotNullExpressionValue(tvAqi, "tvAqi");
            c(item4H71xx, ivSensorIcon, ivTimeIcon2, tvSensorStr, tvTimeStr, tvAqi);
        } else {
            ImageView ivSensorIcon2 = deviceItemLayout23SmallBinding.G;
            Intrinsics.checkNotNullExpressionValue(ivSensorIcon2, "ivSensorIcon");
            Ext4ViewKt.gone(ivSensorIcon2);
            ImageView ivTimeIcon3 = deviceItemLayout23SmallBinding.N;
            Intrinsics.checkNotNullExpressionValue(ivTimeIcon3, "ivTimeIcon");
            Ext4ViewKt.gone(ivTimeIcon3);
            TextView tvSensorStr2 = deviceItemLayout23SmallBinding.T;
            Intrinsics.checkNotNullExpressionValue(tvSensorStr2, "tvSensorStr");
            Ext4ViewKt.gone(tvSensorStr2);
            TextView tvTimeStr2 = deviceItemLayout23SmallBinding.V;
            Intrinsics.checkNotNullExpressionValue(tvTimeStr2, "tvTimeStr");
            Ext4ViewKt.gone(tvTimeStr2);
            TextView tvAqi2 = deviceItemLayout23SmallBinding.R;
            Intrinsics.checkNotNullExpressionValue(tvAqi2, "tvAqi");
            Ext4ViewKt.gone(tvAqi2);
            if (deviceItemLayout23SmallBinding.S.getMaxLines() != 2) {
                deviceItemLayout23SmallBinding.S.setLines(2);
                layoutParams2.topToTop = deviceItemLayout23SmallBinding.f30931z.getId();
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                layoutParams2.bottomToBottom = deviceItemLayout23SmallBinding.f30931z.getId();
                deviceItemLayout23SmallBinding.S.setLayoutParams(layoutParams2);
            }
        }
        ImageView ivQa = deviceItemLayout23SmallBinding.A;
        Intrinsics.checkNotNullExpressionValue(ivQa, "ivQa");
        ConstraintLayout container = deviceItemLayout23SmallBinding.f30924d;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        ImageView ivIcon = deviceItemLayout23SmallBinding.f30931z;
        Intrinsics.checkNotNullExpressionValue(ivIcon, "ivIcon");
        TextView tvName = deviceItemLayout23SmallBinding.S;
        Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
        ImageView ivBT = deviceItemLayout23SmallBinding.f30927v;
        Intrinsics.checkNotNullExpressionValue(ivBT, "ivBT");
        ImageView ivAutoPlay = deviceItemLayout23SmallBinding.f30926p;
        Intrinsics.checkNotNullExpressionValue(ivAutoPlay, "ivAutoPlay");
        ImageView ivWifi = deviceItemLayout23SmallBinding.P;
        Intrinsics.checkNotNullExpressionValue(ivWifi, "ivWifi");
        ImageView ivBattery = deviceItemLayout23SmallBinding.f30928w;
        Intrinsics.checkNotNullExpressionValue(ivBattery, "ivBattery");
        ImageView ivHintIcon = deviceItemLayout23SmallBinding.f30930y;
        Intrinsics.checkNotNullExpressionValue(ivHintIcon, "ivHintIcon");
        ImageView ivStatusIcon = deviceItemLayout23SmallBinding.H;
        Intrinsics.checkNotNullExpressionValue(ivStatusIcon, "ivStatusIcon");
        d(context, iDeviceItem, item4H71xx, ivQa, container, ivIcon, tvName, ivBT, ivAutoPlay, ivWifi, ivBattery, ivHintIcon, ivStatusIcon);
        return true;
    }

    private final void j(SensorData sensorData, TextView textView) {
        int iB;
        if (sensorData.b() != -1) {
            iB = sensorData.b();
        } else if (sensorData.c() == -1) {
            iB = -1;
        } else if (sensorData.c() == 65535) {
            iB = 6;
        } else {
            int iC = sensorData.c();
            if (1 > iC || iC >= 35) {
                int iC2 = sensorData.c();
                if (35 > iC2 || iC2 >= 75) {
                    int iC3 = sensorData.c();
                    iB = (75 > iC3 || iC3 >= 115) ? 4 : 3;
                } else {
                    iB = 2;
                }
            } else {
                iB = 1;
            }
        }
        if (iB != -1 && iB != 0) {
            if (iB == 1) {
                k(textView, R.string.app_aqi_excellent, ResUtil.getColor(R.color.ui_flag_style_57_1_textColor), R.dimen.ui_flag_style_57_5_textSize, R.drawable.component_flag_style_57_1);
                return;
            }
            if (iB == 2) {
                k(textView, R.string.app_aqi_good, ResUtil.getColor(R.color.ui_flag_style_57_2_textColor), R.dimen.ui_flag_style_57_5_textSize, R.drawable.component_flag_style_57_2);
                return;
            }
            if (iB == 3) {
                k(textView, R.string.app_aqi_moderate, ResUtil.getColor(R.color.ui_flag_style_57_3_textColor), R.dimen.ui_flag_style_57_5_textSize, R.drawable.component_flag_style_57_3);
                return;
            } else if (iB == 4) {
                k(textView, R.string.app_aqi_poor, ResUtil.getColor(R.color.ui_flag_style_57_4_textColor), R.dimen.ui_flag_style_57_5_textSize, R.drawable.component_flag_style_57_4);
                return;
            } else if (iB != 6) {
                return;
            }
        }
        k(textView, R.string.app_aqi_invalid, ResUtil.getColor(R.color.ui_flag_style_57_5_textColor), R.dimen.ui_flag_style_57_5_textSize, R.drawable.component_flag_style_57_5);
    }

    private final void k(TextView textView, int i2, int i3, @DimenRes int i5, int i6) {
        textView.setText(ResUtil.getString(i2));
        textView.setTextColor(i3);
        textView.setBackground(ResUtil.getDrawable(i6));
        textView.setTextSize(2, Con4FontSize.Companion.calculateFontSizeSp(i5));
        Ext4ViewKt.visible(textView);
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    @NotNull
    public List<Integer> childClickIds() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(com.govee.base2home.R.id.ivSwitchOn));
        arrayList.add(Integer.valueOf(com.govee.base2home.R.id.ivSwitchOff));
        arrayList.add(Integer.valueOf(com.govee.base2home.R.id.ivQa));
        arrayList.add(Integer.valueOf(com.govee.base2home.R.id.ivSwitch));
        return arrayList;
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    public boolean covert(@Nullable Context context, @NotNull Adapter4DeviceList adapterDeviceList, @NotNull BaseViewHolder holder, @NotNull IDeviceItem item) {
        Intrinsics.checkNotNullParameter(adapterDeviceList, "adapterDeviceList");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 34) {
            return i(context, holder, item);
        }
        if (itemViewType == 35) {
            return e(context, holder, item);
        }
        if (itemViewType == 95) {
            return f(context, adapterDeviceList, holder, item);
        }
        SafeLog.Companion companion = SafeLog.Companion;
        if (!LogInfra.openLog() && !SafeLog.BLE_BROADCAST_LOG_OPEN) {
            return false;
        }
        LogInfra.Log.e("LightHolder4Sensor", "covert() itemType = " + item.getItemType() + " 未匹配到");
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
        int i2 = com.govee.base2home.R.layout.device_item_layout_23_small;
        CardStyle cardStyle = CardStyle.CLASSICS;
        SpanSize spanSize = SpanSize.SMALL;
        return CollectionsKt.mutableListOf(new ItemType(34, i2, cardStyle, spanSize), new ItemType(35, com.govee.base2home.R.layout.device_item_layout_23_big, cardStyle, SpanSize.BIG), new ItemType(95, com.govee.base2home.R.layout.device_item_layout_23_small_new, CardStyle.NEWS, spanSize));
    }

    @Override // com.govee.kt.ui.device.IDeviceHolder
    public void onAfterConvert(@Nullable Context context, @NotNull BaseViewHolder baseViewHolder, @NotNull IDeviceItem iDeviceItem) {
        IDeviceHolder.DefaultImpls.onAfterConvert(this, context, baseViewHolder, iDeviceItem);
    }
}