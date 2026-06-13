package defpackage;

import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class sq0 extends ym implements ko {
    public jo k;
    public boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq0(MainActivity mainActivity, ArrayList arrayList, jo joVar) {
        super(mainActivity, arrayList, null);
        kb.f(arrayList, qs1.COL_BOOKS);
        this.k = joVar;
        this.l = true;
    }

    @Override // defpackage.ko
    public final void H0(boolean z) {
    }

    @Override // defpackage.ko
    public final void I(String str, boolean z) {
        this.l = false;
        f82.a.post(new qz0(this, 3));
    }

    @Override // defpackage.ko
    public final void P1() {
        this.l = false;
        notifyDataSetChanged();
    }

    @Override // defpackage.ko
    public final void Y1(ut1 ut1Var) {
        ArrayList<vt1> arrayList = ut1Var.a;
        if (arrayList == null) {
            this.g = false;
            return;
        }
        kb.e(arrayList, "listData.listItem");
        ArrayList arrayList2 = new ArrayList();
        Iterator<vt1> it = arrayList.iterator();
        while (it.hasNext()) {
            jp jpVar = it.next().a;
            if (jpVar != null) {
                arrayList2.add(jpVar);
            }
        }
        this.i.addAll(arrayList2);
        notifyDataSetChanged();
        this.g = false;
    }

    @Override // defpackage.wi
    public final boolean i() {
        return this.l;
    }

    @Override // defpackage.wi
    public final void j() {
        this.k.a();
        xm xmVar = da.e;
        if (xmVar != null) {
            xmVar.c("bd_load_more_cards", null);
        }
    }
}
