package defpackage;

import defpackage.a51;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class gp1<T> extends AtomicReference<sl0> implements lb2<T>, sl0 {
    public final r80<? super T> a;
    public final r80<? super Throwable> b;
    public final i1 c;
    public final r80<? super sl0> d;

    public gp1(r80 r80Var, r80 r80Var2) {
        a51.a aVar = a51.b;
        r80<? super sl0> r80Var3 = a51.c;
        this.a = r80Var;
        this.b = r80Var2;
        this.c = aVar;
        this.d = r80Var3;
    }

    @Override // defpackage.lb2
    public final void a(sl0 sl0Var) {
        if (vl0.h(this, sl0Var)) {
            try {
                this.d.accept(this);
            } catch (Throwable th) {
                ic.m(th);
                sl0Var.dispose();
                onError(th);
            }
        }
    }

    @Override // defpackage.lb2
    public final void b(T t) {
        if (c()) {
            return;
        }
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            ic.m(th);
            get().dispose();
            onError(th);
        }
    }

    public final boolean c() {
        return get() == vl0.a;
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this);
    }

    @Override // defpackage.lb2
    public final void onComplete() {
        if (c()) {
            return;
        }
        lazySet(vl0.a);
        try {
            this.c.getClass();
        } catch (Throwable th) {
            ic.m(th);
            j03.b(th);
        }
    }

    @Override // defpackage.lb2
    public final void onError(Throwable th) {
        if (c()) {
            j03.b(th);
            return;
        }
        lazySet(vl0.a);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ic.m(th2);
            j03.b(new CompositeException(th, th2));
        }
    }
}
