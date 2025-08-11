package com.govee.base_h71xx.wifi;

import com.govee.base2home.custom.ClearPwdEditText;
import com.govee.base2home.sku.WifiPswConfig;
import com.govee.base2light.databinding.B2lightAcWifiChooseBinding;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nBaseWifiConfigActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity$initEvent$1$3\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,1235:1\n108#2:1236\n80#2,22:1237\n*S KotlinDebug\n*F\n+ 1 BaseWifiConfigActivity.kt\ncom/govee/base_h71xx/wifi/BaseWifiConfigActivity$initEvent$1$3\n*L\n341#1:1236\n341#1:1237,22\n*E\n"})
/* loaded from: classes9.dex */
public final class BaseWifiConfigActivity$initEvent$1$3 implements ClearPwdEditText.OnChangeListener {

    /* renamed from: b */
    final /* synthetic */ B2lightAcWifiChooseBinding f79299b;

    BaseWifiConfigActivity$initEvent$1$3(B2lightAcWifiChooseBinding b2lightAcWifiChooseBinding) {
        b2lightAcWifiChooseBindingN1 = b2lightAcWifiChooseBinding;
    }

    @Override // com.govee.base2home.custom.ClearPwdEditText.OnChangeListener
    public void onFocusChange(ClearPwdEditText clearPwdEditText, boolean z2) {
        Intrinsics.checkNotNullParameter(clearPwdEditText, "clearPwdEditText");
        if (z2 && this.f79298a.S == UIType.wifi_choose_other) {
            String string = b2lightAcWifiChooseBindingN1.G.getText().toString();
            int length = string.length() - 1;
            int i2 = 0;
            boolean z5 = false;
            while (i2 <= length) {
                boolean z6 = Intrinsics.compare((int) string.charAt(!z5 ? i2 : length), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z6) {
                    i2++;
                } else {
                    z5 = true;
                }
            }
            b2lightAcWifiChooseBindingN1.L.o(WifiPswConfig.read().getSavePsw(string.subSequence(i2, length + 1).toString()));
        }
    }

    @Override // com.govee.base2home.custom.ClearPwdEditText.OnChangeListener
    public void onPwdShowChange(ClearPwdEditText clearPwdEditText, boolean z2) {
        Intrinsics.checkNotNullParameter(clearPwdEditText, "clearPwdEditText");
    }
}