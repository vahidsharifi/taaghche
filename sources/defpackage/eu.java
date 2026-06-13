package defpackage;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: loaded from: classes2.dex */
public final class eu<T> extends xa2<ox2<T>> {
    public final cu<T> a;

    public static final class a implements sl0 {
        public final cu<?> a;

        public a(cu<?> cuVar) {
            this.a = cuVar;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.a.cancel();
        }
    }

    public eu(cu<T> cuVar) {
        this.a = cuVar;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super ox2<T>> lb2Var) {
        boolean z;
        cu<T> cuVarClone = this.a.clone();
        lb2Var.a(new a(cuVarClone));
        try {
            ox2<T> ox2VarExecute = cuVarClone.execute();
            if (!cuVarClone.g()) {
                lb2Var.b(ox2VarExecute);
            }
            if (cuVarClone.g()) {
                return;
            }
            try {
                lb2Var.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                ic.m(th);
                if (z) {
                    j03.b(th);
                    return;
                }
                if (cuVarClone.g()) {
                    return;
                }
                try {
                    lb2Var.onError(th);
                } catch (Throwable th2) {
                    ic.m(th2);
                    j03.b(new CompositeException(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
