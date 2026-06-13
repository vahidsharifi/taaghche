package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vk<T, R> implements v70<T>, cn2<R> {
    public final v70<? super R> a;
    public yg3 b;
    public cn2<T> c;
    public boolean d;

    public vk(v70<? super R> v70Var) {
        this.a = v70Var;
    }

    @Override // defpackage.m11, defpackage.sg3
    public final void a(yg3 yg3Var) {
        if (eh3.b(this.b, yg3Var)) {
            this.b = yg3Var;
            if (yg3Var instanceof cn2) {
                this.c = (cn2) yg3Var;
            }
            this.a.a(this);
        }
    }

    @Override // defpackage.yg3
    public final void c(long j) {
        this.b.c(j);
    }

    @Override // defpackage.yg3
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.mb3
    public final void clear() {
        this.c.clear();
    }

    @Override // defpackage.mb3
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.mb3
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.sg3
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // defpackage.sg3
    public final void onError(Throwable th) {
        if (this.d) {
            j03.b(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }
}
