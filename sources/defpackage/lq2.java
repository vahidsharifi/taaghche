package defpackage;

import android.content.Context;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class lq2 extends fp1 implements y31<rv1, jq3> {
    public final /* synthetic */ mq2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq2(mq2 mq2Var) {
        super(1);
        this.a = mq2Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(rv1 rv1Var) {
        kb.f(rv1Var, "it");
        jp2 jp2Var = this.a.j;
        if (jp2Var != null) {
            ReadingDeskViewModel readingDeskViewModel = jp2Var.b;
            ArrayList<jp> arrayList = jp2Var.h;
            if (arrayList == null) {
                kb.m("deskBooksList");
                throw null;
            }
            readingDeskViewModel.getClass();
            Iterator<jp> it = arrayList.iterator();
            while (it.hasNext()) {
                readingDeskViewModel.d.Q(it.next().getId(), false);
            }
            nk0 nk0Var = jp2Var.j;
            if (nk0Var != null) {
                while (nk0Var.getItemCount() > 0) {
                    int iIndexOf = nk0Var.b.indexOf(nk0Var.getItem(0));
                    if (iIndexOf > -1) {
                        nk0Var.b.remove(iIndexOf);
                        nk0Var.notifyItemRemoved(iIndexOf);
                    }
                }
            }
        }
        yp2 yp2Var = this.a.k;
        if (yp2Var != null) {
            ReadingReportViewModel readingReportViewModel = yp2Var.b;
            Context context = yp2Var.a.getContext();
            kb.e(context, "parentLayout.context");
            readingReportViewModel.c(context, false);
            Context context2 = yp2Var.a.getContext();
            kb.e(context2, "parentLayout.context");
            he0 he0Var = yp2Var.b.d;
            kb.f(he0Var, "dbRepository");
            uu2 uu2VarB = he0Var.B();
            uu2VarB.setHour(20);
            uu2VarB.setMinute(0);
            uu2VarB.setTitle(uu2.INITIATE_TITLE);
            uu2VarB.setRepeatingDays(null);
            uu2VarB.setRepeating(false);
            he0Var.e0(uu2VarB);
            context2.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyFirstReminderSet", false).apply();
            context2.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderActive", false).apply();
        }
        return jq3.a;
    }
}
