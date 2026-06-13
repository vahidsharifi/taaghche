package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class gp3 extends hp3<Object> {
    public final /* synthetic */ hp3 a;

    public gp3(hp3 hp3Var) {
        this.a = hp3Var;
    }

    @Override // defpackage.hp3
    public final Object a(ln1 ln1Var) throws IOException {
        if (ln1Var.i0() != 9) {
            return this.a.a(ln1Var);
        }
        ln1Var.e0();
        return null;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Object obj) throws IOException {
        if (obj == null) {
            rn1Var.R();
        } else {
            this.a.b(rn1Var, obj);
        }
    }
}
