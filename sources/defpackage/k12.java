package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k12<T> implements m12<T> {
    @Override // defpackage.m12
    public final void a(l12<? super T> l12Var) {
        try {
            b(l12Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ic.m(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(l12<? super T> l12Var);
}
