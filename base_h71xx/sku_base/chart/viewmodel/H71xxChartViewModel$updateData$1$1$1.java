package com.govee.base_h71xx.sku_base.chart.viewmodel;

import com.govee.base2newth.net.RequestUploadData;
import com.govee.db.dao.AccountDatabase;
import com.govee.db.dao.H71xxModeChartDao;
import com.govee.db.table.H71xxModeChartTable;
import com.govee.home.account.config.AccountConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1", f = "H71xxChartViewModel.kt", i = {}, l = {87, 88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class H71xxChartViewModel$updateData$1$1$1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callBack;
    final /* synthetic */ String $device;
    final /* synthetic */ RequestUploadData $requestUploadData;
    final /* synthetic */ String $sku;
    final /* synthetic */ List<H71xxModeChartTable> $temHums;
    int label;
    final /* synthetic */ H71xxChartViewModel this$0;

    @DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1$1", f = "H71xxChartViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nH71xxChartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel$updateData$1$1$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1869#2,2:268\n*S KotlinDebug\n*F\n+ 1 H71xxChartViewModel.kt\ncom/govee/base_h71xx/sku_base/chart/viewmodel/H71xxChartViewModel$updateData$1$1$1$1\n*L\n90#1:268,2\n*E\n"})
    /* renamed from: com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callBack;
        final /* synthetic */ String $device;
        final /* synthetic */ String $sku;
        final /* synthetic */ List<H71xxModeChartTable> $temHums;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<H71xxModeChartTable> list, Function1<? super Boolean, Unit> function1, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$temHums = list;
            this.$callBack = function1;
            this.$sku = str;
            this.$device = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive((CoroutineScope) this.L$0)) {
                    return Unit.f141676a;
                }
                List<H71xxModeChartTable> list = this.$temHums;
                String str3 = this.$sku;
                str = str3;
                str2 = this.$device;
                it2 = list.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$2;
                String str4 = (String) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str4;
            }
            while (it2.hasNext()) {
                H71xxModeChartTable h71xxModeChartTable = (H71xxModeChartTable) it2.next();
                H71xxModeChartDao h71xxModeChartDaoL = AccountDatabase.f86342b.c(AccountConfig.read().getAccountId()).l();
                long jQ = h71xxModeChartTable.q();
                this.L$0 = str;
                this.L$1 = str2;
                this.L$2 = it2;
                this.label = 1;
                if (h71xxModeChartDaoL.updateForm(str, str2, jQ, 4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$callBack.invoke(Boxing.boxBoolean(true));
            return Unit.f141676a;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(CoroutineScope coroutineScope, String str, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$temHums, this.$callBack, this.$sku, this.$device, continuation);
            anonymousClass1.L$0 = coroutineScope;
            return anonymousClass1.invokeSuspend(Unit.f141676a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    H71xxChartViewModel$updateData$1$1$1(H71xxChartViewModel h71xxChartViewModel, RequestUploadData requestUploadData, List<H71xxModeChartTable> list, Function1<? super Boolean, Unit> function1, String str, String str2, Continuation<? super H71xxChartViewModel$updateData$1$1$1> continuation) {
        super(3, continuation);
        this.this$0 = h71xxChartViewModel;
        this.$requestUploadData = requestUploadData;
        this.$temHums = list;
        this.$callBack = function1;
        this.$sku = str;
        this.$device = str2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (com.govee.mvvm.ext.BaseViewModelExtKt.executeResponse((com.govee.mvvm.network.BaseStatusResponse) r10, r3, r9) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4b
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L32
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel r10 = r9.this$0
            com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartRepository r10 = com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel.access$getRepository(r10)
            com.govee.base2newth.net.RequestUploadData r1 = r9.$requestUploadData
            r9.label = r3
            java.lang.Object r10 = r10.h(r1, r9)
            if (r10 != r0) goto L32
            goto L4a
        L32:
            com.govee.mvvm.network.BaseStatusResponse r10 = (com.govee.mvvm.network.BaseStatusResponse) r10
            com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1$1 r3 = new com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1$1
            java.util.List<com.govee.db.table.H71xxModeChartTable> r4 = r9.$temHums
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r9.$callBack
            java.lang.String r6 = r9.$sku
            java.lang.String r7 = r9.$device
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r9.label = r2
            java.lang.Object r10 = com.govee.mvvm.ext.BaseViewModelExtKt.executeResponse(r10, r3, r9)
            if (r10 != r0) goto L4b
        L4a:
            return r0
        L4b:
            kotlin.Unit r10 = kotlin.Unit.f141676a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.H71xxChartViewModel$updateData$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(CoroutineScope coroutineScope, String str, Continuation<? super Unit> continuation) {
        return new H71xxChartViewModel$updateData$1$1$1(this.this$0, this.$requestUploadData, this.$temHums, this.$callBack, this.$sku, this.$device, continuation).invokeSuspend(Unit.f141676a);
    }
}