package com.govee.base_h71xx.sku_base.push;

import android.app.Activity;
import android.content.DialogInterface;
import com.govee.base2home.alarm.AlarmConfig;
import com.govee.base2home.alarm.AlarmManager;
import com.govee.base2home.community.feedback.FbAcJump;
import com.govee.base2home.push.IPush;
import com.govee.base2home.push.PushUtil;
import com.govee.base2kt.ext.KtExtKt;
import com.govee.base_h71xx.base.dialog.BaseDialog;
import com.govee.base_h71xx.base.dialog.ConfirmDialog;
import com.govee.push.NotificationConfig;
import com.govee.push.NotifyManager;
import com.govee.push.PushData;
import com.govee.push.PushDataLocal;
import com.govee.push.event.NotificationClickEvent;
import com.govee.push.event.NotificationDeleteEvent;
import com.govee.ui.R;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.infra.LogInfra;
import com.ihoment.base2app.infra.SafeLog;
import com.ihoment.base2app.util.JsonUtil;
import com.ihoment.base2app.util.ResUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nCommPushH71xx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommPushH71xx.kt\ncom/govee/base_h71xx/sku_base/push/CommPushH71xx\n+ 2 SafeLog.kt\ncom/ihoment/base2app/infra/SafeLog$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n18#2,4:185\n32#2,4:189\n18#2,4:193\n32#2,4:198\n32#2,4:202\n70#2,4:207\n18#2,4:212\n18#2,4:216\n1#3:197\n1869#4:206\n1870#4:211\n*S KotlinDebug\n*F\n+ 1 CommPushH71xx.kt\ncom/govee/base_h71xx/sku_base/push/CommPushH71xx\n*L\n70#1:185,4\n73#1:189,4\n85#1:193,4\n101#1:198,4\n113#1:202,4\n126#1:207,4\n150#1:212,4\n169#1:216,4\n125#1:206\n125#1:211\n*E\n"})
/* loaded from: classes9.dex */
public abstract class CommPushH71xx implements IPush {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Companion f79089d = new Companion(null);

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String f79090e = "high_temperature_protected";

    @NotNull
    public static final String f = "KettleSiCtrlLostEfficacy";

