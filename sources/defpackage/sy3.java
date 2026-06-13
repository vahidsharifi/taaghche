package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sy3 implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Throwable unused) {
        }
    }
}
