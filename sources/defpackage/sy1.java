package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import ir.taaghche.worker.myworkers.a;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sy1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                qw0 qw0Var = (qw0) this.c;
                int i = MainActivity.s0;
                mainActivity.V(qw0Var);
                break;
            case 1:
                rw3 rw3Var = (rw3) this.b;
                pk0 pk0Var = (pk0) this.c;
                kb.f(rw3Var, "this$0");
                kb.f(pk0Var, "$destination");
                rw3Var.b.a();
                rw3Var.a.H(pk0Var);
                break;
            default:
                a aVar = (a) this.b;
                xl2 xl2Var = (xl2) this.c;
                aVar.getClass();
                pa.c("ReadingEventWorker::_onFail");
                aVar.b.a(false);
                xl2Var.b(KeepUpdateWorker.b.reading);
                break;
        }
    }
}
