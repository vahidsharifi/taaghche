package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nb implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        v83 v83Var;
        lb lbVar = mb.a;
        int i = sb.a;
        synchronized (sb.class) {
            gg2 gg2VarA = sb.a();
            for (m0 m0Var : lbVar.c()) {
                synchronized (lbVar) {
                    v83Var = (v83) ((HashMap) lbVar.a).get(m0Var);
                }
                gg2VarA.a(m0Var, v83Var.b());
            }
            sb.b(gg2VarA);
        }
        mb.a = new lb();
    }
}
