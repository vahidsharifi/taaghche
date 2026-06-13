package ir.taaghche.worker.myworkers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.hilt.work.HiltWorker;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.Cdo;
import defpackage.cd3;
import defpackage.dg1;
import defpackage.g60;
import defpackage.gp1;
import defpackage.he0;
import defpackage.hu1;
import defpackage.li3;
import defpackage.n91;
import defpackage.o91;
import defpackage.oi3;
import defpackage.pa;
import defpackage.qw3;
import defpackage.uy1;
import defpackage.vl0;
import defpackage.vr2;
import defpackage.wr2;
import defpackage.wv2;
import defpackage.xi0;
import defpackage.xl2;
import defpackage.yf0;
import io.realm.l;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
@HiltWorker
public class KeepUpdateWorker extends Worker {
    public CountDownLatch a;
    public boolean b;
    public oi3 c;
    public g60 d;
    public gp1 e;
    public HashMap<b, Boolean> f;
    public xl2<b> g;

    public class a implements Callback<o91> {
        public final /* synthetic */ xl2 a;

        public a(xl2 xl2Var) {
            this.a = xl2Var;
        }

        @Override // retrofit.Callback
        public final void failure(RetrofitError retrofitError) {
            pa.c("HighlightPushWorker::_onFail");
            KeepUpdateWorker.this.a(false);
            this.a.b(b.highlight);
        }

        @Override // retrofit.Callback
        public final void success(o91 o91Var, Response response) {
            o91 o91Var2 = o91Var;
            dg1 dg1Var = KeepUpdateWorker.this.c.c;
            xl2 xl2Var = this.a;
            int i = 2;
            uy1 uy1Var = new uy1(this, xl2Var, i);
            qw3 qw3Var = new qw3(this, xl2Var, i);
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                lVarB.f0(new hu1(o91Var2), new xi0(lVarB, uy1Var), new yf0(lVarB, qw3Var, i));
            }
        }
    }

    public enum b {
        keepUpdate,
        highlight,
        reading
    }

    public KeepUpdateWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = new CountDownLatch(1);
        this.b = true;
        this.f = new HashMap<>();
        this.g = new xl2<>();
    }

    public final void a(boolean z) {
        CountDownLatch countDownLatch = this.a;
        if (countDownLatch == null || countDownLatch.getCount() <= 0) {
            return;
        }
        if (!z) {
            this.b = false;
        }
        this.a.countDown();
    }

    public final void b(xl2<b> xl2Var) {
        Boolean bool;
        boolean z;
        Cdo[] cdoArr;
        b bVar = b.highlight;
        he0 he0Var = (he0) this.c.c;
        synchronized (he0Var) {
            l lVarB = he0Var.a.b();
            try {
                vr2 vr2VarM0 = lVarB.m0(Cdo.class);
                vr2VarM0.a();
                bool = Boolean.FALSE;
                vr2VarM0.g(Cdo.COL_IS_CHANGES_COMMITTED, bool);
                vr2VarM0.y();
                vr2VarM0.h("state", 1);
                vr2VarM0.f();
                z = ((Cdo) vr2VarM0.p()) != null;
                lVarB.close();
            } catch (Throwable th) {
                if (lVarB != null) {
                    try {
                        lVarB.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
        if (!z || !wv2.l()) {
            pa.c("HighlightPushWorker::Result.success");
            xl2Var.b(bVar);
            a(true);
            return;
        }
        he0 he0Var2 = (he0) this.c.c;
        synchronized (he0Var2) {
            try {
                l lVarB2 = he0Var2.a.b();
                try {
                    vr2 vr2VarM02 = lVarB2.m0(Cdo.class);
                    vr2VarM02.g(Cdo.COL_IS_CHANGES_COMMITTED, bool);
                    wr2 wr2VarN = vr2VarM02.n("id", cd3.DESCENDING);
                    List listA0 = lVarB2.a0(wr2VarN.subList(0, Math.min(wr2VarN.size(), 40)));
                    cdoArr = new Cdo[listA0.size()];
                    listA0.toArray(cdoArr);
                    lVarB2.close();
                } catch (Throwable th2) {
                    if (lVarB2 != null) {
                        try {
                            lVarB2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th2;
                }
            } catch (Exception e) {
                pa.d(e);
                pa.i(e);
                cdoArr = null;
            }
        }
        n91 n91Var = new n91("", this.d.d().id, cdoArr);
        if (!n91Var.containsData()) {
            pa.c("HighlightPushWorker::Result.success");
            xl2Var.b(bVar);
        }
        this.c.b.j(n91Var, new a(xl2Var));
    }

    public final void c() throws Throwable {
        long j;
        pa.c("TaaghcheBaseApplication:initKeepUpdatePeriodicWork");
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(KeepUpdateWorker.class).setInputData(new Data.Builder().putBoolean("IS_INSTANTLY", false).putBoolean("DO_KEEP_UPDATE", true).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        g60 g60Var = this.d;
        synchronized (g60Var) {
            j = g60Var.a.getLong(li3.PREFS_keepUpdateIntervalMinutes_PARAMS, 0L);
            if (j == 0) {
                j = 300;
            }
        }
        OneTimeWorkRequest.Builder builderAddTag = constraints.setInitialDelay(j, TimeUnit.MINUTES).addTag("TG_KeepUpdate_PeriodicWorker");
        Data.Builder builder = new Data.Builder();
        builder.putString("xxx", "PeriodicWorkRequest");
        builderAddTag.setInputData(builder.build());
        WorkManager.getInstance(getApplicationContext()).enqueueUniqueWork("TG_KeepUpdate_PeriodicWorker", ExistingWorkPolicy.REPLACE, builderAddTag.build());
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x06df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0640 A[Catch: Exception -> 0x06b1, TRY_LEAVE, TryCatch #8 {Exception -> 0x06b1, blocks: (B:65:0x0628, B:67:0x0640), top: B:143:0x0628 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x06b4  */
    @Override // androidx.work.Worker
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.work.ListenableWorker.Result doWork() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2011
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.worker.myworkers.KeepUpdateWorker.doWork():androidx.work.ListenableWorker$Result");
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        gp1 gp1Var = this.e;
        if (gp1Var != null) {
            vl0.a(gp1Var);
        }
    }
}
