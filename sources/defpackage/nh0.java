package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class nh0 extends pu0 implements Executor {
    public static final nh0 a = new nh0();
    public static final ta0 b;

    static {
        qq3 qq3Var = qq3.a;
        int i = mi3.a;
        if (64 >= i) {
            i = 64;
        }
        b = qq3Var.limitedParallelism(je0.I("kotlinx.coroutines.io.parallelism", i, 0, 0, 12));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // defpackage.ta0
    public final void dispatch(qa0 qa0Var, Runnable runnable) {
        b.dispatch(qa0Var, runnable);
    }

    @Override // defpackage.ta0
    public final void dispatchYield(qa0 qa0Var, Runnable runnable) {
        b.dispatchYield(qa0Var, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(yp0.a, runnable);
    }

    @Override // defpackage.ta0
    public final ta0 limitedParallelism(int i) {
        return qq3.a.limitedParallelism(i);
    }

    @Override // defpackage.ta0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
