package defpackage;

import com.google.android.gms.measurement.internal.zzfs;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fj4 extends dj4 {
    public boolean b;

    public fj4(zzfs zzfsVar) {
        super(zzfsVar);
        this.a.E++;
    }

    public void a() {
    }

    public abstract boolean b();

    public final void c() {
        if (!d()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final boolean d() {
        return this.b;
    }

    public final void zzv() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (b()) {
            return;
        }
        this.a.a();
        this.b = true;
    }

    public final void zzw() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        a();
        this.a.a();
        this.b = true;
    }
}
