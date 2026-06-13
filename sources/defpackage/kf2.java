package defpackage;

import defpackage.zx2;
import ir.taaghche.register.pass.PasswordViewModel;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class kf2 implements gh3 {
    public final /* synthetic */ PasswordViewModel a;
    public final /* synthetic */ c92 b;

    public kf2(PasswordViewModel passwordViewModel, c92 c92Var) {
        this.a = passwordViewModel;
        this.b = c92Var;
    }

    @Override // defpackage.gh3
    public final void a(fh3 fh3Var) {
        kb.f(fh3Var, "subscriptionInfo");
        try {
            this.a.h.o(fh3Var);
            List<em1> list = fh3Var.itemsOnDesk;
            if (list != null && list.size() > 0) {
                this.a.l.h(fh3Var.itemsOnDesk.get(0).bookId);
            }
            this.a.k.C(fh3Var.itemsOnDesk);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.dk2
    public final void b(String str) {
        kb.f(str, "msg");
    }

    @Override // defpackage.dk2
    public final void c(String str) {
        kb.f(str, "msg");
        this.a.p.setValue(new ht0<>(new zx2.c(this.b)));
        PasswordViewModel.e(this.a);
    }
}
