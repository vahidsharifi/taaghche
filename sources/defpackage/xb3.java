package defpackage;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes2.dex */
public final class xb3<T> extends ob3<T> {
    public final ac3<? extends T> a;
    public final i41<? super Throwable, ? extends T> b;

    public final class a implements wb3<T> {
        public final wb3<? super T> a;

        public a(wb3<? super T> wb3Var) {
            this.a = wb3Var;
        }

        @Override // defpackage.wb3
        public final void a(sl0 sl0Var) {
            this.a.a(sl0Var);
        }

        @Override // defpackage.wb3
        public final void onError(Throwable th) {
            T tApply;
            xb3 xb3Var = xb3.this;
            i41<? super Throwable, ? extends T> i41Var = xb3Var.b;
            if (i41Var != null) {
                try {
                    tApply = i41Var.apply(th);
                } catch (Throwable th2) {
                    ic.m(th2);
                    this.a.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                xb3Var.getClass();
                tApply = null;
            }
            if (tApply != null) {
                this.a.onSuccess(tApply);
                return;
            }
            NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
            nullPointerException.initCause(th);
            this.a.onError(nullPointerException);
        }

        @Override // defpackage.wb3
        public final void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public xb3(ac3 ac3Var) {
        z6 z6Var = z6.d;
        this.a = ac3Var;
        this.b = z6Var;
    }

    @Override // defpackage.ob3
    public final void b(wb3<? super T> wb3Var) {
        this.a.a(new a(wb3Var));
    }
}
