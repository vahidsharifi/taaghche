package ir.mservices.mybook.readingtime.service;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.BaseGmsClient;
import defpackage.da;
import defpackage.he0;
import defpackage.kb;
import defpackage.s4;
import defpackage.uu2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderAlarmFireReceiver;
import ir.mservices.mybook.readingtime.receiver.alarm.ReminderBootCompleteReceiver;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class ReminderAlarmService extends Hilt_ReminderAlarmService {
    public static final a f = new a();
    public s4 d;
    public he0 e;

    public static final class a {
        public final void a(Context context, Intent intent) {
            kb.f(context, "origin");
            context.startService(intent);
        }

        public final Intent b(Context context, int i) {
            Intent intent = new Intent(context, (Class<?>) ReminderAlarmService.class);
            intent.setAction("ActionCancelAlarm");
            intent.putExtra("ExtraAlarmId", i);
            return intent;
        }

        public final Intent c(Context context, String str, Integer num, Integer num2, Integer num3) {
            kb.f(context, "origin");
            Intent intent = new Intent(context, (Class<?>) ReminderAlarmService.class);
            intent.setAction(str);
            intent.putExtra("ExtraAlarmId", num);
            intent.putExtra("ExtraTriggerHours", num2);
            intent.putExtra("ExtraTriggerMinutes", num3);
            return intent;
        }
    }

    public final class b extends Binder {
    }

    public final long a(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(7, i);
        calendar.set(11, i2);
        calendar.set(12, i3);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis() > System.currentTimeMillis() ? calendar.getTimeInMillis() : (System.currentTimeMillis() + 604800000) - Math.abs(System.currentTimeMillis() - calendar.getTimeInMillis());
    }

    public final void b() {
        s4 s4Var = this.d;
        if (s4Var == null) {
            kb.m("notificationExhibitor");
            throw null;
        }
        if (s4Var.b == null) {
            Object systemService = s4Var.a.getSystemService("notification");
            kb.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            s4Var.b = (NotificationManager) systemService;
        }
        NotificationManager notificationManager = s4Var.b;
        if (notificationManager != null) {
            notificationManager.cancel(10);
        } else {
            kb.m("notificationManager");
            throw null;
        }
    }

    public final void c(Context context, long j, PendingIntent pendingIntent) {
        Object systemService = context != null ? context.getSystemService(NotificationCompat.CATEGORY_ALARM) : null;
        kb.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
        } else {
            alarmManager.set(0, j, pendingIntent);
        }
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) ReminderBootCompleteReceiver.class), 1, 1);
    }

    public final void d(Context context, int i, int i2, int i3) {
        Intent intent = new Intent(context, (Class<?>) ReminderAlarmFireReceiver.class);
        intent.putExtra("ExtraReceiverReminderId", i);
        PendingIntent broadcast = Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(context, i, intent, 167772160) : PendingIntent.getBroadcast(context, i, intent, 134217728);
        Calendar calendar = Calendar.getInstance();
        int i4 = 1;
        if (!((i3 * 60) + ((i2 * 60) * 60) < calendar.get(13) + ((calendar.get(12) * 60) + ((calendar.get(11) * 60) * 60)))) {
            i4 = Calendar.getInstance().get(7);
        } else if (Calendar.getInstance().get(7) != 7) {
            i4 = 1 + Calendar.getInstance().get(7);
        }
        long jA = a(i4, i2, i3);
        kb.e(broadcast, BaseGmsClient.KEY_PENDING_INTENT);
        c(context, jA, broadcast);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return new b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        Resources resources;
        string = null;
        String string = null;
        if ((intent != null ? intent.getAction() : null) != null) {
            Context baseContext = getBaseContext();
            Bundle extras = intent.getExtras();
            Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("ExtraAlarmId")) : null;
            String action = intent.getAction();
            if (action != null) {
                switch (action.hashCode()) {
                    case -819665983:
                        if (action.equals("ActionCancelAlarm") && numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            Object systemService = baseContext != null ? baseContext.getSystemService(NotificationCompat.CATEGORY_ALARM) : null;
                            kb.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                            AlarmManager alarmManager = (AlarmManager) systemService;
                            Intent intent2 = new Intent(baseContext, (Class<?>) ReminderAlarmFireReceiver.class);
                            alarmManager.cancel(Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(baseContext, iIntValue, intent2, 201326592) : PendingIntent.getBroadcast(baseContext, iIntValue, intent2, 134217728));
                            baseContext.getPackageManager().setComponentEnabledSetting(new ComponentName(baseContext, (Class<?>) ReminderBootCompleteReceiver.class), 2, 1);
                        }
                        break;
                    case 411457701:
                        if (action.equals("ActionPostponeAlarm")) {
                            b();
                            he0 he0Var = this.e;
                            if (he0Var == null) {
                                kb.m("dbRepository");
                                throw null;
                            }
                            uu2 uu2VarB = he0Var.B();
                            int minute = (uu2VarB.getMinute() + 30) % 60;
                            int hour = uu2VarB.getHour();
                            if (uu2VarB.getMinute() + 30 > 59) {
                                hour = hour < 23 ? hour + 1 : 0;
                            }
                            d(baseContext, 8, hour, minute);
                            String strN = da.n(0, 0, 30);
                            if (baseContext != null && (resources = baseContext.getResources()) != null) {
                                string = resources.getString(R.string.reading_reminder_alarm_set_message, strN);
                            }
                            Toast.makeText(baseContext, string, 1).show();
                        }
                        break;
                    case 458412023:
                        if (action.equals("ActionRemoveAlarm")) {
                            b();
                        }
                        break;
                    case 471290757:
                        if (action.equals("ActionSetAlarm") && numValueOf != null) {
                            int iIntValue2 = numValueOf.intValue();
                            Bundle extras2 = intent.getExtras();
                            Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("ExtraTriggerHours")) : null;
                            Bundle extras3 = intent.getExtras();
                            Integer numValueOf3 = extras3 != null ? Integer.valueOf(extras3.getInt("ExtraTriggerMinutes")) : null;
                            if (numValueOf2 != null) {
                                int iIntValue3 = numValueOf2.intValue();
                                if (numValueOf3 != null) {
                                    d(baseContext, iIntValue2, iIntValue3, numValueOf3.intValue());
                                }
                            }
                        }
                        break;
                    case 1794257782:
                        if (action.equals("ActionSetRepeatingAlarm") && numValueOf != null) {
                            int iIntValue4 = numValueOf.intValue();
                            Bundle extras4 = intent.getExtras();
                            Integer numValueOf4 = extras4 != null ? Integer.valueOf(extras4.getInt("ExtraTriggerHours")) : null;
                            Bundle extras5 = intent.getExtras();
                            Integer numValueOf5 = extras5 != null ? Integer.valueOf(extras5.getInt("ExtraTriggerMinutes")) : null;
                            if (numValueOf4 != null) {
                                int iIntValue5 = numValueOf4.intValue();
                                if (numValueOf5 != null) {
                                    long jA = a(numValueOf.intValue(), iIntValue5, numValueOf5.intValue());
                                    Intent intent3 = new Intent(baseContext, (Class<?>) ReminderAlarmFireReceiver.class);
                                    intent3.putExtra("ExtraReceiverReminderId", iIntValue4);
                                    PendingIntent broadcast = Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(baseContext, iIntValue4, intent3, 167772160) : PendingIntent.getBroadcast(baseContext, iIntValue4, intent3, 134217728);
                                    kb.e(broadcast, BaseGmsClient.KEY_PENDING_INTENT);
                                    c(baseContext, jA, broadcast);
                                }
                            }
                        }
                        break;
                }
            }
            stopSelf();
        }
        return 1;
    }
}
