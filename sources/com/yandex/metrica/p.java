package com.yandex.metrica;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0368f3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static final List<String> a = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url");

    public interface Ucc {
        void onError(@NonNull String str);

        void onResult(@NonNull JSONObject jSONObject);
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback, @NonNull List<String> list) {
        C0368f3.a(context, iIdentifierCallback, new ArrayList(list));
    }

    @NonNull
    @Deprecated
    public static YandexMetricaConfig cpcwh(YandexMetricaConfig yandexMetricaConfig, String str) {
        return C0368f3.a(yandexMetricaConfig, str);
    }

    @NonNull
    public static String gcni(@NonNull Context context) {
        return C0368f3.a(context);
    }

    @Nullable
    public static String gdid(@NonNull Context context) {
        return C0368f3.b(context);
    }

    @NonNull
    public static String gmsvn(int i) {
        return C0368f3.a(i);
    }

    public static void guc(@NonNull Ucc ucc, boolean z) {
        C0368f3.a(ucc, z);
    }

    @Nullable
    public static String guid(@NonNull Context context) {
        return C0368f3.d(context);
    }

    public static boolean iifa() {
        return C0368f3.a();
    }

    @NonNull
    public static String mpn(Context context) {
        return C0368f3.c(context);
    }

    @Nullable
    public static String pgai() {
        try {
            return (String) ((FutureTask) C0368f3.b()).get();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static Boolean plat() {
        try {
            return (Boolean) ((FutureTask) C0368f3.c()).get();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void rce(int i, String str, String str2, Map<String, String> map) {
        C0368f3.a(i, str, str2, map);
    }

    public static void rlse(@NonNull Context context, @Nullable Map<String, Object> map) {
        C0368f3.a(context, map);
    }

    public static void seb() {
        C0368f3.d();
    }

    public static void slte(Context context, boolean z) {
        C0368f3.a(context, z);
    }

    @NonNull
    public static String u(@NonNull String str) {
        return C0368f3.a(str);
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback, @NonNull String... strArr) {
        a(context, iIdentifierCallback, (List<String>) Arrays.asList(strArr));
    }

    public static void a(Context context, IIdentifierCallback iIdentifierCallback) {
        a(context, iIdentifierCallback, a);
    }
}
