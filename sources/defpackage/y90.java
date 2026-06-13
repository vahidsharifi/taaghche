package defpackage;

import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(24)
public final class y90<T> extends AtomicBoolean implements Consumer<T> {
    public final x90<T> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y90(x90<? super T> x90Var) {
        super(false);
        kb.f(x90Var, "continuation");
        this.a = x90Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(T t) {
        if (compareAndSet(false, true)) {
            this.a.resumeWith(t);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        StringBuilder sbA = p12.a("ContinuationConsumer(resultAccepted = ");
        sbA.append(get());
        sbA.append(')');
        return sbA.toString();
    }
}
