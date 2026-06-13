package defpackage;

import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import defpackage.ku0;
import defpackage.v13;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class kb2<T> extends f0<T, T> {
    public final long b;
    public final TimeUnit c;
    public final v13 d;
    public final ib2<? extends T> e;

    public static final class a<T> implements lb2<T> {
        public final lb2<? super T> a;
        public final AtomicReference<sl0> b;

        public a(lb2<? super T> lb2Var, AtomicReference<sl0> atomicReference) {
            this.a = lb2Var;
            this.b = atomicReference;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            vl0.c(this.b, sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            this.a.b(t);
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

    public static final class b<T> extends AtomicReference<sl0> implements lb2<T>, sl0, d {
        public final lb2<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final v13.c d;
        public final h83 e = new h83();
        public final AtomicLong f = new AtomicLong();
        public final AtomicReference<sl0> g = new AtomicReference<>();
        public ib2<? extends T> h;

        public b(lb2<? super T> lb2Var, long j, TimeUnit timeUnit, v13.c cVar, ib2<? extends T> ib2Var) {
            this.a = lb2Var;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
            this.h = ib2Var;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            vl0.h(this.g, sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            long j = this.f.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.f.compareAndSet(j, j2)) {
                    this.e.get().dispose();
                    this.a.b(t);
                    d(j2);
                }
            }
        }

        @Override // kb2.d
        public final void c(long j) {
            if (this.f.compareAndSet(j, Long.MAX_VALUE)) {
                vl0.a(this.g);
                ib2<? extends T> ib2Var = this.h;
                this.h = null;
                ((xa2) ib2Var).f(new a(this.a, this));
                this.d.dispose();
            }
        }

        public final void d(long j) {
            vl0.c(this.e, this.d.b(new e(j, this), this.b, this.c));
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this.g);
            vl0.a(this);
            this.d.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (this.f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                vl0.a(this.e);
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (this.f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                j03.b(th);
                return;
            }
            vl0.a(this.e);
            this.a.onError(th);
            this.d.dispose();
        }
    }

    public static final class c<T> extends AtomicLong implements lb2<T>, sl0, d {
        public final lb2<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final v13.c d;
        public final h83 e = new h83();
        public final AtomicReference<sl0> f = new AtomicReference<>();

        public c(lb2<? super T> lb2Var, long j, TimeUnit timeUnit, v13.c cVar) {
            this.a = lb2Var;
            this.b = j;
            this.c = timeUnit;
            this.d = cVar;
        }

        @Override // defpackage.lb2
        public final void a(sl0 sl0Var) {
            vl0.h(this.f, sl0Var);
        }

        @Override // defpackage.lb2
        public final void b(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.e.get().dispose();
                    this.a.b(t);
                    d(j2);
                }
            }
        }

        @Override // kb2.d
        public final void c(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                vl0.a(this.f);
                lb2<? super T> lb2Var = this.a;
                long j2 = this.b;
                TimeUnit timeUnit = this.c;
                ku0.a aVar = ku0.a;
                lb2Var.onError(new TimeoutException("The source did not signal an event for " + j2 + " " + timeUnit.toString().toLowerCase() + " and has been terminated."));
                this.d.dispose();
            }
        }

        public final void d(long j) {
            vl0.c(this.e, this.d.b(new e(j, this), this.b, this.c));
        }

        @Override // defpackage.sl0
        public final void dispose() {
            vl0.a(this.f);
            this.d.dispose();
        }

        @Override // defpackage.lb2
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                vl0.a(this.e);
                this.a.onComplete();
                this.d.dispose();
            }
        }

        @Override // defpackage.lb2
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                j03.b(th);
                return;
            }
            vl0.a(this.e);
            this.a.onError(th);
            this.d.dispose();
        }
    }

    public interface d {
        void c(long j);
    }

    public static final class e implements Runnable {
        public final d a;
        public final long b;

        public e(long j, d dVar) {
            this.b = j;
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb2(xa2 xa2Var, v13 v13Var) {
        super(xa2Var);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.b = SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
        this.c = timeUnit;
        this.d = v13Var;
        this.e = null;
    }

    @Override // defpackage.xa2
    public final void g(lb2<? super T> lb2Var) {
        if (this.e == null) {
            c cVar = new c(lb2Var, this.b, this.c, this.d.createWorker());
            lb2Var.a(cVar);
            cVar.d(0L);
            ((xa2) this.a).f(cVar);
            return;
        }
        b bVar = new b(lb2Var, this.b, this.c, this.d.createWorker(), this.e);
        lb2Var.a(bVar);
        bVar.d(0L);
        ((xa2) this.a).f(bVar);
    }
}
