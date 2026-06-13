package defpackage;

import defpackage.kb;

/* JADX INFO: loaded from: classes3.dex */
public final class ut0<T extends kb> {
    public Class<T> a;
    public ta0 b;
    public ta0 c;
    public y31<? super Exception, jq3> d;
    public boolean e;
    public boolean f;

    public ut0(Class cls, boolean z) {
        nh0 nh0Var = ql0.c;
        fi0 fi0Var = ql0.a;
        jz1 jz1Var = lz1.a;
        tt0 tt0Var = tt0.a;
        kb.f(nh0Var, "subscribeOn");
        kb.f(jz1Var, "observeOn");
        kb.f(tt0Var, "onException");
        this.a = cls;
        this.b = nh0Var;
        this.c = jz1Var;
        this.d = tt0Var;
        this.e = z;
        this.f = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut0)) {
            return false;
        }
        ut0 ut0Var = (ut0) obj;
        return kb.a(this.a, ut0Var.a) && kb.a(this.b, ut0Var.b) && kb.a(this.c, ut0Var.c) && kb.a(this.d, ut0Var.d) && this.e == ut0Var.e && this.f == ut0Var.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        boolean z = this.e;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = (iHashCode + r0) * 31;
        boolean z2 = this.f;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EventFlowConfiguration(eventClass=");
        sbA.append(this.a);
        sbA.append(", subscribeOn=");
        sbA.append(this.b);
        sbA.append(", observeOn=");
        sbA.append(this.c);
        sbA.append(", onException=");
        sbA.append(this.d);
        sbA.append(", asHot=");
        sbA.append(this.e);
        sbA.append(", observeOnce=");
        return p0.b(sbA, this.f, ')');
    }
}
