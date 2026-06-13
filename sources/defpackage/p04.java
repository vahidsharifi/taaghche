package defpackage;

import com.google.android.gms.common.api.internal.zabq;

/* JADX INFO: loaded from: classes.dex */
public final class p04 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zabq b;

    public p04(zabq zabqVar, int i) {
        this.b = zabqVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.g(this.a);
    }
}
