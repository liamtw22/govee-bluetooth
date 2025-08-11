package com.govee.base_h71xx.light71xx.delegate.adapter;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base2light.ble.scenes.CategoryV1;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.light71xx.delegate.bean.LightDiyModeUI;
import com.govee.base_h71xx.light71xx.delegate.bean.LightState;
import com.govee.base_h71xx.light71xx.delegate.bean.LightStateUIType;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.ui.component.ColorItemView;
import com.ihoment.base2app.util.ResUtil;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nLightStateModeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LightStateModeAdapter.kt\ncom/govee/base_h71xx/light71xx/delegate/adapter/LightStateModeAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,178:1\n295#2,2:179\n1869#2,2:186\n1#3:181\n37#4:182\n36#4,3:183\n*S KotlinDebug\n*F\n+ 1 LightStateModeAdapter.kt\ncom/govee/base_h71xx/light71xx/delegate/adapter/LightStateModeAdapter\n*L\n103#1:179,2\n122#1:186,2\n106#1:182\n106#1:183,3\n*E\n"})
/* loaded from: classes9.dex */
public final class LightStateModeAdapter extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f77432c = new Companion(null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f77433d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f77434e = 2;

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private List<LightDiyModeUI> f77435a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f77436b;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public interface ILightStateModeAdapterListener {
        @Nullable
        String getSceneName(int i2);
    }

    public /* synthetic */ class WhenMappings {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77437a;

        static {
            int[] iArr = new int[LightStateUIType.values().length];
            try {
                iArr[LightStateUIType.SCENE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightStateUIType.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LightStateUIType.DIY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77437a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStateModeAdapter(@Nullable List<LightDiyModeUI> list, @NotNull List<MultiItemEntity> data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.f77435a = list;
        addItemType(1, R.layout.h71xx_item_light_mode_state);
        addItemType(2, R.layout.h71xx_item_light_mode_state_child);
    }

    private final void c(LinearLayout linearLayout, Integer... numArr) {
        Integer num;
        Iterator it2 = ArraysKt.toList(numArr).iterator();
        while (it2.hasNext() && (num = (Integer) it2.next()) != null) {
            ColorItemView colorItemView = new ColorItemView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UtlisKt.getDp(24.0f), (int) UtlisKt.getDp(24.0f));
            layoutParams.setMarginStart((int) UtlisKt.getDp(7.0f));
            colorItemView.setLayoutParams(layoutParams);
            colorItemView.setInsideColor(num.intValue());
            if (num.intValue() == ResUtil.getColor(com.govee.ui.R.color.white)) {
                colorItemView.f(ResUtil.getColor(com.govee.ui.R.color.transparent), true, ResUtil.getColor(com.govee.ui.R.color.ui_color_block_normal_style_2_stroke));
            } else {
                int i2 = com.govee.ui.R.color.transparent;
                colorItemView.f(ResUtil.getColor(i2), false, ResUtil.getColor(i2));
            }
            linearLayout.addView(colorItemView);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseViewHolder holder, @NotNull MultiItemEntity item) {
        Object next;
        String strG;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 1) {
            View viewFindViewById = holder.itemView.findViewById(R.id.viewLine);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Ext4ViewKt.visibleByBoolean(viewFindViewById, holder.getLayoutPosition() != 0);
            ((TextView) holder.itemView.findViewById(R.id.tvTitle)).setText(((LightStateParentItem) item).getTitle());
            return;
        }
        if (itemViewType != 2) {
            return;
        }
        LightStateChildItem lightStateChildItem = (LightStateChildItem) item;
        holder.itemView.findViewById(R.id.parentView).setPadding(0, (int) UtlisKt.getDp(lightStateChildItem.getPadding()), 0, (int) UtlisKt.getDp(lightStateChildItem.getPadding()));
        TextView textView = (TextView) holder.itemView.findViewById(R.id.tvTitle);
        textView.setText(lightStateChildItem.getStateInfo().getStateName());
        textView.setTextSize(2, lightStateChildItem.getTextSize());
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.tvMode);
        LinearLayout linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.llColor);
        linearLayout.removeAllViews();
        LightState lightStateBean = lightStateChildItem.getLightStateBean();
        int i2 = WhenMappings.f77437a[lightStateBean.getLightMode().ordinal()];
        String str = "";
        if (i2 == 1) {
            CategoryV1.SceneV1 scene = lightStateBean.getLightScene().getScene();
            String str2 = scene != null ? scene.sceneName : null;
            if (str2 != null) {
                textView2.setText(str2);
                textView2.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_296_textColor));
                return;
            } else if (this.f77436b) {
                textView2.setText(ResUtil.getString(com.govee.ui.R.string.app_load_fail));
                textView2.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_5_2_textColor));
                return;
            } else {
                textView2.setText("");
                textView2.setTextColor(ResUtil.getColor(com.govee.ui.R.color.font_style_296_textColor));
                return;
            }
        }
        if (i2 == 2) {
            textView2.setText("");
            Intrinsics.checkNotNull(linearLayout);
            c(linearLayout, Integer.valueOf(lightStateBean.getLightColor().getColor()));
            return;
        }
        if (i2 != 3) {
            textView2.setText("");
            return;
        }
        List<LightDiyModeUI> list = this.f77435a;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    if (lightStateBean.getLightDiy().getDiyMode() == ((LightDiyModeUI) next).e()) {
                        break;
                    }
                }
            }
            LightDiyModeUI lightDiyModeUI = (LightDiyModeUI) next;
            if (lightDiyModeUI != null && (strG = lightDiyModeUI.g()) != null) {
                str = strG;
            }
        }
        textView2.setText(str);
        List<Integer> diyColorList = lightStateBean.getLightDiy().getDiyColorList();
        List<Integer> list2 = diyColorList.isEmpty() ? null : diyColorList;
        if (list2 != null) {
            Intrinsics.checkNotNull(linearLayout);
            Integer[] numArr = (Integer[]) list2.toArray(new Integer[0]);
            c(linearLayout, (Integer[]) Arrays.copyOf(numArr, numArr.length));
        }
    }

    public final boolean b() {
        return this.f77436b;
    }

    public final void d(boolean z2) {
        this.f77436b = z2;
    }
}