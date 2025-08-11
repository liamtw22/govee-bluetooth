package com.govee.base_h71xx.light71xx.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ac.diy.v1.ViewDiySubEffect;
import com.govee.base2light.following.net.OneParamCallback;
import com.govee.base2light.widget.diy.widget.ViewEffectList;
import com.govee.base_h71xx.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nDiyModeView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiyModeView.kt\ncom/govee/base_h71xx/light71xx/view/DiyModeView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1869#2,2:147\n1878#2,3:149\n1869#2,2:152\n*S KotlinDebug\n*F\n+ 1 DiyModeView.kt\ncom/govee/base_h71xx/light71xx/view/DiyModeView\n*L\n76#1:147,2\n91#1:149,3\n104#1:152,2\n*E\n"})
/* loaded from: classes9.dex */
public final class DiyModeView extends ConstraintLayout {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private ViewEffectList f77632c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private ViewDiySubEffect f77633d;
    private boolean f;

    /* renamed from: g, reason: collision with root package name */
    private int f77634g;

    /* renamed from: p, reason: collision with root package name */
    private int f77635p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> f77636v;

    /* renamed from: w, reason: collision with root package name */
    private List<DiyBean> f77637w;

    @Keep
    public static final class DiyBean {
        private int modeCode;
        private int modeCodeRes;

        @Nullable
        private int[] subCodeArray;

        @Nullable
        private int[] subCodeResIdArray;

        public DiyBean() {
            this(0, 0, null, null, 15, null);
        }

        public final int getModeCode() {
            return this.modeCode;
        }

        public final int getModeCodeRes() {
            return this.modeCodeRes;
        }

        @Nullable
        public final int[] getSubCodeArray() {
            return this.subCodeArray;
        }

        @Nullable
        public final int[] getSubCodeResIdArray() {
            return this.subCodeResIdArray;
        }

        public final void setModeCode(int i2) {
            this.modeCode = i2;
        }

        public final void setModeCodeRes(int i2) {
            this.modeCodeRes = i2;
        }

        public final void setSubCodeArray(@Nullable int[] iArr) {
            this.subCodeArray = iArr;
        }

        public final void setSubCodeResIdArray(@Nullable int[] iArr) {
            this.subCodeResIdArray = iArr;
        }

        public DiyBean(int i2, int i3, @Nullable int[] iArr, @Nullable int[] iArr2) {
            this.modeCode = i2;
            this.modeCodeRes = i3;
            this.subCodeArray = iArr;
            this.subCodeResIdArray = iArr2;
        }

