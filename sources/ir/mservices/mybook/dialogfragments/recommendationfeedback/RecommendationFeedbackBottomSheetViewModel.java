package ir.mservices.mybook.dialogfragments.recommendationfeedback;

import android.app.Application;
import defpackage.ab2;
import defpackage.c23;
import defpackage.g60;
import defpackage.gp1;
import defpackage.hs2;
import defpackage.kb;
import defpackage.kx3;
import defpackage.nm;
import defpackage.os2;
import defpackage.ox2;
import defpackage.p62;
import defpackage.pq1;
import defpackage.ps2;
import defpackage.s51;
import defpackage.sk;
import defpackage.t51;
import defpackage.u6;
import defpackage.v5;
import defpackage.w8;
import defpackage.wv2;
import defpackage.xa2;

/* JADX INFO: loaded from: classes2.dex */
public final class RecommendationFeedbackBottomSheetViewModel extends sk {
    public final w8 c;
    public final g60 d;
    public final kx3 e;
    public gp1 f;
    public pq1 g;
    public p62<nm> h;

    public final class a extends t51<s51> {
        public final b e;

        public a(RecommendationFeedbackBottomSheetViewModel recommendationFeedbackBottomSheetViewModel, b bVar) {
            super(recommendationFeedbackBottomSheetViewModel.c, recommendationFeedbackBottomSheetViewModel.d, recommendationFeedbackBottomSheetViewModel.e, true);
            this.e = bVar;
        }

        @Override // defpackage.t51
        public final void a() {
        }

        @Override // defpackage.t51
        public final void b(s51 s51Var) {
            s51Var.getMessage();
            this.e.R();
        }

        @Override // defpackage.t51
        public final void c(s51 s51Var) {
            s51Var.getMessage();
            this.e.m();
        }
    }

    public interface b {
        void R();

        void m();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendationFeedbackBottomSheetViewModel(Application application, w8 w8Var, g60 g60Var, kx3 kx3Var) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workManager");
        this.c = w8Var;
        this.d = g60Var;
        this.e = kx3Var;
    }

    public final pq1 a() {
        pq1 pq1Var = this.g;
        if (pq1Var != null) {
            return pq1Var;
        }
        kb.m("audioController");
        throw null;
    }

    public final p62<nm> b() {
        p62<nm> p62Var = this.h;
        if (p62Var != null) {
            return p62Var;
        }
        kb.m("bookController");
        throw null;
    }

    public final void c(int i, boolean z, b bVar) {
        if (wv2.m()) {
            ps2 ps2Var = new ps2(i, z);
            os2 os2Var = this.c.x.get();
            kb.e(os2Var, "recommendationFeedbackService.get()");
            xa2<ox2<s51>> xa2VarA = os2Var.a(ps2Var);
            u6 u6Var = u6.g;
            xa2VarA.getClass();
            xa2 xa2VarH = new ab2(xa2VarA, u6Var).d(v5.a()).h(c23.c);
            gp1 gp1Var = new gp1(new a(this, bVar), hs2.b);
            xa2VarH.f(gp1Var);
            this.f = gp1Var;
        }
    }
}
