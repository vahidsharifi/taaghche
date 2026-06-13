package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class jb2<T> extends f0<T, T> {
    public final v13 b;

    public static final class a<T> extends AtomicReference<sl0> implements lb2<T>, sl0 {
        public final lb2<? super T> a;
        public final AtomicReference<sl0> b = new AtomicReference<>();

        public a(lb2<? super T> lb2Var) {
            this.a = lb2Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            vl0.h(this.b, sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            this.a.b(t);
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this.b);
            vl0.a(this);
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            this.a.onError(th);
        }
    }

    public final class b implements Runnable {
        public final a<T> a;

        public b(a<T> aVar) {
            this.a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((xa2) jb2.this.a).f(this.a);
        }
    }

    public jb2(ib2<T> ib2Var, v13 v13Var) {
        super(ib2Var);
        this.b = v13Var;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        a aVar = new a(lb2Var);
        lb2Var.a(aVar);
        vl0.h(aVar, this.b.scheduleDirect(new b(aVar)));
    }
}
