package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.YandexMetricaConfig;
import com.yandex.metrica.b;
import com.yandex.metrica.p;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0368f3 {
    public static C0779vg a = new C0779vg(Y.g().c(), new C0804wg());

    public static void a(@NonNull Context context, @NonNull IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        a.a(context, iIdentifierCallback, list);
    }

    @Nullable
    public static Future<String> b() {
        return a.b();
    }

    @NonNull
    public static String c(@NonNull Context context) {
        return a.c(context);
    }

    @Nullable
    public static String d(@NonNull Context context) {
        return a.d(context);
    }

    public static boolean a() {
        return a.a();
    }

    @Nullable
    public static String b(@NonNull Context context) {
        return a.b(context);
    }

    @Nullable
    public static Future<Boolean> c() {
        return a.c();
    }

    public static void d() {
        a.d();
    }

    @NonNull
    public static String a(Context context) {
        return a.a(context);
    }

    public static void a(int i, String str, String str2, Map<String, String> map) {
        a.a(i, str, str2, map);
    }

    @NonNull
    public static String a(@Nullable String str) {
        a.getClass();
        return B2.c(str);
    }

    @NonNull
    public static String a(int i) {
        a.getClass();
        return C0465j1.a(i);
    }

    @NonNull
    public static YandexMetricaConfig a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull String str) {
        a.getClass();
        b.a aVarA = com.yandex.metrica.b.a(yandexMetricaConfig);
        aVarA.c = Collections.singletonList(str);
        return aVarA.c();
    }

    @NonNull
    public static YandexMetricaConfig a(@NonNull YandexMetricaConfig yandexMetricaConfig, @NonNull List<String> list) {
        a.getClass();
        b.a aVarA = com.yandex.metrica.b.a(yandexMetricaConfig);
        aVarA.c = list;
        return aVarA.c();
    }

    public static void a(Context context, boolean z) {
        a.a(context, z);
    }

    public static void a(@NonNull p.Ucc ucc, boolean z) {
        a.a(ucc, z);
    }

    public static void a(@NonNull Context context, @Nullable Map<String, Object> map) {
        a.a(context, map);
    }
}
