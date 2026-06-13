package com.yandex.metrica.impl.ob;

import android.location.Location;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0407gh;
import com.yandex.metrica.impl.ob.C0481jh;
import com.yandex.metrica.impl.ob.X3;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0556mh extends C0481jh {
    private String A;
    private List<String> B;
    private int C;
    private long D;
    private long E;
    private boolean F;
    private long G;

    @Nullable
    private List<String> H;
    private boolean o;
    private Location p;
    private boolean q;
    private int r;
    private int s;
    private int t;
    private Boolean u;
    private e v;

    @NonNull
    private final d w;
    private String x;
    private boolean y;
    private boolean z;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh$a */
    public static final class a extends C0407gh.a<X3.a, a> {

        @Nullable
        public final String d;

        @Nullable
        public final Location e;
        public final boolean f;
        public final boolean g;
        public final int h;
        public final int i;
        public final int j;
        public final boolean k;
        public final boolean l;

        @Nullable
        public final Map<String, String> m;
        public final int n;

        public a(@NonNull X3.a aVar) {
            this(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h, aVar.i, aVar.j, aVar.k, aVar.l, aVar.m, aVar.n);
        }

        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        @NonNull
        public Object a(@NonNull Object obj) {
            X3.a aVar = (X3.a) obj;
            String str = aVar.a;
            String str2 = this.a;
            if (str != null) {
                str2 = str;
            }
            String str3 = aVar.b;
            String str4 = this.b;
            if (str3 != null) {
                str4 = str3;
            }
            String str5 = aVar.c;
            String str6 = this.c;
            if (str5 != null) {
                str6 = str5;
            }
            String str7 = aVar.d;
            String str8 = this.d;
            if (str7 != null) {
                str8 = str7;
            }
            Boolean bool = aVar.e;
            Boolean boolValueOf = Boolean.valueOf(this.f);
            if (bool != null) {
                boolValueOf = bool;
            }
            Location location = aVar.f;
            Location location2 = this.e;
            if (location != null) {
                location2 = location;
            }
            Boolean bool2 = aVar.g;
            Boolean boolValueOf2 = Boolean.valueOf(this.g);
            if (bool2 != null) {
                boolValueOf2 = bool2;
            }
            Integer num = aVar.h;
            Integer numValueOf = Integer.valueOf(this.h);
            if (num != null) {
                numValueOf = num;
            }
            Integer num2 = aVar.i;
            Integer numValueOf2 = Integer.valueOf(this.i);
            if (num2 != null) {
                numValueOf2 = num2;
            }
            Integer num3 = aVar.j;
            Integer numValueOf3 = Integer.valueOf(this.j);
            if (num3 != null) {
                numValueOf3 = num3;
            }
            Boolean bool3 = aVar.k;
            Boolean boolValueOf3 = Boolean.valueOf(this.k);
            if (bool3 != null) {
                boolValueOf3 = bool3;
            }
            Boolean bool4 = aVar.l;
            Boolean boolValueOf4 = Boolean.valueOf(this.l);
            if (bool4 != null) {
                boolValueOf4 = bool4;
            }
            Map<String, String> map = aVar.m;
            Map<String, String> map2 = this.m;
            if (map != null) {
                map2 = map;
            }
            Integer num4 = aVar.n;
            return new a(str2, str4, str6, str8, boolValueOf, location2, boolValueOf2, numValueOf, numValueOf2, numValueOf3, boolValueOf3, boolValueOf4, map2, num4 == null ? Integer.valueOf(this.n) : num4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:123:0x01a3, code lost:
        
            if (r0.getExtras() == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x01a5, code lost:
        
            r9 = r0.getExtras().equals(r9.getExtras());
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x01b6, code lost:
        
            if (r9.getExtras() != null) goto L128;
         */
        /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
        @Override // com.yandex.metrica.impl.ob.InterfaceC0382fh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(@androidx.annotation.NonNull java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 448
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0556mh.a.b(java.lang.Object):boolean");
        }

        public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool, @Nullable Location location, @Nullable Boolean bool2, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Map<String, String> map, @Nullable Integer num4) {
            super(str, str2, str3);
            this.d = str4;
            Boolean bool5 = Boolean.FALSE;
            this.f = ((Boolean) Bm.a(bool, bool5)).booleanValue();
            this.e = location;
            this.g = ((Boolean) Bm.a(bool2, bool5)).booleanValue();
            this.h = Math.max(10, ((Integer) Bm.a((int) num, 10)).intValue());
            this.i = ((Integer) Bm.a((int) num2, 7)).intValue();
            this.j = ((Integer) Bm.a((int) num3, 90)).intValue();
            this.k = ((Boolean) Bm.a(bool3, bool5)).booleanValue();
            this.l = ((Boolean) Bm.a(bool4, Boolean.TRUE)).booleanValue();
            this.m = map;
            this.n = ((Integer) Bm.a((int) num4, 1000)).intValue();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh$b */
    public static abstract class b implements e {

        @NonNull
        public final M2 a;

        public b(@NonNull M2 m2) {
            this.a = m2;
        }

        @Override // com.yandex.metrica.impl.ob.C0556mh.e
        public boolean a(@Nullable Boolean bool) {
            Boolean bool2 = Boolean.TRUE;
            if (bool == null) {
                bool = bool2;
            }
            return bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh$c */
    public static class c extends C0481jh.a<C0556mh, a> {

        @NonNull
        private final C0369f4 d;

        @NonNull
        private final e e;

        @NonNull
        private final C0756ui f;

        public c(@NonNull C0369f4 c0369f4, @NonNull e eVar) {
            this(c0369f4, eVar, new C0756ui());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yandex.metrica.impl.ob.C0407gh.d
        @NonNull
        public C0407gh a(@NonNull Object obj) {
            C0407gh.c cVar = (C0407gh.c) obj;
            C0556mh c0556mhA = a(cVar);
            C0556mh.a(c0556mhA, ((a) cVar.b).d);
            c0556mhA.a(this.d.w().a());
            c0556mhA.a(this.d.d().a());
            c0556mhA.d(((a) cVar.b).f);
            c0556mhA.a(((a) cVar.b).e);
            c0556mhA.c(((a) cVar.b).g);
            c0556mhA.d(((a) cVar.b).h);
            c0556mhA.c(((a) cVar.b).i);
            c0556mhA.b(((a) cVar.b).j);
            a aVar = (a) cVar.b;
            boolean z = aVar.k;
            c0556mhA.a(Boolean.valueOf(aVar.l), this.e);
            c0556mhA.a(((a) cVar.b).n);
            Ti ti = cVar.a;
            a aVar2 = (a) cVar.b;
            c0556mhA.b(ti.z().contains(aVar2.d) ? ti.A() : ti.H());
            c0556mhA.e(ti.f().c);
            if (ti.F() != null) {
                c0556mhA.b(ti.F().a);
                c0556mhA.c(ti.F().b);
            }
            c0556mhA.b(ti.f().d);
            c0556mhA.h(ti.o());
            c0556mhA.a(this.f.a(aVar2.m, ti, P0.i().e()));
            return c0556mhA;
        }

        @VisibleForTesting
        public c(@NonNull C0369f4 c0369f4, @NonNull e eVar, @NonNull C0756ui c0756ui) {
            super(c0369f4.g(), c0369f4.e().b());
            this.d = c0369f4;
            this.e = eVar;
            this.f = c0756ui;
        }

        @Override // com.yandex.metrica.impl.ob.C0407gh.b
        @NonNull
        public C0407gh a() {
            return new C0556mh(this.d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh$d */
    public interface d {
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mh$e */
    public interface e {
        boolean a(@Nullable Boolean bool);
    }

    @VisibleForTesting
    public C0556mh(@NonNull d dVar) {
        this.w = dVar;
    }

    public static void a(C0556mh c0556mh, String str) {
        c0556mh.x = str;
    }

    public String C() {
        return this.x;
    }

    public int D() {
        return this.C;
    }

    @Nullable
    public List<String> E() {
        return this.H;
    }

    @NonNull
    public String F() {
        String str = this.A;
        return str == null ? "" : str;
    }

    public boolean G() {
        return this.v.a(this.u);
    }

    public int H() {
        return this.s;
    }

    public Location I() {
        return this.p;
    }

    public int J() {
        return this.t;
    }

    public long K() {
        return this.G;
    }

    public long L() {
        return this.D;
    }

    public long M() {
        return this.E;
    }

    public List<String> N() {
        return this.B;
    }

    public int O() {
        return this.r;
    }

    public boolean P() {
        return this.z;
    }

    public boolean Q() {
        return this.q;
    }

    public boolean R() {
        return this.o;
    }

    public boolean S() {
        return this.y;
    }

    public boolean T() {
        return y() && !U2.b(this.B) && this.F;
    }

    public boolean U() {
        return ((C0369f4) this.w).E();
    }

    public void b(List<String> list) {
        this.B = list;
    }

    public void c(long j) {
        this.E = j;
    }

    public void d(boolean z) {
        this.o = z;
    }

    public void e(boolean z) {
        this.y = z;
    }

    public void h(String str) {
        this.A = str;
    }

    public void a(Location location) {
        this.p = location;
    }

    public void b(long j) {
        this.D = j;
    }

    public void c(boolean z) {
        this.q = z;
    }

    public void d(int i) {
        this.r = i;
    }

    public void a(int i) {
        this.C = i;
    }

    public void b(boolean z) {
        this.z = z;
    }

    public void c(int i) {
        this.t = i;
    }

    public void a(long j) {
        this.G = j;
    }

    public void b(int i) {
        this.s = i;
    }

    public void a(@NonNull List<String> list) {
        this.H = list;
    }

    public void a(@Nullable Boolean bool, @NonNull e eVar) {
        this.u = bool;
        this.v = eVar;
    }

    public void a(boolean z) {
        this.F = z;
    }
}
