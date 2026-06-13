package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dy2<T> extends zm1 {
    public final uu<T> e;

    /* JADX WARN: Multi-variable type inference failed */
    public dy2(uu<? super T> uuVar) {
        this.e = uuVar;
    }

    @Override // defpackage.y31
    public final /* bridge */ /* synthetic */ jq3 invoke(Throwable th) {
        r(th);
        return jq3.a;
    }

    @Override // defpackage.w60
    public final void r(Throwable th) {
        Object objC = s().C();
        if (objC instanceof u60) {
            this.e.resumeWith(jk2.k(((u60) objC).a));
        } else {
            this.e.resumeWith(a90.g(objC));
        }
    }
}
