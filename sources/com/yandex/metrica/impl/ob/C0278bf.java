package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Yf;
import com.yandex.metrica.impl.ob.Zc;
import defpackage.ez3;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0278bf {
    private static Map<N0, Integer> g;
    private static final C0278bf h;

    @NonNull
    private final InterfaceC0430hf a;

    @NonNull
    private final InterfaceC0629pf b;

    @NonNull
    private final Ye c;

    @NonNull
    private final InterfaceC0304cf d;

    @NonNull
    private final InterfaceC0405gf e;

    @NonNull
    private final Cif f;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bf$b */
    public static class b {

        @NonNull
        private InterfaceC0430hf a;

        @NonNull
        private InterfaceC0629pf b;

        @NonNull
        private Ye c;

        @NonNull
        private InterfaceC0304cf d;

        @NonNull
        private InterfaceC0405gf e;

        @NonNull
        private Cif f;

        private b(@NonNull C0278bf c0278bf) {
            this.a = c0278bf.a;
            this.b = c0278bf.b;
            this.c = c0278bf.c;
            this.d = c0278bf.d;
            this.e = c0278bf.e;
            this.f = c0278bf.f;
        }

        @NonNull
        public b a(@NonNull InterfaceC0430hf interfaceC0430hf) {
            this.a = interfaceC0430hf;
            return this;
        }

        @NonNull
        public b a(@NonNull InterfaceC0629pf interfaceC0629pf) {
            this.b = interfaceC0629pf;
            return this;
        }

        @NonNull
        public b a(@NonNull Ye ye) {
            this.c = ye;
            return this;
        }

        @NonNull
        public b a(@NonNull InterfaceC0304cf interfaceC0304cf) {
            this.d = interfaceC0304cf;
            return this;
        }

        @NonNull
        public b a(@NonNull InterfaceC0405gf interfaceC0405gf) {
            this.e = interfaceC0405gf;
            return this;
        }

        @NonNull
        public b a(@NonNull Cif cif) {
            this.f = cif;
            return this;
        }

        public C0278bf a() {
            return new C0278bf(this);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(N0.FIRST_OCCURRENCE, 1);
        map.put(N0.NON_FIRST_OCCURENCE, 0);
        map.put(N0.UNKNOWN, -1);
        g = Collections.unmodifiableMap(map);
        h = new C0278bf(new C0554mf(), new C0579nf(), new C0479jf(), new C0529lf(), new C0330df(), new C0355ef());
    }

    private C0278bf(@NonNull b bVar) {
        this(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f);
    }

    public static C0278bf b() {
        return h;
    }

    @NonNull
    public Yf.d.a a(@NonNull C0252af c0252af, @NonNull C0556mh c0556mh) {
        Yf.d.a.C0121a c0121a;
        int iA;
        Yf.d.a aVar = new Yf.d.a();
        Yf.d.a.b bVarA = this.f.a(c0252af.o, c0252af.p, c0252af.i, c0252af.h);
        Yf.b bVarA2 = this.e.a(c0252af.g);
        String str = c0252af.m;
        if (TextUtils.isEmpty(str)) {
            c0121a = null;
        } else {
            ez3 ez3VarA = C0439i.a(str);
            c0121a = new Yf.d.a.C0121a();
            if (!TextUtils.isEmpty(ez3VarA.a)) {
                c0121a.b = ez3VarA.a;
            }
            if (!TextUtils.isEmpty(ez3VarA.b)) {
                c0121a.c = ez3VarA.b;
            }
            if (!U2.b(ez3VarA.c)) {
                c0121a.d = Bm.g(ez3VarA.c);
            }
        }
        if (bVarA != null) {
            aVar.h = bVarA;
        }
        if (bVarA2 != null) {
            aVar.g = bVarA2;
        }
        String strA = this.a.a(c0252af.a);
        if (strA != null) {
            aVar.e = strA;
        }
        aVar.f = this.b.a(c0252af, c0556mh);
        String str2 = c0252af.l;
        if (str2 != null) {
            aVar.i = str2;
        }
        if (c0121a != null) {
            aVar.j = c0121a;
        }
        Integer numA = this.d.a(c0252af);
        if (numA != null) {
            aVar.d = numA.intValue();
        }
        if (c0252af.c != null) {
            aVar.b = r9.intValue();
        }
        if (c0252af.d != null) {
            aVar.p = r9.intValue();
        }
        if (c0252af.e != null) {
            aVar.q = r9.intValue();
        }
        Long l = c0252af.f;
        if (l != null) {
            aVar.c = l.longValue();
        }
        Integer num = c0252af.n;
        if (num != null) {
            aVar.k = num.intValue();
        }
        aVar.l = this.c.a(c0252af.r);
        String str3 = c0252af.g;
        if (str3 != null) {
            try {
                iA = new C0720t7().a(Boolean.valueOf(new Bm.a(str3).getBoolean("enabled")));
            } catch (Throwable unused) {
                iA = -1;
            }
        } else {
            iA = -1;
        }
        aVar.m = iA;
        String str4 = c0252af.q;
        if (str4 != null) {
            aVar.n = str4.getBytes();
        }
        N0 n0 = c0252af.s;
        Integer num2 = n0 != null ? g.get(n0) : null;
        if (num2 != null) {
            aVar.o = num2.intValue();
        }
        M.b.a aVar2 = c0252af.t;
        if (aVar2 != null) {
            aVar.r = C0317d2.a(aVar2);
        }
        Zc.a aVar3 = c0252af.u;
        int iA2 = aVar3 != null ? C0317d2.a(aVar3) : 3;
        Integer num3 = c0252af.v;
        if (num3 != null) {
            aVar.t = num3.intValue();
        }
        aVar.s = iA2;
        Integer num4 = c0252af.w;
        aVar.u = num4 == null ? 0 : num4.intValue();
        I0 i0 = c0252af.x;
        if (i0 != null) {
            aVar.v = i0.a;
        }
        Boolean bool = c0252af.y;
        if (bool != null) {
            aVar.w = bool.booleanValue();
        }
        if (c0252af.z != null) {
            aVar.x = r8.intValue();
        }
        return aVar;
    }

    private C0278bf(@NonNull InterfaceC0430hf interfaceC0430hf, @NonNull InterfaceC0629pf interfaceC0629pf, @NonNull Ye ye, @NonNull InterfaceC0304cf interfaceC0304cf, @NonNull InterfaceC0405gf interfaceC0405gf, @NonNull Cif cif) {
        this.a = interfaceC0430hf;
        this.b = interfaceC0629pf;
        this.c = ye;
        this.d = interfaceC0304cf;
        this.e = interfaceC0405gf;
        this.f = cif;
    }

    public static b a() {
        return new b();
    }
}
