package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yh implements Runnable {
    public final p03 a = new p03();
    public final lt0 b;
    public volatile boolean c;

    public yh(lt0 lt0Var) {
        this.b = lt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yf2 yf2VarC;
        while (true) {
            try {
                yf2VarC = this.a.c();
            } catch (InterruptedException unused) {
                Thread.currentThread().getName();
                return;
            } finally {
                this.c = false;
            }
            if (yf2VarC == null) {
                synchronized (this) {
                    yf2VarC = this.a.b();
                    if (yf2VarC == null) {
                        return;
                    }
                    Thread.currentThread().getName();
                    return;
                }
            }
            this.b.c(yf2VarC);
        }
    }
}
