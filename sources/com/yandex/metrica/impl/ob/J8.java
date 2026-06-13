package com.yandex.metrica.impl.ob;

import androidx.annotation.WorkerThread;
import defpackage.ah0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class J8 {
    public static final a b = new a(null);
    private final K8 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    public static final class b implements L8 {
        public static final b a = new b();

        @Override // com.yandex.metrica.impl.ob.L8
        public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
            JSONObject jSONObject3;
            JSONObject jSONObject4 = new JSONObject();
            Boolean bool = Boolean.FALSE;
            jSONObject4.put("first_event_done", Bm.a(jSONObject2, "first_event_done", Bm.a(jSONObject, "first_event_done", bool)));
            jSONObject4.put("init_event_done", Bm.a(jSONObject2, "init_event_done", Bm.a(jSONObject, "init_event_done", bool)));
            jSONObject4.put("report_request_id", Bm.a(jSONObject2, "report_request_id", Bm.a(jSONObject, "report_request_id", (Integer) (-1))));
            jSONObject4.put("global_number", Bm.a(jSONObject2, "global_number", Bm.a(jSONObject, "global_number", (Integer) 0)));
            jSONObject4.put("session_id", Bm.a(jSONObject2, "session_id", Bm.a(jSONObject, "session_id", (Long) (-1L))));
            jSONObject4.put("referrer_handled", Bm.a(jSONObject2, "referrer_handled", Bm.a(jSONObject, "referrer_handled", bool)));
            JSONObject jSONObject5 = null;
            if (jSONObject.has("numbers_of_type")) {
                try {
                    jSONObject3 = jSONObject.getJSONObject("numbers_of_type");
                } catch (Throwable unused) {
                    jSONObject3 = null;
                }
            } else {
                jSONObject3 = null;
            }
            if (jSONObject2.has("numbers_of_type")) {
                try {
                    jSONObject5 = jSONObject2.getJSONObject("numbers_of_type");
                } catch (Throwable unused2) {
                }
            }
            if (jSONObject5 != null) {
                jSONObject3 = jSONObject5;
            }
            jSONObject4.put("numbers_of_type", jSONObject3);
            jSONObject4.put("open_id", Bm.a(jSONObject2, "open_id", Bm.a(jSONObject, "open_id", (Integer) 1)));
            jSONObject4.put("attribution_id", Bm.a(jSONObject2, "attribution_id", Bm.a(jSONObject, "attribution_id", (Integer) 1)));
            jSONObject4.put("last_migration_api_level", Bm.a(jSONObject2, "last_migration_api_level", Bm.a(jSONObject, "last_migration_api_level", (Integer) 0)));
            return jSONObject4;
        }
    }

    public J8(N8 n8, N8 n82, String str) {
        this.a = new K8(n8, n82, "[VitalComponentDataProvider-" + str + ']', b.a);
    }

    @WorkerThread
    public final synchronized void a(boolean z) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("first_event_done", z);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…(FIRST_EVENT_DONE, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void b(boolean z) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("init_event_done", z);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…t(INIT_EVENT_DONE, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void c(int i) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("report_request_id", i);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…REPORT_REQUEST_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized JSONObject d() {
        return this.a.a().optJSONObject("numbers_of_type");
    }

    @WorkerThread
    public final synchronized int e() {
        return this.a.a().optInt("open_id", 1);
    }

    @WorkerThread
    public final synchronized boolean f() {
        return this.a.a().optBoolean("referrer_handled", false);
    }

    @WorkerThread
    public final synchronized int g() {
        return this.a.a().optInt("report_request_id", -1);
    }

    @WorkerThread
    public final synchronized long h() {
        return this.a.a().optLong("session_id", -1L);
    }

    @WorkerThread
    public final synchronized void i() {
        synchronized (this) {
        }
        int iOptInt = this.a.a().optInt("attribution_id", 1) + 1;
        synchronized (this) {
            K8 k8 = this.a;
            JSONObject jSONObjectPut = k8.a().put("attribution_id", iOptInt);
            defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…EY_ATTRIBUTION_ID, value)");
            k8.a(jSONObjectPut);
        }
    }

    @WorkerThread
    public final synchronized void j() {
        synchronized (this) {
        }
        int iOptInt = this.a.a().optInt("open_id", 1) + 1;
        synchronized (this) {
            K8 k8 = this.a;
            JSONObject jSONObjectPut = k8.a().put("open_id", iOptInt);
            defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…).put(KEY_OPEN_ID, value)");
            k8.a(jSONObjectPut);
        }
    }

    @WorkerThread
    public final synchronized boolean k() {
        return this.a.a().optBoolean("first_event_done", false);
    }

    @WorkerThread
    public final synchronized boolean l() {
        return this.a.a().optBoolean("init_event_done", false);
    }

    @WorkerThread
    public final synchronized void a(int i) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("global_number", i);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…KEY_GLOBAL_NUMBER, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized int b() {
        return this.a.a().optInt("global_number", 0);
    }

    @WorkerThread
    public final synchronized void c(boolean z) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("referrer_handled", z);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…_REFERRER_HANDLED, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void a(long j) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("session_id", j);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…ut(KEY_SESSION_ID, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized void b(int i) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("last_migration_api_level", i);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…GRATION_API_LEVEL, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized int c() {
        return this.a.a().optInt("last_migration_api_level", 0);
    }

    @WorkerThread
    public final synchronized void a(JSONObject jSONObject) {
        K8 k8 = this.a;
        JSONObject jSONObjectPut = k8.a().put("numbers_of_type", jSONObject);
        defpackage.kb.e(jSONObjectPut, "vitalDataProvider.getOrL…Y_NUMBERS_OF_TYPE, value)");
        k8.a(jSONObjectPut);
    }

    @WorkerThread
    public final synchronized int a() {
        return this.a.a().optInt("attribution_id", 1);
    }

    @WorkerThread
    public final synchronized void a(boolean z, boolean z2, Integer num, Integer num2, Long l, Boolean bool, JSONObject jSONObject, Integer num3, Integer num4, Integer num5) {
        JSONObject jSONObjectPut = new JSONObject().put("first_event_done", z).put("init_event_done", z2).put("report_request_id", num).put("global_number", num2).put("session_id", l).put("referrer_handled", bool).put("open_id", num3).put("attribution_id", num4).put("numbers_of_type", jSONObject).put("last_migration_api_level", num5);
        K8 k8 = this.a;
        defpackage.kb.e(jSONObjectPut, "json");
        k8.a(jSONObjectPut);
    }
}
