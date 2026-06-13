package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.google.firebase.messaging.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class q4 implements jx3 {
    public final Context a;
    public final cu0 b;
    public AlarmManager c;
    public final x13 d;
    public final m40 e;

    public q4(Context context, cu0 cu0Var, m40 m40Var, x13 x13Var) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.a = context;
        this.b = cu0Var;
        this.c = alarmManager;
        this.e = m40Var;
        this.d = x13Var;
    }

    @Override // defpackage.jx3
    public final void a(mo3 mo3Var, int i) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", mo3Var.b());
        builder.appendQueryParameter(Constants.FirelogAnalytics.PARAM_PRIORITY, String.valueOf(wk2.a(mo3Var.d())));
        if (mo3Var.c() != null) {
            builder.appendQueryParameter(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE, Base64.encodeToString(mo3Var.c(), 0));
        }
        Intent intent = new Intent(this.a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (PendingIntent.getBroadcast(this.a, 0, intent, 536870912) != null) {
            ky0.e("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", mo3Var);
            return;
        }
        long jU = this.b.u(mo3Var);
        long jB = this.d.b(mo3Var.d(), jU, i);
        ky0.f("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", mo3Var, Long.valueOf(jB), Long.valueOf(jU), Integer.valueOf(i));
        this.c.set(3, this.e.a() + jB, PendingIntent.getBroadcast(this.a, 0, intent, 0));
    }
}
