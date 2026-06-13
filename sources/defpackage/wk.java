package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wk<T, R> implements lb2<T>, an2<R> {
    public final lb2<? super R> a;
    public sl0 b;
    public an2<T> c;
    public boolean d;
    public int e;

    public wk(lb2<? super R> lb2Var) {
        this.a = lb2Var;
    }

    @Override // defpackage.lb2
    public final void a(sl0 sl0Var) {
        if (vl0.i(this.b, sl0Var)) {
            this.b = sl0Var;
            if (sl0Var instanceof an2) {
                this.c = (an2) sl0Var;
            }
            this.a.a(this);
        }
    }

    @Override // defpackage.mb3
    public final void clear() {
        this.c.clear();
    }

    @Override // defpackage.sl0
    public final void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.mb3
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.mb3
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.lb2
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // defpackage.lb2
    public final void onError(Throwable th) {
        if (this.d) {
            j03.b(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }
}
