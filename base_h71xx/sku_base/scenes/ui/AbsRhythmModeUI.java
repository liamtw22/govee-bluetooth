package com.govee.base_h71xx.sku_base.scenes.ui;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base2home.iot.AbsCmd;
import com.govee.base2home.iot.Write;
import com.govee.base2home.scenes.model.DeviceModel;
import com.govee.base2home.util.Encode;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ble.controller.AbsController;
import com.govee.base2light.rhythm.BlueMsg;
import com.govee.base2light.rhythm.RhyRule;
import com.govee.base2light.rhythm.ui.AbsRhythmUI;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemRhythmGearBinding;
import com.govee.base_h71xx.sku_base.scenes.ui.AbsRhythmModeUI;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nAbsRhythmModeUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsRhythmModeUI.kt\ncom/govee/base_h71xx/sku_base/scenes/ui/AbsRhythmModeUI\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,257:1\n1#2:258\n18#3,4:259\n18#3,4:263\n*S KotlinDebug\n*F\n+ 1 AbsRhythmModeUI.kt\ncom/govee/base_h71xx/sku_base/scenes/ui/AbsRhythmModeUI\n*L\n138#1:259,4\n144#1:263,4\n*E\n"})
/* loaded from: classes9.dex */
public abstract class AbsRhythmModeUI extends AbsRhythmUI {

    @Nullable
    private final String L;

    @Nullable
    private ConstraintLayout M;

    @Nullable
    private RecyclerView N;

    @Nullable
    private TextView P;
    private int Q;

    @NotNull
    private final List<IModeInfo> R;

    @NotNull
    private final Lazy S;

    @Nullable
    private Function2<? super Integer, ? super Boolean, Unit> T;

    @SourceDebugExtension({"SMAP\nAbsRhythmModeUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsRhythmModeUI.kt\ncom/govee/base_h71xx/sku_base/scenes/ui/AbsRhythmModeUI$Adapter\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n*L\n1#1,257:1\n18#2,4:258\n*S KotlinDebug\n*F\n+ 1 AbsRhythmModeUI.kt\ncom/govee/base_h71xx/sku_base/scenes/ui/AbsRhythmModeUI$Adapter\n*L\n226#1:258,4\n*E\n"})
    public static final class Adapter extends BaseQuickAdapter<IModeInfo, BaseDataBindingHolder<H71xxItemRhythmGearBinding>> {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private Function1<? super Integer, Unit> f79107a;

        /* renamed from: b, reason: collision with root package name */
        private int f79108b;

