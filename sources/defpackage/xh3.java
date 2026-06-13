package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xh3 extends z90 implements x41<Object> {
    private final int arity;

    public xh3(int i, x90<Object> x90Var) {
        super(x90Var);
        this.arity = i;
    }

    @Override // defpackage.x41
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.zi
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strA = at2.a.a(this);
        kb.e(strA, "renderLambdaToString(this)");
        return strA;
    }

    public xh3(int i) {
        this(i, null);
    }
}
