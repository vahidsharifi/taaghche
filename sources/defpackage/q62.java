package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class q62 implements ac2 {
    public final /* synthetic */ uc2 a;
    public final /* synthetic */ tc2 b;
    public final /* synthetic */ p62 c;

    public q62(p62 p62Var, uc2 uc2Var, tc2 tc2Var) {
        this.c = p62Var;
        this.a = uc2Var;
        this.b = tc2Var;
    }

    @Override // defpackage.ac2
    public final void a() {
        p62 p62Var = this.c;
        if (p62Var.g == 1) {
            if (p62Var.k || p62Var.j) {
                da.g("Text", p62Var.h.getId(), p62Var.e.e(), t81.h(p62Var.h, p62Var.a.isRestricted()), t81.i(p62Var.h, p62Var.a.isRestricted()), p62Var.e.d().subscriptionRemainingTime > 0);
            } else if (p62Var.m) {
                int id = p62Var.h.getId();
                int iE = p62Var.b.g.e();
                xm xmVar = da.e;
                if (xmVar != null) {
                    xmVar.c("bd_purchase_inf_click", xmVar.d(id, iE, "Text"));
                }
            }
        }
        p62 p62Var2 = this.c;
        uc2 uc2Var = this.a;
        tc2 tc2Var = this.b;
        p62Var2.getClass();
        ArrayList<bk2> arrayList = uc2Var.parameters;
        String strA = "";
        if (arrayList != null) {
            for (bk2 bk2Var : arrayList) {
                StringBuilder sbA = p12.a(strA);
                sbA.append(bk2Var.key);
                sbA.append("=");
                strA = h0.a(sbA, bk2Var.value, "&");
            }
        }
        ((pi3) p62Var2.a).x(uc2Var.paymentUrl, strA, tc2Var, new r62(p62Var2));
    }
}
