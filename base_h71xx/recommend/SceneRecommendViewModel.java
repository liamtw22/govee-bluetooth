package com.govee.base_h71xx.recommend;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.govee.base2home.analytics.ParamFixedValue;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.recommend.bean.AutoSceneRecommend;
import com.govee.base_h71xx.recommend.bean.EventAutoSceneRecommend;
import com.govee.base_h71xx.recommend.bean.EventTriggerDialogDismiss;
import com.govee.base_h71xx.utils.RecordUtilsKt;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.mvvm.GeneralViewModel;
import com.govee.mvvm.ext.BaseViewModelExtKt;
import com.govee.mvvm.network.AppException;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nSceneRecommendViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SceneRecommendViewModel.kt\ncom/govee/base_h71xx/recommend/SceneRecommendViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,136:1\n1#2:137\n18#3,4:138\n18#3,4:142\n1573#4:146\n1604#4,4:147\n1573#4:151\n1604#4,4:152\n1869#4:156\n1869#4,2:157\n1870#4:159\n*S KotlinDebug\n*F\n+ 1 SceneRecommendViewModel.kt\ncom/govee/base_h71xx/recommend/SceneRecommendViewModel\n*L\n111#1:138,4\n120#1:142,4\n42#1:146\n42#1:147,4\n63#1:151\n63#1:152,4\n66#1:156\n67#1:157,2\n66#1:159\n*E\n"})
/* loaded from: classes9.dex */
public final class SceneRecommendViewModel extends GeneralViewModel<SceneRecommendRepository> {

    @Nullable
    private String A;

    @Nullable
    private String B;
    private boolean G;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<List<AutoSceneRecommend>> f77779x = new MutableLiveData<>();

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<Boolean> f77780y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private final LiveData<Boolean> f77781z;

    public SceneRecommendViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.f77780y = mutableLiveData;
        this.f77781z = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(SceneRecommendViewModel sceneRecommendViewModel, Object obj) {
        sceneRecommendViewModel.f77780y.postValue(Boolean.TRUE);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(SceneRecommendViewModel sceneRecommendViewModel, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        UtlisKt.toast(it2.getErrorMsg());
        sceneRecommendViewModel.f77780y.postValue(Boolean.FALSE);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(SceneRecommendViewModel sceneRecommendViewModel, List list) {
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((AutoSceneRecommend) obj).setId(i2);
                arrayList.add(Unit.f141676a);
                i2 = i3;
            }
            sceneRecommendViewModel.f77779x.postValue(CollectionsKt.toMutableList((Collection) list));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(SceneRecommendViewModel sceneRecommendViewModel, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        UtlisKt.toast(it2.getErrorMsg());
        sceneRecommendViewModel.f77779x.postValue(new ArrayList());
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(SceneRecommendViewModel sceneRecommendViewModel, List list) {
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((AutoSceneRecommend) obj).setId(i2);
                arrayList.add(Unit.f141676a);
                i2 = i3;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                for (AutoSceneRecommend.Scence scence : ((AutoSceneRecommend) it2.next()).getScences()) {
                    String url = scence.getUrl();
                    scence.setItemType((url == null || url.length() == 0) ? 3 : scence.getVal().getHumidity() > 0 ? 2 : 1);
                }
            }
            sceneRecommendViewModel.f77779x.postValue(CollectionsKt.toMutableList((Collection) list));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(SceneRecommendViewModel sceneRecommendViewModel, AppException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        UtlisKt.toast(it2.getErrorMsg());
        sceneRecommendViewModel.f77779x.postValue(new ArrayList());
        return Unit.f141676a;
    }

    public static /* synthetic */ void loadAutoScenes$default(SceneRecommendViewModel sceneRecommendViewModel, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        sceneRecommendViewModel.M(str, z2);
    }

    public static /* synthetic */ void loadScenes$default(SceneRecommendViewModel sceneRecommendViewModel, String str, String str2, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        sceneRecommendViewModel.P(str, str2, z2);
    }

    public final void C(@NotNull AutoSceneRecommend.Scence item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String str = this.A;
        if (str != null) {
            RecordUtilsKt.recordUseCount(str, ParamFixedValue.rj);
        }
        SceneRecommendSpConfig.Companion.b().setAtoFlagRecommend(this.A, this.B, item);
        AutoSceneRecommend.PairVal val = item.getVal();
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(strG, "applyAutoParams " + hashCode() + ":" + KtExtKt.toJson(val));
        }
        EventAutoSceneRecommend.f77787b.a(val);
    }

    public final void D(@NotNull String sku, @NotNull String feedBackDes, int i2, int i3) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(feedBackDes, "feedBackDes");
        String str = this.A;
        if (str != null) {
            RecordUtilsKt.recordUseCount(str, ParamFixedValue.uj);
        }
        BaseViewModelExtKt.request$default(this, new SceneRecommendViewModel$applyRecommendFeedBack$2(this, sku, feedBackDes, i2, i3, null), null, new Function1() { // from class: com.govee.base_h71xx.recommend.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendViewModel.E(this.f77800c, obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.recommend.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendViewModel.F(this.f77802c, (AppException) obj);
            }
        }, true, null, null, null, null, 482, null);
    }

    public final void G(@Nullable String str, @Nullable String str2) {
        this.A = str;
        this.B = str2;
    }

    public final void H() {
        this.f77780y.setValue(Boolean.FALSE);
    }

    @NotNull
    public final MutableLiveData<List<AutoSceneRecommend>> I() {
        return this.f77779x;
    }

    @NotNull
    public final LiveData<Boolean> J() {
        return this.f77781z;
    }

    @Nullable
    public final String K() {
        return this.B;
    }

    @Nullable
    public final String L() {
        return this.A;
    }

    public final void M(@NotNull String sku, boolean z2) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        BaseViewModelExtKt.request$default(this, new SceneRecommendViewModel$loadAutoScenes$1(this, sku, null), null, new Function1() { // from class: com.govee.base_h71xx.recommend.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendViewModel.N(this.f77804c, (List) obj);
            }
        }, new Function1() { // from class: com.govee.base_h71xx.recommend.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SceneRecommendViewModel.O(this.f77806c, (AppException) obj);
            }
        }, z2, null, null, null, null, 482, null);
    }

    public final void P(@Nullable String str, @Nullable String str2, boolean z2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            this.f77779x.postValue(new ArrayList());
        } else {
            BaseViewModelExtKt.request$default(this, new SceneRecommendViewModel$loadScenes$1(this, str, str2, null), null, new Function1() { // from class: com.govee.base_h71xx.recommend.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SceneRecommendViewModel.Q(this.f77808c, (List) obj);
                }
            }, new Function1() { // from class: com.govee.base_h71xx.recommend.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SceneRecommendViewModel.R(this.f77810c, (AppException) obj);
                }
            }, z2, null, null, null, null, 482, null);
        }
    }

    public final void S(boolean z2) {
        if (z2 && this.G) {
            SafeLog.Companion companion = SafeLog.Companion;
            String strG = g();
            Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(strG, "makeDismiss true");
            }
            EventTriggerDialogDismiss.f77789b.a(true);
        }
    }

    public final void T(boolean z2) {
        this.G = z2;
    }

    public final void U(@Nullable String str) {
        this.B = str;
    }

    public final void V(@Nullable String str) {
        this.A = str;
    }
}