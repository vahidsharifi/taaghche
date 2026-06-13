package defpackage;

import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public final class bk0 extends fp1 implements y31<c61, jq3> {
    public final /* synthetic */ ck0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk0(ck0 ck0Var) {
        super(1);
        this.a = ck0Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(c61 c61Var) {
        c61 c61Var2 = c61Var;
        kb.f(c61Var2, "event");
        if (c61Var2.a) {
            b60 b60Var = c61Var2.c;
            if (b60Var != null) {
                ck0 ck0Var = this.a;
                ck0Var.getClass();
                jp jpVar = ck0Var.j;
                if (jpVar == null) {
                    kb.m("item");
                    throw null;
                }
                jk0 jk0Var = new jk0(jpVar, b60Var, ck0Var.f, ck0Var.e);
                jk0Var.setCancelable(false);
                jk0Var.show(ck0Var.d.getSupportFragmentManager(), "ShowDeskRateBookDialogTag");
            }
        } else {
            String str = c61Var2.b;
            if (str != null) {
                Toast.makeText(this.a.b.getRoot().getContext(), str, 0).show();
            }
        }
        um1 um1Var = this.a.o;
        if (um1Var != null) {
            st0.a(um1Var);
        }
        this.a.d.Y();
        return jq3.a;
    }
}
