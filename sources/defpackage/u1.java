package defpackage;

import com.bumptech.glide.load.engine.a;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements Runnable {
    public final /* synthetic */ a a;

    public u1(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        aVar.getClass();
        while (true) {
            try {
                aVar.b((a.C0065a) aVar.c.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
