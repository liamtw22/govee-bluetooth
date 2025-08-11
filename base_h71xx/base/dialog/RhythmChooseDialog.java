package com.govee.base_h71xx.base.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.govee.base2home.util.ClickUtil;
import com.govee.base_h71xx.R;
import com.govee.base_h71xx.network.bean.AtmosphereListResponse;
import com.ihoment.base2app.adapter.BaseListAdapter;
import com.ihoment.base2app.dialog.BaseEventDialog;
import com.ihoment.base2app.util.AppUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SuppressLint({"NotifyDataSetChanged"})
/* loaded from: classes9.dex */
public final class RhythmChooseDialog extends BaseEventDialog {

    @NotNull
    public static final Companion B = new Companion(null);
    private static final int G = 2;

    @NotNull
    private GridLayoutManager A;

    /* renamed from: c, reason: collision with root package name */
    private int f76394c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private String f76395d;

    @Nullable
    private RecyclerView f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private TextView f76396g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private TextView f76397p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private TextView f76398v;

    /* renamed from: w, reason: collision with root package name */
    @Nullable
    private OnDoneListener f76399w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private Adapter f76400x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f76401y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    private List<AtmosphereListResponse.Data> f76402z;

    public static final class Adapter extends BaseListAdapter<AtmosphereListResponse.Data> {

        /* renamed from: a, reason: collision with root package name */
        private int f76404a = -100;

        public final class ScenesHolder extends BaseListAdapter<AtmosphereListResponse.Data>.ListItemViewHolder<AtmosphereListResponse.Data> {

            /* renamed from: c, reason: collision with root package name */
            @NotNull
            private TextView f76405c;

            /* renamed from: d, reason: collision with root package name */
            @NotNull
            private ImageView f76406d;
            final /* synthetic */ Adapter f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScenesHolder(@NotNull Adapter adapter, View v2) {
                super(v2, true, false);
                Intrinsics.checkNotNullParameter(v2, "v");
                this.f = adapter;
                this.f76405c = (TextView) v2.findViewById(R.id.label);
                this.f76406d = (ImageView) v2.findViewById(R.id.iv_select);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.ihoment.base2app.adapter.BaseListAdapter.ListItemViewHolder
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NotNull AtmosphereListResponse.Data item, int i2) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.f76405c.setText(item.getName());
                this.f76406d.setSelected(this.f.f76404a == item.getCode());
                this.f76405c.setSelected(this.f.f76404a == item.getCode());
            }

            @NotNull
            public final ImageView b() {
                return this.f76406d;
            }

            @NotNull
            public final TextView c() {
                return this.f76405c;
            }

            public final void d(@NotNull ImageView imageView) {
                Intrinsics.checkNotNullParameter(imageView, "<set-?>");
                this.f76406d = imageView;
            }

            public final void e(@NotNull TextView textView) {
                Intrinsics.checkNotNullParameter(textView, "<set-?>");
                this.f76405c = textView;
            }
        }

        public final boolean a() {
            for (AtmosphereListResponse.Data data : getItems()) {
                Intrinsics.checkNotNull(data);
                if (data.getCode() == this.f76404a) {
                    return true;
                }
            }
            return false;
        }

        public final void b(int i2) {
            this.f76404a = i2;
        }

        @Override // com.ihoment.base2app.adapter.BaseListAdapter
        @NotNull
        protected RecyclerView.ViewHolder createViewHolder(@NotNull View v2, int i2) {
            Intrinsics.checkNotNullParameter(v2, "v");
            return new ScenesHolder(this, v2);
        }

        @Override // com.ihoment.base2app.adapter.BaseListAdapter
        protected int getLayout(int i2) {
            return R.layout.h71xx_h7161_item_rhythm;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RhythmChooseDialog a(@Nullable Context context, @NotNull List<AtmosphereListResponse.Data> iScenes, @Nullable String str, int i2, @Nullable String str2, @Nullable OnDoneListener onDoneListener) {
            Intrinsics.checkNotNullParameter(iScenes, "iScenes");
            RhythmChooseDialog rhythmChooseDialog = new RhythmChooseDialog(context, iScenes, str, i2, str2);
            rhythmChooseDialog.E0(onDoneListener);
            return rhythmChooseDialog;
        }

        public final void b() {
            BaseEventDialog.DialogHideEvent.sendDialogHideEvent(RhythmChooseDialog.class.getName());
        }

        private Companion() {
        }
    }

    public interface OnDoneListener {
        void onCancel();

