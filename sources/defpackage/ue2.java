package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ue2 extends we2<Iterable<Object>> {
    public final /* synthetic */ we2 a;

    public ue2(we2 we2Var) {
        this.a = we2Var;
    }

    @Override // defpackage.we2
    public final void a(fw2 fw2Var, Iterable<Object> iterable) {
        Iterable<Object> iterable2 = iterable;
        if (iterable2 == null) {
            return;
        }
        Iterator<Object> it = iterable2.iterator();
        while (it.hasNext()) {
            this.a.a(fw2Var, it.next());
        }
    }
}
