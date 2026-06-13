package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class uz<T> implements b51<T> {
    public final qa0 a;
    public final int b;
    public final gs c;

    public uz(qa0 qa0Var, int i, gs gsVar) {
        this.a = qa0Var;
        this.b = i;
        this.c = gsVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001e A[PHI: r4
      0x001e: PHI (r4v4 int) = (r4v2 int), (r4v2 int), (r4v5 int) binds: [B:8:0x0011, B:13:0x0018, B:16:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.b51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.tz0<T> b(defpackage.qa0 r2, int r3, defpackage.gs r4) {
        /*
            r1 = this;
            qa0 r0 = r1.a
            qa0 r2 = r2.plus(r0)
            gs r0 = defpackage.gs.SUSPEND
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.b
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L14
            goto L1e
        L14:
            r0 = -2
            if (r4 != r0) goto L18
            goto L23
        L18:
            if (r3 != r0) goto L1b
            goto L1e
        L1b:
            int r4 = r4 + r3
            if (r4 < 0) goto L20
        L1e:
            r3 = r4
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            gs r4 = r1.c
        L25:
            qa0 r0 = r1.a
            boolean r0 = defpackage.kb.a(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.b
            if (r3 != r0) goto L36
            gs r0 = r1.c
            if (r4 != r0) goto L36
            return r1
        L36:
            uz r2 = r1.f(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz.b(qa0, int, gs):tz0");
    }

    @Override // defpackage.tz0
    public Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        Object objF = ic.f(new sz(vz0Var, this, null), x90Var);
        return objF == ya0.COROUTINE_SUSPENDED ? objF : jq3.a;
    }

    public String d() {
        return null;
    }

    public abstract Object e(zk2<? super T> zk2Var, x90<? super jq3> x90Var);

    public abstract uz<T> f(qa0 qa0Var, int i, gs gsVar);

    public tz0<T> h() {
        return null;
    }

    public cs2<T> i(xa0 xa0Var) {
        qa0 qa0Var = this.a;
        int i = this.b;
        if (i == -3) {
            i = -2;
        }
        gs gsVar = this.c;
        m41 tzVar = new tz(this, null);
        yk2 yk2Var = new yk2(sa0.c(xa0Var, qa0Var), ic.a(i, gsVar, 4));
        yk2Var.d0(3, yk2Var, tzVar);
        return yk2Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.a != yp0.a) {
            StringBuilder sbA = p12.a("context=");
            sbA.append(this.a);
            arrayList.add(sbA.toString());
        }
        if (this.b != -3) {
            StringBuilder sbA2 = p12.a("capacity=");
            sbA2.append(this.b);
            arrayList.add(sbA2.toString());
        }
        if (this.c != gs.SUSPEND) {
            StringBuilder sbA3 = p12.a("onBufferOverflow=");
            sbA3.append(this.c);
            arrayList.add(sbA3.toString());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return b7.a(sb, j50.y(arrayList, ", ", null, null, null, 62), ']');
    }
}
