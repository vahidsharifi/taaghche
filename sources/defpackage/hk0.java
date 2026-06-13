package defpackage;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public final class hk0 extends fp1 implements y31<c61, jq3> {
    public final /* synthetic */ gk0 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk0(gk0 gk0Var, Context context) {
        super(1);
        this.a = gk0Var;
        this.b = context;
    }

    @Override // defpackage.y31
    public final jq3 invoke(c61 c61Var) {
        c61 c61Var2 = c61Var;
        kb.f(c61Var2, "event");
        if (c61Var2.a) {
            b60 b60Var = c61Var2.c;
            if (b60Var != null) {
                gk0 gk0Var = this.a;
                jk0 jk0Var = new jk0(gk0Var.O, b60Var, gk0Var.Q, gk0Var.P);
                jk0Var.setCancelable(false);
                jk0Var.show(gk0Var.J.getSupportFragmentManager(), "DeskRateBookTag");
            }
        } else {
            String str = c61Var2.b;
            if (str != null) {
                gk0 gk0Var2 = this.a;
                Context context = this.b;
                gk0Var2.getClass();
                if (!ma0.m(str)) {
                    Toast.makeText(context, str, 0).show();
                }
            }
        }
        um1 um1Var = this.a.S;
        if (um1Var != null) {
            st0.a(um1Var);
        }
        this.a.J.Y();
        return jq3.a;
    }
}
