package defpackage;

import defpackage.ya2;
import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public final class sr2 implements fb2<ra2<yo0>> {
    public final /* synthetic */ m a;
    public final /* synthetic */ yo0 b;
    public final /* synthetic */ tr2 c;

    public class a implements mr2<yo0> {
        public final /* synthetic */ bb2 a;

        public a(bb2 bb2Var) {
            this.a = bb2Var;
        }

        @Override // defpackage.mr2
        public final void a(gr2 gr2Var, sa2 sa2Var) {
            yo0 yo0Var = (yo0) gr2Var;
            if (((ya2.a) this.a).a()) {
                return;
            }
            ((ya2.a) this.a).b(new ra2(yo0Var, sa2Var));
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ mr2 a;
        public final /* synthetic */ xo0 b;

        public b(mr2 mr2Var, xo0 xo0Var) {
            this.a = mr2Var;
            this.b = xo0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            sr2.this.b.removeChangeListener(this.a);
            this.b.close();
            sr2.this.c.a.get().b(sr2.this.b);
        }
    }

    public sr2(tr2 tr2Var, m mVar, yo0 yo0Var) {
        this.c = tr2Var;
        this.a = mVar;
        this.b = yo0Var;
    }

    @Override // defpackage.fb2
    public final void subscribe(bb2<ra2<yo0>> bb2Var) {
        m mVar = this.a;
        int i = xo0.k;
        if (mVar == null) {
            throw new IllegalArgumentException("A non-null RealmConfiguration must be provided");
        }
        xo0 xo0Var = (xo0) ar2.b(mVar, xo0.class);
        this.c.a.get().a(this.b);
        a aVar = new a(bb2Var);
        this.b.addChangeListener(aVar);
        ya2.a aVar2 = (ya2.a) bb2Var;
        vl0.d(aVar2, new a03(new b(aVar, xo0Var)));
        aVar2.b(new ra2(this.b, null));
    }
}
