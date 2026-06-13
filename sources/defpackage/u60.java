package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public class u60 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(u60.class, "_handled");
    private volatile /* synthetic */ int _handled;
    public final Throwable a;

    public u60(Throwable th) {
        this.a = th;
        this._handled = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.a + ']';
    }

    public u60(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }
}
