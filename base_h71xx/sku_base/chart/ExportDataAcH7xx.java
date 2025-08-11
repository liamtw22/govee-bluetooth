package com.govee.base_h71xx.sku_base.chart;

import android.app.Activity;
import com.govee.base2home.analytics.AnalyticsRecorder;
import com.govee.base2home.analytics.ParamKey;
import com.govee.base2home.temUnit.TemUnitConfig;
import com.govee.base2newth.net.DataExportRequest;
import com.govee.base2newth.net.DataExportResponse;
import com.govee.base2newth.net.IThNet;
import com.govee.ui.ac.AbsExportDataAc;
import com.ihoment.base2app.Cache;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.network.ErrorResponse;
import com.ihoment.base2app.network.Network;
import com.ihoment.base2app.util.JumpUtil;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nExportDataAcH7xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportDataAcH7xx.kt\ncom/govee/base_h71xx/sku_base/chart/ExportDataAcH7xx\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,80:1\n18#2,4:81\n*S KotlinDebug\n*F\n+ 1 ExportDataAcH7xx.kt\ncom/govee/base_h71xx/sku_base/chart/ExportDataAcH7xx\n*L\n54#1:81,4\n*E\n"})
/* loaded from: classes9.dex */
public final class ExportDataAcH7xx extends AbsExportDataAc {

    @NotNull
    public static final Companion Q = new Companion(null);

    @NotNull
    private final Integer[] P = {1, 15, 30, 60, 120, 240, 360, 480, 720};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@Nullable Activity activity, @Nullable String str, @Nullable String str2) {
            JumpUtil.jumpWithBundle(activity, ExportDataAcH7xx.class, AbsExportDataAc.k2(str, str2));
        }

        private Companion() {
        }
    }

    @Override // com.govee.ui.ac.AbsExportDataAc
    protected void T1(@Nullable List<String> list, int i2, long j2, long j3, boolean z2) {
        o2();
        DataExportRequest dataExportRequest = new DataExportRequest(this.f25754x.createTransaction(), list, i2, j2, j3, this.f135959z, this.f135958y, TemUnitConfig.read().isTemUnitFah(this.f135958y), z2);
        ((IThNet) Cache.get(IThNet.class)).dataExport(dataExportRequest).enqueue(new Network.IHCallBack(dataExportRequest));
    }

    @Override // com.govee.ui.ac.AbsExportDataAc
    @Nullable
    protected Integer[] a2() {
        return this.P;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDataExportResponse(@NotNull DataExportResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (this.f25754x.isMyTransaction(response)) {
            boolean zIsExportAll = response.getRequest().isExportAll();
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f26536c;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(TAG, "onDataExportResponse() exportAll = " + zIsExportAll);
            }
            if (zIsExportAll) {
                AnalyticsRecorder.getInstance().f("use_count", ParamKey.f27135b1, "success");
            }
            z1(response.message);
            c2();
        }
    }

    @Override // com.govee.ui.ac.AbsExportDataAc, com.govee.base2home.AbsNetActivity
    protected void onErrorResponse(@Nullable ErrorResponse errorResponse) {
        super.onErrorResponse(errorResponse);
        c2();
    }

    @Override // com.govee.ui.ac.AbsExportDataAc
    protected boolean q2() {
        return false;
    }
}