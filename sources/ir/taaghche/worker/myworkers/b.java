package ir.taaghche.worker.myworkers;

import defpackage.dk2;
import defpackage.pa;
import defpackage.xl2;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements dk2 {
    public final /* synthetic */ xl2 a;
    public final /* synthetic */ KeepUpdateWorker b;

    public b(KeepUpdateWorker keepUpdateWorker, xl2 xl2Var) {
        this.b = keepUpdateWorker;
        this.a = xl2Var;
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        pa.c("KeepUpdateWorker::_onFail");
        this.a.b(KeepUpdateWorker.b.keepUpdate);
        this.b.a(false);
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        pa.c("KeepUpdateWorker::_onSuccess");
        this.b.a(true);
        this.a.b(KeepUpdateWorker.b.keepUpdate);
    }
}
