package defpackage;

import defpackage.b11;
import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public final class rr2 implements k11<yo0> {
    public final /* synthetic */ m a;
    public final /* synthetic */ yo0 b;
    public final /* synthetic */ tr2 c;

    public class a implements br2<yo0> {
        public final /* synthetic */ c11 a;

        public a(c11 c11Var) {
            this.a = c11Var;
        }

        @Override // defpackage.br2
        public final void a(yo0 yo0Var) {
            yo0 yo0Var2 = yo0Var;
            if (((b11.a) this.a).g()) {
                return;
            }
            this.a.b(yo0Var2);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ br2 a;
        public final /* synthetic */ xo0 b;

        public b(br2 br2Var, xo0 xo0Var) {
            this.a = br2Var;
            this.b = xo0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            lr2.removeChangeListener(rr2.this.b, (br2<yo0>) this.a);
            this.b.close();
            rr2.this.c.a.get().b(rr2.this.b);
        }
    }

    public rr2(tr2 tr2Var, m mVar, yo0 yo0Var) {
        this.c = tr2Var;
        this.a = mVar;
        this.b = yo0Var;
    }

    @Override // defpackage.k11
    public final void a(c11<yo0> c11Var) {
        m mVar = this.a;
        int i = xo0.k;
        if (mVar == null) {
            throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
        }
        xo0 xo0Var = (xo0) ar2.b(mVar, xo0.class);
        this.c.a.get().a(this.b);
        a aVar = new a(c11Var);
        lr2.addChangeListener(this.b, aVar);
        vl0.d(((b11.a) c11Var).b, new a03(new b(aVar, xo0Var)));
        c11Var.b(this.b);
    }
}
