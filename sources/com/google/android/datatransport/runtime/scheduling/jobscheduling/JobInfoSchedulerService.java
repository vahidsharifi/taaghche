package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.Constants;
import defpackage.eh;
import defpackage.lr3;
import defpackage.mo3;
import defpackage.qr3;
import defpackage.ro3;
import defpackage.wk2;
import defpackage.ym1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 21)
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE);
        int i = jobParameters.getExtras().getInt(Constants.FirelogAnalytics.PARAM_PRIORITY);
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        ro3.b(getApplicationContext());
        mo3.a aVarA = mo3.a();
        aVarA.b(string);
        aVarA.c(wk2.b(i));
        int i3 = 0;
        if (string2 != null) {
            ((eh.a) aVarA).b = Base64.decode(string2, 0);
        }
        qr3 qr3Var = ro3.a().d;
        qr3Var.e.execute(new lr3(qr3Var, aVarA.a(), i2, new ym1(this, jobParameters, i3)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
