package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rb implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ v83 b;

    public rb(m0 m0Var, v83 v83Var) {
        this.a = m0Var;
        this.b = v83Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0 m0Var = this.a;
        v83 v83Var = this.b;
        int i = sb.a;
        synchronized (sb.class) {
            gg2 gg2VarA = sb.a();
            if (gg2VarA.a.containsKey(m0Var)) {
                gg2VarA.a.get(m0Var).addAll(v83Var.b());
            } else {
                gg2VarA.a(m0Var, v83Var.b());
            }
            sb.b(gg2VarA);
        }
    }
}
