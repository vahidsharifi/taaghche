package defpackage;

import defpackage.c42;
import defpackage.wz1;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class vz1 {
    public boolean a;
    public int b = -1;
    public int c = -1;
    public wz1.p d;
    public wz1.p e;
    public us0<Object> f;

    public final wz1.p a() {
        return (wz1.p) c42.a(this.d, wz1.p.a);
    }

    public final wz1.p b() {
        return (wz1.p) c42.a(this.e, wz1.p.a);
    }

    public final <K, V> ConcurrentMap<K, V> c() {
        if (!this.a) {
            int i = this.b;
            if (i == -1) {
                i = 16;
            }
            int i2 = this.c;
            if (i2 == -1) {
                i2 = 4;
            }
            return new ConcurrentHashMap(i, 0.75f, i2);
        }
        wz1.b0<Object, Object, wz1.e> b0Var = wz1.j;
        wz1.p.b bVar = wz1.p.b;
        wz1.p pVarA = a();
        wz1.p.a aVar = wz1.p.a;
        if (pVarA == aVar && b() == aVar) {
            return new wz1(this, wz1.q.a.a);
        }
        if (a() == aVar && b() == bVar) {
            return new wz1(this, wz1.s.a.a);
        }
        if (a() == bVar && b() == aVar) {
            return new wz1(this, wz1.w.a.a);
        }
        if (a() == bVar && b() == bVar) {
            return new wz1(this, wz1.y.a.a);
        }
        throw new AssertionError();
    }

    public final vz1 d(wz1.p pVar) {
        wz1.p pVar2 = this.d;
        fp0.o(pVar2 == null, "Key strength was already set to %s", pVar2);
        pVar.getClass();
        this.d = pVar;
        if (pVar != wz1.p.a) {
            this.a = true;
        }
        return this;
    }

    public final String toString() {
        c42.a aVar = new c42.a(vz1.class.getSimpleName());
        int i = this.b;
        if (i != -1) {
            aVar.a("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            aVar.a("concurrencyLevel", i2);
        }
        wz1.p pVar = this.d;
        if (pVar != null) {
            String strM = je0.M(pVar.toString());
            c42.a.b bVar = new c42.a.b();
            aVar.c.c = bVar;
            aVar.c = bVar;
            bVar.b = strM;
            bVar.a = "keyStrength";
        }
        wz1.p pVar2 = this.e;
        if (pVar2 != null) {
            String strM2 = je0.M(pVar2.toString());
            c42.a.b bVar2 = new c42.a.b();
            aVar.c.c = bVar2;
            aVar.c = bVar2;
            bVar2.b = strM2;
            bVar2.a = "valueStrength";
        }
        if (this.f != null) {
            c42.a.b bVar3 = new c42.a.b();
            aVar.c.c = bVar3;
            aVar.c = bVar3;
            bVar3.b = "keyEquivalence";
        }
        return aVar.toString();
    }
}
