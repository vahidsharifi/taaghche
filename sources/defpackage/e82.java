package defpackage;

import defpackage.f82;

/* JADX INFO: loaded from: classes3.dex */
public final class e82 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ f82.a b;

    public e82(f82.a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f82.a aVar = this.b;
        int i = this.a;
        if (aVar.a != i) {
            return;
        }
        aVar.a();
        if (aVar.a != i) {
            return;
        }
        f82.a.postDelayed(new e82(aVar, i), aVar.b);
    }
}
