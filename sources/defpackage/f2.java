package defpackage;

import defpackage.i2;

/* JADX INFO: loaded from: classes.dex */
public final class f2 implements Runnable {
    public final /* synthetic */ i2.a a;
    public final /* synthetic */ Object b;

    public f2(i2.a aVar, Object obj) {
        this.a = aVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a = this.b;
    }
}
