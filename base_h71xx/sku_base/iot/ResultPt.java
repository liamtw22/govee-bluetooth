package com.govee.base_h71xx.sku_base.iot;

import androidx.annotation.Keep;
import com.govee.base2home.util.Encode;
import com.govee.base2light.ble.BleUtil;
import com.ihoment.base2app.infra.LogInfra;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@SourceDebugExtension({"SMAP\nResultPt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultPt.kt\ncom/govee/base_h71xx/sku_base/iot/ResultPt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1869#2,2:42\n*S KotlinDebug\n*F\n+ 1 ResultPt.kt\ncom/govee/base_h71xx/sku_base/iot/ResultPt\n*L\n22#1:42,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ResultPt {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String TAG = "ResultPt";

    @Nullable
    private List<String> command;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Nullable
    public final List<String> getCommand() {
        return this.command;
    }

    @NotNull
    public final List<byte[]> getPtBytes() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.command;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    byte[] bArrDecryByBase64 = Encode.decryByBase64((String) it2.next());
                    if (bArrDecryByBase64 != null) {
                        if (LogInfra.openLog()) {
                            LogInfra.Log.i(TAG, "getPtBytes() commandBytes = " + BleUtil.bytesToHexString(bArrDecryByBase64));
                        }
                        arrayList.add(bArrDecryByBase64);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void setCommand(@Nullable List<String> list) {
        this.command = list;
    }
}