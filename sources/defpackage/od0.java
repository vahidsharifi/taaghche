package defpackage;

import com.google.android.material.datepicker.a;

/* JADX INFO: loaded from: classes2.dex */
public final class od0 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ a b;

    public od0(a aVar, long j) {
        this.b = aVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.b;
        aVar.a.setError(String.format(aVar.d, qd0.a(this.a)));
        this.b.a();
    }
}
