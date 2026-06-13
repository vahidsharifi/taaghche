package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class tx0 {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static final ConcurrentLinkedQueue<c> b = new ConcurrentLinkedQueue<>();
    public static final Map<String, JSONObject> c = new ConcurrentHashMap();

    @Nullable
    public static Long d;

    public static class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public a(String str, Context context, String str2) {
            this.a = str;
            this.b = context;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONObject jSONObjectA = tx0.a(this.a);
            if (jSONObjectA != null) {
                tx0.d(this.a, jSONObjectA);
                this.b.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(this.c, jSONObjectA.toString()).apply();
                tx0.d = Long.valueOf(System.currentTimeMillis());
            }
            tx0.e();
            tx0.a.set(false);
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a();
        }
    }

    public interface c {
        void a();
    }

    @Nullable
    public static JSONObject a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
        HashSet<uv1> hashSet = com.facebook.c.a;
        bundle.putString("sdk_version", "5.15.3");
        bundle.putString("fields", "gatekeepers");
        GraphRequest graphRequestM = GraphRequest.m(String.format("%s/%s", str, "mobile_sdk_gk"));
        graphRequestM.i = true;
        graphRequestM.e = bundle;
        return graphRequestM.d().b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, org.json.JSONObject>, java.util.concurrent.ConcurrentHashMap] */
    public static boolean b(String str, String str2, boolean z) {
        c(null);
        if (str2 != null) {
            ?? r0 = c;
            if (r0.containsKey(str2)) {
                return ((JSONObject) r0.get(str2)).optBoolean(str, z);
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:14:0x0026, B:17:0x002b, B:21:0x0045, B:23:0x0056, B:27:0x0061, B:28:0x0064, B:32:0x006c, B:36:0x0076, B:25:0x005d, B:9:0x0011), top: B:42:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[Catch: all -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000a, B:14:0x0026, B:17:0x002b, B:21:0x0045, B:23:0x0056, B:27:0x0061, B:28:0x0064, B:32:0x006c, B:36:0x0076, B:25:0x005d, B:9:0x0011), top: B:42:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void c(@androidx.annotation.Nullable tx0.c r8) {
        /*
            java.lang.Class<tx0> r0 = defpackage.tx0.class
            monitor-enter(r0)
            if (r8 == 0) goto La
            java.util.concurrent.ConcurrentLinkedQueue<tx0$c> r1 = defpackage.tx0.b     // Catch: java.lang.Throwable -> L80
            r1.add(r8)     // Catch: java.lang.Throwable -> L80
        La:
            java.lang.Long r8 = defpackage.tx0.d     // Catch: java.lang.Throwable -> L80
            r1 = 0
            r2 = 1
            if (r8 != 0) goto L11
            goto L23
        L11:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L80
            long r5 = r8.longValue()     // Catch: java.lang.Throwable -> L80
            long r3 = r3 - r5
            r5 = 3600000(0x36ee80, double:1.7786363E-317)
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 >= 0) goto L23
            r8 = 1
            goto L24
        L23:
            r8 = 0
        L24:
            if (r8 == 0) goto L2b
            e()     // Catch: java.lang.Throwable -> L80
            monitor-exit(r0)
            return
        L2b:
            java.util.HashSet<uv1> r8 = com.facebook.c.a     // Catch: java.lang.Throwable -> L80
            defpackage.at3.d()     // Catch: java.lang.Throwable -> L80
            android.content.Context r8 = com.facebook.c.i     // Catch: java.lang.Throwable -> L80
            defpackage.at3.d()     // Catch: java.lang.Throwable -> L80
            java.lang.String r3 = com.facebook.c.c     // Catch: java.lang.Throwable -> L80
            java.lang.String r4 = "com.facebook.internal.APP_GATEKEEPERS.%s"
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L80
            r5[r1] = r3     // Catch: java.lang.Throwable -> L80
            java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch: java.lang.Throwable -> L80
            if (r8 != 0) goto L45
            monitor-exit(r0)
            return
        L45:
            java.lang.String r5 = "com.facebook.internal.preferences.APP_GATEKEEPERS"
            android.content.SharedPreferences r5 = r8.getSharedPreferences(r5, r1)     // Catch: java.lang.Throwable -> L80
            r6 = 0
            java.lang.String r5 = r5.getString(r4, r6)     // Catch: java.lang.Throwable -> L80
            boolean r7 = defpackage.us3.q(r5)     // Catch: java.lang.Throwable -> L80
            if (r7 != 0) goto L64
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5d java.lang.Throwable -> L80
            r7.<init>(r5)     // Catch: org.json.JSONException -> L5d java.lang.Throwable -> L80
            r6 = r7
            goto L5f
        L5d:
            java.util.HashSet<uv1> r5 = com.facebook.c.a     // Catch: java.lang.Throwable -> L80
        L5f:
            if (r6 == 0) goto L64
            d(r3, r6)     // Catch: java.lang.Throwable -> L80
        L64:
            java.util.concurrent.Executor r5 = com.facebook.c.b()     // Catch: java.lang.Throwable -> L80
            if (r5 != 0) goto L6c
            monitor-exit(r0)
            return
        L6c:
            java.util.concurrent.atomic.AtomicBoolean r6 = defpackage.tx0.a     // Catch: java.lang.Throwable -> L80
            boolean r1 = r6.compareAndSet(r1, r2)     // Catch: java.lang.Throwable -> L80
            if (r1 != 0) goto L76
            monitor-exit(r0)
            return
        L76:
            tx0$a r1 = new tx0$a     // Catch: java.lang.Throwable -> L80
            r1.<init>(r3, r8, r4)     // Catch: java.lang.Throwable -> L80
            r5.execute(r1)     // Catch: java.lang.Throwable -> L80
            monitor-exit(r0)
            return
        L80:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx0.c(tx0$c):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map<java.lang.String, org.json.JSONObject>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map<java.lang.String, org.json.JSONObject>, java.util.concurrent.ConcurrentHashMap] */
    public static synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ?? r1 = c;
        jSONObject2 = r1.containsKey(str) ? (JSONObject) r1.get(str) : new JSONObject();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optJSONArray("gatekeepers") == null) {
            c.put(str, jSONObject2);
        } else {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                    jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                } catch (JSONException unused) {
                    HashSet<uv1> hashSet = com.facebook.c.a;
                }
            }
            c.put(str, jSONObject2);
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            c cVarPoll = concurrentLinkedQueue.poll();
            if (cVarPoll != null) {
                handler.post(new b(cVarPoll));
            }
        }
    }
}
