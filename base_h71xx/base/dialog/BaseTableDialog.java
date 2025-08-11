package com.govee.base_h71xx.base.dialog;

import android.content.Context;
import android.widget.TextView;
import com.govee.base2kt.ext.Ext4ViewKt;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.databinding.H71xxDialogTableBinding;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class BaseTableDialog extends BaseDBDialog<H71xxDialogTableBinding> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTableDialog(@NotNull Context context) {
        super(context, 0, 2, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(BaseTableDialog baseTableDialog) {
        baseTableDialog.dismiss();
        return Unit.f141676a;
    }

    @Override // com.govee.base_h71xx.base.dialog.BaseDBDialog
    public int b() {
        return R.layout.h71xx_dialog_table;
    }

    @Override // com.govee.base_h71xx.base.dialog.BaseDBDialog
    public void g() {
        TextView btnDone = d().f77083c;
        Intrinsics.checkNotNullExpressionValue(btnDone, "btnDone");
        Ext4ViewKt.clickDelay$default(btnDone, 0L, new Function0() { // from class: com.govee.base_h71xx.base.dialog.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseTableDialog.k(this.f76459c);
            }
        }, 1, null);
    }

    @Override // com.govee.base_h71xx.base.dialog.BaseDBDialog, android.app.Dialog
    public void show() {
        super.show();
        BaseDBDialog.initNormalWindow$default(this, 0, 0.8f, 1, null);
    }

    public static final class TableDialogParams {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private String f76324a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        private String f76325b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        private List<String> f76326c;

        public TableDialogParams(@NotNull String title, @NotNull String content, @NotNull List<String> tableList) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(tableList, "tableList");
            this.f76324a = title;
            this.f76325b = content;
            this.f76326c = tableList;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TableDialogParams copy$default(TableDialogParams tableDialogParams, String str, String str2, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = tableDialogParams.f76324a;
            }
            if ((i2 & 2) != 0) {
                str2 = tableDialogParams.f76325b;
            }
            if ((i2 & 4) != 0) {
                list = tableDialogParams.f76326c;
            }
            return tableDialogParams.d(str, str2, list);
        }

        @NotNull
        public final String a() {
            return this.f76324a;
        }

        @NotNull
        public final String b() {
            return this.f76325b;
        }

        @NotNull
        public final List<String> c() {
            return this.f76326c;
        }

        @NotNull
        public final TableDialogParams d(@NotNull String title, @NotNull String content, @NotNull List<String> tableList) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(tableList, "tableList");
            return new TableDialogParams(title, content, tableList);
        }

        @NotNull
        public final String e() {
            return this.f76325b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TableDialogParams)) {
                return false;
            }
            TableDialogParams tableDialogParams = (TableDialogParams) obj;
            return Intrinsics.areEqual(this.f76324a, tableDialogParams.f76324a) && Intrinsics.areEqual(this.f76325b, tableDialogParams.f76325b) && Intrinsics.areEqual(this.f76326c, tableDialogParams.f76326c);
        }

        @NotNull
        public final List<String> f() {
            return this.f76326c;
        }

        @NotNull
        public final String g() {
            return this.f76324a;
        }

        public final void h(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f76325b = str;
        }

        public int hashCode() {
            return (((this.f76324a.hashCode() * 31) + this.f76325b.hashCode()) * 31) + this.f76326c.hashCode();
        }

        public final void i(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f76326c = list;
        }

        public final void j(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f76324a = str;
        }

        @NotNull
        public String toString() {
            return "TableDialogParams(title=" + this.f76324a + ", content=" + this.f76325b + ", tableList=" + this.f76326c + ")";
        }

        public /* synthetic */ TableDialogParams(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? new ArrayList() : list);
        }
    }
}