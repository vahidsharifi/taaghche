package defpackage;

import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.c;

/* JADX INFO: loaded from: classes.dex */
public final class qb implements GraphRequest.c {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ v83 b;
    public final /* synthetic */ o11 c;

    public qb(m0 m0Var, GraphRequest graphRequest, v83 v83Var, o11 o11Var) {
        this.a = m0Var;
        this.b = v83Var;
        this.c = o11Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.facebook.GraphRequest.c
    public final void a(o71 o71Var) {
        n11 n11Var;
        m0 m0Var = this.a;
        v83 v83Var = this.b;
        o11 o11Var = this.c;
        n11 n11Var2 = n11.NO_CONNECTIVITY;
        FacebookRequestError facebookRequestError = o71Var.c;
        n11 n11Var3 = n11.SUCCESS;
        if (facebookRequestError == null) {
            n11Var = n11Var3;
        } else if (facebookRequestError.b == -1) {
            n11Var = n11Var2;
        } else {
            String.format("Failed:\n  Response: %s\n  Error %s", o71Var.toString(), facebookRequestError.toString());
            n11Var = n11.SERVER_ERROR;
        }
        c.g();
        boolean z = facebookRequestError != null;
        synchronized (v83Var) {
            if (z) {
                v83Var.a.addAll(v83Var.b);
                v83Var.b.clear();
                v83Var.c = 0;
            } else {
                v83Var.b.clear();
                v83Var.c = 0;
            }
        }
        if (n11Var == n11Var2) {
            c.b().execute(new rb(m0Var, v83Var));
        }
        if (n11Var == n11Var3 || o11Var.b == n11Var2) {
            return;
        }
        o11Var.b = n11Var;
    }
}
