package defpackage;

import android.app.Application;
import android.content.Context;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import ir.taaghche.worker.myworkers.HighlightPullWorker;
import ir.taaghche.worker.myworkers.KeepUpdateWorker;
import ir.taaghche.worker.myworkers.RefreshBookLinksWorker;
import ir.taaghche.worker.myworkers.readingtime.AddOfflineReminderWorker;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class cj0 implements kx3 {
    public final Application a;

    public cj0(Application application) {
        this.a = application;
    }

    @Override // defpackage.kx3
    public final void a(Context context) throws Throwable {
        pa.c("TaaghcheBaseApplication:initKeepUpdatePeriodicWork");
        Data dataBuild = new Data.Builder().putBoolean("IS_INSTANTLY", true).putBoolean("DO_KEEP_UPDATE", true).build();
        OneTimeWorkRequest.Builder builderAddTag = new OneTimeWorkRequest.Builder(KeepUpdateWorker.class).setInputData(dataBuild).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).setRequiresBatteryNotLow(false).build()).addTag("TG_KeepUpdate_PeriodicWorker");
        Data.Builder builder = new Data.Builder();
        builder.putString("xxx", "PeriodicWorkRequest");
        builderAddTag.setInputData(builder.build());
        WorkManager.getInstance(context).enqueueUniqueWork("TG_KeepUpdate_PeriodicWorker", ExistingWorkPolicy.REPLACE, builderAddTag.build());
    }

    @Override // defpackage.kx3
    public final void b(int i) {
        pa.c("CommonServiceProxy::refreshBookLinks");
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(RefreshBookLinksWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        Data.Builder builder = new Data.Builder();
        builder.putInt("bookId", i);
        constraints.setInputData(builder.build());
        WorkManager.getInstance(this.a).enqueueUniqueWork("TG_RefreshBookLinks", ExistingWorkPolicy.APPEND_OR_REPLACE, constraints.build());
    }

    @Override // defpackage.kx3
    public final void c(int i) throws Throwable {
        pa.c("CommonServiceProxy::keepUpdate");
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(KeepUpdateWorker.class).setInputData(new Data.Builder().putBoolean("IS_INSTANTLY", true).putBoolean("DO_KEEP_UPDATE", true).build()).setInitialDelay(new Random(i).nextInt() + 15, TimeUnit.MINUTES).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        Data.Builder builder = new Data.Builder();
        builder.putString("xxx", "OneTimeWorkRequest");
        constraints.setInputData(builder.build());
        WorkManager.getInstance(this.a).enqueueUniqueWork("TG_KeepUpdate_OneTimeWorker", ExistingWorkPolicy.REPLACE, constraints.build());
    }

    @Override // defpackage.kx3
    public final void d(int i, int[] iArr, boolean z) {
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(AddOfflineReminderWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        Data.Builder builder = new Data.Builder();
        builder.putInt("KeyReadingReminderTime", i);
        builder.putIntArray("KeyReadingReminderDays", iArr);
        builder.putBoolean("KeyReadingReminderEnable", z);
        constraints.setInputData(builder.build());
        WorkManager.getInstance(this.a).enqueueUniqueWork("TG_AddReadingDeskBook", ExistingWorkPolicy.APPEND, constraints.build());
    }

    @Override // defpackage.kx3
    public final void e(boolean z) throws Throwable {
        pa.c("CommonServiceProxy::keepUpdate");
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(KeepUpdateWorker.class).setInputData(new Data.Builder().putBoolean("IS_INSTANTLY", true).putBoolean("DO_KEEP_UPDATE", z).build()).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        Data.Builder builder = new Data.Builder();
        builder.putString("xxx", "OneTimeWorkRequest");
        constraints.setInputData(builder.build());
        WorkManager.getInstance(this.a).enqueueUniqueWork("TG_KeepUpdate_OneTimeWorker", ExistingWorkPolicy.REPLACE, constraints.build());
    }

    @Override // defpackage.kx3
    public final void f() throws Throwable {
        e(false);
    }

    @Override // defpackage.kx3
    public final void g(int i) {
        pa.c("CommonServiceProxy::pullBookHighlights");
        OneTimeWorkRequest.Builder constraints = new OneTimeWorkRequest.Builder(HighlightPullWorker.class).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build());
        Data.Builder builder = new Data.Builder();
        builder.putInt("bookId", i);
        constraints.setInputData(builder.build());
        WorkManager.getInstance(this.a).enqueueUniqueWork("TG_PullHighlight", ExistingWorkPolicy.APPEND_OR_REPLACE, constraints.build());
    }
}