    /* renamed from: a, reason: collision with root package name */
    private String f79091a = getClass().getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    private HashMap<String, PushDataLocal> f79092b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    private HashMap<String, BaseDialog> f79093c = new HashMap<>();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(final String str, final String str2, String str3) {
        BaseDialog baseDialog = this.f79093c.get(CommPushH71xxKt.a(str, str2));
        if (baseDialog != null) {
            baseDialog.hide();
        }
        final Activity topActivity = BaseApplication.getBaseApplication().getTopActivity();
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f79091a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG, "push-->" + (topActivity != null ? topActivity.getLocalClassName() : null) + "-" + (topActivity != null ? topActivity.getPackageName() : null));
        }
        if (topActivity != null && !topActivity.isFinishing()) {
            String stringFormat = ResUtil.getStringFormat(R.string.app_hint_e2_error_s_s, str3, "E2");
            Intrinsics.checkNotNullExpressionValue(stringFormat, "getStringFormat(...)");
            BaseDialog baseDialogB = new ConfirmDialog.Builder(topActivity, 0, stringFormat, 2, null).P(R.string.cancel).V(false).Q(R.string.feedback_ac_title).W(new ConfirmDialog.DoneListener() { // from class: com.govee.base_h71xx.sku_base.push.CommPushH71xx$showE2Dialog$dialog$1
                @Override // com.govee.base_h71xx.base.dialog.ConfirmDialog.DoneListener
                public void done() {
                    FbAcJump.jumpFbAc(topActivity, true, str);
                }
            }).b();
            baseDialogB.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.govee.base_h71xx.sku_base.push.a
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    CommPushH71xx.e(this.f79096c, str, str2, dialogInterface);
                }
            });
            baseDialogB.show();
            this.f79093c.put(CommPushH71xxKt.a(str, str2), baseDialogB);
        }
        String TAG2 = this.f79091a;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.d(TAG2, "push-->显示e2弹窗");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(CommPushH71xx commPushH71xx, String str, String str2, DialogInterface dialogInterface) {
        commPushH71xx.f79093c.remove(CommPushH71xxKt.a(str, str2));
    }

    public final void b() {
        AlarmManager.f26919b.cancelAllAlarm();
        this.f79092b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(boolean r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$1
            if (r0 == 0) goto L13
            r0 = r13
            com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$1 r0 = (com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$1 r0 = new com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            boolean r12 = r0.Z$0
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$0
            com.govee.base_h71xx.sku_base.push.CommPushH71xx r4 = (com.govee.base_h71xx.sku_base.push.CommPushH71xx) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto L51
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            kotlin.ResultKt.throwOnFailure(r13)
            java.util.HashMap<java.lang.String, com.govee.push.PushDataLocal> r13 = r11.f79092b
            java.util.Collection r13 = r13.values()
            java.lang.String r2 = "<get-values>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            r4 = r11
            r2 = r13
        L51:
            boolean r13 = r2.hasNext()
            if (r13 == 0) goto Ld0
            java.lang.Object r13 = r2.next()
            com.govee.push.PushDataLocal r13 = (com.govee.push.PushDataLocal) r13
            com.ihoment.base2app.infra.SafeLog$Companion r5 = com.ihoment.base2app.infra.SafeLog.Companion
            java.lang.String r5 = r4.f79091a
            java.lang.String r6 = "TAG"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            boolean r6 = com.ihoment.base2app.infra.LogInfra.openLog()
            if (r6 != 0) goto L70
            boolean r6 = com.ihoment.base2app.infra.SafeLog.BLE_BROADCAST_LOG_OPEN
            if (r6 == 0) goto La2
        L70:
            java.lang.String r6 = r13.sku
            java.lang.String r7 = r13.device
            int r8 = r13.f130248a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "---------释放所有强力通知，暂停 "
            r9.append(r10)
            r9.append(r6)
            java.lang.String r6 = " - "
            r9.append(r6)
            r9.append(r7)
            java.lang.String r6 = " notifyId: "
            r9.append(r6)
            r9.append(r8)
            java.lang.String r6 = " needShowDialog："
            r9.append(r6)
            r9.append(r12)
            java.lang.String r6 = r9.toString()
            com.ihoment.base2app.infra.LogInfra.Log.e(r5, r6)
        La2:
            com.govee.base2home.alarm.AlarmManager r5 = com.govee.base2home.alarm.AlarmManager.f26919b
            java.lang.String r6 = r13.sku
            java.lang.String r7 = r13.device
            r5.stopAlarm(r6, r7)
            java.lang.String r5 = r13.f130249b
            java.lang.String r6 = "KettleSiCtrlLostEfficacy"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L51
            if (r12 == 0) goto L51
            kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
            com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$2$2 r6 = new com.govee.base_h71xx.sku_base.push.CommPushH71xx$releaseStrengthPushList$2$2
            r7 = 0
            r6.<init>(r4, r13, r7)
            r0.L$0 = r4
            r0.L$1 = r2
            r0.Z$0 = r12
            r0.label = r3
            java.lang.Object r13 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r13 != r1) goto L51
            return r1
        Ld0:
            java.util.HashMap<java.lang.String, com.govee.push.PushDataLocal> r12 = r4.f79092b
            r12.clear()
            kotlin.Unit r12 = kotlin.Unit.f141676a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.govee.base_h71xx.sku_base.push.CommPushH71xx.c(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.govee.base2home.push.IPush
    public boolean checkConsumePush(@Nullable NotificationClickEvent notificationClickEvent) {
        Object next;
        Collection<PushDataLocal> collectionValues = this.f79092b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it2 = collectionValues.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            PushDataLocal pushDataLocal = (PushDataLocal) next;
            if (notificationClickEvent != null && pushDataLocal.f130248a == notificationClickEvent.f130274a) {
                break;
            }
        }
        PushDataLocal pushDataLocal2 = (PushDataLocal) next;
        if (pushDataLocal2 != null) {
            SafeLog.Companion companion = SafeLog.Companion;
            String TAG = this.f79091a;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                LogInfra.Log.w(TAG, "---------点击通知消费，存在强力铃声，暂停 " + pushDataLocal2.sku + " - " + pushDataLocal2.device + " notifyId: " + (notificationClickEvent != null ? Integer.valueOf(notificationClickEvent.f130274a) : null));
            }
            AlarmManager.f26919b.stopAlarm(pushDataLocal2.sku, pushDataLocal2.device);
        }
        return false;
    }

    @Override // com.govee.base2home.push.IPush
    public boolean checkDeletePush(@Nullable NotificationDeleteEvent notificationDeleteEvent) {
        Object next;
        Collection<PushDataLocal> collectionValues = this.f79092b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it2 = collectionValues.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            PushDataLocal pushDataLocal = (PushDataLocal) next;
            if (notificationDeleteEvent != null && pushDataLocal.f130248a == notificationDeleteEvent.f130278a) {
                break;
            }
        }
        PushDataLocal pushDataLocal2 = (PushDataLocal) next;
        if (pushDataLocal2 == null) {
            return false;
        }
        SafeLog.Companion companion = SafeLog.Companion;
        String TAG = this.f79091a;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
            LogInfra.Log.w(TAG, "---------点击通知消费，存在强力铃声，暂停 " + pushDataLocal2.sku + " - " + pushDataLocal2.device + " notifyId: " + (notificationDeleteEvent != null ? Integer.valueOf(notificationDeleteEvent.f130278a) : null));
        }
        AlarmManager.f26919b.stopAlarm(pushDataLocal2.sku, pushDataLocal2.device);
        return true;
    }

    @Override // com.govee.base2home.push.IPush
    public void showPushData(@NotNull PushData pushData) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        String str = pushData.data;
        if (LogInfra.openLog()) {
            LogInfra.Log.i(this.f79091a, "showPush() data = " + KtExtKt.toJson(pushData));
        }
        MsgPush msgPush = (MsgPush) JsonUtil.fromJson(str, MsgPush.class);
        if (msgPush != null) {
            String deviceName = msgPush.getDeviceName();
            String message = msgPush.getMessage();
            int notifyId = PushUtil.getNotifyId();
            String string = ResUtil.getString(R.string.channel_id_warning_string);
            int i2 = R.mipmap.new_icon_push;
            boolean zIsInBackground = BaseApplication.getBaseApplication().isInBackground();
            String type = msgPush.getType();
            String str2 = f;
            if (Intrinsics.areEqual(type, f)) {
                String str3 = pushData.sku + "_" + pushData.device;
                if (zIsInBackground) {
                    SafeLog.Companion companion = SafeLog.Companion;
                    String TAG = this.f79091a;
                    Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.d(TAG, "后台KettleSiCtrlLostEfficacy--》响铃");
                    }
                    if (this.f79092b.get(str3) != null) {
                        AlarmManager.f26919b.stopAlarm(pushData.sku, pushData.device);
                        String TAG2 = this.f79091a;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                            LogInfra.Log.w(TAG2, "==========已存在播报铃声，暂停 " + str3);
                        }
                    }
                    HashMap<String, PushDataLocal> map = this.f79092b;
                    PushDataLocal pushDataLocalCopyPushData = PushDataLocal.copyPushData(pushData);
                    pushDataLocalCopyPushData.f(notifyId);
                    pushDataLocalCopyPushData.d(f);
                    pushDataLocalCopyPushData.e(deviceName);
                    map.put(str3, pushDataLocalCopyPushData);
                    AlarmManager.f26919b.startAlarm(new AlarmConfig.Builder(pushData.sku, pushData.device).o(-1).p(false).q(true).l());
                } else {
                    SafeLog.Companion companion2 = SafeLog.Companion;
                    String TAG3 = this.f79091a;
                    Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                    if (LogInfra.openLog() || SafeLog.BLE_BROADCAST_LOG_OPEN) {
                        LogInfra.Log.d(TAG3, "后台KettleSiCtrlLostEfficacy--》弹窗");
                    }
                    String sku = pushData.sku;
                    Intrinsics.checkNotNullExpressionValue(sku, "sku");
                    String device = pushData.device;
                    Intrinsics.checkNotNullExpressionValue(device, "device");
                    d(sku, device, msgPush.getDeviceName());
                }
            } else {
                str2 = "high_temperature_protected";
            }
            NotifyManager.getInstance().f(BaseApplication.getContext(), notifyId, new NotificationConfig("", message, i2, true, false, false, -1, str2, string), Boolean.TRUE);
        }
    }
}