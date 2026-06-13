package defpackage;

import android.content.Context;
import defpackage.ei3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class qr3 {
    public final Context a;
    public final rh b;
    public final cu0 c;
    public final jx3 d;
    public final Executor e;
    public final ei3 f;
    public final m40 g;

    public qr3(Context context, rh rhVar, cu0 cu0Var, jx3 jx3Var, Executor executor, ei3 ei3Var, m40 m40Var) {
        this.a = context;
        this.b = rhVar;
        this.c = cu0Var;
        this.d = jx3Var;
        this.e = executor;
        this.f = ei3Var;
        this.g = m40Var;
    }

    public final void a(final mo3 mo3Var, final int i) {
        uh uhVarA;
        lo3 lo3Var = this.b.get(mo3Var.b());
        final Iterable iterable = (Iterable) this.f.a(new mr3(this, mo3Var));
        if (iterable.iterator().hasNext()) {
            if (lo3Var == null) {
                ky0.e("Uploader", "Unknown backend for %s, deleting event batch for it...", mo3Var);
                uhVarA = uh.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fg2) it.next()).a());
                }
                uhVarA = lo3Var.a(new pg(arrayList, mo3Var.c(), null));
            }
            final uh uhVar = uhVarA;
            this.f.a(new ei3.a(this, uhVar, iterable, mo3Var, i) { // from class: nr3
                public final qr3 a;
                public final uh b;
                public final Iterable c;
                public final mo3 d;
                public final int e;

                {
                    this.a = this;
                    this.b = uhVar;
                    this.c = iterable;
                    this.d = mo3Var;
                    this.e = i;
                }

                @Override // ei3.a
                public final Object execute() {
                    qr3 qr3Var = this.a;
                    uh uhVar2 = this.b;
                    Iterable<fg2> iterable2 = this.c;
                    mo3 mo3Var2 = this.d;
                    int i2 = this.e;
                    if (uhVar2.c() == 2) {
                        qr3Var.c.P(iterable2);
                        qr3Var.d.a(mo3Var2, i2 + 1);
                        return null;
                    }
                    qr3Var.c.k(iterable2);
                    if (uhVar2.c() == 1) {
                        qr3Var.c.O(mo3Var2, uhVar2.b() + qr3Var.g.a());
                    }
                    if (!qr3Var.c.M(mo3Var2)) {
                        return null;
                    }
                    qr3Var.d.a(mo3Var2, 1);
                    return null;
                }
            });
        }
    }
}
