package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.scenes.builder.BaseCmdModel;
import com.govee.base2home.scenes.builder.BleCmdBuilder;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public abstract class BleCmdBuilderH71xx<T extends BaseCmdModel> extends BleCmdBuilder<T> {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private final String[] f79098c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    private final UUID f79099d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    private final UUID f79100e;

    public BleCmdBuilderH71xx(@NotNull String[] supportKeysArray, @NotNull UUID pServiceUuid, @NotNull UUID pCharacteristicUUID) {
        Intrinsics.checkNotNullParameter(supportKeysArray, "supportKeysArray");
        Intrinsics.checkNotNullParameter(pServiceUuid, "pServiceUuid");
        Intrinsics.checkNotNullParameter(pCharacteristicUUID, "pCharacteristicUUID");
        this.f79098c = supportKeysArray;
        this.f79099d = pServiceUuid;
        this.f79100e = pCharacteristicUUID;
    }

    @Override // com.govee.base2home.scenes.builder.BleCmdBuilder
    @NotNull
    public UUID e(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f79100e;
    }

    @Override // com.govee.base2home.scenes.builder.BleCmdBuilder
    @NotNull
    public UUID f(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f79099d;
    }

    @Override // com.govee.base2home.scenes.builder.BleCmdBuilder
    @NotNull
    public String[] g() {
        return this.f79098c;
    }
}