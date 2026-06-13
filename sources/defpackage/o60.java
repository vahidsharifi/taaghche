package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class o60<T> extends an1 implements n60<T> {
    public o60(um1 um1Var) {
        super(true);
        G(um1Var);
    }

    @Override // defpackage.dj0
    public final Object I(x90<? super T> x90Var) {
        return m(x90Var);
    }

    @Override // defpackage.n60
    public final boolean complete() throws Throwable {
        Object objW;
        jq3 jq3Var = jq3.a;
        do {
            objW = W(C(), jq3Var);
            if (objW == a90.d) {
                return false;
            }
            if (objW == a90.e) {
                break;
            }
        } while (objW == a90.f);
        return true;
    }
}
