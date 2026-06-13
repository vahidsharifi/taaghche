package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Runnable {
    public final /* synthetic */ Runnable a;

    public j(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }
}
