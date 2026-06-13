package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class fr4 extends tj1 {
    public final cq4 b = new cq4(0);

    @Override // defpackage.tj1
    public final void h(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        cq4 cq4Var = this.b;
        for (Reference referencePoll = ((ReferenceQueue) cq4Var.b).poll(); referencePoll != null; referencePoll = ((ReferenceQueue) cq4Var.b).poll()) {
            ((ConcurrentHashMap) cq4Var.a).remove(referencePoll);
        }
        List vector = (List) ((ConcurrentHashMap) cq4Var.a).get(new mr4(th, null));
        if (vector == null) {
            vector = new Vector(2);
            List list = (List) ((ConcurrentHashMap) cq4Var.a).putIfAbsent(new mr4(th, (ReferenceQueue) cq4Var.b), vector);
            if (list != null) {
                vector = list;
            }
        }
        vector.add(th2);
    }
}
