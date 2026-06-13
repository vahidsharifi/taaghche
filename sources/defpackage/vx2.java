package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vx2 extends zi {
    public vx2(x90<Object> x90Var) {
        super(x90Var);
        if (x90Var != null) {
            if (!(x90Var.getContext() == yp0.a)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return yp0.a;
    }
}
