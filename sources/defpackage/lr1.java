package defpackage;

import defpackage.lp0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lr1 implements lp0.a, Serializable {
    public final /* synthetic */ nr1 a;

    public /* synthetic */ lr1(nr1 nr1Var) {
        this.a = nr1Var;
    }

    @Override // lp0.a
    public final void W(qs1 qs1Var) {
        Object next;
        nr1 nr1Var = this.a;
        kb.f(nr1Var, "this$0");
        kb.e(qs1Var, "item");
        ArrayList<or1> arrayList = nr1Var.c;
        ArrayList arrayList2 = new ArrayList();
        Iterator<or1> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            or1 next2 = it.next();
            if (next2.a == 3) {
                arrayList2.add(next2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                if (((or1) next).a().getId() == qs1Var.getId()) {
                    break;
                }
            }
        }
        qp3.a(nr1Var.c).remove((or1) next);
        nr1Var.notifyDataSetChanged();
    }
}
