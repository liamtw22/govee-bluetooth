package com.govee.base_h71xx.light71xx.delegate.dialog;

import android.view.View;
import com.govee.cubeview.ShapeExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nShapeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShapeExt.kt\ncom/govee/cubeview/ShapeExtKt$clickNoRepeat$1\n+ 2 DiyModeEffectDialog.kt\ncom/govee/base_h71xx/light71xx/delegate/dialog/DiyModeEffectDialog\n*L\n1#1,36:1\n92#2,2:37\n*E\n"})
/* loaded from: classes9.dex */
public final class DiyModeEffectDialog$initRecycleView$lambda$7$$inlined$clickNoRepeat$default$1 implements View.OnClickListener {

    /* renamed from: c */
    final /* synthetic */ long f77482c;

    /* renamed from: d */
    final /* synthetic */ DiyModeEffectDialog f77483d;

    public DiyModeEffectDialog$initRecycleView$lambda$7$$inlined$clickNoRepeat$default$1(long j2, DiyModeEffectDialog diyModeEffectDialog) {
        j2 = j2;
        this = diyModeEffectDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ShapeExtKt.getLastClickTime() == 0 || jCurrentTimeMillis - ShapeExtKt.getLastClickTime() >= j2) {
                ShapeExtKt.setLastClickTime(jCurrentTimeMillis);
                Intrinsics.checkNotNull(view);
                this.hide();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}