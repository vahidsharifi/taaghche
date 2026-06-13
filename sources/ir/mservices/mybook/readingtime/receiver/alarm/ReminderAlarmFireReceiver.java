package ir.mservices.mybook.readingtime.receiver.alarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.bp2;
import defpackage.eu2;
import defpackage.g60;
import defpackage.he0;
import defpackage.kb;
import defpackage.kx0;
import defpackage.rt0;
import defpackage.s4;
import defpackage.uu2;
import defpackage.ze;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;

/* JADX INFO: loaded from: classes2.dex */
public final class ReminderAlarmFireReceiver extends Hilt_ReminderAlarmFireReceiver {
    public he0 c;
    public g60 d;
    public s4 e;
    public rt0 f;

    public final he0 a() {
        he0 he0Var = this.c;
        if (he0Var != null) {
            return he0Var;
        }
        kb.m("dbRepository");
        throw null;
    }

    @Override // ir.mservices.mybook.readingtime.receiver.alarm.Hilt_ReminderAlarmFireReceiver, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        super.onReceive(context, intent);
        kb.f(context, "context");
        s4 s4Var = this.e;
        if (s4Var == null) {
            kb.m("notificationExhibitor");
            throw null;
        }
        uu2 uu2VarB = a().B();
        kb.e(uu2VarB, "dbRepository.reminder");
        s4Var.a(uu2VarB);
        Integer numValueOf = (intent == null || (extras = intent.getExtras()) == null) ? null : Integer.valueOf(extras.getInt("ExtraReceiverReminderId"));
        boolean z = numValueOf == null || numValueOf.intValue() != 8;
        int hour = a().B().getHour();
        int minute = a().B().getMinute();
        g60 g60Var = this.d;
        if (g60Var == null) {
            kb.m("commonServiceProxy");
            throw null;
        }
        int i = g60Var.d().id;
        StringBuilder sb = new StringBuilder();
        sb.append(hour);
        sb.append(':');
        sb.append(minute);
        String string = sb.toString();
        bp2 bp2Var = kx0.f;
        if (bp2Var != null) {
            bp2Var.c("dsk_alarm_notif_fired", ze.c("keyAlarmFiredUserId", i, "keyAlarmFiredTime", string));
        }
        if (!z) {
            context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderActive", false).apply();
        } else if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            ReminderAlarmService.a aVar = ReminderAlarmService.f;
            aVar.a(context, aVar.c(context, "ActionSetRepeatingAlarm", Integer.valueOf(iIntValue), Integer.valueOf(hour), Integer.valueOf(minute)));
        }
        if (numValueOf != null) {
            int iIntValue2 = numValueOf.intValue();
            rt0 rt0Var = this.f;
            if (rt0Var != null) {
                rt0Var.e(new eu2(iIntValue2, z));
            } else {
                kb.m("eventFlowBus");
                throw null;
            }
        }
    }
}
