package com.govee.base_h71xx.base.vm;

import com.govee.base2home.BaseViewModel;
import com.govee.base_h71xx.base.utils.SingleLiveData;
import com.govee.base_h71xx.base.vm.BaseViewModel71xx;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public class BaseViewModel71xx extends BaseViewModel {

    @NotNull
    private final Lazy f = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.vm.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BaseViewModel71xx.h(this.f76878c);
        }
    });

    public final class UiLoadingChange {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        private final Lazy f76868a = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseViewModel71xx.UiLoadingChange.f();
            }
        });

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        private final Lazy f76869b = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseViewModel71xx.UiLoadingChange.c();
            }
        });

        public UiLoadingChange() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SingleLiveData c() {
            return new SingleLiveData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SingleLiveData f() {
            return new SingleLiveData();
        }

        @NotNull
        public final SingleLiveData<Boolean> d() {
            return (SingleLiveData) this.f76869b.getValue();
        }

        @NotNull
        public final SingleLiveData<Long> e() {
            return (SingleLiveData) this.f76868a.getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UiLoadingChange h(BaseViewModel71xx baseViewModel71xx) {
        return baseViewModel71xx.new UiLoadingChange();
    }

    @NotNull
    public final UiLoadingChange g() {
        return (UiLoadingChange) this.f.getValue();
    }
}