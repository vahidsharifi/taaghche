package androidx.fragment.app;

import androidx.fragment.app.b;
import androidx.fragment.app.p;
import defpackage.l2;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Runnable {
    public final /* synthetic */ b.d a;
    public final /* synthetic */ p.d b;

    public j(b.d dVar, p.d dVar2) {
        this.a = dVar;
        this.b = dVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.b);
        }
    }
}
