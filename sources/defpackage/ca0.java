package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ca0 extends AtomicBoolean implements Runnable {
    public final x90<jq3> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ca0(x90<? super jq3> x90Var) {
        super(false);
        kb.f(x90Var, "continuation");
        this.a = x90Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (compareAndSet(false, true)) {
            this.a.resumeWith(jq3.a);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        StringBuilder sbA = p12.a("ContinuationRunnable(ran = ");
        sbA.append(get());
        sbA.append(')');
        return sbA.toString();
    }
}
