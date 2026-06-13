package ir.taaghche.worker.myworkers;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.hilt.work.HiltWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import defpackage.b72;
import defpackage.dg1;
import defpackage.he0;
import defpackage.jp;
import defpackage.oi3;
import defpackage.pa;
import defpackage.qk3;
import defpackage.qu1;
import defpackage.rm0;
import defpackage.tc2;
import defpackage.uc2;
import defpackage.vr2;
import defpackage.xx2;
import defpackage.zn;
import io.realm.l;
import ir.taaghche.worker.base.TaaghcheBaseWorker;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@HiltWorker
public class RefreshBookLinksWorker extends TaaghcheBaseWorker {
    public oi3 c;
    public xx2 d;

    public class a extends b72<uc2> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // defpackage.b72
        public final void a(String str) {
            if (rm0.h.indexOf(Integer.valueOf(this.a)) != -1) {
                ArrayList<Integer> arrayList = rm0.h;
                arrayList.remove(arrayList.indexOf(Integer.valueOf(this.a)));
            }
            pa.c("RefreshBookLinksWorker::failure");
            RefreshBookLinksWorker.this.a(false);
        }

        @Override // defpackage.b72
        public final void b(uc2 uc2Var) {
            ArrayList<zn> arrayList;
            uc2 uc2Var2 = uc2Var;
            if (uc2Var2 == null || (arrayList = uc2Var2.tracks) == null || arrayList.size() == 0) {
                if (rm0.h.indexOf(Integer.valueOf(this.a)) != -1) {
                    ArrayList<Integer> arrayList2 = rm0.h;
                    arrayList2.remove(arrayList2.indexOf(Integer.valueOf(this.a)));
                }
                pa.c("RefreshBookLinksWorker::success");
                RefreshBookLinksWorker.this.a(true);
                return;
            }
            pa.c("RefreshBookLinksWorker::success:swapAudioBookFiles");
            dg1 dg1Var = RefreshBookLinksWorker.this.c.c;
            int i = this.a;
            ArrayList<zn> arrayList3 = uc2Var2.tracks;
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                try {
                    try {
                        lVarB.beginTransaction();
                        vr2 vr2VarM0 = lVarB.m0(jp.class);
                        vr2VarM0.h("id", Integer.valueOf(i));
                        jp jpVar = (jp) vr2VarM0.p();
                        jpVar.swapAudioFilesOnLocal(arrayList3);
                        lVarB.g();
                        new Handler().post(new qu1(he0Var, (jp) lVarB.Z(jpVar), 5));
                        lVarB.close();
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        lVarB.a();
                    }
                } finally {
                    lVarB.close();
                }
            }
            RefreshBookLinksWorker.this.a(true);
        }
    }

    public RefreshBookLinksWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // ir.taaghche.worker.base.TaaghcheBaseWorker, androidx.work.Worker
    @NonNull
    public final ListenableWorker.Result doWork() {
        pa.c("RefreshBookLinksWorker::doWork");
        int i = getInputData().getInt("bookId", -1);
        if (i == -1) {
            pa.c("RefreshBookLinksWorker::Result.success");
            return ListenableWorker.Result.success();
        }
        this.c.b.j0(new tc2("", 1, i, null, false, this.d.e(), qk3.b().id()), true, new a(i));
        return super.doWork();
    }
}
