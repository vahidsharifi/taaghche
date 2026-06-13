package defpackage;

import defpackage.v13;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class za2<T> extends f0<T, T> {
    public final long b;
    public final TimeUnit c;
    public final v13 d;

    public static final class a<T> extends AtomicReference<sl0> implements Runnable, sl0 {
        public final T a;
        public final long b;
        public final b<T> c;
        public final AtomicBoolean d = new AtomicBoolean();

        public a(T t, long j, b<T> bVar) {
            this.a = t;
            this.b = j;
            this.c = bVar;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.d.compareAndSet(false, true)) {
                b<T> bVar = this.c;
                long j = this.b;
                T t = this.a;
                if (j == bVar.g) {
                    bVar.a.b(t);
                    vl0.a(this);
                }
            }
        }
    }

    public static final class b<T> implements lb2<T>, sl0 {
        public final lb2<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final v13.c d;
        public sl0 e;
        public a f;
        public volatile long g;
        public boolean h;

        public b(lb2<? super T> lb2Var, long j, TimeUnit timeUnit, v13.c cVar) {
            this.a = lb2Var;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            if (vl0.i(this.e, sl0Var)) {
                this.e = sl0Var;
                this.a.a(this);
            }
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            if (this.h) {
                return;
            }
            long j = this.g + 1;
            this.g = j;
            a aVar = this.f;
            if (aVar != null) {
                vl0.a(aVar);
            }
            a aVar2 = new a(t, j, this);
            this.f = aVar2;
            vl0.c(aVar2, this.d.b(aVar2, this.b, this.c));
        }

        @Override // defpackage.sl0
        public final void dispose() {
            this.e.dispose();
            this.d.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            a aVar = this.f;
            if (aVar != null) {
                vl0.a(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.a.onComplete();
            this.d.dispose();
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (this.h) {
                j03.b(th);
                return;
            }
            a aVar = this.f;
            if (aVar != null) {
                vl0.a(aVar);
            }
            this.h = true;
            this.a.onError(th);
            this.d.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za2(ib2 ib2Var, v13 v13Var) {
        super(ib2Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.b = 500L;
        this.c = timeUnit;
        this.d = v13Var;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        ((xa2) this.a).f(new b(new k83(lb2Var), this.b, this.c, this.d.createWorker()));
    }
}
