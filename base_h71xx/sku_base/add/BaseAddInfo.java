package com.govee.base_h71xx.sku_base.add;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public class BaseAddInfo implements Parcelable {

    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    @Nullable
    private String A;

    @Nullable
    private String B;

    @Nullable
    private String G;

    @Nullable
    private String H;

    @Nullable
    private String L;

    @Nullable
    private String M;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    private String f78021c;

    /* renamed from: d, reason: collision with root package name */
    private int f78022d;

    @Nullable
    private String f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    private String f78023g;

    /* renamed from: p, reason: collision with root package name */
    @Nullable
    private String f78024p;

    /* renamed from: v, reason: collision with root package name */
    @Nullable
    private String f78025v;

    /* renamed from: w, reason: collision with root package name */
    private int f78026w;

    /* renamed from: x, reason: collision with root package name */
    private int f78027x;

    /* renamed from: y, reason: collision with root package name */
    @Nullable
    private String f78028y;

    /* renamed from: z, reason: collision with root package name */
    @Nullable
    private String f78029z;

    public static final class CREATOR implements Parcelable.Creator<BaseAddInfo> {
        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseAddInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BaseAddInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseAddInfo[] newArray(int i2) {
            return new BaseAddInfo[i2];
        }

        private CREATOR() {
        }
    }

    public BaseAddInfo() {
    }

    @Nullable
    public final String A() {
        return this.B;
    }

    public final void F(@Nullable String str) {
        this.f78023g = str;
    }

    public final void K(@Nullable String str) {
        this.f = str;
    }

    public final void L(@Nullable String str) {
        this.A = str;
    }

    public final void M(@Nullable String str) {
        this.f78024p = str;
    }

    public final void N(int i2) {
        this.f78022d = i2;
    }

    public final void P(@Nullable String str) {
        this.H = str;
    }

    public final void U(@Nullable String str) {
        this.L = str;
    }

    public final void Z(int i2) {
        this.f78027x = i2;
    }

    @Nullable
    public final String a() {
        return this.f78023g;
    }

    public final void a0(int i2) {
        this.f78026w = i2;
    }

    @Nullable
    public final String b() {
        return this.f;
    }

    public final void b0(@Nullable String str) {
        this.f78025v = str;
    }

    public final void c0(@Nullable String str) {
        this.f78021c = str;
    }

    @Nullable
    public final String d() {
        return this.A;
    }

    public final void d0(@Nullable String str) {
        this.f78029z = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String e() {
        return this.f78024p;
    }

    public final void e0(@Nullable String str) {
        this.f78028y = str;
    }

    public final int f() {
        return this.f78022d;
    }

    public final void f0(@Nullable String str) {
        this.G = str;
    }

    @Nullable
    public final String g() {
        return this.H;
    }

    public final void g0(@Nullable String str) {
        this.M = str;
    }

    @Nullable
    public final String h() {
        return this.L;
    }

    public final void h0(@Nullable String str) {
        this.B = str;
    }

    public final int j() {
        return this.f78027x;
    }

    public final int k() {
        return this.f78026w;
    }

    @Nullable
    public final String l() {
        return this.f78025v;
    }

    @Nullable
    public final String m() {
        return this.f78021c;
    }

    @Nullable
    public final String q() {
        return this.f78029z;
    }

    @Nullable
    public final String r() {
        return this.f78028y;
    }

    @Nullable
    public final String v() {
        return this.G;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f78021c);
        dest.writeInt(this.f78022d);
        dest.writeString(this.f);
        dest.writeString(this.f78023g);
        dest.writeString(this.f78024p);
        dest.writeString(this.f78025v);
        dest.writeInt(this.f78026w);
        dest.writeInt(this.f78027x);
        dest.writeString(this.f78028y);
        dest.writeString(this.f78029z);
        dest.writeString(this.A);
        dest.writeString(this.B);
        dest.writeString(this.G);
        dest.writeString(this.H);
        dest.writeString(this.L);
        dest.writeString(this.M);
    }

    @Nullable
    public final String x() {
        return this.M;
    }

    public BaseAddInfo(@NotNull Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f78021c = parcel.readString();
        this.f78022d = parcel.readInt();
        this.f = parcel.readString();
        this.f78023g = parcel.readString();
        this.f78024p = parcel.readString();
        this.f78025v = parcel.readString();
        this.f78026w = parcel.readInt();
        this.f78027x = parcel.readInt();
        this.f78028y = parcel.readString();
        this.f78029z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.L = parcel.readString();
        this.M = parcel.readString();
    }
}