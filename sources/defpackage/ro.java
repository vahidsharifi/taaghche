package defpackage;

import android.view.View;
import defpackage.hl1;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.invitation.history.InvitationHistoryViewModel;
import ir.mservices.presentation.BookCoverImageView;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ro implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ro(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                to toVar = (to) this.b;
                ut1 ut1Var = (ut1) this.c;
                boolean z = to.l0;
                toVar.getClass();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < ut1Var.b.size(); i++) {
                    md3 md3Var = ut1Var.b.get(i);
                    arrayList.add(new d.C0154d(md3Var.title, md3Var.id == toVar.h0, new ko0(toVar, md3Var, 1)));
                }
                toVar.h.P(arrayList);
                return;
            case 1:
                xq1 xq1Var = (xq1) this.b;
                BookCoverImageView bookCoverImageView = (BookCoverImageView) this.c;
                int i2 = xq1.K;
                xq1Var.getClass();
                ic.l("details");
                MainActivity mainActivity = xq1Var.J;
                if (mainActivity != null) {
                    mainActivity.I0(xq1Var.B, bookCoverImageView);
                }
                xq1Var.dismiss();
                return;
            case 2:
                nk1 nk1Var = (nk1) this.b;
                hl1 hl1Var = (hl1) this.c;
                int i3 = nk1.J;
                kb.f(nk1Var, "this$0");
                kb.f(hl1Var, "$type");
                nk1Var.h.W();
                InvitationHistoryViewModel invitationHistoryViewModelE3 = nk1Var.e3();
                jl1 jl1Var = ((hl1.a) hl1Var).a;
                invitationHistoryViewModelE3.getClass();
                kb.f(jl1Var, "prize");
                try {
                    invitationHistoryViewModelE3.h.c().a(new s1(jl1Var.getId())).c(c23.c).a(new vb3(new t80(new rk1(new vk1(invitationHistoryViewModelE3, jl1Var), 0), new sk1(new uk1(invitationHistoryViewModelE3), 0)), v5.a()));
                    return;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    ic.m(th);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            default:
                jr1 jr1Var = (jr1) this.b;
                jr1Var.f.I0((jp) this.c, jr1Var.c);
                return;
        }
    }
}
