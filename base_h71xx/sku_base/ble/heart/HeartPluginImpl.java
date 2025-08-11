package com.govee.base_h71xx.sku_base.ble.heart;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nHeartPluginImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartPluginImpl.kt\ncom/govee/base_h71xx/sku_base/ble/heart/HeartPluginImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1869#2,2:55\n*S KotlinDebug\n*F\n+ 1 HeartPluginImpl.kt\ncom/govee/base_h71xx/sku_base/ble/heart/HeartPluginImpl\n*L\n38#1:55,2\n*E\n"})
/* loaded from: classes9.dex */
public final class HeartPluginImpl extends ViewModel implements IHeartPlugin {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f78637d = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f78638c = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.sku_base.ble.heart.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HeartPluginImpl.c();
        }
    });

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> HeartPluginImpl a(@NotNull ComponentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (HeartPluginImpl) new ViewModelProvider(activity).get(HeartPluginImpl.class);
        }

        private Companion() {
        }
    }

    private final ArrayList<HeartParser<?>> b() {
        return (ArrayList) this.f78638c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList c() {
        return new ArrayList();
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        b().clear();
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.IHeartPlugin
    public void parseModels(@NotNull byte[] validBytes) {
        Intrinsics.checkNotNullParameter(validBytes, "validBytes");
        ArrayList<HeartParser<?>> arrayListB = b();
        int size = arrayListB.size();
        int i2 = 0;
        while (i2 < size) {
            HeartParser<?> heartParser = arrayListB.get(i2);
            i2++;
            HeartParser<?> heartParser2 = heartParser;
            if (heartParser2.h() != -1) {
                byte[] bArr = new byte[heartParser2.g()];
                System.arraycopy(validBytes, heartParser2.h(), bArr, 0, heartParser2.g());
                heartParser2.i(heartParser2.parse2Obj(bArr));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.govee.base_h71xx.sku_base.ble.heart.IHeartPlugin
    public <T> void registerParser(@Nullable HeartParser<T> heartParser) {
        if (heartParser != 0) {
            b().add(heartParser);
        }
    }
}