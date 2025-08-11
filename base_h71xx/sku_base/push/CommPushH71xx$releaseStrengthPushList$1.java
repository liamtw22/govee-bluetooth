package com.govee.base_h71xx.sku_base.push;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.push.CommPushH71xx", f = "CommPushH71xx.kt", i = {0, 0}, l = {129}, m = "releaseStrengthPushList", n = {"this", "needShowDialog"}, s = {"L$0", "Z$0"})
/* loaded from: classes9.dex */
final class CommPushH71xx$releaseStrengthPushList$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CommPushH71xx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommPushH71xx$releaseStrengthPushList$1(CommPushH71xx commPushH71xx, Continuation<? super CommPushH71xx$releaseStrengthPushList$1> continuation) {
        super(continuation);
        this.this$0 = commPushH71xx;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(false, this);
    }
}