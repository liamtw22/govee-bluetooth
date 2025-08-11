package com.govee.base_h71xx.light71xx.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.govee.base2kt.ext.Ext4NumberKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.base.fragment.BaseVmDbFragment;
import com.govee.base_h71xx.databinding.H71xxFragmentNightlightDefaultBinding;
import com.govee.base_h71xx.light71xx.repository.ModelProvider;
import com.govee.base_h71xx.light71xx.view.NlDefaultFragment;
import com.govee.base_h71xx.light71xx.viewModel.NightLightMergeVM;
import com.govee.base_h71xx.utils.decoration.GridSpacingItemDecoration;
import com.ihoment.base2app.ui.view.AlignImageSpan;
import com.ihoment.base2app.util.ResUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class NlDefaultFragment extends BaseVmDbFragment<NightLightMergeVM, H71xxFragmentNightlightDefaultBinding> {

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public static final Companion f77650y = new Companion(null);

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    private String f77651w = "NightLight";

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f77652x = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.light71xx.view.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NlDefaultFragment.S();
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NlDefaultFragment a() {
            Bundle bundle = new Bundle();
            NlDefaultFragment nlDefaultFragment = new NlDefaultFragment();
            nlDefaultFragment.setArguments(bundle);
            return nlDefaultFragment;
        }

        private Companion() {
        }
    }

    public static final class TableItem {

        /* renamed from: a, reason: collision with root package name */
        @Nullable
        private final SpannableString f77653a;

        /* renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f77654b;

        public TableItem() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Nullable
        public final SpannableString a() {
            return this.f77653a;
        }

        @Nullable
        public final String b() {
            return this.f77654b;
        }

        public TableItem(@Nullable SpannableString spannableString, @Nullable String str) {
            this.f77653a = spannableString;
            this.f77654b = str;
        }

        public /* synthetic */ TableItem(SpannableString spannableString, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : spannableString, (i2 & 2) != 0 ? null : str);
        }
    }

    private final SpannableString P(int i2, String str) {
        Drawable drawable = ResUtil.getDrawable(i2);
        Intrinsics.checkNotNull(drawable);
        AlignImageSpan alignImageSpan = new AlignImageSpan(drawable, 1);
        alignImageSpan.setBounds(0, 0, Ext4NumberKt.getDp4Int(12.0f), Ext4NumberKt.getDp4Int(12.0f));
        String str2 = "  " + str;
        SpannableString spannableString = new SpannableString(str2);
        spannableString.setSpan(alignImageSpan, 0, 1, 33);
        spannableString.setSpan(new ForegroundColorSpan(ResUtil.getColor(i2)), 1, str2.length(), 33);
        return spannableString;
    }

    private final NlDefaultFragment$mAdapter$2$1 Q() {
        return (NlDefaultFragment$mAdapter$2$1) this.f77652x.getValue();
    }

    private final void R() {
        H71xxFragmentNightlightDefaultBinding h71xxFragmentNightlightDefaultBindingK = K();
        h71xxFragmentNightlightDefaultBindingK.f77130d.setLayoutManager(new GridLayoutManager(getContext(), 3));
        h71xxFragmentNightlightDefaultBindingK.f77130d.addItemDecoration(new GridSpacingItemDecoration(3, 1, true));
        h71xxFragmentNightlightDefaultBindingK.f77130d.setAdapter(Q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.govee.base_h71xx.light71xx.view.NlDefaultFragment$mAdapter$2$1] */
    public static final NlDefaultFragment$mAdapter$2$1 S() {
        final int i2 = R.layout.h71xx_item_dialog_table;
        return new BaseQuickAdapter<TableItem, BaseViewHolder>(i2) { // from class: com.govee.base_h71xx.light71xx.view.NlDefaultFragment$mAdapter$2$1
            {
                List list = null;
                int i3 = 2;
                byte b3 = 0 == true ? 1 : 0;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void convert(BaseViewHolder holder, NlDefaultFragment.TableItem item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                SpannableString spannableStringA = item.a();
                if (spannableStringA != null) {
                    ((TextView) holder.getView(R.id.table_title)).setText(spannableStringA);
                }
                String strB = item.b();
                if (strB != null) {
                    ((TextView) holder.getView(R.id.table_title)).setText(strB);
                }
            }
        };
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    protected boolean J() {
        return true;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    @NotNull
    public String L() {
        return this.f77651w;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment
    public void N(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f77651w = str;
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmDbFragment, com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void v() {
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        arrayList.add(new TableItem(null, ResUtil.getString(com.govee.ui.R.string.h71xx_table_label_num), i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, ResUtil.getString(com.govee.ui.R.string.h71xx_table_label_level), i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, ResUtil.getString(com.govee.ui.R.string.h71xx_table_label_color), i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "0~35 μg/m³", i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "Excellent", i2, 0 == true ? 1 : 0));
        int i3 = com.govee.ui.R.color.font_style_295_textColor;
        String string = ResUtil.getString(com.govee.ui.R.string.app_green);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableStringP = P(i3, string);
        int i5 = 2;
        arrayList.add(new TableItem(spannableStringP, 0 == true ? 1 : 0, i5, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "36~75 μg/m³", i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "Good", i2, 0 == true ? 1 : 0));
        int i6 = com.govee.ui.R.color.font_style_77_4_textColor;
        String string2 = ResUtil.getString(com.govee.ui.R.string.app_blue);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(new TableItem(P(i6, string2), 0 == true ? 1 : 0, i5, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "76~115 μg/m³", i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "Moderate", i2, 0 == true ? 1 : 0));
        int i7 = com.govee.ui.R.color.font_style_300_textColor;
        String string3 = ResUtil.getString(com.govee.ui.R.string.app_yellow);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(new TableItem(P(i7, string3), 0 == true ? 1 : 0, i5, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "＞115 μg/m³", i2, 0 == true ? 1 : 0));
        arrayList.add(new TableItem(0 == true ? 1 : 0, "Poor", i2, 0 == true ? 1 : 0));
        int i8 = com.govee.ui.R.color.font_style_73_5_textColor;
        String string4 = ResUtil.getString(com.govee.ui.R.string.app_red);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(new TableItem(P(i8, string4), 0 == true ? 1 : 0, i5, 0 == true ? 1 : 0));
        Q().setList(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public void w(@Nullable Bundle bundle) {
        String strJ;
        ModelProvider modelProviderY = ((NightLightMergeVM) t()).y();
        if (modelProviderY != null && (strJ = modelProviderY.j(((NightLightMergeVM) t()).q())) != null) {
            K().f.setText(strJ);
        }
        R();
    }

    @Override // com.govee.base_h71xx.base.fragment.BaseVmFragment
    public int x() {
        return R.layout.h71xx_fragment_nightlight_default;
    }
}