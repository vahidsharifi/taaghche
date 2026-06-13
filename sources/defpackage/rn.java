package defpackage;

import defpackage.sn;

/* JADX INFO: loaded from: classes2.dex */
public final class rn implements Runnable {
    public final /* synthetic */ sn.a a;

    public rn(sn.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sn.this.notifyDataSetChanged();
    }
}
