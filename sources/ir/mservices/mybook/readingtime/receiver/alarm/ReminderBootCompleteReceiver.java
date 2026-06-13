package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import defpackage.da;
import defpackage.he0;
import defpackage.kb;
import defpackage.uu2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ReminderBootCompleteReceiver extends Hilt_ReminderBootCompleteReceiver {
    public he0 c;

    @Override // ir.mservices.mybook.readingtime.receiver.alarm.Hilt_ReminderBootCompleteReceiver, ir.taaghche.downloader.service.HiltBroadcastReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kb.f(context, "context");
        kb.f(intent, "intent");
        super.onReceive(context, intent);
        he0 he0Var = this.c;
        if (he0Var == null) {
            kb.m("dbRepository");
            throw null;
        }
        uu2 uu2VarB = he0Var.B();
        if (kb.a(intent.getAction(), "android.intent.action.BOOT_COMPLETED") && context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getBoolean("keyReminderActive", false)) {
            kb.e(uu2VarB, NotificationCompat.CATEGORY_REMINDER);
            if (uu2VarB.hasRepeating()) {
                for (Integer num : uu2VarB.getRepeatingDays()) {
                    ReminderAlarmService.a aVar = ReminderAlarmService.f;
                    aVar.a(context, aVar.c(context, "ActionSetRepeatingAlarm", Integer.valueOf(uu2VarB.getId()), Integer.valueOf(uu2VarB.getHour()), Integer.valueOf(uu2VarB.getMinute())));
                }
            } else {
                ReminderAlarmService.a aVar2 = ReminderAlarmService.f;
                aVar2.a(context, aVar2.c(context, "ActionSetAlarm", Integer.valueOf(uu2VarB.getId()), Integer.valueOf(uu2VarB.getHour()), Integer.valueOf(uu2VarB.getMinute())));
            }
            String string = uu2VarB.hasRepeating() ? context.getResources().getString(R.string.reading_reminder_repeating_alarm_set_message, da.p(context, new ArrayList(uu2VarB.getRepeatingDays())), da.q(uu2VarB.getHour(), uu2VarB.getMinute())) : da.m(context, uu2VarB);
            kb.e(string, "if (reminder.hasRepeatin…text, reminder)\n        }");
            Toast.makeText(context, string, 0).show();
        }
    }
}