        public /* synthetic */ DiyBean(int i2, int i3, int[] iArr, int[] iArr2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? null : iArr, (i5 & 8) != 0 ? null : iArr2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiyModeView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(DiyModeView diyModeView, int i2) {
        if (diyModeView.f) {
            diyModeView.f77635p = i2;
        } else {
            diyModeView.f77634g = i2;
        }
        Function2<? super Integer, ? super Integer, Unit> function2 = diyModeView.f77636v;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(diyModeView.f77634g), Integer.valueOf(diyModeView.f77635p));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(DiyModeView diyModeView, int i2) {
        diyModeView.e(i2);
    }

    private final void e(int i2) {
        List<DiyBean> list = this.f77637w;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
            list = null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            DiyBean diyBean = (DiyBean) it2.next();
            if (diyBean.getModeCodeRes() == i2) {
                this.f77634g = diyBean.getModeCode();
                int[] subCodeArray = diyBean.getSubCodeArray();
                int i3 = 0;
                if (subCodeArray != null) {
                    if (!(subCodeArray.length == 0)) {
                        int[] subCodeArray2 = diyBean.getSubCodeArray();
                        Intrinsics.checkNotNull(subCodeArray2);
                        i3 = subCodeArray2[0];
                    }
                }
                this.f77635p = i3;
                f(diyBean);
                this.f77632c.f(i2);
            }
        }
        Function2<? super Integer, ? super Integer, Unit> function2 = this.f77636v;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.f77634g), Integer.valueOf(this.f77635p));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void f(com.govee.base_h71xx.light71xx.view.DiyModeView.DiyBean r6) {
        /*
            r5 = this;
            boolean r0 = r5.f
            if (r0 == 0) goto L7
            int r0 = r5.f77635p
            goto L9
        L7:
            int r0 = r5.f77634g
        L9:
            com.govee.base2light.ac.diy.v1.ViewDiySubEffect r1 = r5.f77633d
            int[] r2 = r6.getSubCodeArray()
            int[] r3 = r6.getSubCodeResIdArray()
            r4 = 1
            r1.l(r2, r3, r0, r4)
            com.govee.base2light.ac.diy.v1.ViewDiySubEffect r1 = r5.f77633d
            r1.j(r0)
            int[] r6 = r6.getSubCodeArray()
            r0 = 0
            if (r6 == 0) goto L2d
            int r6 = r6.length
            if (r6 != 0) goto L28
            r6 = r4
            goto L29
        L28:
            r6 = r0
        L29:
            r6 = r6 ^ r4
            if (r6 != r4) goto L2d
            goto L2e
        L2d:
            r4 = r0
        L2e:
            com.govee.base2light.ac.diy.v1.ViewDiySubEffect r6 = r5.f77633d
            com.govee.base2kt.ext.Ext4ViewKt.visibleByBoolean(r6, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.light71xx.view.DiyModeView.f(com.govee.base_h71xx.light71xx.view.DiyModeView$DiyBean):void");
    }

    public final void g(boolean z2, @NotNull List<DiyBean> list, int i2, int i3) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f77637w = list;
        this.f = z2;
        this.f77634g = i2;
        this.f77635p = i3;
        int i5 = 0;
        int modeCodeRes = -1;
        List<DiyBean> list2 = null;
        if (z2) {
            Ext4ViewKt.visibleByBoolean(this.f77632c, true);
            ArrayList arrayList = new ArrayList();
            List<DiyBean> list3 = this.f77637w;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataList");
            } else {
                list2 = list3;
            }
            for (DiyBean diyBean : list2) {
                arrayList.add(Integer.valueOf(diyBean.getModeCodeRes()));
                if (diyBean.getModeCode() == i2) {
                    f(diyBean);
                    modeCodeRes = diyBean.getModeCodeRes();
                }
            }
            this.f77632c.p(false, arrayList, Integer.valueOf(modeCodeRes));
            return;
        }
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
            list = null;
        }
        int[] iArr = new int[list.size()];
        List<DiyBean> list4 = this.f77637w;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
            list4 = null;
        }
        int[] iArr2 = new int[list4.size()];
        List<DiyBean> list5 = this.f77637w;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataList");
        } else {
            list2 = list5;
        }
        for (Object obj : list2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DiyBean diyBean2 = (DiyBean) obj;
            iArr[i5] = diyBean2.getModeCode();
            iArr2[i5] = diyBean2.getModeCodeRes();
            i5 = i6;
        }
        f(new DiyBean(-1, -1, iArr, iArr2));
    }

    @Nullable
    public final Function2<Integer, Integer, Unit> getChangeModeListener() {
        return this.f77636v;
    }

    public final void setChangeModeListener(@Nullable Function2<? super Integer, ? super Integer, Unit> function2) {
        this.f77636v = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiyModeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DiyModeView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiyModeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.h71xx_layout_light_mode, (ViewGroup) this, true);
        this.f77633d = (ViewDiySubEffect) findViewById(R.id.subEffect);
        this.f77632c = (ViewEffectList) findViewById(R.id.effectListLayout);
        this.f77633d.setSubChangeListener(new ViewDiySubEffect.SubChangeListener() { // from class: com.govee.base_h71xx.light71xx.view.e
            @Override // com.govee.base2light.ac.diy.v1.ViewDiySubEffect.SubChangeListener
            public final void changeSub(int i3) {
                DiyModeView.c(this.f77672a, i3);
            }
        });
        this.f77632c.setChangeEffectCallback(new OneParamCallback() { // from class: com.govee.base_h71xx.light71xx.view.f
            @Override // com.govee.base2light.following.net.OneParamCallback
            public final void callback(Object obj) {
                DiyModeView.d(this.f77673a, ((Integer) obj).intValue());
            }
        });
    }
}