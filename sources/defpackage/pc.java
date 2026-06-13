package defpackage;

import defpackage.cc1;
import defpackage.vc0;

/* JADX INFO: loaded from: classes.dex */
public final class pc implements i51<Object> {
    public volatile vc0.j a;
    public final Object b = new Object();
    public final k70 c;

    public pc(k70 k70Var) {
        this.c = k70Var;
    }

    @Override // defpackage.i51
    public final Object i() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = (vc0.j) ((cc1.a) this.c).a();
                }
            }
        }
        return this.a;
    }
}
