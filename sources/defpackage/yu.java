package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class yu extends u60 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(yu.class, "_resumed");
    private volatile /* synthetic */ int _resumed;

    public yu(x90<?> x90Var, Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + x90Var + " was cancelled normally");
        }
        super(th, z);
        this._resumed = 0;
    }
}
