package defpackage;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class pb implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ jb b;

    public pb(m0 m0Var, jb jbVar) {
        this.a = m0Var;
        this.b = jbVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<jb>] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int size;
        lb lbVar = mb.a;
        m0 m0Var = this.a;
        jb jbVar = this.b;
        synchronized (lbVar) {
            lbVar.b(m0Var).a(jbVar);
        }
        xb.a();
        lb lbVar2 = mb.a;
        synchronized (lbVar2) {
            i = 0;
            for (v83 v83Var : ((HashMap) lbVar2.a).values()) {
                synchronized (v83Var) {
                    size = v83Var.a.size();
                }
                i += size;
            }
        }
        if (i > 100) {
            mb.a(5);
        } else if (mb.c == null) {
            mb.c = mb.b.schedule(mb.d, 15L, TimeUnit.SECONDS);
        }
    }
}
