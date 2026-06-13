package androidx.fragment.app;

import androidx.collection.ArrayMap;
import androidx.fragment.app.p;
import defpackage.g31;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {
    public final /* synthetic */ p.d a;
    public final /* synthetic */ p.d b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayMap d;

    public g(p.d dVar, p.d dVar2, boolean z, ArrayMap arrayMap) {
        this.a = dVar;
        this.b = dVar2;
        this.c = z;
        this.d = arrayMap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g31.a(this.a.c, this.b.c, this.c, this.d, false);
    }
}
