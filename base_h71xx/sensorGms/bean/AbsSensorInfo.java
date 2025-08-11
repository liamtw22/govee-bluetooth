package com.govee.base_h71xx.sensorGms.bean;

/* loaded from: classes9.dex */
public class AbsSensorInfo {

    /* renamed from: a, reason: collision with root package name */
    private boolean f77840a = true;

    /* renamed from: b, reason: collision with root package name */
    private boolean f77841b = true;

    /* renamed from: c, reason: collision with root package name */
    private int f77842c;

    /* renamed from: d, reason: collision with root package name */
    private int f77843d;

    /* renamed from: e, reason: collision with root package name */
    private int f77844e;

    public final boolean a() {
        return !f() && e();
    }

    public int b() {
        return this.f77844e;
    }

    public int c() {
        return this.f77843d;
    }

    public int d() {
        return this.f77842c;
    }

    public boolean e() {
        return this.f77841b;
    }

    public boolean f() {
        return this.f77840a;
    }

    public final boolean g() {
        return !e() && f();
    }

    public void h(int i2) {
        this.f77844e = i2;
    }

    public void i(boolean z2) {
        this.f77841b = z2;
    }

    public void j(boolean z2) {
        this.f77840a = z2;
    }

    public void k(int i2) {
        this.f77843d = i2;
    }

    public void l(int i2) {
        this.f77842c = i2;
    }
}