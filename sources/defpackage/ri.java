package defpackage;

import defpackage.p62;
import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ri implements p62.d, l.a.InterfaceC0144a {
    public final /* synthetic */ Object a;

    public /* synthetic */ ri(Object obj) {
        this.a = obj;
    }

    @Override // p62.d
    public final void b(Object obj) {
        si siVar = (si) this.a;
        uc2 uc2Var = (uc2) obj;
        kb.f(siVar, "this$0");
        kb.f(uc2Var, "response");
        siVar.d(uc2Var);
    }

    @Override // io.realm.l.a.InterfaceC0144a
    public final void onError(Throwable th) {
        l lVar = (l) this.a;
        int i = he0.f;
        lVar.close();
    }
}
