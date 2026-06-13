package defpackage;

import com.google.android.gms.measurement.internal.zzkn;

/* JADX INFO: loaded from: classes2.dex */
public abstract class go4 extends fo4 {
    public boolean c;

    public go4(zzkn zzknVar) {
        super(zzknVar);
        this.b.q++;
    }

    public final void a() {
        if (!this.c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public abstract void b();

    public final void zzZ() {
        if (this.c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        b();
        this.b.r++;
        this.c = true;
    }
}
