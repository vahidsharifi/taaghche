package defpackage;

import defpackage.ku0;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class qf3<T> extends AtomicInteger implements m11<T>, yg3 {
    public final sg3<? super T> a;
    public final de b = new de();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference<yg3> d = new AtomicReference<>();
    public final AtomicBoolean e = new AtomicBoolean();
    public volatile boolean f;

    public qf3(sg3<? super T> sg3Var) {
        this.a = sg3Var;
    }

    @Override // defpackage.m11, defpackage.sg3
    public final void a(yg3 yg3Var) {
        boolean z = false;
        if (!this.e.compareAndSet(false, true)) {
            yg3Var.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.a.a(this);
        AtomicReference<yg3> atomicReference = this.d;
        AtomicLong atomicLong = this.c;
        if (yg3Var == null) {
            throw new NullPointerException("s is null");
        }
        if (atomicReference.compareAndSet(null, yg3Var)) {
            z = true;
        } else {
            yg3Var.cancel();
            if (atomicReference.get() != eh3.a) {
                j03.b(new ProtocolViolationException("Subscription already set!"));
            }
        }
        if (z) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                yg3Var.c(andSet);
            }
        }
    }

    @Override // defpackage.sg3
    public final void b(T t) {
        sg3<? super T> sg3Var = this.a;
        de deVar = this.b;
        if (get() == 0 && compareAndSet(0, 1)) {
            sg3Var.b(t);
            if (decrementAndGet() != 0) {
                Throwable thA = deVar.a();
                if (thA != null) {
                    sg3Var.onError(thA);
                } else {
                    sg3Var.onComplete();
                }
            }
        }
    }

    @Override // defpackage.yg3
    public final void c(long j) {
        if (j <= 0) {
            cancel();
            onError(new IllegalArgumentException(v1.c("§3.9 violated: positive request amount required but it was ", j)));
            return;
        }
        AtomicReference<yg3> atomicReference = this.d;
        AtomicLong atomicLong = this.c;
        yg3 yg3Var = atomicReference.get();
        if (yg3Var != null) {
            yg3Var.c(j);
            return;
        }
        if (eh3.a(j)) {
            y53.a(atomicLong, j);
            yg3 yg3Var2 = atomicReference.get();
            if (yg3Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    yg3Var2.c(andSet);
                }
            }
        }
    }

    @Override // defpackage.yg3
    public final void cancel() {
        yg3 andSet;
        if (this.f) {
            return;
        }
        AtomicReference<yg3> atomicReference = this.d;
        yg3 yg3Var = atomicReference.get();
        eh3 eh3Var = eh3.a;
        if (yg3Var == eh3Var || (andSet = atomicReference.getAndSet(eh3Var)) == eh3Var || andSet == null) {
            return;
        }
        andSet.cancel();
    }

    @Override // defpackage.sg3
    public final void onComplete() {
        this.f = true;
        sg3<? super T> sg3Var = this.a;
        de deVar = this.b;
        if (getAndIncrement() == 0) {
            Throwable thA = deVar.a();
            if (thA != null) {
                sg3Var.onError(thA);
            } else {
                sg3Var.onComplete();
            }
        }
    }

    @Override // defpackage.sg3
    public final void onError(Throwable th) {
        boolean z = true;
        this.f = true;
        sg3<? super T> sg3Var = this.a;
        de deVar = this.b;
        deVar.getClass();
        ku0.a aVar = ku0.a;
        while (true) {
            Throwable th2 = deVar.get();
            if (th2 == ku0.a) {
                z = false;
                break;
            } else {
                if (deVar.compareAndSet(th2, th2 == null ? th : new CompositeException(th2, th))) {
                    break;
                }
            }
        }
        if (!z) {
            j03.b(th);
        } else if (getAndIncrement() == 0) {
            sg3Var.onError(deVar.a());
        }
    }
}
