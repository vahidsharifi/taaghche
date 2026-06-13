package defpackage;

import defpackage.zx2;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sp2 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sp2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ReadingDeskViewModel readingDeskViewModel = (ReadingDeskViewModel) this.b;
                kb.f(readingDeskViewModel, "this$0");
                readingDeskViewModel.k.d(new wj0(false, 0));
                ((Throwable) obj).printStackTrace();
                break;
            case 1:
                g63 g63Var = (g63) this.b;
                Boolean bool = (Boolean) obj;
                int i = g63.y;
                kb.f(g63Var, "this$0");
                kb.e(bool, "hasInternet");
                if (!bool.booleanValue()) {
                    g63Var.C2();
                } else {
                    SelectGenreViewModel selectGenreViewModelY2 = g63Var.y2();
                    selectGenreViewModelY2.b.setValue(new ht0<>(new zx2.a(true)));
                    selectGenreViewModelY2.a.b.x(new r63(selectGenreViewModelY2));
                }
                break;
            default:
                LoginViewModel loginViewModel = (LoginViewModel) this.b;
                kb.f(loginViewModel, "this$0");
                loginViewModel.q.setValue(new ht0<>(new zx2.a(false)));
                qa3.b(loginViewModel, null, 1, null);
                break;
        }
    }
}
