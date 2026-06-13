package defpackage;

import defpackage.b11;
import io.realm.l;
import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public final class pr2 implements k11<gr2> {
    public final /* synthetic */ m a;
    public final /* synthetic */ gr2 b;
    public final /* synthetic */ tr2 c;

    public class a implements br2<gr2> {
        public final /* synthetic */ c11 a;

        public a(c11 c11Var) {
            this.a = c11Var;
        }

        @Override // defpackage.br2
        public final void a(gr2 gr2Var) {
            gr2 gr2Var2 = gr2Var;
            if (((b11.a) this.a).g()) {
                return;
            }
            this.a.b(gr2Var2);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ br2 a;
        public final /* synthetic */ l b;

        public b(br2 br2Var, l lVar) {
            this.a = br2Var;
            this.b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            lr2.removeChangeListener(pr2.this.b, (br2<gr2>) this.a);
            this.b.close();
            pr2.this.c.a.get().b(pr2.this.b);
        }
    }

    public pr2(tr2 tr2Var, m mVar, gr2 gr2Var) {
        this.c = tr2Var;
        this.a = mVar;
        this.b = gr2Var;
    }

    @Override // defpackage.k11
    public final void a(c11<gr2> c11Var) {
        l lVarH0 = l.h0(this.a);
        this.c.a.get().a(this.b);
        a aVar = new a(c11Var);
        lr2.addChangeListener(this.b, aVar);
        vl0.d(((b11.a) c11Var).b, new a03(new b(aVar, lVarH0)));
        c11Var.b(this.b);
    }
}
