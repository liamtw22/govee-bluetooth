package com.govee.base_h71xx.sku_base.scenes.builder;

import com.govee.base2home.scenes.builder.BaseCmdModel;
import com.govee.base2home.scenes.builder.CmdBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public abstract class IotCmdBuilderH71xx<T extends BaseCmdModel> extends CmdBuilder<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private final String[] f79101a;

    public IotCmdBuilderH71xx(@NotNull String[] supportKeysArray) {
        Intrinsics.checkNotNullParameter(supportKeysArray, "supportKeysArray");
        this.f79101a = supportKeysArray;
    }

    @Override // com.govee.base2home.scenes.builder.CmdBuilder
    @NotNull
    public String[] e() {
        return this.f79101a;
    }
}