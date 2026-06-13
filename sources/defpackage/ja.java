package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ja implements Runnable {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ la c;

    public ja(la laVar, Runnable runnable, Runnable runnable2) {
        this.c = laVar;
        this.a = runnable;
        this.b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.d()) {
            this.a.run();
            return;
        }
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
