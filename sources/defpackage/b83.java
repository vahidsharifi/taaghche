package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b83 implements y73<Object> {
    public final /* synthetic */ m41 a;

    public b83(m41 m41Var) {
        this.a = m41Var;
    }

    @Override // defpackage.y73
    public final Iterator<Object> iterator() {
        m41 m41Var = this.a;
        kb.f(m41Var, "block");
        z73 z73Var = new z73();
        z73Var.d = je0.k(m41Var, z73Var, z73Var);
        return z73Var;
    }
}
