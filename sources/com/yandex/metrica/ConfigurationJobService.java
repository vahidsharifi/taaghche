package com.yandex.metrica;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.app.job.JobWorkItem;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0761un;
import com.yandex.metrica.impl.ob.D6;
import com.yandex.metrica.impl.ob.J6;
import com.yandex.metrica.impl.ob.N6;
import com.yandex.metrica.impl.ob.P0;
import com.yandex.metrica.impl.ob.P6;
import com.yandex.metrica.impl.ob.Q6;
import com.yandex.metrica.impl.ob.R6;
import defpackage.gy3;
import defpackage.oy3;
import defpackage.r54;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(26)
public class ConfigurationJobService extends JobService {
    public J6 a;

    @NonNull
    public SparseArray<P6> b = new SparseArray<>();

    @NonNull
    public Map<String, P6> c = new HashMap();

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, com.yandex.metrica.impl.ob.P6>] */
    public static void a(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        configurationJobService.getClass();
        while (true) {
            try {
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return;
                }
                Intent intent = jobWorkItemDequeueWork.getIntent();
                if (intent != null) {
                    P6 p6 = (P6) configurationJobService.c.get(intent.getAction());
                    if (p6 != null) {
                        configurationJobService.a.a(p6, intent.getExtras(), new oy3(configurationJobService, jobParameters, jobWorkItemDequeueWork));
                    } else {
                        jobParameters.completeWork(jobWorkItemDequeueWork);
                    }
                } else {
                    jobParameters.completeWork(jobWorkItemDequeueWork);
                }
            } catch (Throwable unused) {
                configurationJobService.jobFinished(jobParameters, true);
                return;
            }
        }
    }

    public boolean complexJob(int i) {
        return i == 1512302347;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        P0.a(getApplicationContext());
        Context applicationContext = getApplicationContext();
        String.format(Locale.US, "[ConfigurationJobService:%s]", applicationContext.getPackageName());
        this.a = new J6();
        N6 n6 = new N6(getApplicationContext(), this.a.a(), new D6(applicationContext));
        this.b.append(1512302345, new Q6(getApplicationContext(), n6));
        this.b.append(1512302346, new R6(getApplicationContext(), n6));
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@Nullable JobParameters jobParameters) {
        if (jobParameters == null) {
            return false;
        }
        try {
            try {
                if (complexJob(jobParameters.getJobId())) {
                    ((C0761un) this.a.a()).execute(new r54(this, jobParameters, 3));
                } else {
                    P6 p6 = this.b.get(jobParameters.getJobId());
                    if (p6 == null) {
                        return false;
                    }
                    this.a.a(p6, jobParameters.getTransientExtras(), new gy3(this, jobParameters));
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable unused2) {
            jobFinished(jobParameters, false);
            return false;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@Nullable JobParameters jobParameters) {
        return jobParameters != null && complexJob(jobParameters.getJobId());
    }
}
