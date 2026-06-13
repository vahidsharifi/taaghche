package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tb3<T> extends ob3<T> {
    public final T a;

    public tb3(T t) {
        this.a = t;
    }

    @Override // defpackage.ob3
    public final void b(wb3<? super T> wb3Var) {
        wb3Var.a(zp0.INSTANCE);
        wb3Var.onSuccess(this.a);
    }
}
