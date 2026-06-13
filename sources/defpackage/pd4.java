package defpackage;

import com.google.android.gms.internal.measurement.zzee;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pd4 implements Runnable {
    public final long a;
    public final long b;
    public final boolean c;
    public final /* synthetic */ zzee d;

    public pd4(zzee zzeeVar, boolean z) {
        this.d = zzeeVar;
        this.a = zzeeVar.a.currentTimeMillis();
        this.b = zzeeVar.a.elapsedRealtime();
        this.c = z;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.f) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            this.d.a(e, false, this.c);
            b();
        }
    }
}
