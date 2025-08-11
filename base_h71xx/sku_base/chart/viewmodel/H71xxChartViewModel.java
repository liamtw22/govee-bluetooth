package com.govee.base_h71xx.sku_base.chart.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.govee.db.dao.AccountDatabase;
import com.govee.db.dao.H71xxModeChartDao;
import com.govee.home.account.config.AccountConfig;
import com.govee.mvvm.GeneralViewModel;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nH71xxChartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,267:1\n70#2,4:268\n*S KotlinDebug\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel\n*L\n217#1:268,4\n*E\n"})
/* loaded from: classes9.dex */
public final class H71xxChartViewModel extends GeneralViewModel<H71xxChartRepository> {

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f78975x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.chart.viewmodel.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H71xxChartViewModel.x();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final H71xxModeChartDao x() {
        return AccountDatabase.f86342b.c(AccountConfig.read().getAccountId()).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final H71xxModeChartDao y() {
        return (H71xxModeChartDao) this.f78975x.getValue();
    }

    public final void A(@NotNull String sku, @NotNull String device, @NotNull Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new H71xxChartViewModel$updateDataMergeMode$1(this, sku, device, callBack, null), 2, null);
    }

    public final void B(@NotNull String sku, @NotNull String device, @NotNull Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new H71xxChartViewModel$updateDataNew$1(this, sku, device, callBack, null), 2, null);
    }

    public final void C(@NotNull String sku, @NotNull String device, @NotNull Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        SafeLog.Companion companion = SafeLog.Companion;
        String strG = g();
        Intrinsics.checkNotNullExpressionValue(strG, "<get-TAG>(...)");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.e(strG, "--------->>>updatePm25Data");
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new H71xxChartViewModel$updatePm25Data$2(this, sku, device, callBack, null), 2, null);
    }

    public final void z(@NotNull String sku, @NotNull String device, @NotNull Function1<? super Boolean, Unit> callBack) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new H71xxChartViewModel$updateData$1(this, sku, device, callBack, null), 2, null);
    }
}