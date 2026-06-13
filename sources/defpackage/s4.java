package defpackage;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderNotificationEventReceiver;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class s4 {
    public final Application a;
    public NotificationManager b;

    public s4(Application application) {
        this.a = application;
    }

    public final void a(uu2 uu2Var) {
        Object systemService = this.a.getSystemService("notification");
        kb.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.b = (NotificationManager) systemService;
        String str = String.format("%s %02d:%02d", Arrays.copyOf(new Object[]{"ساعت", Integer.valueOf(uu2Var.getHour()), Integer.valueOf(uu2Var.getMinute())}, 3));
        kb.e(str, "format(format, *args)");
        String strJ = zp3.j(str);
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        kb.e(defaultUri, "getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.a, "ir.taaghche.reminder.NotificationChannelID");
        builder.setPriority(2);
        builder.setColor(ContextCompat.getColor(this.a, R.color.cl_taaghche_light));
        builder.setDefaults(-1);
        int i = Build.VERSION.SDK_INT;
        builder.setSmallIcon(i > 19 ? R.drawable.ic_reminder_notif : R.drawable.ic_reminder_notif_black);
        builder.setContentTitle(strJ);
        builder.setTicker(uu2Var.getTitle());
        builder.setContentText(uu2Var.getTitle());
        builder.setSound(defaultUri);
        builder.setDeleteIntent(b(4, uu2Var));
        builder.setContentIntent(b(3, uu2Var));
        builder.setCategory(NotificationCompat.CATEGORY_ALARM);
        builder.setAutoCancel(true);
        builder.setOnlyAlertOnce(true);
        builder.addAction(0, this.a.getString(R.string.notification_action_edit_reminder), b(0, uu2Var));
        builder.addAction(0, this.a.getString(R.string.notification_action_postpone_reminder), b(1, uu2Var));
        if (i >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("ir.taaghche.reminder.NotificationChannelID", "یادآور مطالعه طاقچه", 4);
            notificationChannel.setShowBadge(false);
            notificationChannel.enableVibration(true);
            notificationChannel.setDescription("یادآور مطالعه در طاقچه");
            notificationChannel.enableLights(false);
            NotificationManager notificationManager = this.b;
            if (notificationManager == null) {
                kb.m("notificationManager");
                throw null;
            }
            notificationManager.createNotificationChannel(notificationChannel);
            builder.setChannelId("ir.taaghche.reminder.NotificationChannelID");
        }
        NotificationManager notificationManager2 = this.b;
        if (notificationManager2 != null) {
            notificationManager2.notify(10, builder.build());
        } else {
            kb.m("notificationManager");
            throw null;
        }
    }

    @SuppressLint({"UnspecifiedImmutableFlag"})
    public final PendingIntent b(int i, uu2 uu2Var) {
        if (i == 0) {
            Application application = this.a;
            int i2 = MainActivity.s0;
            Intent intent = new Intent(application, (Class<?>) MainActivity.class);
            intent.putExtra("FIRST_FRAGMENT", 1048);
            intent.setFlags(536870912);
            return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getActivity(this.a, i, intent, 201326592) : PendingIntent.getActivity(this.a, i, intent, 134217728);
        }
        if (i == 1) {
            Intent intent2 = new Intent(this.a, (Class<?>) ReminderAlarmService.class);
            intent2.setAction("ActionPostponeAlarm");
            return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getService(this.a, i, intent2, 201326592) : PendingIntent.getService(this.a, i, intent2, 134217728);
        }
        if (i == 3) {
            Intent intent3 = new Intent(this.a, (Class<?>) ReminderNotificationEventReceiver.class);
            intent3.setAction("OpenAppIntentAction");
            intent3.putExtra("ExtraOpenAppIntentHour", uu2Var.getHour());
            intent3.putExtra("ExtraOpenAppIntentMinute", uu2Var.getMinute());
            return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(this.a, i, intent3, 201326592) : PendingIntent.getBroadcast(this.a, i, intent3, 134217728);
        }
        if (i != 4) {
            return null;
        }
        Intent intent4 = new Intent(this.a, (Class<?>) ReminderNotificationEventReceiver.class);
        intent4.setAction("DismissNotifIntentAction");
        intent4.putExtra("ExtraOpenAppIntentHour", uu2Var.getHour());
        intent4.putExtra("ExtraOpenAppIntentMinute", uu2Var.getMinute());
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(this.a, i, intent4, 201326592) : PendingIntent.getBroadcast(this.a, i, intent4, 134217728);
    }
}
