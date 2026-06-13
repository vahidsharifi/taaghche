package defpackage;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes2.dex */
public final class cy2<T> extends xa2<by2> {
    public final xa2<ox2<T>> a;

    public static class a<R> implements lb2<ox2<R>> {
        public final lb2<? super by2> a;

        public a(lb2<? super by2> lb2Var) {
            this.a = lb2Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            this.a.a(sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            lb2<? super by2> lb2Var = this.a;
            if (ox2Var == null) {
                throw new NullPointerException("response == null");
            }
            lb2Var.b(new by2());
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            try {
                lb2<? super by2> lb2Var = this.a;
                if (th == null) {
                    throw new NullPointerException("error == null");
                }
                lb2Var.b(new by2());
                this.a.onComplete();
            } catch (Throwable th2) {
                try {
                    this.a.onError(th2);
                } catch (Throwable th3) {
                    ic.m(th3);
                    j03.b(new CompositeException(th2, th3));
                }
            }
        }
    }

    public cy2(xa2<ox2<T>> xa2Var) {
        this.a = xa2Var;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super by2> lb2Var) {
        this.a.f(new a(lb2Var));
    }
}
