package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class vb3<T> extends AtomicReference<sl0> implements wb3<T>, sl0, Runnable {
    public final wb3<? super T> a;
    public final v13 b;
    public T c;
    public Throwable d;

    public vb3(wb3<? super T> wb3Var, v13 v13Var) {
        this.a = wb3Var;
        this.b = v13Var;
    }

    @Override // defpackage.wb3
    public final void a(sl0 sl0Var) {
        if (vl0.h(this, sl0Var)) {
            this.a.a(this);
        }
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this);
    }

    @Override // defpackage.wb3
    public final void onError(Throwable th) {
        this.d = th;
        vl0.c(this, this.b.scheduleDirect(this));
    }

    @Override // defpackage.wb3
    public final void onSuccess(T t) {
        this.c = t;
        vl0.c(this, this.b.scheduleDirect(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.d;
        if (th != null) {
            this.a.onError(th);
        } else {
            this.a.onSuccess(this.c);
        }
    }
}
