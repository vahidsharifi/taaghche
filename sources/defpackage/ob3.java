package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ob3<T> implements ac3<T> {
    @Override // defpackage.ac3
    public final void a(wb3<? super T> wb3Var) {
        if (wb3Var == null) {
            throw new NullPointerException("observer is null");
        }
        try {
            b(wb3Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ic.m(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(wb3<? super T> wb3Var);

    public final ob3<T> c(v13 v13Var) {
        if (v13Var != null) {
            return new bc3(this, v13Var);
        }
        throw new NullPointerException("scheduler is null");
    }
}
