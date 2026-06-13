package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.YandexMetrica;
import com.yandex.metrica.impl.ob.A;
import com.yandex.metrica.impl.ob.C0344e4;
import com.yandex.metrica.impl.ob.C0556mh;
import com.yandex.metrica.impl.ob.C0769v6;
import com.yandex.metrica.impl.ob.X3;
import defpackage.ui1;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0369f4 implements InterfaceC0543m4, InterfaceC0468j4, Zb, C0556mh.d {

    @NonNull
    private final Context a;

    @NonNull
    private final C0293c4 b;

    @NonNull
    private final J9 c;

    @NonNull
    private final L9 d;

    @NonNull
    private final H9 e;

    @NonNull
    private final C0541m2 f;

    @NonNull
    private final C0721t8 g;

    @NonNull
    private final C0395g5 h;

    @NonNull
    private final C0320d5 i;

    @NonNull
    private final A j;

    @NonNull
    private final V3 k;

    @NonNull
    private final C0769v6 l;

    @NonNull
    private final C0717t4 m;

    @NonNull
    private final C0396g6 n;

    @NonNull
    private final Lm o;

    @NonNull
    private final Am p;

    @NonNull
    private final C0742u4 q;

    @NonNull
    private final C0344e4.b r;

    @NonNull
    private final Yb s;

    @NonNull
    private final Vb t;

    @NonNull
    private final C0249ac u;

    @NonNull
    private final P v;

    @NonNull
    private final R2 w;

    @NonNull
    private final C0291c2 x;

    @NonNull
    private final J8 y;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.f4$a */
    public class a implements C0769v6.a {
        public a() {
        }

        @Override // com.yandex.metrica.impl.ob.C0769v6.a
        public void a(@NonNull C0489k0 c0489k0, @NonNull C0794w6 c0794w6) {
            C0369f4.this.q.a(c0489k0, c0794w6);
        }
    }

    @VisibleForTesting
    public C0369f4(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull V3 v3, @NonNull R2 r2, @NonNull C0394g4 c0394g4) {
        this.a = context.getApplicationContext();
        this.b = c0293c4;
        this.k = v3;
        this.w = r2;
        J8 j8D = c0394g4.d();
        this.y = j8D;
        this.x = P0.i().m();
        C0717t4 c0717t4A = c0394g4.a(this);
        this.m = c0717t4A;
        Lm lmB = c0394g4.b().b();
        this.o = lmB;
        Am amA = c0394g4.b().a();
        this.p = amA;
        J9 j9A = c0394g4.c().a();
        this.c = j9A;
        this.e = c0394g4.c().b();
        this.d = P0.i().u();
        A a2 = v3.a(c0293c4, lmB, j9A);
        this.j = a2;
        this.n = c0394g4.a();
        C0721t8 c0721t8B = c0394g4.b(this);
        this.g = c0721t8B;
        C0541m2<C0369f4> c0541m2E = c0394g4.e(this);
        this.f = c0541m2E;
        this.r = c0394g4.d(this);
        C0249ac c0249acA = c0394g4.a(c0721t8B, c0717t4A);
        this.u = c0249acA;
        Vb vbA = c0394g4.a(c0721t8B);
        this.t = vbA;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0249acA);
        arrayList.add(vbA);
        this.s = c0394g4.a(arrayList, this);
        y();
        C0769v6 c0769v6A = c0394g4.a(this, j8D, new a());
        this.l = c0769v6A;
        if (amA.c()) {
            amA.a("Read app environment for component %s. Value: %s", c0293c4.toString(), a2.a().a);
        }
        this.q = c0394g4.a(j9A, j8D, c0769v6A, c0721t8B, a2, c0541m2E);
        C0320d5 c0320d5C = c0394g4.c(this);
        this.i = c0320d5C;
        this.h = c0394g4.a(this, c0320d5C);
        this.v = c0394g4.a(j9A);
        c0721t8B.e();
    }

    private void y() {
        int libraryApiLevel = YandexMetrica.getLibraryApiLevel();
        Integer numJ = this.c.j();
        if (numJ == null) {
            numJ = Integer.valueOf(this.y.c());
        }
        if (numJ.intValue() < libraryApiLevel) {
            this.r.a(new C0702se(new C0727te(this.a, this.b.a()))).a();
            this.y.b(libraryApiLevel);
        }
    }

    public boolean A() {
        return this.q.d() && m().y();
    }

    public boolean B() {
        return this.q.c() && m().P() && m().y();
    }

    public void C() {
        this.m.e();
    }

    public boolean D() {
        C0556mh c0556mhM = m();
        return c0556mhM.S() && this.w.b(this.q.a(), c0556mhM.M(), "should force send permissions");
    }

    public boolean E() {
        return !(this.x.a().d && this.m.d().N());
    }

    public void F() {
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public synchronized void a(@NonNull Ki ki, @Nullable Ti ti) {
    }

    public void b(C0489k0 c0489k0) {
        boolean z;
        this.j.a(c0489k0.b());
        A.a aVarA = this.j.a();
        V3 v3 = this.k;
        J9 j9 = this.c;
        synchronized (v3) {
            if (aVarA.b > j9.f().b) {
                j9.a(aVarA).d();
                z = true;
            } else {
                z = false;
            }
        }
        if (z && this.o.c()) {
            this.o.a("Save new app environment for %s. Value: %s", this.b, aVarA.a);
        }
    }

    public synchronized void c() {
        this.f.d();
    }

    @NonNull
    public P d() {
        return this.v;
    }

    @NonNull
    public C0293c4 e() {
        return this.b;
    }

    @NonNull
    public J9 f() {
        return this.c;
    }

    @NonNull
    public Context g() {
        return this.a;
    }

    @Nullable
    public String h() {
        return this.c.n();
    }

    @NonNull
    public C0721t8 i() {
        return this.g;
    }

    @NonNull
    public C0396g6 j() {
        return this.n;
    }

    @NonNull
    public C0320d5 k() {
        return this.i;
    }

    @NonNull
    public Yb l() {
        return this.s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public C0556mh m() {
        return (C0556mh) this.m.b();
    }

    @NonNull
    @Deprecated
    public final C0727te n() {
        return new C0727te(this.a, this.b.a());
    }

    @NonNull
    public H9 o() {
        return this.e;
    }

    @Nullable
    public String p() {
        return this.c.m();
    }

    @NonNull
    public Lm q() {
        return this.o;
    }

    @NonNull
    public C0742u4 r() {
        return this.q;
    }

    @NonNull
    public CounterConfiguration.b s() {
        return CounterConfiguration.b.MANUAL;
    }

    @NonNull
    public L9 t() {
        return this.d;
    }

    @NonNull
    public C0769v6 u() {
        return this.l;
    }

    @NonNull
    public Ti v() {
        return this.m.d();
    }

    @NonNull
    public J8 w() {
        return this.y;
    }

    public void x() {
        this.q.b();
    }

    public boolean z() {
        C0556mh c0556mhM = m();
        return c0556mhM.S() && c0556mhM.y() && this.w.b(this.q.a(), c0556mhM.L(), "need to check permissions");
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0543m4
    public void a(@NonNull C0489k0 c0489k0) {
        if (this.o.c()) {
            Lm lm = this.o;
            lm.getClass();
            if (J0.c(c0489k0.n())) {
                StringBuilder sbB = ui1.b("Event received on service", ": ");
                sbB.append(c0489k0.g());
                if (J0.e(c0489k0.n()) && !TextUtils.isEmpty(c0489k0.p())) {
                    sbB.append(" with value ");
                    sbB.append(c0489k0.p());
                }
                lm.b(sbB.toString());
            }
        }
        String strA = this.b.a();
        if ((TextUtils.isEmpty(strA) || "-1".equals(strA)) ? false : true) {
            this.h.a(c0489k0);
        }
    }

    public void b() {
        this.j.b();
        V3 v3 = this.k;
        A.a aVarA = this.j.a();
        J9 j9 = this.c;
        synchronized (v3) {
            j9.a(aVarA).d();
        }
    }

    public void b(@Nullable String str) {
        this.c.i(str).d();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0543m4
    public synchronized void a(@NonNull X3.a aVar) {
        C0717t4 c0717t4 = this.m;
        synchronized (c0717t4) {
            c0717t4.a(aVar);
        }
        if (Boolean.TRUE.equals(aVar.k)) {
            this.o.e();
        } else {
            if (Boolean.FALSE.equals(aVar.k)) {
                this.o.d();
            }
        }
    }

    @Override // com.yandex.metrica.impl.ob.Oi
    public synchronized void a(@NonNull Ti ti) {
        this.m.a(ti);
        this.g.b(ti);
        this.s.c();
    }

    public void a(String str) {
        this.c.j(str).d();
    }
}
