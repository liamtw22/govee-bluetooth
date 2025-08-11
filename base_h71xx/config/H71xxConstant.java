package com.govee.base_h71xx.config;

import com.govee.base2home.Constant;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class H71xxConstant {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final H71xxConstant f76896a = new H71xxConstant();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private static final String f76897b = "https://%1$s/user-manual/descale/%2$s";

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String f76898c = "https://%1$s/user-manual/clean/%2$s";

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private static final String f76899d = "https://%1$s/user-manual/troubleshooting/%2$s";

    private H71xxConstant() {
    }

    @NotNull
    public final String a(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String str = String.format(f76898c, Arrays.copyOf(new Object[]{Constant.getH5RunModeDomainV2(), sku}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String b(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String str = String.format(f76897b, Arrays.copyOf(new Object[]{Constant.getH5RunModeDomainV2(), sku}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String c(@NotNull String sku) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f142101a;
        String str = String.format(f76899d, Arrays.copyOf(new Object[]{Constant.getH5RunModeDomainV2(), sku}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}