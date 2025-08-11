package com.govee.base_h71xx.sku_base.config;

import android.text.TextUtils;
import com.ihoment.base2app.infra.AbsConfig;
import com.ihoment.base2app.infra.StorageInfra;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class SecretKeyConfig extends AbsConfig {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final HashMap<String, String> secretKeyMap = new HashMap<>();

    @SourceDebugExtension({"SMAP\nSecretKeyConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecretKeyConfig.kt\ncom/govee/base_h71xx/sku_base/config/SecretKeyConfig$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SecretKeyConfig a() {
            SecretKeyConfig secretKeyConfig = (SecretKeyConfig) StorageInfra.get(SecretKeyConfig.class);
            if (secretKeyConfig != null) {
                return secretKeyConfig;
            }
            SecretKeyConfig secretKeyConfig2 = new SecretKeyConfig();
            secretKeyConfig2.write();
            return secretKeyConfig2;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final SecretKeyConfig read() {
        return Companion.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean write() {
        return StorageInfra.put(this);
    }

    @Nullable
    public final String getSecretKey(@NotNull String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return this.secretKeyMap.get(address);
    }

    @Override // com.ihoment.base2app.infra.AbsConfig
    protected void initDefaultAttrs() {
    }

    public final boolean saveSecretKey(@NotNull String address, @NotNull String secretCode) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(secretCode, "secretCode");
        if (TextUtils.isEmpty(address) || TextUtils.isEmpty(secretCode)) {
            return false;
        }
        this.secretKeyMap.put(address, secretCode);
        return write();
    }
}