package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.messaging.Constants;
import defpackage.x13;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 21)
public final class xm1 implements jx3 {
    public final Context a;
    public final cu0 b;
    public final x13 c;

    public xm1(Context context, cu0 cu0Var, x13 x13Var) {
        this.a = context;
        this.b = cu0Var;
        this.c = x13Var;
    }

    @Override // defpackage.jx3
    public final void a(mo3 mo3Var, int i) {
        boolean z;
        boolean z2;
        char c;
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(mo3Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(wk2.a(mo3Var.d())).array());
        if (mo3Var.c() != null) {
            adler32.update(mo3Var.c());
        }
        int value = (int) adler32.getValue();
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i2 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == value) {
                z = i2 >= i;
            }
        }
        if (z) {
            ky0.e("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", mo3Var);
            return;
        }
        long jU = this.b.u(mo3Var);
        x13 x13Var = this.c;
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        uk2 uk2VarD = mo3Var.d();
        builder.setMinimumLatency(x13Var.b(uk2VarD, jU, i));
        Set<x13.b> setC = x13Var.c().get(uk2VarD).c();
        if (setC.contains(x13.b.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
            z2 = true;
        } else {
            z2 = true;
            builder.setRequiredNetworkType(1);
        }
        if (setC.contains(x13.b.DEVICE_CHARGING)) {
            builder.setRequiresCharging(z2);
        }
        if (setC.contains(x13.b.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(z2);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", mo3Var.b());
        persistableBundle.putInt(Constants.FirelogAnalytics.PARAM_PRIORITY, wk2.a(mo3Var.d()));
        if (mo3Var.c() != null) {
            c = 0;
            persistableBundle.putString(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE, Base64.encodeToString(mo3Var.c(), 0));
        } else {
            c = 0;
        }
        builder.setExtras(persistableBundle);
        Object[] objArr = new Object[5];
        objArr[c] = mo3Var;
        objArr[1] = Integer.valueOf(value);
        objArr[2] = Long.valueOf(this.c.b(mo3Var.d(), jU, i));
        objArr[3] = Long.valueOf(jU);
        objArr[4] = Integer.valueOf(i);
        ky0.f("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
        jobScheduler.schedule(builder.build());
    }
}