        void onDone(@Nullable String str, int i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RhythmChooseDialog(@Nullable Context context, @NotNull final List<AtmosphereListResponse.Data> iScenes, @Nullable String str, int i2, @Nullable String str2) {
        super(context);
        Intrinsics.checkNotNullParameter(iScenes, "iScenes");
        this.f76394c = i2;
        this.f76395d = str2;
        this.f76402z = new ArrayList();
        TextView textView = this.f76398v;
        Intrinsics.checkNotNull(textView);
        textView.setText(str);
        this.f76400x = new Adapter();
        this.f76402z.addAll(iScenes);
        this.f76400x.setItems(this.f76402z);
        this.f76400x.b(this.f76394c);
        this.f76400x.setClickItemCallback(new BaseListAdapter.OnClickItemCallback() { // from class: com.govee.base_h71xx.base.dialog.q0
            @Override // com.ihoment.base2app.adapter.BaseListAdapter.OnClickItemCallback
            public final void onClickItem(int i3, Object obj, View view) {
                RhythmChooseDialog.Y(this.f76456c, i3, (AtmosphereListResponse.Data) obj, view);
            }
        });
        RecyclerView recyclerView = this.f;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.govee.base_h71xx.base.dialog.RhythmChooseDialog.2
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                outRect.left = (AppUtil.getScreenWidth() * 15) / 375;
                outRect.right = (AppUtil.getScreenWidth() * 15) / 375;
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int size = iScenes.size();
                int i3 = childAdapterPosition + 1;
                if ((i3 / 2) + (i3 % 2 != 0 ? 1 : 0) < (size / 2) + (size % 2 == 0 ? 0 : 1)) {
                    outRect.bottom = (AppUtil.getScreenWidth() * 12) / 375;
                }
            }
        });
        this.A = new GridLayoutManager(context, 2);
        RecyclerView recyclerView2 = this.f;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setLayoutManager(this.A);
        RecyclerView recyclerView3 = this.f;
        Intrinsics.checkNotNull(recyclerView3);
        recyclerView3.setAdapter(this.f76400x);
        if (iScenes.size() > 10) {
            RecyclerView recyclerView4 = this.f;
            Intrinsics.checkNotNull(recyclerView4);
            ViewGroup.LayoutParams layoutParams = recyclerView4.getLayoutParams();
            layoutParams.height = (AppUtil.getScreenWidth() * 293) / 375;
            RecyclerView recyclerView5 = this.f;
            Intrinsics.checkNotNull(recyclerView5);
            recyclerView5.setLayoutParams(layoutParams);
        }
        ignoreBackPressed();
        immersionMode();
        changeDialogOutside(false);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(RhythmChooseDialog rhythmChooseDialog, int i2, AtmosphereListResponse.Data data, View view) {
        int i3 = rhythmChooseDialog.f76394c;
        Intrinsics.checkNotNull(data);
        if (i3 == data.getCode()) {
            return;
        }
        rhythmChooseDialog.f76394c = data.getCode();
        rhythmChooseDialog.f76395d = data.getName();
        rhythmChooseDialog.f76400x.b(data.getCode());
        rhythmChooseDialog.f76400x.notifyDataSetChanged();
        rhythmChooseDialog.d0();
    }

    private final void d0() {
        boolean zA = this.f76400x.a();
        TextView textView = this.f76396g;
        Intrinsics.checkNotNull(textView);
        textView.setEnabled(zA);
        TextView textView2 = this.f76396g;
        Intrinsics.checkNotNull(textView2);
        textView2.setAlpha(zA ? 1.0f : 0.3f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(RhythmChooseDialog rhythmChooseDialog, View view) {
        if (ClickUtil.f34855c.a()) {
            return;
        }
        OnDoneListener onDoneListener = rhythmChooseDialog.f76399w;
        if (onDoneListener != null) {
            Intrinsics.checkNotNull(onDoneListener);
            onDoneListener.onCancel();
        }
        rhythmChooseDialog.hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(RhythmChooseDialog rhythmChooseDialog, View view) {
        if (ClickUtil.f34855c.a()) {
            return;
        }
        OnDoneListener onDoneListener = rhythmChooseDialog.f76399w;
        if (onDoneListener != null) {
            Intrinsics.checkNotNull(onDoneListener);
            onDoneListener.onDone(rhythmChooseDialog.f76395d, rhythmChooseDialog.f76394c);
        }
        if (rhythmChooseDialog.f76401y) {
            return;
        }
        rhythmChooseDialog.hide();
    }

    public final void A0(@Nullable TextView textView) {
        this.f76397p = textView;
    }

    public final void B0(@Nullable TextView textView) {
        this.f76396g = textView;
    }

    public final void C0(int i2) {
        this.f76394c = i2;
    }

    public final void D0() {
        this.f76401y = true;
    }

    public final void E0(@Nullable OnDoneListener onDoneListener) {
        this.f76399w = onDoneListener;
    }

    public final void F0(@Nullable String str) {
        this.f76395d = str;
    }

    public final void G0(@Nullable RecyclerView recyclerView) {
        this.f = recyclerView;
    }

    public final void H0(@Nullable TextView textView) {
        this.f76398v = textView;
    }

    @Nullable
    public final TextView f0() {
        return this.f76397p;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getLayout() {
        return R.layout.h71xx_h7161_dialog_rhythm;
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected int getWidth() {
        return (AppUtil.getScreenWidth() * 335) / 375;
    }

    @Override // com.ihoment.base2app.dialog.BaseEventDialog, com.ihoment.base2app.dialog.BaseDialog
    public void hide() {
        this.f76399w = null;
        super.hide();
    }

    @Override // com.ihoment.base2app.dialog.BaseDialog
    protected void initView(int i2) {
        super.initView(i2);
        this.f = (RecyclerView) this.customDialog.findViewById(R.id.rv_data);
        this.f76397p = (TextView) this.customDialog.findViewById(R.id.btn_cancel);
        this.f76396g = (TextView) this.customDialog.findViewById(R.id.btn_done);
        this.f76398v = (TextView) this.customDialog.findViewById(R.id.title);
        TextView textView = this.f76397p;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RhythmChooseDialog.y0(this.f76458c, view);
                }
            });
        }
        TextView textView2 = this.f76396g;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.govee.base_h71xx.base.dialog.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RhythmChooseDialog.z0(this.f76460c, view);
                }
            });
        }
    }

    @Nullable
    public final TextView m0() {
        return this.f76396g;
    }

    public final int t0() {
        return this.f76394c;
    }

    @Nullable
    public final String u0() {
        return this.f76395d;
    }

    @Nullable
    public final RecyclerView w0() {
        return this.f;
    }

    @Nullable
    public final TextView x0() {
        return this.f76398v;
    }
}