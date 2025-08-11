package com.govee.base_h71xx.light71xx.model;

import android.graphics.Color;
import com.govee.base2light.ac.diy.DiyM;
import com.govee.base2light.ble.BleUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class ModeDiy {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f77595e = new Companion(null);
    private static final int f = DiyM.EffectCode.f36973l[0];

    /* renamed from: g, reason: collision with root package name */
    private static final int f77596g = DiyM.EffectCode.f36978n[0];

    /* renamed from: h, reason: collision with root package name */
    private static final int f77597h = 0;

    /* renamed from: a, reason: collision with root package name */
    private int f77598a;

    /* renamed from: b, reason: collision with root package name */
    private int f77599b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private List<Integer> f77600c;

    /* renamed from: d, reason: collision with root package name */
    private int f77601d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Integer> a() {
            return CollectionsKt.mutableListOf(Integer.valueOf(Color.rgb(255, 0, 0)), Integer.valueOf(Color.rgb(255, 127, 0)), Integer.valueOf(Color.rgb(255, 255, 0)), Integer.valueOf(Color.rgb(0, 255, 0)), Integer.valueOf(Color.rgb(0, 255, 255)), Integer.valueOf(Color.rgb(0, 0, 255)), Integer.valueOf(Color.rgb(139, 0, 255)));
        }

        @JvmStatic
        @NotNull
        public final byte[] b() {
            byte[] bArr = {0, 0};
            bArr[0] = 0;
            return bArr;
        }

        public final int c() {
            return ModeDiy.f;
        }

        public final int d() {
            return ModeDiy.f77596g;
        }

        private Companion() {
        }
    }

    public ModeDiy() {
        this(0, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModeDiy copy$default(ModeDiy modeDiy, int i2, int i3, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = modeDiy.f77598a;
        }
        if ((i5 & 2) != 0) {
            i3 = modeDiy.f77599b;
        }
        if ((i5 & 4) != 0) {
            list = modeDiy.f77600c;
        }
        return modeDiy.d(i2, i3, list);
    }

    @JvmStatic
    @NotNull
    public static final byte[] getSingleBytes() {
        return f77595e.b();
    }

    public final int a() {
        return this.f77598a;
    }

    public final int b() {
        return this.f77599b;
    }

    @NotNull
    public final List<Integer> c() {
        return this.f77600c;
    }

    @NotNull
    public final ModeDiy d(int i2, int i3, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        return new ModeDiy(i2, i3, colorList);
    }

    public final int e() {
        return this.f77601d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ModeDiy.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.govee.base_h71xx.light71xx.model.ModeDiy");
        ModeDiy modeDiy = (ModeDiy) obj;
        return this.f77598a == modeDiy.f77598a && this.f77599b == modeDiy.f77599b && Intrinsics.areEqual(this.f77600c, modeDiy.f77600c) && this.f77601d == modeDiy.f77601d;
    }

    @NotNull
    public final List<Integer> f() {
        return this.f77600c;
    }

    public final int g() {
        return this.f77598a;
    }

    @NotNull
    public final byte[] h() {
        int size = !this.f77600c.isEmpty() ? this.f77600c.size() * 3 : 0;
        byte[] bArr = new byte[size + 4];
        bArr[0] = (byte) this.f77598a;
        bArr[1] = (byte) this.f77601d;
        bArr[2] = (byte) this.f77599b;
        bArr[3] = (byte) size;
        if (size > 0) {
            byte[] bArr2 = new byte[size];
            Iterator<Integer> it2 = this.f77600c.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                byte[] signedBytesFor3 = BleUtil.getSignedBytesFor3(it2.next().intValue(), true);
                bArr2[i2] = signedBytesFor3[0];
                bArr2[i2 + 1] = signedBytesFor3[1];
                bArr2[i2 + 2] = signedBytesFor3[2];
                i2 += 3;
            }
            System.arraycopy(bArr2, 0, bArr, 4, size);
        }
        return bArr;
    }

    public int hashCode() {
        return (((((this.f77598a * 31) + this.f77599b) * 31) + this.f77600c.hashCode()) * 31) + this.f77601d;
    }

    public final int i() {
        return this.f77599b;
    }

    public final void j(int i2) {
        this.f77601d = i2;
    }

    public final void k(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f77600c = list;
    }

    public final void l(int i2) {
        this.f77598a = i2;
    }

    public final void m(int i2) {
        this.f77599b = i2;
    }

    @NotNull
    public String toString() {
        return "ModeDiy(diyMode=" + this.f77598a + ", speed=" + this.f77599b + ", colorList=" + this.f77600c + ")";
    }

    public ModeDiy(int i2, int i3, @NotNull List<Integer> colorList) {
        Intrinsics.checkNotNullParameter(colorList, "colorList");
        this.f77598a = i2;
        this.f77599b = i3;
        this.f77600c = colorList;
    }

    public /* synthetic */ ModeDiy(int i2, int i3, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? f : i2, (i5 & 2) != 0 ? 70 : i3, (i5 & 4) != 0 ? f77595e.a() : list);
    }
}