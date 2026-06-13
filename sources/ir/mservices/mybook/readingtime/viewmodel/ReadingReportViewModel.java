package ir.mservices.mybook.readingtime.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import defpackage.ab2;
import defpackage.c23;
import defpackage.da;
import defpackage.eq2;
import defpackage.f7;
import defpackage.fr2;
import defpackage.g60;
import defpackage.gp1;
import defpackage.gu2;
import defpackage.he0;
import defpackage.j50;
import defpackage.kb;
import defpackage.kx0;
import defpackage.kx3;
import defpackage.om;
import defpackage.ox2;
import defpackage.r80;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.s51;
import defpackage.sk;
import defpackage.uu2;
import defpackage.v1;
import defpackage.v5;
import defpackage.v9;
import defpackage.w8;
import defpackage.wp2;
import defpackage.wv2;
import defpackage.xa2;
import ir.mservices.mybook.readingtime.service.ReminderAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ReadingReportViewModel extends sk {
    public final v9 c;
    public final he0 d;
    public final w8 e;
    public final kx3 f;
    public final g60 g;
    public final rt0 h;
    public final Application i;
    public gp1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadingReportViewModel(v9 v9Var, he0 he0Var, w8 w8Var, kx3 kx3Var, rm0 rm0Var, om omVar, g60 g60Var, rt0 rt0Var, Application application) {
        super(application);
        kb.f(he0Var, "dbRepository");
        kb.f(kx3Var, "workerManager");
        kb.f(rm0Var, "downloadHandler");
        kb.f(omVar, "bookCoverRepository");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(rt0Var, "eventFlowBus");
        this.c = v9Var;
        this.d = he0Var;
        this.e = w8Var;
        this.f = kx3Var;
        this.g = g60Var;
        this.h = rt0Var;
        this.i = application;
    }

    public final uu2 a() {
        return this.d.B();
    }

    public final void b(Context context, uu2 uu2Var, boolean z) {
        if (uu2Var.hasRepeating()) {
            uu2 uu2VarA = a();
            if (uu2VarA != null) {
                if (z) {
                    int i = this.g.d().id;
                    StringBuilder sb = new StringBuilder();
                    sb.append('{');
                    sb.append(uu2VarA.getHour());
                    sb.append(':');
                    sb.append(uu2VarA.getMinute());
                    kx0.c(i, sb.toString(), da.l(this.i, new ArrayList(uu2VarA.getRepeatingDays())));
                    Iterator<Integer> it = uu2VarA.getRepeatingDays().iterator();
                    while (it.hasNext()) {
                        context.startService(ReminderAlarmService.f.c(context, "ActionSetRepeatingAlarm", it.next(), Integer.valueOf(uu2VarA.getHour()), Integer.valueOf(uu2VarA.getMinute())));
                    }
                } else {
                    for (Integer num : uu2VarA.getRepeatingDays()) {
                        ReminderAlarmService.a aVar = ReminderAlarmService.f;
                        kb.e(num, "day");
                        context.startService(aVar.b(context, num.intValue()));
                    }
                }
            }
        } else {
            c(context, z);
        }
        int hour = (uu2Var.getHour() * 60) + uu2Var.getMinute();
        if (!wv2.m()) {
            kx3 kx3Var = this.f;
            fr2<Integer> repeatingDays = uu2Var.getRepeatingDays();
            kb.e(repeatingDays, "reminder.repeatingDays");
            kx3Var.d(hour, j50.E(repeatingDays), z);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num2 : uu2Var.getRepeatingDays()) {
            kb.e(num2, "day");
            arrayList.add(new gu2(hour, num2.intValue()));
        }
        xa2<ox2<s51>> xa2VarA = this.e.i().a(new wp2(arrayList, z));
        eq2 eq2Var = new r80() { // from class: eq2
            @Override // defpackage.r80
            public final void accept(Object obj) {
                Throwable th = (Throwable) obj;
                pa.d(th);
                pa.i(th);
            }
        };
        xa2VarA.getClass();
        xa2 xa2VarD = new ab2(xa2VarA, eq2Var).h(c23.c).d(v5.a());
        gp1 gp1Var = new gp1(v1.a, f7.g);
        xa2VarD.f(gp1Var);
        this.j = gp1Var;
    }

    public final void c(Context context, boolean z) {
        Intent intentB;
        if (z) {
            uu2 uu2VarA = a();
            int i = this.g.d().id;
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            sb.append(uu2VarA != null ? Integer.valueOf(uu2VarA.getHour()) : null);
            sb.append(':');
            sb.append(uu2VarA != null ? Integer.valueOf(uu2VarA.getMinute()) : null);
            kx0.c(i, sb.toString(), "");
            intentB = ReminderAlarmService.f.c(context, "ActionSetAlarm", 8, uu2VarA != null ? Integer.valueOf(uu2VarA.getHour()) : null, uu2VarA != null ? Integer.valueOf(uu2VarA.getMinute()) : null);
        } else {
            intentB = ReminderAlarmService.f.b(context, 8);
        }
        ReminderAlarmService.a aVar = ReminderAlarmService.f;
        context.startService(intentB);
    }
}