        public Adapter() {
            super(R.layout.h71xx_item_rhythm_gear, null, 2, null);
            this.f79108b = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(BaseDataBindingHolder baseDataBindingHolder, Adapter adapter) {
            if (baseDataBindingHolder.getLayoutPosition() != adapter.f79108b) {
                int layoutPosition = baseDataBindingHolder.getLayoutPosition();
                adapter.f79108b = layoutPosition;
                Function1<? super Integer, Unit> function1 = adapter.f79107a;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(layoutPosition));
                }
                adapter.notifyDataSetChanged();
            }
            return Unit.f141676a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        @SuppressLint({"NotifyDataSetChanged"})
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void convert(@NotNull final BaseDataBindingHolder<H71xxItemRhythmGearBinding> holder, @NotNull IModeInfo item) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(item, "item");
            if (-1 == getItemPosition(item)) {
                return;
            }
            SafeLog.Companion companion = SafeLog.Companion;
            String str = AbsRhythmUI.B;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p$s-2052918244(...)");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.d(str, "convert: " + this.f79108b);
            }
            H71xxItemRhythmGearBinding h71xxItemRhythmGearBinding = (H71xxItemRhythmGearBinding) holder.getDataBinding();
            if (h71xxItemRhythmGearBinding != null) {
                h71xxItemRhythmGearBinding.f77204c.setText(item.getStrValue());
                h71xxItemRhythmGearBinding.f77204c.setSelected(holder.getLayoutPosition() == this.f79108b);
                TextView tvGear = h71xxItemRhythmGearBinding.f77204c;
                Intrinsics.checkNotNullExpressionValue(tvGear, "tvGear");
                Ext4ViewKt.clickDelay$default(tvGear, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.scenes.ui.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbsRhythmModeUI.Adapter.c(holder, this);
                    }
                }, 1, null);
                h71xxItemRhythmGearBinding.executePendingBindings();
            }
        }

        public final int d() {
            return this.f79108b;
        }

        public final void e(@NotNull Function1<? super Integer, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f79107a = listener;
        }

        public final void f(int i2) {
            this.f79108b = i2;
        }
    }

    public interface IModeInfo {
        int getGearModeValue();

        int getModeByteValue();

        @NotNull
        String getStrValue();
    }

    public /* synthetic */ AbsRhythmModeUI(AppCompatActivity appCompatActivity, DeviceModel deviceModel, AbsRhythmUI.OnSelectChangeListener onSelectChangeListener, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, deviceModel, onSelectChangeListener, (i2 & 8) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Adapter B() {
        return new Adapter();
    }

    private final Adapter C() {
        return (Adapter) this.S.getValue();
    }

    private final void I(View view) {
        RecyclerView.ItemAnimator itemAnimator;
        C().e(new Function1() { // from class: com.govee.base_h71xx.sku_base.scenes.ui.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbsRhythmModeUI.J(this.f79111c, ((Integer) obj).intValue());
            }
        });
        RecyclerView recyclerView = this.N;
        if (recyclerView != null && (itemAnimator = recyclerView.getItemAnimator()) != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView recyclerView2 = this.N;
        if (recyclerView2 != null) {
            final AppCompatActivity appCompatActivity = this.f136506c;
            recyclerView2.setLayoutManager(new GridLayoutManager(appCompatActivity) { // from class: com.govee.base_h71xx.sku_base.scenes.ui.AbsRhythmModeUI$initRecyclerView$2
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    return false;
                }
            });
        }
        RecyclerView recyclerView3 = this.N;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(C());
        }
        this.R.addAll(H());
        R(this.Q, false);
        C().setList(this.R);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = AbsRhythmUI.B;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "initRecyclerView selectedPos:" + this.Q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(AbsRhythmModeUI absRhythmModeUI, int i2) {
        absRhythmModeUI.Q = i2;
        Function2<? super Integer, ? super Boolean, Unit> function2 = absRhythmModeUI.T;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i2), Boolean.valueOf(absRhythmModeUI.f66654x));
        }
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(AbsRhythmModeUI absRhythmModeUI, boolean z2) {
        RecyclerView recyclerView = absRhythmModeUI.N;
        if (recyclerView != null) {
            Ext4ViewKt.visibleByBoolean(recyclerView, z2);
        }
    }

    public static Unit y(AbsRhythmModeUI absRhythmModeUI) {
        if (absRhythmModeUI.f66654x && absRhythmModeUI.m()) {
            absRhythmModeUI.v(false);
            AbsRhythmUI.OnSelectChangeListener onSelectChangeListener = absRhythmModeUI.f66655y;
            if (onSelectChangeListener != null) {
                onSelectChangeListener.onSelectChange(absRhythmModeUI, false);
            }
        } else {
            absRhythmModeUI.v(true);
            AbsRhythmUI.OnSelectChangeListener onSelectChangeListener2 = absRhythmModeUI.f66655y;
            if (onSelectChangeListener2 != null) {
                onSelectChangeListener2.onSelectChange(absRhythmModeUI, true);
            }
        }
        return Unit.f141676a;
    }

    @NotNull
    public final List<IModeInfo> D() {
        return this.R;
    }

    @Nullable
    public final Function2<Integer, Boolean, Unit> E() {
        return this.T;
    }

    @Nullable
    public final String F() {
        return this.L;
    }

    public final int G() {
        return this.Q;
    }

    @NotNull
    public abstract List<IModeInfo> H();

    @Nullable
    public abstract AbsController K();

    @Nullable
    public BlueMsg L() {
        AbsController absControllerK = K();
        if (absControllerK == null || !absControllerK.isWrite()) {
            return null;
        }
        BlueMsg blueMsg = new BlueMsg();
        blueMsg.type = "mode";
        blueMsg.bleCmd = Encode.encryptByBase64(absControllerK.getValue());
        AbsController absControllerN = N();
        if (absControllerN != null) {
            blueMsg.secretCodeCmd = Encode.encryptByBase64(absControllerN.getValue());
        }
        return blueMsg;
    }

    @Nullable
    public abstract AbsCmd M();

    @Nullable
    protected AbsController N() {
        return null;
    }

    public int O(int i2) {
        int i3 = i2 / 1000;
        int i5 = i2 % 1000;
        if (i3 != 1) {
            if (i3 != 3) {
                return i3 != 9 ? 0 : 3;
            }
            return 4;
        }
        if (i5 != 1) {
            return i5 != 2 ? 2 : 1;
        }
        return 0;
    }

    public final void P(@Nullable Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.T = function2;
    }

    public final void Q(int i2) {
        this.Q = i2;
    }

    public final void R(int i2, boolean z2) {
        this.Q = i2;
        C().f(i2);
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = AbsRhythmUI.B;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "updateData pos:" + i2);
        }
        if (z2) {
            v(true);
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void l(@Nullable RhyRule rhyRule) {
        if (rhyRule != null) {
            if (!rhyRule.containsModeRule()) {
                rhyRule = null;
            }
            if (rhyRule != null) {
                R(O(rhyRule.getModeValue()), true);
            }
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    public boolean m() {
        return true;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    public void r(@Nullable RhyRule rhyRule) {
        IModeInfo iModeInfo = this.R.get(this.Q);
        int modeByteValue = iModeInfo.getModeByteValue();
        if (rhyRule != null) {
            rhyRule.addModeRule(L(), Write.getWriteMsg4Transaction(M()), modeByteValue, iModeInfo.getGearModeValue());
        }
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    public boolean t() {
        return false;
    }

    @Override // com.govee.base2light.rhythm.ui.AbsRhythmUI
    @SuppressLint({"NotifyDataSetChanged"})
    public void w() {
        String str;
        final boolean z2 = this.f66654x;
        ConstraintLayout constraintLayout = this.M;
        if (constraintLayout != null) {
            constraintLayout.setSelected(z2);
        }
        TextView textView = this.P;
        if (textView != null) {
            Ext4ViewKt.visibleByBoolean(textView, (!z2 || (str = this.L) == null || str.length() == 0) ? false : true);
        }
        if (z2) {
            C().f(this.Q);
            C().notifyDataSetChanged();
        }
        Function2<? super Integer, ? super Boolean, Unit> function2 = this.T;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(this.Q), Boolean.valueOf(this.f66654x));
        }
        RecyclerView recyclerView = this.N;
        if (recyclerView != null) {
            recyclerView.postDelayed(new Runnable() { // from class: com.govee.base_h71xx.sku_base.scenes.ui.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbsRhythmModeUI.S(this.f79109c, z2);
                }
            }, z2 ? 40L : 0L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRhythmModeUI(@NotNull AppCompatActivity ac, @NotNull DeviceModel deviceModel, @NotNull AbsRhythmUI.OnSelectChangeListener onSelectChangeListener, @Nullable String str) {
        super(ac, R.layout.h71xx_component_rhythm_gear, deviceModel, onSelectChangeListener);
        Intrinsics.checkNotNullParameter(ac, "ac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(onSelectChangeListener, "onSelectChangeListener");
        this.L = str;
        this.R = new ArrayList();
        this.S = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.scenes.ui.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbsRhythmModeUI.B();
            }
        });
        View view = this.f136507d;
        if (view != null) {
            this.M = (ConstraintLayout) view.findViewById(R.id.itemView);
            this.N = (RecyclerView) view.findViewById(R.id.rvGear);
            TextView textView = (TextView) view.findViewById(R.id.mode_remind);
            this.P = textView;
            if (textView != null) {
                Ext4ViewKt.visibleByBoolean(textView, !TextUtils.isEmpty(str));
            }
            TextView textView2 = this.P;
            if (textView2 != null) {
                textView2.setText(str == null ? "" : str);
            }
            ConstraintLayout constraintLayout = this.M;
            if (constraintLayout != null) {
                Ext4ViewKt.clickDelay$default(constraintLayout, 0L, new Function0() { // from class: com.govee.base_h71xx.sku_base.scenes.ui.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AbsRhythmModeUI.y(this.f79112c);
                    }
                }, 1, null);
            }
            I(view);
        }
    }
}