package ir.taaghche.worker.myworkers;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.hilt.work.HiltWorker;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ForegroundInfo;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import defpackage.g60;
import defpackage.gr1;
import defpackage.ie0;
import defpackage.is1;
import defpackage.jp;
import defpackage.jq3;
import defpackage.kb;
import defpackage.om;
import defpackage.rt0;
import defpackage.ur1;
import defpackage.vz0;
import defpackage.x90;
import defpackage.z90;
import defpackage.zx2;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
@HiltWorker
public final class SyncLibraryWorkManager extends CoroutineWorker {
    public final Context a;
    public rt0 b;
    public is1 c;
    public g60 d;
    public om e;

    @ie0(c = "ir.taaghche.worker.myworkers.SyncLibraryWorkManager", f = "SyncLibraryWorkManager.kt", l = {47, 50}, m = "doWork")
    public static final class a extends z90 {
        public SyncLibraryWorkManager a;
        public /* synthetic */ Object b;
        public int d;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return SyncLibraryWorkManager.this.doWork(this);
        }
    }

    public static final class b<T> implements vz0 {
        public b() {
        }

        @Override // defpackage.vz0
        public final Object emit(Object obj, x90 x90Var) {
            zx2 zx2Var = (zx2) obj;
            if (!(zx2Var instanceof zx2.a) && !(zx2Var instanceof zx2.b) && (zx2Var instanceof zx2.c)) {
                ur1 ur1Var = (ur1) ((zx2.c) zx2Var).a;
                SyncLibraryWorkManager syncLibraryWorkManager = SyncLibraryWorkManager.this;
                String str = ur1Var.libraryVersionNumber;
                kb.e(str, "libDiff.libraryVersionNumber");
                syncLibraryWorkManager.a().r(str);
                SyncLibraryWorkManager syncLibraryWorkManager2 = SyncLibraryWorkManager.this;
                gr1[] gr1VarArr = ur1Var.items;
                kb.e(gr1VarArr, "libDiff.items");
                syncLibraryWorkManager2.getClass();
                for (gr1 gr1Var : gr1VarArr) {
                    jp jpVar = gr1Var.book;
                    jpVar.getId();
                    om omVar = syncLibraryWorkManager2.e;
                    if (omVar == null) {
                        kb.m("bookCoverRepository");
                        throw null;
                    }
                    omVar.a(jpVar, true);
                }
                if (ur1Var.hasMore) {
                    Context context = SyncLibraryWorkManager.this.a;
                    String str2 = ur1Var.libraryVersionNumber;
                    kb.e(str2, "libDiff.libraryVersionNumber");
                    kb.f(context, "context");
                    OneTimeWorkRequest.Builder expedited = new OneTimeWorkRequest.Builder(SyncLibraryWorkManager.class).setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
                    Constraints constraintsBuild = new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
                    kb.e(constraintsBuild, "Builder()\n              …\n                .build()");
                    OneTimeWorkRequest oneTimeWorkRequestBuild = expedited.setConstraints(constraintsBuild).build();
                    kb.e(oneTimeWorkRequestBuild, "Builder(SyncLibraryWorkM…\n                .build()");
                    WorkManager.getInstance(context).enqueueUniqueWork(str2, ExistingWorkPolicy.APPEND_OR_REPLACE, oneTimeWorkRequestBuild);
                }
            }
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncLibraryWorkManager(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        kb.f(context, "context");
        kb.f(workerParameters, "workerParams");
        this.a = context;
    }

    public final g60 a() {
        g60 g60Var = this.d;
        if (g60Var != null) {
            return g60Var;
        }
        kb.m("commonServiceProxy");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doWork(defpackage.x90<? super androidx.work.ListenableWorker.Result> r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof ir.taaghche.worker.myworkers.SyncLibraryWorkManager.a
            if (r0 == 0) goto L13
            r0 = r8
            ir.taaghche.worker.myworkers.SyncLibraryWorkManager$a r0 = (ir.taaghche.worker.myworkers.SyncLibraryWorkManager.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ir.taaghche.worker.myworkers.SyncLibraryWorkManager$a r0 = new ir.taaghche.worker.myworkers.SyncLibraryWorkManager$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.jk2.r(r8)
            goto L80
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            ir.taaghche.worker.myworkers.SyncLibraryWorkManager r2 = r0.a
            defpackage.jk2.r(r8)
            goto L6e
        L39:
            defpackage.jk2.r(r8)
            g60 r8 = r7.a()
            r8.d()
            is1 r8 = r7.c
            if (r8 == 0) goto L90
            g60 r2 = r7.a()
            g1 r2 = r2.d()
            java.lang.String r2 = r2.lastLibraryVersion
            java.lang.String r6 = "commonServiceProxy.account.lastLibraryVersion"
            defpackage.kb.e(r2, r6)
            rt0 r6 = r7.b
            if (r6 == 0) goto L8a
            r0.a = r7
            r0.d = r4
            vh0 r8 = (defpackage.vh0) r8
            uh0 r4 = new uh0
            r4.<init>(r2, r8, r6, r5)
            c13 r8 = new c13
            r8.<init>(r4)
            if (r8 != r1) goto L6d
            return r1
        L6d:
            r2 = r7
        L6e:
            tz0 r8 = (defpackage.tz0) r8
            ir.taaghche.worker.myworkers.SyncLibraryWorkManager$b r4 = new ir.taaghche.worker.myworkers.SyncLibraryWorkManager$b
            r4.<init>()
            r0.a = r5
            r0.d = r3
            java.lang.Object r8 = r8.collect(r4, r0)
            if (r8 != r1) goto L80
            return r1
        L80:
            androidx.work.ListenableWorker$Result r8 = androidx.work.ListenableWorker.Result.success()
            java.lang.String r0 = "success()"
            defpackage.kb.e(r8, r0)
            return r8
        L8a:
            java.lang.String r8 = "eventFlowBus"
            defpackage.kb.m(r8)
            throw r5
        L90:
            java.lang.String r8 = "libraryRepository"
            defpackage.kb.m(r8)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.worker.myworkers.SyncLibraryWorkManager.doWork(x90):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object getForegroundInfo(x90<? super ForegroundInfo> x90Var) {
        NotificationCompat.Builder builder;
        if (Build.VERSION.SDK_INT < 26) {
            builder = new NotificationCompat.Builder(this.a);
        } else {
            ((NotificationManager) this.a.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("1", "ChannelName", 3));
            builder = new NotificationCompat.Builder(this.a, "1");
        }
        builder.setSmallIcon(R.drawable.notif_icon).setContentTitle(this.a.getResources().getString(R.string.app_name)).setContentText(this.a.getResources().getString(R.string.library_notification)).setAutoCancel(true).setPriority(2).build();
        Notification notificationBuild = builder.build();
        kb.e(notificationBuild, "completedNotification.build()");
        return new ForegroundInfo(1, notificationBuild);
    }
}
