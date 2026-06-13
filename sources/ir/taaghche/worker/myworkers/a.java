package ir.taaghche.worker.myworkers;

import defpackage.dg1;
import defpackage.ek3;
import defpackage.he0;
import defpackage.pa;
import defpackage.rf;
import defpackage.sy1;
import defpackage.um2;
import defpackage.xf0;
import defpackage.xl2;
import io.realm.l;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Callback<um2> {
    public final /* synthetic */ xl2 a;
    public final /* synthetic */ KeepUpdateWorker b;

    public a(KeepUpdateWorker keepUpdateWorker, xl2 xl2Var) {
        this.b = keepUpdateWorker;
        this.a = xl2Var;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        pa.c("ReadingEventWorker::_onFail");
        this.b.a(false);
        this.a.b(KeepUpdateWorker.b.reading);
    }

    @Override // retrofit.Callback
    public final void success(um2 um2Var, Response response) {
        dg1 dg1Var = this.b.c.c;
        String[] strArr = um2Var.localIds;
        xl2 xl2Var = this.a;
        final rf rfVar = new rf(this, xl2Var, 3);
        sy1 sy1Var = new sy1(this, xl2Var, 2);
        he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            if (strArr != null) {
                if (strArr.length >= 1) {
                    final l lVarB = he0Var.a.b();
                    lVarB.f0(new ek3(strArr), new l.a.b() { // from class: de0
                        @Override // io.realm.l.a.b
                        public final void m() {
                            l lVar = lVarB;
                            Runnable runnable = rfVar;
                            lVar.close();
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                    }, new xf0(lVarB, sy1Var, 4));
                }
            }
        }
    }
}
