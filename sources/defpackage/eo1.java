package defpackage;

import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import ir.taaghche.worker.myworkers.b;

/* JADX INFO: loaded from: classes3.dex */
public final class eo1 implements iz3 {
    public final /* synthetic */ bo1 a;
    public final /* synthetic */ xl2 b;
    public final /* synthetic */ KeepUpdateWorker c;

    public eo1(KeepUpdateWorker keepUpdateWorker, bo1 bo1Var, xl2 xl2Var) {
        this.c = keepUpdateWorker;
        this.a = bo1Var;
        this.b = xl2Var;
    }

    public final void a() {
        KeepUpdateWorker keepUpdateWorker = this.c;
        keepUpdateWorker.c.b.m0(this.a, new b(keepUpdateWorker, this.b));
    }

    public final void b(String str) {
        bo1 bo1Var = this.a;
        bo1Var.device.adid = str;
        KeepUpdateWorker keepUpdateWorker = this.c;
        keepUpdateWorker.c.b.m0(bo1Var, new b(keepUpdateWorker, this.b));
    }
}
