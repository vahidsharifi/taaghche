package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class wx2 extends vx2 implements x41<Object> {
    public final int a;

    public wx2(x90 x90Var) {
        super(x90Var);
        this.a = 2;
    }

    @Override // defpackage.x41
    public final int getArity() {
        return this.a;
    }

    @Override // defpackage.zi
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strA = at2.a.a(this);
        kb.e(strA, "renderLambdaToString(this)");
        return strA;
    }
}
