package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class d03 implements l12<Object> {
    public final /* synthetic */ tu<Object> a;

    public d03(tu<Object> tuVar) {
        this.a = tuVar;
    }

    @Override // defpackage.l12
    public final void a(sl0 sl0Var) {
        c03.b(this.a, sl0Var);
    }

    @Override // defpackage.l12
    public final void onComplete() {
        this.a.resumeWith(null);
    }

    @Override // defpackage.l12
    public final void onError(Throwable th) {
        this.a.resumeWith(jk2.k(th));
    }

    @Override // defpackage.l12
    public final void onSuccess(Object obj) {
        this.a.resumeWith(obj);
    }
}
