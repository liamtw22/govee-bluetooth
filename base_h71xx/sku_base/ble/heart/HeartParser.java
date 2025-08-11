package com.govee.base_h71xx.sku_base.ble.heart;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public abstract class HeartParser<T> implements IHeartSegment<T>, Comparable<HeartParser<T>> {

    /* renamed from: c, reason: collision with root package name */
    private final int f78635c;

    /* renamed from: d, reason: collision with root package name */
    private final int f78636d;

    @NotNull
    private final IParserCallback<T> f;

    public HeartParser(int i2, int i3, @NotNull IParserCallback<T> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f78635c = i2;
        this.f78636d = i3;
        this.f = callback;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull HeartParser<T> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f78635c > other.f78635c ? 1 : -1;
    }

    @NotNull
    public final IParserCallback<T> e() {
        return this.f;
    }

    public final int g() {
        return this.f78636d;
    }

    public final int h() {
        return this.f78635c;
    }

    public void i(@Nullable Object obj) {
        this.f.onModelBack(obj);
    }

    @Override // com.govee.base_h71xx.sku_base.ble.heart.IHeartSegment
    public abstract T parse2Obj(@NotNull byte[] bArr);
}