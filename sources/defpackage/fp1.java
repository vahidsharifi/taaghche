package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fp1<R> implements x41<R>, Serializable {
    private final int arity;

    public fp1(int i) {
        this.arity = i;
    }

    @Override // defpackage.x41
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strA = at2.a.a(this);
        kb.e(strA, "renderLambdaToString(this)");
        return strA;
    }
}
