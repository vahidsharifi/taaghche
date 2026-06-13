package com.yandex.metrica.impl.ob;

import android.util.Base64;
import androidx.annotation.WorkerThread;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.d00;
import io.adtrace.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class I8 {
    private final K8 a;

    public static final class a implements L8 {
        public static final a a = new a();

        @Override // com.yandex.metrica.impl.ob.L8
        public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("device_id", Bm.a(jSONObject, jSONObject2, "device_id"));
            jSONObject3.put("device_id_hash", Bm.a(jSONObject, jSONObject2, "device_id_hash"));
            jSONObject3.put(Constants.REFERRER, Bm.a(jSONObject, jSONObject2, Constants.REFERRER));
            jSONObject3.put("referrer_checked", Bm.a(jSONObject2, "referrer_checked", Bm.a(jSONObject, "referrer_checked", Boolean.FALSE)));
            jSONObject3.put(FirebaseAnalytics.Param.LOCATION_ID, Bm.a(jSONObject2, FirebaseAnalytics.Param.LOCATION_ID, Bm.a(jSONObject, FirebaseAnalytics.Param.LOCATION_ID, (Long) (-1L))));
            jSONObject3.put("lbs_id", Bm.a(jSONObject2, "lbs_id", Bm.a(jSONObject, "lbs_id", (Long) (-1L))));
            jSONObject3.put("location_request_id", Bm.a(jSONObject2, "location_request_id", Bm.a(jSONObject, "location_request_id", (Long) (-1L))));
            jSONObject3.put("last_migration_api_level", Bm.a(jSONObject2, "last_migration_api_level", Bm.a(jSONObject, "last_migration_api_level", (Integer) (-1))));
            return jSONObject3;
        }
    }

    public I8(N8 n8, N8 n82) {
        this.a = new K8(n8, n82, "[VitalCommonDataProvider]", a.a);
    }

    @WorkerThread
    public final synchronized String a() {
        return Bm.b(this.a.a(), "device_id");
    }

    @WorkerThread
    public final synchronized String b() {
        return Bm.b(this.a.a(), "device_id_hash");
    }

    @WorkerThread
    public final synchronized void c(long j) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("location_request_id", j);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…CATION_REQUEST_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized long d() {
        return this.a.a().optLong("lbs_id", -1L);
    }

    @WorkerThread
    public final synchronized long e() {
        return this.a.a().optLong(FirebaseAnalytics.Param.LOCATION_ID, -1L);
    }

    @WorkerThread
    public final synchronized long f() {
        return this.a.a().optLong("location_request_id", -1L);
    }

    @WorkerThread
    public final synchronized Ig g() {
        Ig igA;
        String strB = Bm.b(this.a.a(), Constants.REFERRER);
        if (strB != null) {
            try {
                byte[] bytes = strB.getBytes(d00.a);
                defpackage.kb.e(bytes, "(this as java.lang.String).getBytes(charset)");
                igA = Ig.a(Base64.decode(bytes, 0));
            } catch (Throwable unused) {
                igA = null;
            }
        } else {
            igA = null;
        }
        return igA;
    }

    @WorkerThread
    public final synchronized boolean h() {
        return this.a.a().optBoolean("referrer_checked", false);
    }

    @WorkerThread
    public final synchronized void a(String str) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("device_id", str);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…put(KEY_DEVICE_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void b(String str) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("device_id_hash", str);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…EY_DEVICE_ID_HASH, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized int c() {
        return this.a.a().optInt("last_migration_api_level", -1);
    }

    @WorkerThread
    public final synchronized void a(Ig ig) {
        String str;
        K8 k8 = this.a;
        JSONObject jSONObjectA = k8.a();
        if (ig != null) {
            byte[] bArrEncode = Base64.encode(ig.a(), 0);
            defpackage.kb.e(bArrEncode, "Base64.encode(toProto(), 0)");
            str = new String(bArrEncode, d00.a);
        } else {
            str = null;
        }
        JSONObject jSONObjectPut = jSONObjectA.put(Constants.REFERRER, str);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…value?.toEncodedString())");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void b(long j) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put(FirebaseAnalytics.Param.LOCATION_ID, j);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…t(KEY_LOCATION_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void a(boolean z) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("referrer_checked", z);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…_REFERRER_CHECKED, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void a(long j) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("lbs_id", j);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…().put(KEY_LBS_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void a(int i) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("last_migration_api_level", i);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…GRATION_API_LEVEL, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void a(String str, String str2, String str3, Boolean bool, Long l, Long l2, Long l3, Integer num) {
        JSONObject jSONObjectPut = new JSONObject().put("device_id", str).put("device_id_hash", str2).put(Constants.REFERRER, str3).put("referrer_checked", bool).put(FirebaseAnalytics.Param.LOCATION_ID, l).put("lbs_id", l2).put("location_request_id", l3).put("last_migration_api_level", num);
        K8 k8 = this.a;
        defpackage.kb.e(jSONObjectPut, "json");
        k8.a(jSONObjectPut);
    }
}
