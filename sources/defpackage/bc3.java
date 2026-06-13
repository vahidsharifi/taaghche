package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class bc3<T> extends ob3<T> {
    public final ac3<? extends T> a;
    public final v13 b;

    public static final class a<T> extends AtomicReference<sl0> implements wb3<T>, sl0, Runnable {
        public final wb3<? super T> a;
        public final h83 b = new h83();
        public final ac3<? extends T> c;

        public a(wb3<? super T> wb3Var, ac3<? extends T> ac3Var) {
            this.a = wb3Var;
            this.c = ac3Var;
        }

        @Override // defpackage.wb3
        public final void a(sl0 sl0Var) {
            vl0.h(this, sl0Var);
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this);
            vl0.a(this.b);
        }

        @Override // defpackage.wb3
        public final void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.wb3
        public final void onSuccess(T t) {
            this.a.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.c.a(this);
        }
    }

    public bc3(ac3<? extends T> ac3Var, v13 v13Var) {
        this.a = ac3Var;
        this.b = v13Var;
    }

    @Override // defpackage.ob3
    public final void b(wb3<? super T> wb3Var) {
        a aVar = new a(wb3Var, this.a);
        wb3Var.a(aVar);
        vl0.c(aVar.b, this.b.scheduleDirect(aVar));
    }
}
