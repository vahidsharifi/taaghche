package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ya2<T> extends xa2<T> {
    public final fb2<T> a;

    public static final class a<T> extends AtomicReference<sl0> implements bb2<T>, sl0 {
        public final lb2<? super T> a;

        public a(lb2<? super T> lb2Var) {
            this.a = lb2Var;
        }

        public final boolean a() {
            return vl0.b(get());
        }

        @Override // defpackage.tp0
        public final void b(T t) {
            if (t != null) {
                if (a()) {
                    return;
                }
                this.a.b(t);
            } else {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                if (d(nullPointerException)) {
                    return;
                }
                j03.b(nullPointerException);
            }
        }

        public final void c() {
            if (a()) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                vl0.a(this);
            }
        }

        public final boolean d(Throwable th) {
            if (a()) {
                return false;
            }
            try {
                this.a.onError(th);
                vl0.a(this);
                return true;
            } catch (Throwable th2) {
                vl0.a(this);
                throw th2;
            }
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public ya2(fb2<T> fb2Var) {
        this.a = fb2Var;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        a aVar = new a(lb2Var);
        lb2Var.a(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            ic.m(th);
            if (aVar.d(th)) {
                return;
            }
            j03.b(th);
        }
    }
}
