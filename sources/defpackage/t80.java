package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class t80<T> extends AtomicReference<sl0> implements wb3<T>, sl0 {
    public final r80<? super T> a;
    public final r80<? super Throwable> b;

    public t80(r80<? super T> r80Var, r80<? super Throwable> r80Var2) {
        this.a = r80Var;
        this.b = r80Var2;
    }

    @Override // defpackage.wb3
    public final void a(sl0 sl0Var) {
        vl0.h(this, sl0Var);
    }

    @Override // defpackage.sl0
    public final void dispose() {
        vl0.a(this);
    }

    @Override // defpackage.wb3
    public final void onError(Throwable th) {
        lazySet(vl0.a);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ic.m(th2);
            j03.b(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.wb3
    public final void onSuccess(T t) {
        lazySet(vl0.a);
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            ic.m(th);
            j03.b(th);
        }
    }
}
