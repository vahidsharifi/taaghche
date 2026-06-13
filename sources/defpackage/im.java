package defpackage;

import com.jakewharton.retrofit2.adapter.rxjava2.HttpException;
import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes2.dex */
public final class im<T> extends xa2<T> {
    public final xa2<ox2<T>> a;

    public static class a<R> implements lb2<ox2<R>> {
        public final lb2<? super R> a;
        public boolean b;

        public a(lb2<? super R> lb2Var) {
            this.a = lb2Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            this.a.a(sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(Object obj) {
            ox2 ox2Var = (ox2) obj;
            if (ox2Var.b()) {
                this.a.b(ox2Var.b);
                return;
            }
            this.b = true;
            HttpException httpException = new HttpException(ox2Var);
            try {
                this.a.onError(httpException);
            } catch (Throwable th) {
                ic.m(th);
                j03.b(new CompositeException(httpException, th));
            }
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.b) {
                return;
            }
            this.a.onComplete();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (!this.b) {
                this.a.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            j03.b(assertionError);
        }
    }

    public im(xa2<ox2<T>> xa2Var) {
        this.a = xa2Var;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        this.a.f(new a(lb2Var));
    }
}
