package com.govee.base_h71xx.sku_base.chart;

import com.govee.base2newth.db.DbController;
import com.govee.ui.R;
import com.ihoment.base2app.util.CaughtRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ThChartDetailAc$dataOver$2 extends CaughtRunnable {
    ThChartDetailAc$dataOver$2() {
    }

    @Override // com.ihoment.base2app.util.CaughtRunnable
    protected void runSafe() {
        String str = this.f78837c.G;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str = null;
        }
        String str3 = this.f78837c.H;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            str3 = null;
        }
        long jQueryValidDataLength = DbController.queryValidDataLength(str, str3);
        String str4 = this.f78837c.G;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sku");
            str4 = null;
        }
        String str5 = this.f78837c.H;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
        } else {
            str2 = str5;
        }
        this.f78837c.A1((DbController.queryLastValidTime(str4, str2) > this.f78837c.m1 || jQueryValidDataLength > this.f78837c.l1) ? R.string.hint_fresh_done : R.string.temhum_data_sync_suc_no_new);
    }
}