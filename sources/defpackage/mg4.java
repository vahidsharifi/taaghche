package defpackage;

import com.google.android.gms.measurement.internal.zzfs;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mg4 extends ie4 {
    public boolean b;

    public mg4(zzfs zzfsVar) {
        super(zzfsVar);
        this.a.E++;
    }

    public void a() {
    }

    public abstract boolean b();

    public final void zza() {
        if (!this.b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzb() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (b()) {
            return;
        }
        this.a.a();
        this.b = true;
    }

    public final void zzc() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        a();
        this.a.a();
        this.b = true;
    }
}
