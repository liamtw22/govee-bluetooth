package com.govee.base_h71xx.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.govee.base_h71xx.base.utils.KtExKt;
import com.govee.base_h71xx.base.utils.SingleLiveData;
import com.govee.base_h71xx.base.vm.BaseViewModel71xx;
import com.govee.base_h71xx.utils.UtlisKt;
import com.govee.mvvm.ext.CommExtKt;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nBaseVmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseVmFragment.kt\ncom/govee/base_h71xx/base/fragment/BaseVmFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,180:1\n13472#2,2:181\n*S KotlinDebug\n*F\n+ 1 BaseVmFragment.kt\ncom/govee/base_h71xx/base/fragment/BaseVmFragment\n*L\n166#1:181,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class BaseVmFragment<VM extends BaseViewModel71xx> extends Fragment {

    /* renamed from: d, reason: collision with root package name */
    public VM f76482d;
    public AppCompatActivity f;

    /* renamed from: c, reason: collision with root package name */
    private boolean f76481c = true;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    private final Lazy f76483g = FragmentViewModelLazyKt.createViewModelLazy$default(this, KtExKt.getVmKClass(this), new Function0() { // from class: com.govee.base_h71xx.base.fragment.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseVmFragment.z(this.f76500c);
        }
    }, null, new Function0() { // from class: com.govee.base_h71xx.base.fragment.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseVmFragment.A(this.f76501c);
        }
    }, 4, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModelProvider.Factory A(BaseVmFragment baseVmFragment) {
        return baseVmFragment.requireActivity().getDefaultViewModelProviderFactory();
    }

    private final void B() {
        View view;
        if (getLifecycle().getCurrentState() == Lifecycle.State.STARTED && this.f76481c && (view = getView()) != null) {
            view.post(new Runnable() { // from class: com.govee.base_h71xx.base.fragment.e
                @Override // java.lang.Runnable
                public final void run() {
                    BaseVmFragment.C(this.f76499c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(BaseVmFragment baseVmFragment) {
        baseVmFragment.y();
        baseVmFragment.f76481c = false;
    }

    private final void D() {
        SingleLiveData<Long> singleLiveDataE = t().g().e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        singleLiveDataE.observe(viewLifecycleOwner, new BaseVmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.fragment.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseVmFragment.E(this.f76495c, ((Long) obj).longValue());
            }
        }));
        SingleLiveData<Boolean> singleLiveDataD = t().g().d();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        singleLiveDataD.observe(viewLifecycleOwner2, new BaseVmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.fragment.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseVmFragment.F(this.f76496c, ((Boolean) obj).booleanValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(BaseVmFragment baseVmFragment, long j2) {
        baseVmFragment.I(j2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(BaseVmFragment baseVmFragment, boolean z2) {
        baseVmFragment.u();
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(BaseVmFragment baseVmFragment, long j2) {
        baseVmFragment.I(j2);
        return Unit.f141676a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(BaseVmFragment baseVmFragment, boolean z2) {
        baseVmFragment.u();
        return Unit.f141676a;
    }

    private final VM q() {
        if (!J()) {
            return (VM) new ViewModelProvider(this).get(CommExtKt.getTypeFirstArgumentClass(this));
        }
        try {
            requireActivity();
            H(s());
        } catch (Exception e2) {
            UtlisKt.loge("BaseVmFragment", "createViewModel: " + e2);
        }
        return (VM) t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModelStore z(BaseVmFragment baseVmFragment) {
        return baseVmFragment.requireActivity().getViewModelStore();
    }

    public final void G(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.f = appCompatActivity;
    }

    public final void H(@NotNull VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.f76482d = vm;
    }

    public abstract void I(long j2);

    protected boolean J() {
        return false;
    }

    protected final void m(@NotNull BaseViewModel71xx... viewModels) {
        Intrinsics.checkNotNullParameter(viewModels, "viewModels");
        for (BaseViewModel71xx baseViewModel71xx : viewModels) {
            baseViewModel71xx.g().e().observe(this, new BaseVmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.fragment.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseVmFragment.n(this.f76497c, ((Long) obj).longValue());
                }
            }));
            baseViewModel71xx.g().d().observe(this, new BaseVmFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.govee.base_h71xx.base.fragment.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseVmFragment.o(this.f76498c, ((Boolean) obj).booleanValue());
                }
            }));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        G((AppCompatActivity) context);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(x(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        B();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f76481c = true;
        H(q());
        w(bundle);
        p();
        D();
        v();
    }

    public abstract void p();

    @NotNull
    public final AppCompatActivity r() {
        AppCompatActivity appCompatActivity = this.f;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        return null;
    }

    @NotNull
    public final VM s() {
        return (VM) this.f76483g.getValue();
    }

    @NotNull
    public final VM t() {
        VM vm = this.f76482d;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public abstract void u();

    public void v() {
    }

    public abstract void w(@Nullable Bundle bundle);

    public abstract int x();

    public abstract void y();
}