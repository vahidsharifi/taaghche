package com.webengage.sdk.android;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class a0 {
    public Context a;

    public a0(Context context) {
        this.a = null;
        this.a = context.getApplicationContext();
    }

    private void a(String str, List<Object> list) {
        PendingIntent pendingIntentA;
        if (list != null) {
            AlarmManager alarmManager = (AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            for (int i = 0; i < list.size(); i++) {
                Long l = (Long) list.get(i);
                if (l != null && (pendingIntentA = PendingIntentFactory.a(str, l.longValue(), this.a)) != null) {
                    alarmManager.cancel(pendingIntentA);
                }
            }
        }
    }

    private void b(String str, List<Object> list) {
        PendingIntent pendingIntentA;
        if (list != null) {
            AlarmManager alarmManager = (AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            for (int i = 0; i < list.size(); i++) {
                Long l = (Long) list.get(i);
                if (l != null && (pendingIntentA = PendingIntentFactory.a(str, l.longValue(), this.a)) != null) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        alarmManager.setAndAllowWhileIdle(0, l.longValue() + System.currentTimeMillis(), pendingIntentA);
                    } else {
                        alarmManager.set(0, l.longValue() + System.currentTimeMillis(), pendingIntentA);
                    }
                }
            }
        }
    }

    private int c() {
        return (this.a.getPackageName() + WebEngage.get().getWebEngageConfig().getWebEngageKey()).hashCode();
    }

    public void a() {
        ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntentFactory.e(this.a));
    }

    @SuppressLint({"MissingPermission"})
    public void a(long j) {
        Context context;
        int i;
        int iC = c();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21) {
            AlarmManager alarmManager = (AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null) {
                if (i2 >= 23) {
                    context = this.a;
                    i = 201326592;
                } else {
                    context = this.a;
                    i = 134217728;
                }
                alarmManager.set(1, System.currentTimeMillis() + j, PendingIntentFactory.a(context, iC, i));
                return;
            }
            return;
        }
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            JobInfo.Builder builder = new JobInfo.Builder(iC, new ComponentName(this.a, (Class<?>) WebEngageJobService.class));
            builder.setMinimumLatency(j);
            builder.setRequiredNetworkType(1);
            builder.setRequiresCharging(false);
            if (i2 >= 26) {
                builder.setRequiresBatteryNotLow(true);
            }
            if (i2 >= 28) {
                builder.setPrefetch(true);
            }
            if (com.webengage.sdk.android.utils.f.a("android.permission.RECEIVE_BOOT_COMPLETED", this.a)) {
                builder.setPersisted(true);
            } else {
                Logger.e("WebEngage", "For WebEngage push amplification to work even after boot-up, add RECEIVE_BOOT_COMPLETED permission in the AndroidManifest.");
            }
            jobScheduler.schedule(builder.build());
        }
    }

    public void a(List<Object> list) {
        a("we_wk_page_delay", list);
    }

    public void b() {
        ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntentFactory.f(this.a));
    }

    public void b(long j) {
        ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, j, PendingIntentFactory.a(this.a));
    }

    public void b(List<Object> list) {
        a("we_wk_session_delay", list);
    }

    public void c(long j) {
        AlarmManager alarmManager = (AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(1, j, PendingIntentFactory.d(this.a));
        } else {
            alarmManager.set(1, j, PendingIntentFactory.d(this.a));
        }
    }

    public void c(List<Object> list) {
        b("we_wk_page_delay", list);
    }

    public void d(long j) {
        AlarmManager alarmManager = (AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(0, j, PendingIntentFactory.e(this.a));
        } else {
            alarmManager.set(0, j, PendingIntentFactory.e(this.a));
        }
    }

    public void d(List<Object> list) {
        b("we_wk_session_delay", list);
    }

    public boolean d() {
        Context context;
        int i;
        int iC = c();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 21) {
            if (i2 >= 23) {
                context = this.a;
                i = 603979776;
            } else {
                context = this.a;
                i = 536870912;
            }
            return PendingIntentFactory.a(context, iC, i) != null;
        }
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (it.hasNext()) {
                if (it.next().getId() == iC) {
                    return true;
                }
            }
        }
        return false;
    }

    public void e(long j) {
        ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, j, PendingIntentFactory.f(this.a));
    }
}
