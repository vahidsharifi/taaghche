package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class oo3 implements no3 {
    public final Set<nq0> a;
    public final mo3 b;
    public final qo3 c;

    public oo3(Set<nq0> set, mo3 mo3Var, qo3 qo3Var) {
        this.a = set;
        this.b = mo3Var;
        this.c = qo3Var;
    }

    @Override // defpackage.no3
    public final <T> ko3<T> getTransport(String str, Class<T> cls, nq0 nq0Var, eo3<T, byte[]> eo3Var) {
        if (this.a.contains(nq0Var)) {
            return new po3(this.b, str, nq0Var, eo3Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", nq0Var, this.a));
    }
}
