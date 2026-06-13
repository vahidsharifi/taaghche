package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class n70 {
    public final HashSet<um1> a = new HashSet<>();

    public final void a() {
        for (um1 um1Var : this.a) {
            kb.e(um1Var, "job");
            st0.a(um1Var);
        }
    }

    public final void b(um1 um1Var) {
        kb.f(um1Var, "job");
        this.a.add(um1Var);
    }
}
