package com.govee.base_h71xx.sensorGms.view;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemSensorBindBinding;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SensorBindAdapter extends BaseQuickAdapter<ResponseSupportDevice.Device, BaseDataBindingHolder<H71xxItemSensorBindBinding>> {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private ResponseSupportDevice.Device f77890a;

    public SensorBindAdapter() {
        super(R.layout.h71xx_item_sensor_bind, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseDataBindingHolder<H71xxItemSensorBindBinding> holder, @NotNull ResponseSupportDevice.Device item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        SkuResource.showSkuIcon((ImageView) holder.getView(R.id.ivSKu), item.getSku(), "", ModelMaker.getInstance().e(item.getSku(), 0));
        holder.setText(R.id.tvContent, item.getDeviceName());
        ImageView imageView = (ImageView) holder.getView(R.id.ivChoose);
        String device = item.getDevice();
        ResponseSupportDevice.Device device2 = this.f77890a;
        imageView.setImageDrawable(ResUtil.getDrawable(Intrinsics.areEqual(device, device2 != null ? device2.getDevice() : null) ? com.govee.ui.R.mipmap.new_public_icon_choose_type_choose : com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
    }

    @Nullable
    public final ResponseSupportDevice.Device b() {
        return this.f77890a;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c(@Nullable ResponseSupportDevice.Device device) {
        this.f77890a = device;
        notifyDataSetChanged();
    }
}