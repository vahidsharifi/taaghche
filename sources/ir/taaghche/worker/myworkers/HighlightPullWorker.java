package ir.taaghche.worker.myworkers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.hilt.work.HiltWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import defpackage.dg1;
import defpackage.g60;
import defpackage.he0;
import defpackage.jp;
import defpackage.kx3;
import defpackage.m91;
import defpackage.pa;
import defpackage.wv2;
import ir.taaghche.repository.model.api.IApiRepository;
import ir.taaghche.worker.base.TaaghcheBaseWorker;

/* JADX INFO: loaded from: classes3.dex */
@HiltWorker
public class HighlightPullWorker extends TaaghcheBaseWorker {
    public IApiRepository c;
    public dg1 d;
    public g60 e;
    public kx3 f;

    public HighlightPullWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // ir.taaghche.worker.base.TaaghcheBaseWorker, androidx.work.Worker
    @NonNull
    public final ListenableWorker.Result doWork() {
        pa.c("HighlightPullWorker::doWork");
        int i = getInputData().getInt("bookId", -1);
        if (i == -1) {
            pa.c("HighlightPullWorker::Result.success");
            return ListenableWorker.Result.success();
        }
        jp jpVarP = ((he0) this.d).p(i);
        if (jpVarP == null || jpVarP.isSample()) {
            pa.c("HighlightPullWorker::Result.success");
            return ListenableWorker.Result.success();
        }
        if (!wv2.l()) {
            pa.c("HighlightPullWorker::Result.success");
            return ListenableWorker.Result.success();
        }
        this.c.k0(i, jpVarP.getHighlightVersionNumber(), new m91(this, this.e.d().id, i));
        return super.doWork();
    }
}
