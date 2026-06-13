package ir.mservices.mybook.readingtime.viewmodel;

import android.app.Application;
import defpackage.g60;
import defpackage.gp1;
import defpackage.gt2;
import defpackage.he0;
import defpackage.kb;
import defpackage.kx3;
import defpackage.om;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.s51;
import defpackage.sk;
import defpackage.t51;
import defpackage.v9;
import defpackage.w8;

/* JADX INFO: loaded from: classes2.dex */
public final class ReadingTimeViewModel extends sk {
    public final v9 c;
    public final he0 d;
    public final w8 e;
    public final kx3 f;
    public final g60 g;
    public final rt0 h;
    public final Application i;
    public gp1 j;

    public final class a extends t51<s51> {
        public a() {
            super(ReadingTimeViewModel.this.e, ReadingTimeViewModel.this.g, ReadingTimeViewModel.this.f, true);
        }

        @Override // defpackage.t51
        public final void a() {
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            Application application = ReadingTimeViewModel.this.i;
            kb.f(application, "context");
            application.getSharedPreferences(" ir.mservices.mybook.readingtime.persistence.ReadingDeskWorkerStorage", 0).edit().putString("keyOfflineAddedBookIds", "").apply();
            ReadingTimeViewModel.this.h.d(new gt2(8));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadingTimeViewModel(v9 v9Var, he0 he0Var, w8 w8Var, kx3 kx3Var, rm0 rm0Var, om omVar, g60 g60Var, rt0 rt0Var, Application application) {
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
}
