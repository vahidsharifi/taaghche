package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class cw2 extends dw2 {
    public final /* synthetic */ g22 a;
    public final /* synthetic */ File b;

    public cw2(g22 g22Var, File file) {
        this.a = g22Var;
        this.b = file;
    }

    @Override // defpackage.dw2
    public final long a() {
        return this.b.length();
    }

    @Override // defpackage.dw2
    public final g22 b() {
        return this.a;
    }

    @Override // defpackage.dw2
    public final void d(is isVar) {
        hd3 hd3VarF = null;
        try {
            hd3VarF = sb2.f(this.b);
            isVar.v(hd3VarF);
        } finally {
            ps3.f(hd3VarF);
        }
    }
}
