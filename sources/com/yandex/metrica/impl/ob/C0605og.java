package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0265b2;
import com.yandex.metrica.impl.ob.Ei;
import com.yandex.metrica.impl.ob.Yd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0605og {
    private static final Map<Ei.a, C0265b2.d> i = Collections.unmodifiableMap(new a());

    @NonNull
    private final Context a;

    @NonNull
    private final T9 b;

    @NonNull
    private final InterfaceExecutorC0786vn c;

    @NonNull
    private final Nh d;

    @NonNull
    private final M2 e;

    @NonNull
    private final InterfaceC0890zm f;
    private e g;
    private boolean h = false;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$a */
    public class a extends HashMap<Ei.a, C0265b2.d> {
        public a() {
            put(Ei.a.CELL, C0265b2.d.CELL);
            put(Ei.a.WIFI, C0265b2.d.WIFI);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0605og.a(C0605og.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$c */
    public class c implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ Ti b;

        public c(List list, Ti ti) {
            this.a = list;
            this.b = ti;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0605og.a(C0605og.this, this.a, this.b.C());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$d */
    public class d implements Runnable {
        public final /* synthetic */ e.a a;

        public d(e.a aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0605og.this.e.e()) {
                return;
            }
            C0605og.this.d.b(this.a);
            e.b bVar = new e.b(this.a);
            InterfaceC0890zm interfaceC0890zm = C0605og.this.f;
            Context context = C0605og.this.a;
            ((C0760um) interfaceC0890zm).getClass();
            C0265b2.d dVarA = C0265b2.a(context);
            bVar.a(dVarA);
            if (dVarA == C0265b2.d.OFFLINE) {
                bVar.a(e.b.a.OFFLINE);
            } else if (this.a.f.contains(dVarA)) {
                bVar.a(e.b.a.ERROR);
                try {
                    HttpsURLConnection httpsURLConnectionA = P0.i().x().a(this.a.b);
                    for (Map.Entry<String, ? extends Collection<String>> entry : this.a.d.a()) {
                        httpsURLConnectionA.setRequestProperty(entry.getKey(), TextUtils.join(",", entry.getValue()));
                    }
                    httpsURLConnectionA.setInstanceFollowRedirects(true);
                    httpsURLConnectionA.setRequestMethod(this.a.c);
                    int i = Yd.a.a;
                    httpsURLConnectionA.setConnectTimeout(i);
                    httpsURLConnectionA.setReadTimeout(i);
                    httpsURLConnectionA.connect();
                    int responseCode = httpsURLConnectionA.getResponseCode();
                    bVar.a(e.b.a.COMPLETE);
                    bVar.a(Integer.valueOf(responseCode));
                    try {
                        bVar.e = V0.a(httpsURLConnectionA.getInputStream(), 102400);
                    } catch (IOException unused) {
                    }
                    try {
                        bVar.f = V0.a(httpsURLConnectionA.getErrorStream(), 102400);
                    } catch (IOException unused2) {
                    }
                    bVar.a(httpsURLConnectionA.getHeaderFields());
                } catch (Throwable th) {
                    bVar.a(th);
                }
            } else {
                bVar.a(e.b.a.INCOMPATIBLE_NETWORK_TYPE);
            }
            C0605og.a(C0605og.this, bVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$e */
    public static class e {

        @NonNull
        private final List<a> a;

        @NonNull
        private final LinkedHashMap<String, Object> b = new LinkedHashMap<>();

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$e$a */
        public static class a {

            @NonNull
            public final String a;

            @NonNull
            public final String b;

            @NonNull
            public final String c;

            @NonNull
            public final C0312cn<String, String> d;
            public final long e;

            @NonNull
            public final List<C0265b2.d> f;

            public a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull C0312cn<String, String> c0312cn, long j, @NonNull List<C0265b2.d> list) {
                this.a = str;
                this.b = str2;
                this.c = str3;
                this.e = j;
                this.f = list;
                this.d = c0312cn;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || a.class != obj.getClass()) {
                    return false;
                }
                return this.a.equals(((a) obj).a);
            }

            public int hashCode() {
                return this.a.hashCode();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$e$b */
        public static class b {

            @NonNull
            private final a a;

            @Nullable
            private a b;

            @Nullable
            private C0265b2.d c;

            @Nullable
            private Integer d;

            @Nullable
            public byte[] e;

            @Nullable
            public byte[] f;

            @Nullable
            private Map<String, List<String>> g;

            @Nullable
            private Throwable h;

            /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.og$e$b$a */
            public enum a {
                OFFLINE,
                INCOMPATIBLE_NETWORK_TYPE,
                COMPLETE,
                ERROR
            }

            public b(@NonNull a aVar) {
                this.a = aVar;
            }

            @Nullable
            public byte[] b() {
                return this.f;
            }

            @Nullable
            public Throwable c() {
                return this.h;
            }

            @NonNull
            public a d() {
                return this.a;
            }

            @Nullable
            public byte[] e() {
                return this.e;
            }

            @Nullable
            public Integer f() {
                return this.d;
            }

            @Nullable
            public Map<String, List<String>> g() {
                return this.g;
            }

            @Nullable
            public a h() {
                return this.b;
            }

            public void a(@NonNull a aVar) {
                this.b = aVar;
            }

            @Nullable
            public C0265b2.d a() {
                return this.c;
            }

            public void a(@Nullable C0265b2.d dVar) {
                this.c = dVar;
            }

            public void a(@Nullable Integer num) {
                this.d = num;
            }

            public void a(@Nullable Map<String, List<String>> map) {
                this.g = map;
            }

            public void a(@Nullable Throwable th) {
                this.h = th;
            }
        }

        public e(@NonNull List<a> list, @NonNull List<String> list2) {
            this.a = list;
            if (U2.b(list2)) {
                return;
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                this.b.put(it.next(), new Object());
            }
        }

        public boolean a(@NonNull a aVar) {
            if (this.b.get(aVar.a) != null || this.a.contains(aVar)) {
                return false;
            }
            this.a.add(aVar);
            return true;
        }

        @NonNull
        public List<a> b() {
            return this.a;
        }

        public void b(@NonNull a aVar) {
            this.b.put(aVar.a, new Object());
            this.a.remove(aVar);
        }

        @NonNull
        public Set<String> a() {
            HashSet hashSet = new HashSet();
            Iterator<String> it = this.b.keySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                hashSet.add(it.next());
                i++;
                if (i > 1000) {
                    break;
                }
            }
            return hashSet;
        }
    }

    @VisibleForTesting
    public C0605og(@NonNull Context context, @NonNull T9 t9, @NonNull M2 m2, @NonNull Nh nh, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull InterfaceC0890zm interfaceC0890zm) {
        this.a = context;
        this.b = t9;
        this.e = m2;
        this.d = nh;
        this.g = (e) t9.b();
        this.c = interfaceExecutorC0786vn;
        this.f = interfaceC0890zm;
    }

    public static void a(C0605og c0605og, List list, long j) {
        Long l;
        c0605og.getClass();
        if (U2.b(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ei ei = (Ei) it.next();
            if (ei.a != null && ei.b != null && ei.c != null && (l = ei.e) != null && l.longValue() >= 0 && !U2.b(ei.f)) {
                String str = ei.a;
                String str2 = ei.b;
                String str3 = ei.c;
                List<Pair<String, String>> list2 = ei.d;
                C0312cn c0312cn = new C0312cn(false);
                for (Pair<String, String> pair : list2) {
                    c0312cn.a(pair.first, pair.second);
                }
                long millis = TimeUnit.SECONDS.toMillis(ei.e.longValue() + j);
                List<Ei.a> list3 = ei.f;
                ArrayList arrayList = new ArrayList(list3.size());
                Iterator<Ei.a> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(i.get(it2.next()));
                }
                c0605og.a(new e.a(str, str2, str3, c0312cn, millis, arrayList));
            }
        }
    }

    private void b(@NonNull e.a aVar) {
        long jMax = Math.max(aVar.e - System.currentTimeMillis(), 0L);
        ((C0761un) this.c).a(new d(aVar), Math.max(C0787w.c, jMax));
    }

    public synchronized void a() {
        ((C0761un) this.c).execute(new b());
    }

    public static void a(C0605og c0605og) {
        if (c0605og.h) {
            return;
        }
        e eVar = (e) c0605og.b.b();
        c0605og.g = eVar;
        Iterator<e.a> it = eVar.b().iterator();
        while (it.hasNext()) {
            c0605og.b(it.next());
        }
        c0605og.h = true;
    }

    public synchronized void a(@NonNull Ti ti) {
        List<Ei> listI = ti.I();
        ((C0761un) this.c).execute(new c(listI, ti));
    }

    private boolean a(@NonNull e.a aVar) {
        boolean zA = this.g.a(aVar);
        if (zA) {
            b(aVar);
            this.d.a(aVar);
        }
        this.b.a(this.g);
        return zA;
    }

    public static void a(C0605og c0605og, e.b bVar) {
        synchronized (c0605og) {
            c0605og.g.b(bVar.a);
            c0605og.b.a(c0605og.g);
            c0605og.d.a(bVar);
        }
    }
}
