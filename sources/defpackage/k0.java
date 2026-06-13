package defpackage;

import defpackage.l0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k0<S extends l0<?>> {
    public S[] a;
    public int b;
    public int c;
    public ah3 d;

    public final S d() {
        S s;
        ah3 ah3Var;
        synchronized (this) {
            S[] sArr = this.a;
            if (sArr == null) {
                sArr = (S[]) f();
                this.a = sArr;
            } else if (this.b >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                kb.e(objArrCopyOf, "copyOf(this, newSize)");
                this.a = (S[]) ((l0[]) objArrCopyOf);
                sArr = (S[]) ((l0[]) objArrCopyOf);
            }
            int i = this.c;
            do {
                s = sArr[i];
                if (s == null) {
                    s = (S) e();
                    sArr[i] = s;
                }
                i++;
                if (i >= sArr.length) {
                    i = 0;
                }
            } while (!s.a(this));
            this.c = i;
            this.b++;
            ah3Var = this.d;
        }
        if (ah3Var != null) {
            ah3Var.w(1);
        }
        return s;
    }

    public abstract S e();

    public abstract l0[] f();

    public final ue3<Integer> g() {
        ah3 ah3Var;
        synchronized (this) {
            ah3Var = this.d;
            if (ah3Var == null) {
                ah3Var = new ah3(this.b);
                this.d = ah3Var;
            }
        }
        return ah3Var;
    }

    public final void h(S s) {
        ah3 ah3Var;
        int i;
        x90<jq3>[] x90VarArrB;
        synchronized (this) {
            int i2 = this.b - 1;
            this.b = i2;
            ah3Var = this.d;
            if (i2 == 0) {
                this.c = 0;
            }
            x90VarArrB = s.b(this);
        }
        for (x90<jq3> x90Var : x90VarArrB) {
            if (x90Var != null) {
                x90Var.resumeWith(jq3.a);
            }
        }
        if (ah3Var != null) {
            ah3Var.w(-1);
        }
    }
}
