package com.govee.base_h71xx.airBind71xx.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2home.AbsNetActivity;
import com.govee.base2home.custom.LoadingDialog;
import com.govee.base2home.sku.ModelMaker;
import com.govee.base2home.theme.SkuResource;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.airBind71xx.config.AirBindEventMgr;
import com.govee.base_h71xx.airBind71xx.config.EventMsgResult;
import com.govee.base_h71xx.airBind71xx.notify_event.AirBindResultEvent;
import com.govee.base_h71xx.airBind71xx.view.AirBindAc;
import com.govee.base_h71xx.base.dialog.ThermBindWhatDialog;
import com.govee.base_h71xx.sku_base.adjust.component.ThermometerSupport;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.RequestSupportSkus;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportDevice;
import com.govee.base_h71xx.sku_base.net.bean.ResponseSupportSku;
import com.govee.ui.dialog.DefScrollHintDialog;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAirBindAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindAc\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,464:1\n1#2:465\n18#3,4:466\n18#3,4:470\n18#3,4:474\n18#3,4:478\n*S KotlinDebug\n*F\n+ 1 AirBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindAc\n*L\n325#1:466,4\n332#1:470,4\n339#1:474,4\n111#1:478,4\n*E\n"})
/* loaded from: classes8.dex */
public final class AirBindAc extends AbsNetActivity {
    private static final int V0 = 2;

    @NotNull
    public static final Companion Y = new Companion(null);
    private static final int Z = 0;
    private static final int j1 = 3;

    /* renamed from: k0, reason: collision with root package name */
    private static final int f76022k0 = 1;

    @NotNull
    private static final String k1 = "sku";

    @NotNull
    private static final String l1 = "device";

    @NotNull
    private static final String m1 = "showTitleRemind";

    @NotNull
    private static final String n1 = "key_bind_hint";
    public TextView A;
    private View B;
    private ImageView G;
    private View H;
    public ImageView L;
    private boolean M;
    private int N;

    @Nullable
    private Adapter Q;

    @NotNull
    private String W;
    private boolean X;

    /* renamed from: y, reason: collision with root package name */
    public RecyclerView f76023y;

    /* renamed from: z, reason: collision with root package name */
    private View f76024z;

    @NotNull
    private List<ItemModel> P = new ArrayList();

    @NotNull
    private List<String> R = new ArrayList();

    @NotNull
    private final String[] S = new String[0];

    @NotNull
    private String T = "";

    @NotNull
    private String V = "";

    public final class Adapter extends BaseMultiItemQuickAdapter<ItemModel, BaseViewHolder> {

        /* renamed from: a, reason: collision with root package name */
        public String f76025a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private Function0<Unit> f76026b;

        /* renamed from: c, reason: collision with root package name */
        @Nullable
        private Function2<? super ItemModel, ? super Integer, Unit> f76027c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ AirBindAc f76028d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Adapter(@NotNull AirBindAc airBindAc, List<ItemModel> data) {
            super(data);
            Intrinsics.checkNotNullParameter(data, "data");
            this.f76028d = airBindAc;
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
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AirBindAc.Adapter.f(this.f76075c, itemModel, baseViewHolder, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(Adapter adapter, ItemModel itemModel, BaseViewHolder baseViewHolder, View view) {
            Function2<? super ItemModel, ? super Integer, Unit> function2 = adapter.f76027c;
            if (function2 != null) {
                function2.invoke(itemModel, Integer.valueOf(baseViewHolder.getLayoutPosition()));
            }
        }

        private final void j(BaseViewHolder baseViewHolder) {
            baseViewHolder.setText(R.id.hint_tv, this.f76028d.W);
            baseViewHolder.getView(R.id.hint_about_iv).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AirBindAc.Adapter.k(this.f76077c, view);
                }
            });
            baseViewHolder.getView(R.id.hint_suport_label).setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AirBindAc.Adapter.l(this.f76078c, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(Adapter adapter, View view) {
            Function0<Unit> function0 = adapter.f76026b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(Adapter adapter, View view) {
            Function0<Unit> function0 = adapter.f76026b;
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
            return this.f76027c;
        }

        @Nullable
        public final Function0<Unit> h() {
            return this.f76026b;
        }

        @NotNull
        public final String i() {
            String str = this.f76025a;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            return null;
        }

        public final void m(@Nullable Function2<? super ItemModel, ? super Integer, Unit> function2) {
            this.f76027c = function2;
        }

        public final void n(@Nullable Function0<Unit> function0) {
            this.f76026b = function0;
        }

        public final void o(@NotNull Function2<? super ItemModel, ? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f76027c = listener;
        }

        public final void p(@NotNull Function0<Unit> hintListener) {
            Intrinsics.checkNotNullParameter(hintListener, "hintListener");
            this.f76026b = hintListener;
        }

        public final void q(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f76025a = str;
        }
    }

    @SourceDebugExtension({"SMAP\nAirBindAc.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AirBindAc.kt\ncom/govee/base_h71xx/airBind71xx/view/AirBindAc$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,464:1\n1#2:465\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void jump2BindThAc$default(Companion companion, Context context, String str, String str2, boolean z2, String str3, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                z2 = false;
            }
            boolean z5 = z2;
            if ((i2 & 16) != 0) {
                str3 = null;
            }
            companion.a(context, str, str2, z5, str3);
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String sku, @NotNull String device, boolean z2, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sku, "sku");
            Intrinsics.checkNotNullParameter(device, "device");
            Bundle bundle = new Bundle();
            bundle.putString("sku", sku);
            bundle.putString("device", device);
            bundle.putBoolean(AirBindAc.m1, z2);
            bundle.putString(AirBindAc.n1, str);
            Unit unit = Unit.f141676a;
            JumpUtil.jump(context, AirBindAc.class, bundle, new int[0]);
        }

