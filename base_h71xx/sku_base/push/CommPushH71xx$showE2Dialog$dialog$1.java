package com.govee.base_h71xx.sku_base.push;

import android.app.Activity;
import com.govee.base2home.community.feedback.FbAcJump;
import com.govee.base_h71xx.base.dialog.ConfirmDialog;

/* loaded from: classes9.dex */
public final class CommPushH71xx$showE2Dialog$dialog$1 implements ConfirmDialog.DoneListener {

    /* renamed from: a */
    final /* synthetic */ Activity f79094a;

    /* renamed from: b */
    final /* synthetic */ String f79095b;

    CommPushH71xx$showE2Dialog$dialog$1(Activity activity, String str) {
        topActivity = activity;
        str = str;
    }

    @Override // com.govee.base_h71xx.base.dialog.ConfirmDialog.DoneListener
    public void done() {
        FbAcJump.jumpFbAc(topActivity, true, str);
    }
}