package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ob implements Runnable {
    public final /* synthetic */ int a;

    public ob(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mb.a(this.a);
    }
}
