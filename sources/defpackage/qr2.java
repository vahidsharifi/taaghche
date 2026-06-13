package defpackage;

import defpackage.ya2;
import io.realm.l;
import io.realm.m;

/* JADX INFO: loaded from: classes2.dex */
public final class qr2 implements fb2<ra2<gr2>> {
    public final /* synthetic */ m a;
    public final /* synthetic */ gr2 b;
    public final /* synthetic */ tr2 c;

    public class a implements mr2<gr2> {
        public final /* synthetic */ bb2 a;

        public a(bb2 bb2Var) {
            this.a = bb2Var;
        }

        @Override // defpackage.mr2
        public final void a(gr2 gr2Var, sa2 sa2Var) {
            if (((ya2.a) this.a).a()) {
                return;
            }
            ((ya2.a) this.a).b(new ra2(gr2Var, sa2Var));
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ mr2 a;
        public final /* synthetic */ l b;

        public b(mr2 mr2Var, l lVar) {
            this.a = mr2Var;
            this.b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            lr2.removeChangeListener(qr2.this.b, this.a);
            this.b.close();
            qr2.this.c.a.get().b(qr2.this.b);
        }
    }

    public qr2(tr2 tr2Var, m mVar, gr2 gr2Var) {
        this.c = tr2Var;
        this.a = mVar;
        this.b = gr2Var;
    }

    @Override // defpackage.fb2
    public final void subscribe(bb2<ra2<gr2>> bb2Var) {
        l lVarH0 = l.h0(this.a);
        this.c.a.get().a(this.b);
        a aVar = new a(bb2Var);
        lr2.addChangeListener(this.b, aVar);
        ya2.a aVar2 = (ya2.a) bb2Var;
        vl0.d(aVar2, new a03(new b(aVar, lVarH0)));
        aVar2.b(new ra2(this.b, null));
    }
}
