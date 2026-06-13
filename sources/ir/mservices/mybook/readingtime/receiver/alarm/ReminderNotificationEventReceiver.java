package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.g60;
import defpackage.kb;
import defpackage.kx0;
import ir.mservices.mybook.core.MainActivity;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ReminderNotificationEventReceiver extends Hilt_ReminderNotificationEventReceiver {
    public g60 c;

    @Override // ir.mservices.mybook.readingtime.receiver.alarm.Hilt_ReminderNotificationEventReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent != null) {
            Bundle extras = intent.getExtras();
            Integer numValueOf = extras != null ? Integer.valueOf(extras.getInt("ExtraOpenAppIntentHour", 20)) : null;
            Bundle extras2 = intent.getExtras();
            Integer numValueOf2 = extras2 != null ? Integer.valueOf(extras2.getInt("ExtraOpenAppIntentMinute", 0)) : null;
            Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i = calendar.get(11);
            int i2 = calendar.get(12);
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(':');
            sb.append(i2);
            String string = sb.toString();
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -1643733783) {
                    if (iHashCode == 232680952 && action.equals("DismissNotifIntentAction")) {
                        g60 g60Var = this.c;
                        if (g60Var == null) {
                            kb.m("commonServiceProxy");
                            throw null;
                        }
                        int i3 = g60Var.d().id;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(numValueOf);
                        sb2.append(':');
                        sb2.append(numValueOf2);
                        kx0.b(i3, false, sb2.toString(), string);
                        return;
                    }
                    return;
                }
                if (action.equals("OpenAppIntentAction")) {
                    g60 g60Var2 = this.c;
                    if (g60Var2 == null) {
                        kb.m("commonServiceProxy");
                        throw null;
                    }
                    int i4 = g60Var2.d().id;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(numValueOf);
                    sb3.append(':');
                    sb3.append(numValueOf2);
                    kx0.b(i4, true, sb3.toString(), string);
                    int i5 = MainActivity.s0;
                    Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                    intent2.setFlags(268435456);
                    if (context != null) {
                        context.startActivity(intent2);
                    }
                }
            }
        }
    }
}
