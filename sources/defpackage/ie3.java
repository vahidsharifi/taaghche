package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ie3<T> implements x90<T>, za0 {
    public final x90<T> a;
    public final qa0 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ie3(x90<? super T> x90Var, qa0 qa0Var) {
        this.a = x90Var;
        this.b = qa0Var;
    }

    @Override // defpackage.za0
    public final za0 getCallerFrame() {
        x90<T> x90Var = this.a;
        if (x90Var instanceof za0) {
            return (za0) x90Var;
        }
        return null;
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return this.b;
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