        private Companion() {
        }
    }

    public static final class ItemModel implements MultiItemEntity {

        /* renamed from: p, reason: collision with root package name */
        @NotNull
        public static final Companion f76029p = new Companion(null);

        /* renamed from: v, reason: collision with root package name */
        public static final int f76030v = 0;

        /* renamed from: w, reason: collision with root package name */
        public static final int f76031w = 1;

        /* renamed from: c, reason: collision with root package name */
        private final int f76032c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f76033d;

        @Nullable
        private ResponseSupportDevice.Device f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f76034g;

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
            this.f76032c = i2;
        }

        public final boolean a() {
            return this.f76033d;
        }

        @Nullable
        public final ResponseSupportDevice.Device b() {
            return this.f;
        }

        public final boolean c() {
            return this.f76034g;
        }

        public final boolean d() {
            return getItemType() == 1;
        }

        public final void e(boolean z2) {
            this.f76033d = z2;
        }

        public final void f(@Nullable ResponseSupportDevice.Device device) {
            this.f = device;
        }

        public final void g(boolean z2) {
            this.f76034g = z2;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.f76032c;
        }
    }

    public AirBindAc() {
        String string = ResUtil.getString(com.govee.ui.R.string.airquality_bind_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.W = string;
    }

    private final void P1() {
        ResponseSupportDevice.Device deviceB;
        Iterator<ItemModel> it2 = this.P.iterator();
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
            u2();
            AirBindEventMgr.f75958x.getInstance(this.T, this.V).b(deviceB);
        }
    }

    private final String V1() {
        StringBuilder sb = new StringBuilder();
        if (this.R.isEmpty()) {
            for (String str : this.S) {
                sb.append(str);
                sb.append(",");
            }
        } else {
            Iterator<String> it2 = this.R.iterator();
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
    private final void Z1() {
        String stringExtra = getIntent().getStringExtra("sku");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.T = stringExtra;
        Adapter adapter = this.Q;
        if (adapter != null) {
            adapter.q(stringExtra);
        }
        String stringExtra2 = getIntent().getStringExtra("device");
        this.V = stringExtra2 != null ? stringExtra2 : "";
        String stringExtra3 = getIntent().getStringExtra(n1);
        ImageView imageView = null;
        if (stringExtra3 != null) {
            if (stringExtra3.length() <= 0) {
                stringExtra3 = null;
            }
            if (stringExtra3 != null) {
                this.W = stringExtra3;
            }
        }
        this.X = getIntent().getBooleanExtra(m1, false);
        w2(0);
        m2();
        l2();
        Adapter adapter2 = this.Q;
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        if (this.X) {
            ImageView imageView2 = this.G;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivTitleRemind");
            } else {
                imageView = imageView2;
            }
            Ext4ViewKt.visible(imageView);
        }
    }

    private final void a2() {
        AirBindEventMgr.f75958x.getInstance(this.T, this.V).o(new Function1() { // from class: com.govee.base_h71xx.airBind71xx.view.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AirBindAc.b2(this.f76072c, (EventMsgResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b2(AirBindAc airBindAc, EventMsgResult event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zE = event.e();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = airBindAc.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "onBindThResult() result = " + zE);
        }
        airBindAc.Y1();
        AirBindResultEvent.f76005b.a(zE);
        if (zE) {
            airBindAc.finish();
        }
        airBindAc.z1(event.d());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d2(AirBindAc airBindAc) {
        airBindAc.v2();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e2(AirBindAc airBindAc, ItemModel item, int i2) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!airBindAc.M) {
            airBindAc.M = true;
            Ext4ViewKt.setAlphaClickByBoolean$default((View) airBindAc.R1(), true, 0.0f, 4, (Object) null);
        }
        if (item.a()) {
            return Unit.f141676a;
        }
        Iterator<ItemModel> it2 = airBindAc.P.iterator();
        while (it2.hasNext()) {
            it2.next().e(false);
        }
        item.e(true);
        Adapter adapter = airBindAc.Q;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        return Unit.f141676a;
    }

    private final void f2() {
        K0(R.id.top_flag, (AppUtil.getScreenWidth() * 61) / 750);
        s2((TextView) findViewById(R.id.title));
        this.f76024z = findViewById(R.id.area_empty);
        this.H = findViewById(R.id.loading);
        this.B = findViewById(R.id.area_net_error);
        int i2 = R.id.iv_what;
        this.G = (ImageView) findViewById(i2);
        W1().setText(ResUtil.getText(com.govee.ui.R.string.airquality_bind_label));
        int i3 = R.id.btn_ok;
        o2((ImageView) findViewById(i3));
        Ext4ViewKt.setAlphaClickByBoolean$default((View) R1(), false, 0.0f, 4, (Object) null);
        Ext4ViewKt.setClick(this, R.id.btn_back, new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirBindAc.g2(this.f76067c, view);
            }
        });
        Ext4ViewKt.setClick(this, i3, new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirBindAc.h2(this.f76069c, view);
            }
        });
        Ext4ViewKt.setClick(this, R.id.btn_retry, new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirBindAc.i2(this.f76070c, view);
            }
        });
        Ext4ViewKt.setClick(this, i2, new View.OnClickListener() { // from class: com.govee.base_h71xx.airBind71xx.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AirBindAc.j2(this.f76071c, view);
            }
        });
        c2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g2(AirBindAc airBindAc, View view) {
        view.setEnabled(false);
        airBindAc.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h2(AirBindAc airBindAc, View view) {
        airBindAc.P1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(AirBindAc airBindAc, View view) {
        airBindAc.Z1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j2(AirBindAc airBindAc, View view) {
        ThermometerSupport thermometerSupport = ThermometerSupport.f78087a;
        new ThermBindWhatDialog.Builder(airBindAc, thermometerSupport.c(airBindAc.T), thermometerSupport.d(airBindAc.T)).b().show();
    }

    @JvmStatic
    public static final void jump2BindThAc(@NotNull Context context, @NotNull String str, @NotNull String str2, boolean z2, @Nullable String str3) {
        Y.a(context, str, str2, z2, str3);
    }

    private final void k2(List<ResponseSupportDevice.Device> list) {
        this.P.add(ItemModel.f76029p.b());
        if (list != null) {
            Iterator<ResponseSupportDevice.Device> it2 = list.iterator();
            while (it2.hasNext()) {
                this.P.add(ItemModel.f76029p.a(it2.next(), !Intrinsics.areEqual(r1, CollectionsKt.last((List) list))));
            }
        }
    }

    private final void l2() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "querySupportDevices()");
        }
        ((SkuNet) Cache.get(SkuNet.class)).getSupportDevices(this.T, this.V).enqueue(new Network.IHCallBack(new RequestSupportDevice(this.f25754x.createTransaction())));
    }

    private final void m2() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "querySupportSkus()");
        }
        ((SkuNet) Cache.get(SkuNet.class)).getSupportSkus(this.T, this.V).enqueue(new Network.IHCallBack(new RequestSupportSkus(this.f25754x.createTransaction())));
    }

    private final void v2() {
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f26536c;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "toShowHintDialog()");
        }
        DefScrollHintDialog.createDialog(this, true).x0(com.govee.ui.R.string.app_group_support_label).m0(com.govee.ui.R.string.hint_done_got_it).T(DefScrollHintDialog.f).f0(StringsKt.trimIndent("\n            " + V1() + "\n            ")).show();
    }

    private final void w2(int i2) {
        this.N = i2;
        View view = null;
        if (i2 == 0) {
            S1().setVisibility(8);
            View view2 = this.H;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.f76024z;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view3 = null;
            }
            view3.setVisibility(8);
            View view4 = this.B;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
            } else {
                view = view4;
            }
            view.setVisibility(8);
            return;
        }
        if (i2 == 1) {
            S1().setVisibility(0);
            View view5 = this.H;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view5 = null;
            }
            view5.setVisibility(8);
            View view6 = this.f76024z;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view6 = null;
            }
            view6.setVisibility(8);
            View view7 = this.B;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
            } else {
                view = view7;
            }
            view.setVisibility(8);
            return;
        }
        if (i2 == 2) {
            S1().setVisibility(8);
            View view8 = this.H;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
                view8 = null;
            }
            view8.setVisibility(8);
            View view9 = this.f76024z;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
                view9 = null;
            }
            view9.setVisibility(8);
            View view10 = this.B;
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
        S1().setVisibility(0);
        View view11 = this.H;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaLoading");
            view11 = null;
        }
        view11.setVisibility(8);
        View view12 = this.f76024z;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaEmpty");
            view12 = null;
        }
        view12.setVisibility(0);
        View view13 = this.B;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("areaNetFail");
        } else {
            view = view13;
        }
        view.setVisibility(8);
    }

    @Nullable
    public final Adapter Q1() {
        return this.Q;
    }

    @NotNull
    public final ImageView R1() {
        ImageView imageView = this.L;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnOk");
        return null;
    }

    @NotNull
    public final RecyclerView S1() {
        RecyclerView recyclerView = this.f76023y;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceList");
        return null;
    }

    @NotNull
    public final List<ItemModel> T1() {
        return this.P;
    }

    @NotNull
    public final List<String> U1() {
        return this.R;
    }

    @NotNull
    public final TextView W1() {
        TextView textView = this.A;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        return null;
    }

    public final int X1() {
        return this.N;
    }

    public final void Y1() {
        LoadingDialog.hideDialog("BIND_TH_AC");
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int Z0() {
        return R.id.ac_container;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void c2() {
        p2((RecyclerView) findViewById(R.id.device_list));
        S1().setLayoutManager(new LinearLayoutManager(this));
        this.Q = new Adapter(this, this.P);
        S1().setAdapter(this.Q);
        Adapter adapter = this.Q;
        if (adapter != null) {
            adapter.p(new Function0() { // from class: com.govee.base_h71xx.airBind71xx.view.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirBindAc.d2(this.f76073c);
                }
            });
        }
        Adapter adapter2 = this.Q;
        if (adapter2 != null) {
            adapter2.o(new Function2() { // from class: com.govee.base_h71xx.airBind71xx.view.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AirBindAc.e2(this.f76074c, (AirBindAc.ItemModel) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected int d1() {
        return R.layout.h71xx_activity_thermometer_bind;
    }

    @Override // android.app.Activity
    public void finish() {
        Y1();
        super.finish();
    }

    public final void n2(@Nullable Adapter adapter) {
        this.Q = adapter;
    }

    public final void o2(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.L = imageView;
    }

    @Override // com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        f2();
        Z1();
        a2();
    }

    @Override // com.govee.base2home.AbsNetActivity, com.govee.base2home.ui.AbsEventActivity, com.govee.base2home.ac.AbsBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Y1();
        super.onDestroy();
    }

    @Override // com.govee.base2home.AbsNetActivity
    public void onError(@NotNull ErrorResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        super.onError(response);
        if (response.request instanceof RequestSupportDevice) {
            w2(2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN_ORDERED)
    public final void onResponseSupportDevices(@NotNull ResponseSupportDevice response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!h1() && this.f25754x.isMyTransaction(response)) {
            ResponseSupportDevice.Data data = response.getData();
            List<ResponseSupportDevice.Device> support = data != null ? data.getSupport() : null;
            if (support == null) {
                w2(2);
            } else if (support.isEmpty()) {
                k2(null);
                w2(3);
            } else {
                k2(support);
                w2(1);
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
                this.R.clear();
                this.R.addAll(support);
            }
        }
    }

    public final void p2(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.f76023y = recyclerView;
    }

    public final void q2(@NotNull List<ItemModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.P = list;
    }

    public final void r2(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.R = list;
    }

    public final void s2(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.A = textView;
    }

    public final void t2(int i2) {
        this.N = i2;
    }

    public final void u2() {
        LoadingDialog.createDialog(this, 60000L, (LoadingDialog.AutoCloseListener) null).setEventKey("BIND_TH_AC").show();
    }

    @Override // com.govee.base2home.ac.AbsBaseActivity
    protected boolean w1() {
        return false;
    }
}