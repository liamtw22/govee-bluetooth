package com.govee.ble.comm;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public class SendCommandObserve {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, AtomicBoolean> f80058a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, CanExecuteCallback> f80059b;

    public interface CanExecuteCallback {
        void run();
    }

    private static final class GenerateObj {

        /* renamed from: a, reason: collision with root package name */
        private static final SendCommandObserve f80060a = new SendCommandObserve();

        private GenerateObj() {
        }
    }

    public static SendCommandObserve getInstance() {
        return GenerateObj.f80060a;
    }

    public void a(String str, CanExecuteCallback canExecuteCallback) {
        if (TextUtils.isEmpty(str) || canExecuteCallback == null) {
            return;
        }
        this.f80059b.put(str, canExecuteCallback);
    }

    public boolean b(String str) {
        if (this.f80058a.containsKey(str)) {
            return this.f80058a.get(str).get();
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f80058a.put(str, atomicBoolean);
        return atomicBoolean.get();
    }

    public void c(String str) {
        CanExecuteCallback canExecuteCallback;
        if (this.f80059b.size() == 0 || (canExecuteCallback = this.f80059b.get(str)) == null) {
            return;
        }
        canExecuteCallback.run();
        this.f80059b.remove(str);
    }

    public void d(String str) {
        this.f80059b.remove(str);
    }

    public void e(String str) {
        if (str == null) {
            return;
        }
        this.f80058a.remove(str);
    }

    public void f(String str, boolean z2) {
        if (this.f80058a.containsKey(str)) {
            this.f80058a.get(str).set(z2);
        } else {
            this.f80058a.put(str, new AtomicBoolean(z2));
        }
        if (z2) {
            c(str);
        }
    }

    private SendCommandObserve() {
        this.f80058a = new ConcurrentHashMap<>();
        this.f80059b = new ConcurrentHashMap<>();
    }
}