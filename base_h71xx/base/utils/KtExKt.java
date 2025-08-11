package com.govee.base_h71xx.base.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ihoment.base2app.BaseApplication;
import com.ihoment.base2app.util.AppUtil;
import com.ihoment.base2app.util.ToastUtil;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class KtExKt {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    private static final Lazy f76579a = LazyKt.lazy(new Function0() { // from class: com.govee.base_h71xx.base.utils.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return KtExKt.b();
        }
    });

    public static final void addViewMargin(@NotNull ConstraintLayout constraintLayout, @NotNull View subView, int i2, int i3, int i5, int i6) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
        Intrinsics.checkNotNullParameter(subView, "subView");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i3, i5);
        layoutParams.topToBottom = i2;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i6;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        constraintLayout.addView(subView, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context b() {
        return BaseApplication.getContext();
    }

    public static final Context getAppContext() {
        return (Context) f76579a.getValue();
    }

    @NotNull
    public static final <T> Class<T> getClass(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<T of com.govee.base_h71xx.base.utils.KtExKt.getClass>");
        return (Class) type;
    }

    public static final <VM> VM getVmClazz(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        return (VM) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
    }

    @NotNull
    public static final <T> KClass<T> getVmKClass(@NotNull Object obj) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Object vmClazz = getVmClazz(obj);
        Intrinsics.checkNotNull(vmClazz, "null cannot be cast to non-null type java.lang.Class<T of com.govee.base_h71xx.base.utils.KtExKt.getVmKClass>");
        Class<?> cls = Class.forName(((Class) vmClazz).getName());
        Intrinsics.checkNotNullExpressionValue(cls, "forName(...)");
        KClass<T> kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
        Intrinsics.checkNotNull(kotlinClass, "null cannot be cast to non-null type kotlin.reflect.KClass<T of com.govee.base_h71xx.base.utils.KtExKt.getVmKClass>");
        return kotlinClass;
    }

    @NotNull
    public static final String toJson(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            return new Gson().toJson(obj);
        } catch (Exception unused) {
            return "";
        }
    }

    public static final /* synthetic */ <T> List<T> toObjList(String str) throws JsonSyntaxException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Gson gson = new Gson();
        Intrinsics.needClassReification();
        Object objFromJson = gson.fromJson(str, new TypeToken<List<? extends T>>() { // from class: com.govee.base_h71xx.base.utils.KtExKt.toObjList.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (List) objFromJson;
    }

    public static final /* synthetic */ <T> T toObject(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Gson gson = new Gson();
        Intrinsics.needClassReification();
        return (T) gson.fromJson(str, new TypeToken<T>() { // from class: com.govee.base_h71xx.base.utils.KtExKt.toObject.1
        }.getType());
    }

    public static final int toScreenW(int i2) {
        return (AppUtil.getScreenWidth() * i2) / 375;
    }

    public static final void toast(int i2) {
        ToastUtil.getInstance().toast(i2);
    }

    public static final int toScreenW(float f) {
        return (int) ((AppUtil.getScreenWidth() * f) / 375);
    }

    public static final void toast(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ToastUtil.getInstance().toast(str);
    }
}