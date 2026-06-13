package defpackage;

import defpackage.nj1;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class wq2 implements nj1.a {
    public final List<nj1> a;
    public final if3 b;
    public final hf1 c;
    public final vq2 d;
    public final int e;
    public final yv2 f;
    public final bu g;
    public final wt0 h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    public wq2(List<nj1> list, if3 if3Var, hf1 hf1Var, vq2 vq2Var, int i, yv2 yv2Var, bu buVar, wt0 wt0Var, int i2, int i3, int i4) {
        this.a = list;
        this.d = vq2Var;
        this.b = if3Var;
        this.c = hf1Var;
        this.e = i;
        this.f = yv2Var;
        this.g = buVar;
        this.h = wt0Var;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public final nx2 a(yv2 yv2Var) {
        return b(yv2Var, this.b, this.c, this.d);
    }

    public final nx2 b(yv2 yv2Var, if3 if3Var, hf1 hf1Var, vq2 vq2Var) {
        if (this.e >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.c != null && !this.d.k(yv2Var.a)) {
            StringBuilder sbA = p12.a("network interceptor ");
            sbA.append(this.a.get(this.e - 1));
            sbA.append(" must retain the same host and port");
            throw new IllegalStateException(sbA.toString());
        }
        if (this.c != null && this.l > 1) {
            StringBuilder sbA2 = p12.a("network interceptor ");
            sbA2.append(this.a.get(this.e - 1));
            sbA2.append(" must call proceed() exactly once");
            throw new IllegalStateException(sbA2.toString());
        }
        List<nj1> list = this.a;
        int i = this.e;
        wq2 wq2Var = new wq2(list, if3Var, hf1Var, vq2Var, i + 1, yv2Var, this.g, this.h, this.i, this.j, this.k);
        nj1 nj1Var = list.get(i);
        nx2 nx2VarA = nj1Var.a(wq2Var);
        if (hf1Var != null && this.e + 1 < this.a.size() && wq2Var.l != 1) {
            throw new IllegalStateException("network interceptor " + nj1Var + " must call proceed() exactly once");
        }
        if (nx2VarA == null) {
            throw new NullPointerException("interceptor " + nj1Var + " returned null");
        }
        if (nx2VarA.g != null) {
            return nx2VarA;
        }
        throw new IllegalStateException("interceptor " + nj1Var + " returned a response with no body");
    }
}
