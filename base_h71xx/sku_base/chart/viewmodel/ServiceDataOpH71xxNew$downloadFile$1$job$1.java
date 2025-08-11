package com.govee.base_h71xx.sku_base.chart.viewmodel;

import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1", f = "ServiceDataOpH71xxNew.kt", i = {0, 0}, l = {210, 210}, m = "invokeSuspend", n = {"fileName", "file"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
final class ServiceDataOpH71xxNew$downloadFile$1$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $link;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ServiceDataOpH71xxNew this$0;

    /* renamed from: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements FlowCollector {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ServiceDataOpH71xxNew f79045c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f79046d;
        final /* synthetic */ File f;

        AnonymousClass1(ServiceDataOpH71xxNew serviceDataOpH71xxNew, String str, File file) {
            this.f79045c = serviceDataOpH71xxNew;
            this.f79046d = str;
            this.f = file;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(com.govee.base2home.update.downloadv2.DownloadState r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            /*
                Method dump skipped, instructions count: 243
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1.AnonymousClass1.emit(com.govee.base2home.update.downloadv2.DownloadState, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServiceDataOpH71xxNew$downloadFile$1$job$1(String str, ServiceDataOpH71xxNew serviceDataOpH71xxNew, Continuation<? super ServiceDataOpH71xxNew$downloadFile$1$job$1> continuation) {
        super(2, continuation);
        this.$link = str;
        this.this$0 = serviceDataOpH71xxNew;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ServiceDataOpH71xxNew$downloadFile$1$job$1(this.$link, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        if (((kotlinx.coroutines.flow.Flow) r9).collect(r4, r8) == r0) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1a:
            java.lang.Object r1 = r8.L$1
            java.io.File r1 = (java.io.File) r1
            java.lang.Object r3 = r8.L$0
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.throwOnFailure(r9)
            goto L63
        L26:
            kotlin.ResultKt.throwOnFailure(r9)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r4)
            java.lang.String r1 = ".txt"
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            java.io.File r1 = new java.io.File
            com.ihoment.base2app.BaseApplication r6 = com.ihoment.base2app.BaseApplication.getBaseApplication()
            java.io.File r6 = r6.getCacheDir()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r1.<init>(r6, r4)
            com.govee.base2home.update.downloadv2.DownloadManager r4 = com.govee.base2home.update.downloadv2.DownloadManager.f34675a
            java.lang.String r5 = r8.$link
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r3
            java.lang.Object r3 = r4.a(r5, r1, r8)
            if (r3 != r0) goto L60
            goto L79
        L60:
            r7 = r3
            r3 = r9
            r9 = r7
        L63:
            kotlinx.coroutines.flow.Flow r9 = (kotlinx.coroutines.flow.Flow) r9
            com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1$1 r4 = new com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1$1
            com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew r5 = r8.this$0
            r4.<init>(r5, r3, r1)
            r1 = 0
            r8.L$0 = r1
            r8.L$1 = r1
            r8.label = r2
            java.lang.Object r9 = r9.collect(r4, r8)
            if (r9 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r9 = kotlin.Unit.f141676a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.chart.viewmodel.ServiceDataOpH71xxNew$downloadFile$1$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ServiceDataOpH71xxNew$downloadFile$1$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f141676a);
    }
}