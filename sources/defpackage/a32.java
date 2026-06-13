package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class a32 implements ul2 {
    public final ul2<Context> a;
    public final ul2<vb0> b;

    public a32(ul2<Context> ul2Var, ul2<vb0> ul2Var2) {
        this.a = ul2Var;
        this.b = ul2Var2;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new z22(this.a.get(), this.b.get());
    }
}
