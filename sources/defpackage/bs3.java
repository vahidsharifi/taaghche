package defpackage;

import android.widget.Toast;
import io.realm.l;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bs3 implements dk2 {
    public final /* synthetic */ ds3 a;

    public bs3(ds3 ds3Var) {
        this.a = ds3Var;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        ds3 ds3Var = this.a;
        int i = ds3.C;
        ds3Var.h.Y();
        ds3 ds3Var2 = this.a;
        Toast.makeText(ds3Var2.h, ds3Var2.h.getResources().getString(R.string.server_error), 1).show();
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        ds3 ds3Var = this.a;
        dg1 dg1Var = ds3Var.p.c;
        final jp jpVar = ds3Var.q;
        final ArrayList arrayList = new ArrayList();
        for (qs1 qs1Var : ds3Var.r) {
            if (qs1Var.isChecked()) {
                arrayList.add(qs1Var);
            }
        }
        final he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            lVarB.f0(new l.a() { // from class: vd0
                @Override // io.realm.l.a
                public final void e(l lVar) {
                    he0 he0Var2 = he0Var;
                    jp jpVar2 = jpVar;
                    List<qs1> list = arrayList;
                    he0Var2.getClass();
                    jp jpVarR = he0Var2.r(lVar, jpVar2.getId());
                    if (jpVarR == null) {
                        return;
                    }
                    jpVarR.setLibraryUserCategories(list);
                    lVar.k0(jpVarR);
                }
            }, new i13(he0Var, lVarB), new k2(lVarB));
        }
        this.a.h.Y();
        this.a.dismissAllowingStateLoss();
    }
}
