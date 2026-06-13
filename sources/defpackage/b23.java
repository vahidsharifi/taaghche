package defpackage;

import defpackage.v13;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b23 extends v13 implements sl0 {
    public static final g d = new g();
    public final v13 a;
    public final l11<a11<m60>> b;
    public xp0 c;

    public static final class a implements i41<f, m60> {
        public final v13.c a;

        /* JADX INFO: renamed from: b23$a$a, reason: collision with other inner class name */
        public final class C0053a extends m60 {
            public final f a;

            public C0053a(f fVar) {
                this.a = fVar;
            }

            @Override // defpackage.m60
            public final void a(r60 r60Var) {
                g gVar;
                vl0.h((xp0) r60Var, this.a);
                f fVar = this.a;
                v13.c cVar = a.this.a;
                sl0 sl0Var = fVar.get();
                g gVar2 = b23.d;
                if (sl0Var != zp0.INSTANCE && sl0Var == (gVar = b23.d)) {
                    sl0 sl0VarA = fVar.a(cVar, r60Var);
                    if (fVar.compareAndSet(gVar, sl0VarA)) {
                        return;
                    }
                    sl0VarA.dispose();
                }
            }
        }

        public a(v13.c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.i41
        public final m60 apply(f fVar) {
            return new C0053a(fVar);
        }
    }

    public static class b extends f {
        public final Runnable a;
        public final long b;
        public final TimeUnit c;

        public b(Runnable runnable, long j, TimeUnit timeUnit) {
            this.a = runnable;
            this.b = j;
            this.c = timeUnit;
        }

        @Override // b23.f
        public final sl0 a(v13.c cVar, r60 r60Var) {
            return cVar.b(new d(this.a, r60Var), this.b, this.c);
        }
    }

    public static class c extends f {
        public final Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // b23.f
        public final sl0 a(v13.c cVar, r60 r60Var) {
            return cVar.a(new d(this.a, r60Var));
        }
    }

    public static class d implements Runnable {
        public final r60 a;
        public final Runnable b;

        public d(Runnable runnable, r60 r60Var) {
            this.b = runnable;
            this.a = r60Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.b.run();
            } finally {
                this.a.onComplete();
            }
        }
    }

    public static final class e extends v13.c {
        public final AtomicBoolean a = new AtomicBoolean();
        public final l11<f> b;
        public final v13.c c;

        public e(l11<f> l11Var, v13.c cVar) {
            this.b = l11Var;
            this.c = cVar;
        }

        @Override // v13.c
        public final sl0 a(Runnable runnable) {
            c cVar = new c(runnable);
            this.b.b(cVar);
            return cVar;
        }

        @Override // v13.c
        public final sl0 b(Runnable runnable, long j, TimeUnit timeUnit) {
            b bVar = new b(runnable, j, timeUnit);
            this.b.b(bVar);
            return bVar;
        }

        @Override // defpackage.sl0
        public final void dispose() {
            if (this.a.compareAndSet(false, true)) {
                this.b.onComplete();
                this.c.dispose();
            }
        }
    }

    public static abstract class f extends AtomicReference<sl0> implements sl0 {
        public f() {
            super(b23.d);
        }

        public abstract sl0 a(v13.c cVar, r60 r60Var);

        @Override // defpackage.sl0
        public final void dispose() {
            sl0 sl0Var;
            zp0 zp0Var = zp0.INSTANCE;
            g gVar = b23.d;
            do {
                sl0Var = get();
                g gVar2 = b23.d;
                if (sl0Var == zp0Var) {
                    return;
                }
            } while (!compareAndSet(sl0Var, zp0Var));
            if (sl0Var != b23.d) {
                sl0Var.dispose();
            }
        }
    }

    public static final class g implements sl0 {
        @Override // defpackage.sl0
        public final void dispose() {
        }
    }

    public b23(i41<a11<a11<m60>>, m60> i41Var, v13 v13Var) {
        this.a = v13Var;
        l11<a11<m60>> iq3Var = new iq3<>(a11.a);
        iq3Var = iq3Var instanceof l83 ? iq3Var : new l83(iq3Var);
        this.b = iq3Var;
        try {
            m60 m60VarApply = i41Var.apply(iq3Var);
            m60VarApply.getClass();
            xp0 xp0Var = new xp0();
            try {
                try {
                    m60VarApply.a(xp0Var);
                    this.c = xp0Var;
                } catch (NullPointerException e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                ic.m(th);
                j03.b(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        } catch (Throwable th2) {
            throw ku0.a(th2);
        }
    }

    @Override // defpackage.v13
    public final v13.c createWorker() {
        v13.c cVarCreateWorker = this.a.createWorker();
        l11 iq3Var = new iq3(a11.a);
        if (!(iq3Var instanceof l83)) {
            iq3Var = new l83(iq3Var);
        }
        f11 f11Var = new f11(iq3Var, new a(cVarCreateWorker));
        e eVar = new e(iq3Var, cVarCreateWorker);
        this.b.b(f11Var);
        return eVar;
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this.c);
    }
}
