package ir.taaghche.worker.myworkers.readingtime;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.hilt.work.HiltWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import defpackage.c23;
import defpackage.gu2;
import defpackage.kb;
import defpackage.u6;
import defpackage.v5;
import defpackage.w8;
import defpackage.wp2;
import ir.taaghche.worker.base.TaaghcheBaseWorker;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@HiltWorker
public final class AddOfflineReminderWorker extends TaaghcheBaseWorker {
    public w8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddOfflineReminderWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kb.f(context, "context");
        kb.f(workerParameters, "workerParams");
    }

    @Override // ir.taaghche.worker.base.TaaghcheBaseWorker, androidx.work.Worker
    @SuppressLint({"CheckResult"})
    public final ListenableWorker.Result doWork() {
        ArrayList arrayList = new ArrayList();
        int i = getInputData().getInt("KeyReadingReminderTime", 1200);
        int[] intArray = getInputData().getIntArray("KeyReadingReminderDays");
        kb.d(intArray, "null cannot be cast to non-null type kotlin.IntArray");
        boolean z = getInputData().getBoolean("KeyReadingReminderEnable", false);
        for (int i2 : intArray) {
            arrayList.add(new gu2(i, i2));
        }
        if (!arrayList.isEmpty()) {
            wp2 wp2Var = new wp2(arrayList, z);
            w8 w8Var = this.c;
            if (w8Var == null) {
                kb.m("apiProvider");
                throw null;
            }
            w8Var.i().a(wp2Var).h(c23.c).d(v5.a()).e(u6.h);
        }
        ListenableWorker.Result resultDoWork = super.doWork();
        kb.e(resultDoWork, "super.doWork()");
        return resultDoWork;
    }
}
