package com.govee.base_h71xx.sku_base.adjust.component.ac;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.AbsNetActivity;
import com.govee.base2home.Constant4L5;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.dialog.ThermBindWhatDialog;
import com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport;
import com.govee.base_h71xx.sku_base.adjust.component.ac.ThermometerBindAc;
import com.govee.base_h71xx.sku_base.adjust.notify_event.ThermometerEvent;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportSkus;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportSku;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.JumpUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ThermometerBindAc extends AbsNetActivity {

    @NotNull
    private static final String V0 = "sku";

    @NotNull
    public static final Companion W = new Companion(null);
    private static final int X = 0;
    private static final int Y = 1;
    private static final int Z = 2;

    @NotNull
    private static final String j1 = "device";

    /* renamed from: k0, reason: collision with root package name */
    private static final int f78113k0 = 3;

    @NotNull
    private static final String k1 = "showTitleRemind";
    private View A;
    private ImageView B;
    public ImageView G;
    private boolean H;
    private View L;
    private int M;

    @Nullable
    private Adapter P;
    private boolean V;

    /* renamed from: y, reason: collision with root package name */
    public RecyclerView f78114y;

    /* renamed from: z, reason: collision with root package name */
    private View f78115z;

    @NotNull
    private List<ItemModel> N = new ArrayList();

    @NotNull
    private List<String> Q = new ArrayList();

    @NotNull
    private final String[] R = {Constant4L5.R};

    @NotNull
    private String S = "";

    @NotNull
    private String T = "";

    public static final class Adapter extends BaseMultiItemQuickAdapter<ItemModel, BaseViewHolder> {

        /* renamed from: a, reason: collision with root package name */
        public String f78116a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f78117b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private Function2<? super ItemModel, ? super Integer, Unit> f78118c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Adapter(@NotNull List<ItemModel> data) {
            super(data);
            Intrinsics.checkNotNullParameter(data, "data");
            addItemType(0, R.layout.h71xx_item_thermometer_bind_hint);
            addItemType(1, R.layout.h71xx_item_thermometer_bind_device);
        }

        private final void e(final BaseViewHolder baseViewHolder, final ItemModel itemModel) {
            ResponseSupportDevice.Device deviceB = itemModel.b();
            if (deviceB != null) {
                SkuResource.showSkuIcon((ImageView) baseViewHolder.getView(R.id.item_icon_iv), deviceB.getSku(), "", ModelMaker.getInstance().e(deviceB.getSku(), 0));
                baseViewHolder.setText(R.id.item_label_tv, deviceB.getDeviceName());
                ((ImageView) baseViewHolder.getView(R.id.item_icon_choose_iv)).setImageDrawable(ResUtil.getDrawable(itemModel.a() ? com.govee.ui.R.mipmap.new_public_icon_choose_type_choose : com.govee.ui.R.mipmap.new_public_icon_choose_type_unchoose));
                Ext4ViewKt.visibleByBoolean(baseViewHolder.getView(R.id.view_1), itemModel.c());
            }
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ThermometerBindAc.Adapter.f(this.f78161c, itemModel, baseViewHolder, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(Adapter adapter, ItemModel itemModel, BaseViewHolder baseViewHolder, View view) {
            Function2<? super ItemModel, ? super Integer, Unit> function2 = adapter.f78118c;
            if (function2 != null) {
                function2.invoke(itemModel, Integer.valueOf(baseViewHolder.getLayoutPosition()));
            }
        }

        private final void j(BaseViewHolder baseViewHolder) {
            int i2 = R.id.hint_tv;
            ThermometerSupport thermometerSupport = ThermometerSupport.f78087a;
            baseViewHolder.setText(i2, thermometerSupport.b(i()));
            int i3 = R.id.hint_suport_label;
            baseViewHolder.setText(i3, thermometerSupport.a(i()));
            baseViewHolder.getView(R.id.hint_about_iv).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ThermometerBindAc.Adapter.k(this.f78164c, view);
                }
            });
            baseViewHolder.getView(i3).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ThermometerBindAc.Adapter.l(this.f78166c, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(Adapter adapter, View view) {
            Function0<Unit> function0 = adapter.f78117b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(Adapter adapter, View view) {
            Function0<Unit> function0 = adapter.f78117b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void convert(@NotNull BaseViewHolder holder, @NotNull ItemModel item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            if (holder.getItemViewType() == 0) {
                j(holder);
            } else {
                e(holder, item);
            }
        }

        @Nullable
        public final Function2<ItemModel, Integer, Unit> g() {
            return this.f78118c;
        }

        @Nullable
        public final Function0<Unit> h() {
            return this.f78117b;
        }

        @NotNull
        public final String i() {
            String str = this.f78116a;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            return null;
        }

        public final void m(@Nullable Function2<? super ItemModel, ? super Integer, Unit> function2) {
            this.f78118c = function2;
        }

        public final void n(@Nullable Function0<Unit> function0) {
            this.f78117b = function0;
        }

        public final void o(@NotNull Function2<? super ItemModel, ? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f78118c = listener;
        }

        public final void p(@NotNull Function0<Unit> hintListener) {
            Intrinsics.checkNotNullParameter(hintListener, "hintListener");
            this.f78117b = hintListener;
        }

        public final void q(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f78116a = str;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void jump2BindThAc$default(Companion companion, Context context, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z2 = false;
            }
            companion.a(context, str, str2, z2);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String sku, @NotNull String device, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            Bundle bundle = new Bundle();
            bundle.putString("sku", sku);
            bundle.putString("device", device);
            bundle.putBoolean(ThermometerBindAc.k1, z2);
            Unit unit = Unit.f141676a;
            JumpUtil.jump(context, ThermometerBindAc.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    public static final class ItemModel implements MultiItemEntity {

        /* renamed from: p, reason: collision with root package name */
        @NotNull
        public static final Companion f78119p = new Companion(null);

        /* renamed from: v, reason: collision with root package name */
        public static final int f78120v = 0;

        /* renamed from: w, reason: collision with root package name */
        public static final int f78121w = 1;

        /* renamed from: c, reason: collision with root package name */
        private final int f78122c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f78123d;

        @Nullable
        private ResponseSupportDevice.Device f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f78124g;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final ItemModel a(@NotNull ResponseSupportDevice.Device model, boolean z2) {
                Intrinsics.checkNotNullParameter(model, "model");
                ItemModel itemModel = new ItemModel(1);
                itemModel.g(z2);
                itemModel.f(model);
                return itemModel;
            }

            @NotNull
            public final ItemModel b() {
                return new ItemModel(0);
            }

            private Companion() {
            }
        }

        public ItemModel(int i2) {
            this.f78122c = i2;
        }

        public final boolean a() {
            return this.f78123d;
        }

        @Nullable
        public final ResponseSupportDevice.Device b() {
            return this.f;
        }

        public final boolean c() {
            return this.f78124g;
        }

        public final boolean d() {
            return getItemType() == 1;
        }

        public final void e(boolean z2) {
            this.f78123d = z2;
        }

        public final void f(@Nullable ResponseSupportDevice.Device device) {
            this.f = device;
        }

        public final void g(boolean z2) {
            this.f78124g = z2;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.f78122c;
        }
    }

    private final void O1() {
        ResponseSupportDevice.Device deviceB;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "checkBindDevice()");
        }
        Iterator<ItemModel> it2 = this.N.iterator();
        while (true) {
            if (!it2.hasNext()) {
                deviceB = null;
                break;
            }
            ItemModel next = it2.next();
            if (next.d() && next.a()) {
                deviceB = next.b();
                break;
            }
        }
        if (deviceB == null || deviceB.getBleAddress().length() == 0) {
            finish();
        } else {
            p2();
            ThermometerEvent.f78368a.b(deviceB);
        }
    }

    private final String U1() {
        StringBuilder sb = new StringBuilder();
        if (this.Q.isEmpty()) {
            for (String str : this.R) {
                sb.append(str);
                sb.append(",");
            }
        } else {
            Iterator<String> it2 = this.Q.iterator();
            while (it2.hasNext()) {
                sb.append(it2.next());
                sb.append(",");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() <= 1) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void X1() {
        String stringExtra = getIntent().getStringExtra("sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.S = stringExtra;
        Adapter adapter = this.P;
        if (adapter != null) {
            adapter.q(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("device");
        this.T = stringExtra2 != null ? stringExtra2 : "";
        this.V = getIntent().getBooleanExtra(k1, false);
        r2(0);
        i2();
        h2();
        Adapter adapter2 = this.P;
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (this.V) {
            ImageView imageView = this.B;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTitleRemind");
                imageView = null;
            }
            Ext4ViewKt.visible(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z1(ThermometerBindAc thermometerBindAc) {
        thermometerBindAc.q2();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a2(ThermometerBindAc thermometerBindAc, ItemModel item, int i2) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!thermometerBindAc.H) {
            thermometerBindAc.H = true;
            Ext4ViewKt.setAlphaClickByBoolean$default((View) thermometerBindAc.Q1(), true, 0.0f, 4, (Object) null);
        }
        if (item.a()) {
            return Unit.f141676a;
        }
        Iterator<ItemModel> it2 = thermometerBindAc.N.iterator();
        while (it2.hasNext()) {
            it2.next().e(false);
        }
        item.e(true);
        Adapter adapter = thermometerBindAc.P;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        return Unit.f141676a;
    }

    private final void b2() {
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        this.f78115z = findViewById(R.id.area_empty);
        this.L = findViewById(R.id.loading);
        this.A = findViewById(R.id.area_net_error);
        int i2 = R.id.iv_what;
        this.B = (ImageView) findViewById(i2);
        int i3 = R.id.btn_ok;
        k2((ImageView) findViewById(i3));
        Ext4ViewKt.setAlphaClickByBoolean$default((View) Q1(), false, 0.0f, 4, (Object) null);
        Ext4ViewKt.setClick(this, R.id.btn_back, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerBindAc.c2(this.f78145c, view);
            }
        });
        Ext4ViewKt.setClick(this, i3, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerBindAc.d2(this.f78149c, view);
            }
        });
        Ext4ViewKt.setClick(this, R.id.btn_retry, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerBindAc.e2(this.f78152c, view);
            }
        });
        Ext4ViewKt.setClick(this, i2, new View.OnClickListener() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThermometerBindAc.f2(this.f78155c, view);
            }
        });
        Y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(ThermometerBindAc thermometerBindAc, View view) {
        view.setEnabled(false);
        thermometerBindAc.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d2(ThermometerBindAc thermometerBindAc, View view) {
        thermometerBindAc.O1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e2(ThermometerBindAc thermometerBindAc, View view) {
        thermometerBindAc.X1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f2(ThermometerBindAc thermometerBindAc, View view) {
        ThermometerSupport thermometerSupport = ThermometerSupport.f78087a;
        new ThermBindWhatDialog.Builder(thermometerBindAc, thermometerSupport.c(thermometerBindAc.S), thermometerSupport.d(thermometerBindAc.S)).b().show();
    }

    private final void g2(List<ResponseSupportDevice.Device> list) {
        this.N.add(ItemModel.f78119p.b());
        if (list != null) {
            Iterator<ResponseSupportDevice.Device> it2 = list.iterator();
            while (it2.hasNext()) {
                this.N.add(ItemModel.f78119p.a(it2.next(), !Intrinsics.areEqual(r1, CollectionsKt.last((List) list))));
            }
        }
    }

    private final void h2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "querySupportDevices()");
        }
        ((SkuNet) Cache.get(SkuNet.class)).getSupportDevices(this.S, this.T).enqueue(new Network.IHCallBack(new RequestSupportDevice(this.f25754x.createTransaction())));
    }

    private final void i2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "querySupportSkus()");
        }
        ((SkuNet) Cache.get(SkuNet.class)).getSupportSkus(this.S, this.T).enqueue(new Network.IHCallBack(new RequestSupportSkus(this.f25754x.createTransaction())));
    }

    @JvmStatic
    public static final void jump2BindThAc(@NotNull Context context, @NotNull String str, @NotNull String str2, boolean z2) {
        W.a(context, str, str2, z2);
    }

    private final void q2() {
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "toShowHintDialog()");
        }
        DefScrollHintDialog.createDialog(this, true).x0(com.govee.ui.R.string.app_group_support_label).m0(com.govee.ui.R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(StringsKt.trimIndent("\n            " + U1() + "\n            \n            " + ResUtil.getString(com.govee.ui.R.string.humidify_4_h7141_dialog_bind_thermometer_hint) + "\n            ")).show();
    }

    private final void r2(int i2) {
        this.M = i2;
        View view = null;
        if (i2 == 0) {
            R1().setVisibility(8);
            View view2 = this.L;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.f78115z;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view3 = null;
            }
            view3.setVisibility(8);
            View view4 = this.A;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
            } else {
                view = view4;
            }
            view.setVisibility(8);
            return;
        }
        if (i2 == 1) {
            R1().setVisibility(0);
            View view5 = this.L;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view5 = null;
            }
            view5.setVisibility(8);
            View view6 = this.f78115z;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view6 = null;
            }
            view6.setVisibility(8);
            View view7 = this.A;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
            } else {
                view = view7;
            }
            view.setVisibility(8);
            return;
        }
        if (i2 == 2) {
            R1().setVisibility(8);
            View view8 = this.L;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view8 = null;
            }
            view8.setVisibility(8);
            View view9 = this.f78115z;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view9 = null;
            }
            view9.setVisibility(8);
            View view10 = this.A;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
            } else {
                view = view10;
            }
            view.setVisibility(0);
            return;
        }
        if (i2 != 3) {
            return;
        }
        R1().setVisibility(0);
        View view11 = this.L;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
            view11 = null;
        }
        view11.setVisibility(8);
        View view12 = this.f78115z;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
            view12 = null;
        }
        view12.setVisibility(0);
        View view13 = this.A;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
        } else {
            view = view13;
        }
        view.setVisibility(8);
    }

    @Nullable
    public final Adapter P1() {
        return this.P;
    }

    @NotNull
    public final ImageView Q1() {
        ImageView imageView = this.G;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnOk");
        return null;
    }

    @NotNull
    public final RecyclerView R1() {
        RecyclerView recyclerView = this.f78114y;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceList");
        return null;
    }

    @NotNull
    public final List<ItemModel> S1() {
        return this.N;
    }

    @NotNull
    public final List<String> T1() {
        return this.Q;
    }

    public final int V1() {
        return this.M;
    }

    public final void W1() {
        LoadingDialog.hideDialog("BIND_TH_AC");
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void Y1() {
        l2((RecyclerView) findViewById(R.id.device_list));
        R1().setLayoutManager(new LinearLayoutManager(this));
        this.P = new Adapter(this.N);
        R1().setAdapter(this.P);
        Adapter adapter = this.P;
        if (adapter != null) {
            adapter.p(new Function0() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThermometerBindAc.Z1(this.f78157c);
                }
            });
        }
        Adapter adapter2 = this.P;
        if (adapter2 != null) {
            adapter2.o(new Function2() { // from class: com.govee.base_h71xx.sku_base.adjust.component.ac.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThermometerBindAc.a2(this.f78159c, (ThermometerBindAc.ItemModel) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_activity_thermometer_bind;
    }

    @Override // android.app.Activity
    public void finish() {
        W1();
        super.finish();
    }

    public final void j2(@Nullable Adapter adapter) {
        this.P = adapter;
    }

    public final void k2(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.G = imageView;
    }

    public final void l2(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.f78114y = recyclerView;
    }

    public final void m2(@NotNull List<ItemModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.N = list;
    }

    public final void n2(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.Q = list;
    }

    public final void o2(int i2) {
        this.M = i2;
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onBindThResult(@NotNull ThermometerEvent.EventBindThResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zB = event.b();
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f26536c, "onBindThResult() result = " + zB);
        }
        W1();
        if (zB) {
            finish();
        }
        z1(event.a());
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        b2();
        X1();
    }

    @Override // com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        W1();
        super.onDestroy();
    }

    @Override // com.govee.base2home.AbsNetActivity
    public void onError(@NotNull ErrorResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        super.onError(response);
        if (response.request instanceof RequestSupportDevice) {
            r2(2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onResponseSupportDevices(@NotNull ResponseSupportDevice response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!h1() && this.f25754x.isMyTransaction(response)) {
            ResponseSupportDevice.Data data = response.getData();
            List<ResponseSupportDevice.Device> support = data != null ? data.getSupport() : null;
            if (support == null) {
                r2(2);
            } else if (support.isEmpty()) {
                g2(null);
                r2(3);
            } else {
                g2(support);
                r2(1);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onResponseSupportSkus(@NotNull ResponseSupportSku response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!h1() && this.f25754x.isMyTransaction(response)) {
            ResponseSupportSku.Data data = response.getData();
            List<String> support = data != null ? data.getSupport() : null;
            if (support != null) {
                this.Q.clear();
                this.Q.addAll(support);
            }
        }
    }

    public final void p2() {
        LoadingDialog.createDialog(this, 60000L, (LoadingDialog.AutoCloseListener) null).setEventKey("BIND_TH_AC").show();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}