package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class pt2 implements ot2 {
    public final ArrayList<vv1> a = new ArrayList<>();

    @Override // defpackage.ot2
    public final void a(vv1 vv1Var) {
        if (this.a.contains(vv1Var)) {
            return;
        }
        this.a.add(vv1Var);
    }

    @Override // defpackage.ot2
    public final void b() {
        Iterator<vv1> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().m();
        }
    }

    @Override // defpackage.ot2
    public final void c() {
        this.a.clear();
    }

    @Override // defpackage.ot2
    public final void d() {
        Iterator<vv1> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().o();
        }
    }
}
