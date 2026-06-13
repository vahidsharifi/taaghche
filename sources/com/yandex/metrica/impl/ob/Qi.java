package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IParamsCallback;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Qi {
    private final Set<String> a;
    private final Map<String, C0391g1> b;
    private List<String> c;
    private Map<String, String> d;
    private long e;
    private boolean f;

    @Nullable
    private Ll g;

    @NonNull
    private C0248ab h;
    private long i;

    @NonNull
    private final List<Ml> j;
    private final I9 k;

    @NonNull
    private final C0756ui l;

    @NonNull
    private final C0806wi m;

    @NonNull
    private final C0886zi n;

    public Qi(@NonNull Context context, @NonNull I9 i9) {
        this(i9, new C0657qi(), new C0756ui(), Ij.a(context).a(context, new Lj(i9)), new C0806wi(), new C0886zi(), new C0861yi());
    }

    private void b(@NonNull String str, @Nullable C0391g1 c0391g1) {
        if (a(c0391g1)) {
            return;
        }
        this.b.put(str, c0391g1);
    }

    private void h() {
        this.k.i(this.b.get("yandex_mobile_metrica_uuid")).e(this.b.get("yandex_mobile_metrica_device_id")).d(this.b.get("appmetrica_device_id_hash")).a(this.b.get("yandex_mobile_metrica_get_ad_url")).b(this.b.get("yandex_mobile_metrica_report_ad_url")).h(this.e).h(this.b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS)).r(Bm.c(this.d)).a(this.g).a(this.h).f(this.b.get("yandex_mobile_metrica_google_adv_id")).g(this.b.get("yandex_mobile_metrica_huawei_oaid")).j(this.b.get("yandex_mobile_metrica_yandex_adv_id")).d(this.f).c(this.m.a()).g(this.i).a(this.n.a()).d();
    }

    public void a(@Nullable Map<String, String> map) {
        if (U2.b(map) || U2.a(map, this.d)) {
            return;
        }
        this.d = new HashMap(map);
        this.f = true;
        h();
    }

    @Nullable
    public String c() {
        C0391g1 c0391g1 = this.b.get("yandex_mobile_metrica_device_id");
        if (c0391g1 == null) {
            return null;
        }
        return c0391g1.a;
    }

    @NonNull
    public C0248ab d() {
        return this.h;
    }

    public long e() {
        return this.e;
    }

    public Ll f() {
        return this.g;
    }

    @Nullable
    public String g() {
        C0391g1 c0391g1 = this.b.get("yandex_mobile_metrica_uuid");
        if (c0391g1 == null) {
            return null;
        }
        return c0391g1.a;
    }

    private boolean b(@Nullable C0391g1 c0391g1) {
        return c0391g1 == null || TextUtils.isEmpty(c0391g1.a);
    }

    @VisibleForTesting
    public Qi(@NonNull I9 i9, @NonNull C0657qi c0657qi, @NonNull C0756ui c0756ui, @NonNull Hj hj, @NonNull C0806wi c0806wi, @NonNull C0886zi c0886zi, @NonNull C0861yi c0861yi) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        this.b = new HashMap();
        this.j = new ArrayList();
        hashSet.add("yandex_mobile_metrica_google_adv_id");
        hashSet.add("yandex_mobile_metrica_huawei_oaid");
        hashSet.add("yandex_mobile_metrica_yandex_adv_id");
        this.k = i9;
        this.l = c0756ui;
        this.m = c0806wi;
        this.n = c0886zi;
        a("yandex_mobile_metrica_uuid", hj.a());
        a("yandex_mobile_metrica_device_id", i9.l());
        a("appmetrica_device_id_hash", i9.k());
        a("yandex_mobile_metrica_get_ad_url", i9.f());
        a("yandex_mobile_metrica_report_ad_url", i9.g());
        b(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, i9.r());
        a("yandex_mobile_metrica_google_adv_id", i9.o());
        a("yandex_mobile_metrica_huawei_oaid", i9.p());
        a("yandex_mobile_metrica_yandex_adv_id", i9.v());
        c0806wi.a(i9.j());
        c0886zi.a(i9.n());
        this.c = i9.i();
        String strK = i9.k(null);
        this.d = strK != null ? Bm.a(strK) : null;
        this.f = i9.b(true);
        this.e = i9.d(0L);
        this.g = i9.t();
        this.h = i9.m();
        this.i = i9.q();
        h();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean b(@androidx.annotation.NonNull java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.Collection r0 = com.yandex.metrica.impl.ob.Ri.a(r7)     // Catch: java.lang.Throwable -> L56
            boolean r0 = r6.a(r0)     // Catch: java.lang.Throwable -> L56
            r1 = 1
            r0 = r0 ^ r1
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L56
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L53
        L10:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L53
            r3 = 0
            if (r2 == 0) goto L28
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L53
            java.util.Set<java.lang.String> r4 = r6.a     // Catch: java.lang.Throwable -> L53
            boolean r2 = r4.contains(r2)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L10
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            r7 = 1
            goto L2a
        L28:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            r7 = 0
        L2a:
            long r4 = r6.i     // Catch: java.lang.Throwable -> L56
            boolean r2 = com.yandex.metrica.impl.ob.Ri.a(r4)     // Catch: java.lang.Throwable -> L56
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L56
            com.yandex.metrica.impl.ob.Ll r4 = r6.g     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L3d
            boolean r4 = r4.a()     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L3d
            r4 = 1
            goto L3e
        L3d:
            r4 = 0
        L3e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            r4 = r4 ^ r1
            if (r0 != 0) goto L4e
            if (r7 != 0) goto L4e
            if (r2 != 0) goto L4e
            boolean r7 = r6.f     // Catch: java.lang.Throwable -> L56
            if (r7 != 0) goto L4e
            if (r4 == 0) goto L4d
            goto L4e
        L4d:
            r1 = 0
        L4e:
            monitor-exit(r6)
            return r1
        L50:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            throw r7     // Catch: java.lang.Throwable -> L56
        L53:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L56
            throw r7     // Catch: java.lang.Throwable -> L56
        L56:
            r7 = move-exception
            monitor-exit(r6)
            goto L5a
        L59:
            throw r7
        L5a:
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Qi.b(java.util.List):boolean");
    }

    public boolean a() {
        C0391g1 c0391g1 = this.b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        if (!a(c0391g1) && c0391g1.a.isEmpty()) {
            return U2.b(this.d);
        }
        return true;
    }

    private void a(@NonNull String str, @Nullable C0391g1 c0391g1) {
        if (b(c0391g1)) {
            return;
        }
        this.b.put(str, c0391g1);
    }

    private boolean a(@Nullable C0391g1 c0391g1) {
        return c0391g1 == null || c0391g1.a == null;
    }

    public List<String> b() {
        return this.c;
    }

    public synchronized void a(@NonNull List<String> list, Map<String, C0391g1> map) {
        for (String str : list) {
            C0391g1 c0391g1 = this.b.get(str);
            if (c0391g1 != null) {
                map.put(str, c0391g1);
            }
        }
        this.m.a(list, map);
        this.n.a(list, map);
    }

    public synchronized boolean a(@NonNull Collection<String> collection) {
        for (String str : collection) {
            C0391g1 c0391g1A = this.b.get(str);
            if (c0391g1A == null) {
                c0391g1A = this.m.b().get(str);
            }
            if (c0391g1A == null) {
                c0391g1A = this.n.a(str);
            }
            if (IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS.equals(str)) {
                if (this.f || a(c0391g1A) || (c0391g1A.a.isEmpty() && !U2.b(this.d))) {
                    return false;
                }
            } else if (IParamsCallback.YANDEX_MOBILE_METRICA_FEATURE_LIB_SSL_ENABLED.equals(str)) {
                if (c0391g1A == null) {
                    return false;
                }
            } else if (b(c0391g1A)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(@androidx.annotation.NonNull android.os.Bundle r5) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Qi.a(android.os.Bundle):void");
    }

    public synchronized void a(@NonNull Ml ml) {
        this.j.add(ml);
    }

    public void a(List<String> list) {
        this.c = list;
        this.k.b(list);
    }
}
