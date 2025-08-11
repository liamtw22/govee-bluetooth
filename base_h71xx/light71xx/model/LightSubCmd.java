package com.govee.base_h71xx.light71xx.model;

import com.govee.base_h71xx.sku_base.BleProtocolConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public class LightSubCmd {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f77585b = new Companion(null);

    /* renamed from: c, reason: collision with root package name */
    private static final int f77586c;

    /* renamed from: d, reason: collision with root package name */
    private static final int f77587d;

    /* renamed from: a, reason: collision with root package name */
    private int f77588a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return LightSubCmd.f77587d;
        }

        public final int b() {
            return LightSubCmd.f77586c;
        }

        private Companion() {
        }
    }

    static {
        BleProtocolConstants bleProtocolConstants = BleProtocolConstants.f77953a;
        f77586c = bleProtocolConstants.h();
        f77587d = bleProtocolConstants.g();
    }

    public LightSubCmd(int i2) {
        this.f77588a = i2;
    }

    public final int a() {
        return this.f77588a;
    }

    public final void b(int i2) {
        this.f77588a = i2;
    }
}