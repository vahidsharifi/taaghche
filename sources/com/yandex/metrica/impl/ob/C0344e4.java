package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.offline.DownloadService;
import com.yandex.metrica.impl.ob.A;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0344e4 {
    private final C0369f4 a;
    private final C0702se b;
    private List<j> c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$b */
    public static class b {

        @NonNull
        private final C0369f4 a;

        public b(@NonNull C0369f4 c0369f4) {
            this.a = c0369f4;
        }

        public C0344e4 a(@NonNull C0702se c0702se) {
            return new C0344e4(this.a, c0702se);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$c */
    public static class c extends j {
        private final C0802we b;
        private final J9 c;

        public c(C0369f4 c0369f4) {
            super(c0369f4);
            this.b = new C0802we(c0369f4.g(), c0369f4.e().toString());
            this.c = c0369f4.f();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            C0844y6 c0844y6 = new C0844y6(this.c, "background");
            if (!c0844y6.h()) {
                long jC = this.b.c(-1L);
                if (jC != -1) {
                    c0844y6.d(jC);
                }
                long jA = this.b.a(Long.MIN_VALUE);
                if (jA != Long.MIN_VALUE) {
                    c0844y6.a(jA);
                }
                long jB = this.b.b(0L);
                if (jB != 0) {
                    c0844y6.c(jB);
                }
                long jD = this.b.d(0L);
                if (jD != 0) {
                    c0844y6.e(jD);
                }
                c0844y6.b();
            }
            C0844y6 c0844y62 = new C0844y6(this.c, DownloadService.KEY_FOREGROUND);
            if (!c0844y62.h()) {
                long jG = this.b.g(-1L);
                if (-1 != jG) {
                    c0844y62.d(jG);
                }
                boolean zBooleanValue = this.b.a(true).booleanValue();
                if (zBooleanValue) {
                    c0844y62.a(zBooleanValue);
                }
                long jE = this.b.e(Long.MIN_VALUE);
                if (jE != Long.MIN_VALUE) {
                    c0844y62.a(jE);
                }
                long jF = this.b.f(0L);
                if (jF != 0) {
                    c0844y62.c(jF);
                }
                long jH = this.b.h(0L);
                if (jH != 0) {
                    c0844y62.e(jH);
                }
                c0844y62.b();
            }
            A.a aVarF = this.b.f();
            if (aVarF != null) {
                this.c.a(aVarF);
            }
            String strB = this.b.b((String) null);
            if (!TextUtils.isEmpty(strB) && TextUtils.isEmpty(this.c.n())) {
                this.c.j(strB);
            }
            long jI = this.b.i(Long.MIN_VALUE);
            if (jI != Long.MIN_VALUE && this.c.b(Long.MIN_VALUE) == Long.MIN_VALUE) {
                this.c.c(jI);
            }
            this.b.h();
            this.c.d();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return this.b.g();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$d */
    public static class d extends k {
        public d(C0369f4 c0369f4, C0702se c0702se) {
            super(c0369f4, c0702se);
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            d().a();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return a() instanceof C0593o4;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$e */
    public static class e extends j {
        private final C0727te b;
        private final H9 c;

        public e(C0369f4 c0369f4, C0727te c0727te) {
            super(c0369f4);
            this.b = c0727te;
            this.c = c0369f4.o();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            if ("DONE".equals(this.b.c(null))) {
                this.c.j();
            }
            if ("DONE".equals(this.b.d(null))) {
                this.c.k();
            }
            this.b.h();
            this.b.g();
            this.b.i();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return "DONE".equals(this.b.c(null)) || "DONE".equals(this.b.d(null));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$f */
    public static class f extends k {
        public f(C0369f4 c0369f4, C0702se c0702se) {
            super(c0369f4, c0702se);
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            C0702se c0702seD = d();
            if (a() instanceof C0593o4) {
                c0702seD.b();
            } else {
                c0702seD.c();
            }
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return a().o().g(null) == null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$g */
    public static class g extends j {

        @NonNull
        private final L9 b;

        @VisibleForTesting
        public g(@NonNull C0369f4 c0369f4, @NonNull L9 l9) {
            super(c0369f4);
            this.b = l9;
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            if (this.b.a(new Be("REFERRER_HANDLED", null).a(), false)) {
                a().f().q();
            }
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$h */
    public static class h extends j {

        @Deprecated
        public static final Be c = new Be("SESSION_SLEEP_START", null);

        @Deprecated
        public static final Be d = new Be("SESSION_ID", null);

        @Deprecated
        public static final Be e = new Be("SESSION_COUNTER_ID", null);

        @Deprecated
        public static final Be f = new Be("SESSION_INIT_TIME", null);

        @Deprecated
        public static final Be g = new Be("SESSION_IS_ALIVE_REPORT_NEEDED", null);

        @Deprecated
        public static final Be h = new Be("BG_SESSION_ID", null);

        @Deprecated
        public static final Be i = new Be("BG_SESSION_SLEEP_START", null);

        @Deprecated
        public static final Be j = new Be("BG_SESSION_COUNTER_ID", null);

        @Deprecated
        public static final Be k = new Be("BG_SESSION_INIT_TIME", null);

        @Deprecated
        public static final Be l = new Be("BG_SESSION_IS_ALIVE_REPORT_NEEDED", null);
        private final J9 b;

        public h(C0369f4 c0369f4) {
            super(c0369f4);
            this.b = c0369f4.f();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            J9 j9 = this.b;
            Be be = i;
            long jA = j9.a(be.a(), -2147483648L);
            if (jA != -2147483648L) {
                C0844y6 c0844y6 = new C0844y6(this.b, "background");
                if (!c0844y6.h()) {
                    if (jA != 0) {
                        c0844y6.e(jA);
                    }
                    long jA2 = this.b.a(h.a(), -1L);
                    if (jA2 != -1) {
                        c0844y6.d(jA2);
                    }
                    boolean zA = this.b.a(l.a(), true);
                    if (zA) {
                        c0844y6.a(zA);
                    }
                    long jA3 = this.b.a(k.a(), Long.MIN_VALUE);
                    if (jA3 != Long.MIN_VALUE) {
                        c0844y6.a(jA3);
                    }
                    long jA4 = this.b.a(j.a(), 0L);
                    if (jA4 != 0) {
                        c0844y6.c(jA4);
                    }
                    c0844y6.b();
                }
            }
            J9 j92 = this.b;
            Be be2 = c;
            long jA5 = j92.a(be2.a(), -2147483648L);
            if (jA5 != -2147483648L) {
                C0844y6 c0844y62 = new C0844y6(this.b, DownloadService.KEY_FOREGROUND);
                if (!c0844y62.h()) {
                    if (jA5 != 0) {
                        c0844y62.e(jA5);
                    }
                    long jA6 = this.b.a(d.a(), -1L);
                    if (-1 != jA6) {
                        c0844y62.d(jA6);
                    }
                    boolean zA2 = this.b.a(g.a(), true);
                    if (zA2) {
                        c0844y62.a(zA2);
                    }
                    long jA7 = this.b.a(f.a(), Long.MIN_VALUE);
                    if (jA7 != Long.MIN_VALUE) {
                        c0844y62.a(jA7);
                    }
                    long jA8 = this.b.a(e.a(), 0L);
                    if (jA8 != 0) {
                        c0844y62.c(jA8);
                    }
                    c0844y62.b();
                }
            }
            this.b.f(be2.a());
            this.b.f(d.a());
            this.b.f(e.a());
            this.b.f(f.a());
            this.b.f(g.a());
            this.b.f(h.a());
            this.b.f(be.a());
            this.b.f(j.a());
            this.b.f(k.a());
            this.b.f(l.a());
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$i */
    public static class i extends j {

        @NonNull
        private final H9 b;

        @NonNull
        private final J9 c;

        @NonNull
        private final J8 d;

        @NonNull
        private final String e;

        @NonNull
        private final String f;

        @NonNull
        private final String g;

        @NonNull
        private final String h;

        @NonNull
        private final String i;

        public i(C0369f4 c0369f4) {
            super(c0369f4);
            this.e = new Be("LAST_REQUEST_ID").a();
            this.f = new Be("NEXT_EVENT_GLOBAL_NUMBER").a();
            this.g = new Be("CURRENT_SESSION_ID").a();
            this.h = new Be("ATTRIBUTION_ID").a();
            this.i = new Be("OPEN_ID").a();
            this.b = c0369f4.o();
            this.c = c0369f4.f();
            this.d = c0369f4.w();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            JSONObject jSONObject = new JSONObject();
            for (String str : this.c.e()) {
                if (str.startsWith("EVENT_NUMBER_OF_TYPE_")) {
                    try {
                        jSONObject.put(String.valueOf(Integer.parseInt(str.substring(21))), this.c.a(str, 0));
                        this.c.f(str);
                    } catch (Throwable unused) {
                    }
                }
            }
            this.d.a(this.b.f(), this.b.g(), this.c.c(this.e) ? Integer.valueOf(this.c.a(this.e, -1)) : null, this.c.c(this.f) ? Integer.valueOf(this.c.a(this.f, 0)) : null, this.c.c(this.g) ? Long.valueOf(this.c.a(this.g, -1L)) : null, this.c.t(), jSONObject, this.c.c(this.i) ? Integer.valueOf(this.c.a(this.i, 1)) : null, this.c.c(this.h) ? Integer.valueOf(this.c.a(this.h, 1)) : null, this.c.j());
            this.b.h().i().d();
            this.c.s().r().f(this.e).f(this.f).f(this.g).f(this.h).f(this.i).d();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$j */
    public static abstract class j {
        private final C0369f4 a;

        public j(C0369f4 c0369f4) {
            this.a = c0369f4;
        }

        public C0369f4 a() {
            return this.a;
        }

        public abstract void b();

        public abstract boolean c();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$k */
    public static abstract class k extends j {
        private C0702se b;

        public k(C0369f4 c0369f4, C0702se c0702se) {
            super(c0369f4);
            this.b = c0702se;
        }

        public C0702se d() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e4$l */
    public static class l extends j {
        private final H9 b;

        public l(C0369f4 c0369f4) {
            super(c0369f4);
            this.b = c0369f4.o();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public void b() {
            this.b.f(new Be("first_event_description_key", null).a()).d();
        }

        @Override // com.yandex.metrica.impl.ob.C0344e4.j
        public boolean c() {
            return true;
        }
    }

    private void b() {
        LinkedList linkedList = new LinkedList();
        this.c = linkedList;
        linkedList.add(new d(this.a, this.b));
        this.c.add(new f(this.a, this.b));
        List<j> list = this.c;
        C0369f4 c0369f4 = this.a;
        list.add(new e(c0369f4, c0369f4.n()));
        this.c.add(new c(this.a));
        this.c.add(new h(this.a));
        List<j> list2 = this.c;
        C0369f4 c0369f42 = this.a;
        list2.add(new g(c0369f42, c0369f42.t()));
        this.c.add(new l(this.a));
        this.c.add(new i(this.a));
    }

    public void a() {
        if (C0702se.b.values().contains(this.a.e().a())) {
            return;
        }
        for (j jVar : this.c) {
            if (jVar.c()) {
                jVar.b();
            }
        }
    }

    private C0344e4(C0369f4 c0369f4, C0702se c0702se) {
        this.a = c0369f4;
        this.b = c0702se;
        b();
    }
}
