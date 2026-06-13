package defpackage;

import android.content.Context;
import defpackage.eu0;
import defpackage.fu0;

/* JADX INFO: loaded from: classes.dex */
public final class l23 implements ul2 {
    public final ul2<Context> a;
    public final ul2<String> b;
    public final ul2<Integer> c;

    public l23(ul2 ul2Var) {
        eu0 eu0Var = eu0.a.a;
        fu0 fu0Var = fu0.a.a;
        this.a = ul2Var;
        this.b = eu0Var;
        this.c = fu0Var;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new k23(this.a.get(), this.b.get(), this.c.get().intValue());
    }
}
