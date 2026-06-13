package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gm1 extends y<Object> {
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ kk2 d;

    public gm1(Iterator it, kk2 kk2Var) {
        this.c = it;
        this.d = kk2Var;
    }

    @Override // defpackage.y
    public final Object a() {
        while (this.c.hasNext()) {
            Object next = this.c.next();
            if (this.d.apply(next)) {
                return next;
            }
        }
        this.a = 3;
        return null;
    }
}
