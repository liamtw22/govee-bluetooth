package com.govee.base_h71xx.sku_base.shop;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.govee.base_h71xx.sku_base.net.SkuNet;
import com.govee.mvvm.ext.BaseViewModelExtKt;
import com.govee.mvvm.network.AppException;
import com.govee.mvvm.network.BaseStatusResponse;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.ext.ExtKt;
import com.ihoment.base2app.util.HolderArg;
import com.ihoment.base2app.util.SingletonHolder4Arg;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSkuAccessoryMgr.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkuAccessoryMgr.kt\ncom/govee/base_h71xx/sku_base/shop/SkuAccessoryMgr\n+ 2 ScopeConfig.kt\ncom/govee/ctlchannel/utils/ScopeConfigKt\n*L\n1#1,63:1\n219#2,4:64\n*S KotlinDebug\n*F\n+ 1 SkuAccessoryMgr.kt\ncom/govee/base_h71xx/sku_base/shop/SkuAccessoryMgr\n*L\n55#1:64,4\n*E\n"})
/* loaded from: classes9.dex */
public final class SkuAccessoryMgr extends HolderArg<String> implements DefaultLifecycleObserver {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final Companion f79115g = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f79116c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<List<Accessory>> f79117d;

    @Nullable
    private Job f;

    public static final class Companion extends SingletonHolder4Arg<SkuAccessoryMgr, String> {

        /* renamed from: com.govee.base_h71xx.sku_base.shop.SkuAccessoryMgr$Companion$1, reason: invalid class name */
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, SkuAccessoryMgr> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(1, SkuAccessoryMgr.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final SkuAccessoryMgr invoke(String p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                return new SkuAccessoryMgr(p02, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            super(AnonymousClass1.INSTANCE);
        }
    }

    public /* synthetic */ SkuAccessoryMgr(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object c(String str, Continuation<? super BaseStatusResponse<Accessories>> continuation) {
        return ((SkuNet) Cache.get(SkuNet.class)).getAccessories(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(SkuAccessoryMgr skuAccessoryMgr, Accessories it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        skuAccessoryMgr.f79117d.postValue(it2.getAccessories());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(SkuAccessoryMgr skuAccessoryMgr, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        skuAccessoryMgr.f79117d.postValue(CollectionsKt.emptyList());
        return Unit.f141676a;
    }

    @NotNull
    public final MutableLiveData<List<Accessory>> d() {
        return this.f79117d;
    }

    @Nullable
    public final List<Accessory> e() {
        return this.f79117d.getValue();
    }

    @NotNull
    public final String f() {
        return this.f79116c;
    }

    public final void g() {
        List<Accessory> value = this.f79117d.getValue();
        if (value == null || value.isEmpty()) {
            Job job = this.f;
            if (ExtKt.isTrue(job != null ? Boolean.valueOf(job.isActive()) : null)) {
                Job job2 = this.f;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                this.f = null;
            }
            this.f = BaseViewModelExtKt.requestInGlobalScope$default(new SkuAccessoryMgr$queryAccessories$1(this, null), null, new Function1() { // from class: com.govee.base_h71xx.sku_base.shop.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkuAccessoryMgr.h(this.f79120c, (Accessories) obj);
                }
            }, new Function1() { // from class: com.govee.base_h71xx.sku_base.shop.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkuAccessoryMgr.i(this.f79121c, (AppException) obj);
                }
            }, null, null, null, 114, null);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        Job job = this.f;
        if (job != null && job.isActive()) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f = null;
    }

    private SkuAccessoryMgr(String str) {
        super(str);
        this.f79116c = str;
        this.f79117d = new MutableLiveData<>();
    }
}