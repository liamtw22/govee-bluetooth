package com.govee.base_h71xx.base.view;

import androidx.annotation.DrawableRes;
import androidx.annotation.Keep;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseDataBindingHolder;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxItemFoldNotifyBinding;
import com.ihoment.base2app.util.ResUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class FoldNotifyAdapter extends BaseQuickAdapter<FoldNotifyBean, BaseDataBindingHolder<H71xxItemFoldNotifyBinding>> {

    @Keep
    public static final class FoldNotifyBean {

        @NotNull
        private String content;
        private int img;
        private int isOpen;

        @NotNull
        private String key;

        public FoldNotifyBean() {
            this(0, null, null, 0, 15, null);
        }

        public static /* synthetic */ FoldNotifyBean copy$default(FoldNotifyBean foldNotifyBean, int i2, String str, String str2, int i3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i2 = foldNotifyBean.img;
            }
            if ((i5 & 2) != 0) {
                str = foldNotifyBean.content;
            }
            if ((i5 & 4) != 0) {
                str2 = foldNotifyBean.key;
            }
            if ((i5 & 8) != 0) {
                i3 = foldNotifyBean.isOpen;
            }
            return foldNotifyBean.copy(i2, str, str2, i3);
        }

        public final int component1() {
            return this.img;
        }

        @NotNull
        public final String component2() {
            return this.content;
        }

        @NotNull
        public final String component3() {
            return this.key;
        }

        public final int component4() {
            return this.isOpen;
        }

        @NotNull
        public final FoldNotifyBean copy(@DrawableRes int i2, @NotNull String content, @NotNull String key, int i3) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(key, "key");
            return new FoldNotifyBean(i2, content, key, i3);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FoldNotifyBean)) {
                return false;
            }
            FoldNotifyBean foldNotifyBean = (FoldNotifyBean) obj;
            return this.img == foldNotifyBean.img && Intrinsics.areEqual(this.content, foldNotifyBean.content) && Intrinsics.areEqual(this.key, foldNotifyBean.key) && this.isOpen == foldNotifyBean.isOpen;
        }

        @NotNull
        public final String getContent() {
            return this.content;
        }

        public final int getImg() {
            return this.img;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.img) * 31) + this.content.hashCode()) * 31) + this.key.hashCode()) * 31) + Integer.hashCode(this.isOpen);
        }

        public final int isOpen() {
            return this.isOpen;
        }

        public final void setContent(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.content = str;
        }

        public final void setImg(int i2) {
            this.img = i2;
        }

        public final void setKey(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.key = str;
        }

        public final void setOpen(int i2) {
            this.isOpen = i2;
        }

        @NotNull
        public String toString() {
            return "FoldNotifyBean(img=" + this.img + ", content=" + this.content + ", key=" + this.key + ", isOpen=" + this.isOpen + ")";
        }

        public FoldNotifyBean(@DrawableRes int i2, @NotNull String content, @NotNull String key, int i3) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(key, "key");
            this.img = i2;
            this.content = content;
            this.key = key;
            this.isOpen = i3;
        }

        public /* synthetic */ FoldNotifyBean(int i2, String str, String str2, int i3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? -1 : i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? "" : str2, (i5 & 8) != 0 ? 1 : i3);
        }
    }

    public FoldNotifyAdapter() {
        super(R.layout.h71xx_item_fold_notify, null, 2, 0 == true ? 1 : 0);
        addChildClickViewIds(R.id.ivSwitch);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(@NotNull BaseDataBindingHolder<H71xxItemFoldNotifyBinding> holder, @NotNull FoldNotifyBean item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        H71xxItemFoldNotifyBinding h71xxItemFoldNotifyBinding = (H71xxItemFoldNotifyBinding) holder.getDataBinding();
        if (h71xxItemFoldNotifyBinding != null) {
            h71xxItemFoldNotifyBinding.f77180c.setImageDrawable(ResUtil.getDrawable(item.getImg()));
            h71xxItemFoldNotifyBinding.f.setText(item.getContent());
            h71xxItemFoldNotifyBinding.f77181d.setSelected(item.isOpen() == 1);
        }
    }
}