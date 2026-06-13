package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h72 implements Runnable {
    public final String a;

    public h72(String str, Object... objArr) {
        this.a = ps3.n(str, objArr);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
