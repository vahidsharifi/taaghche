package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s13 extends r implements Runnable {
    public s13(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b = Thread.currentThread();
        try {
            this.a.run();
            this.b = null;
        } catch (Throwable th) {
            this.b = null;
            lazySet(r.c);
            j03.b(th);
        }
    }
}
