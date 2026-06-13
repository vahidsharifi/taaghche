package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfn extends zzjv<zzfo, zzfn> implements zzlh {
    public zzfn() {
        super(zzfo.zza);
    }

    public final int zza() {
        return ((zzfo) this.b).zzb();
    }

    public final long zzb() {
        return ((zzfo) this.b).zzc();
    }

    public final long zzc() {
        return ((zzfo) this.b).zzd();
    }

    public final zzfn zzd(Iterable<? extends zzfs> iterable) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.n((zzfo) this.b, iterable);
        return this;
    }

    public final zzfn zze(zzfr zzfrVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.m((zzfo) this.b, zzfrVar.zzaA());
        return this;
    }

    public final zzfn zzf(zzfs zzfsVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.m((zzfo) this.b, zzfsVar);
        return this;
    }

    public final zzfn zzg() {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.o((zzfo) this.b);
        return this;
    }

    public final zzfn zzh(int i) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.p((zzfo) this.b, i);
        return this;
    }

    public final zzfn zzi(String str) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.q((zzfo) this.b, str);
        return this;
    }

    public final zzfn zzj(int i, zzfr zzfrVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.l((zzfo) this.b, i, zzfrVar.zzaA());
        return this;
    }

    public final zzfn zzk(int i, zzfs zzfsVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.l((zzfo) this.b, i, zzfsVar);
        return this;
    }

    public final zzfn zzl(long j) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.s((zzfo) this.b, j);
        return this;
    }

    public final zzfn zzm(long j) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfo.r((zzfo) this.b, j);
        return this;
    }

    public final zzfs zzn(int i) {
        return ((zzfo) this.b).zzg(i);
    }

    public final String zzo() {
        return ((zzfo) this.b).zzh();
    }

    public final List<zzfs> zzp() {
        return Collections.unmodifiableList(((zzfo) this.b).zzi());
    }

    public final boolean zzq() {
        return ((zzfo) this.b).zzu();
    }

    public /* synthetic */ zzfn(fp0 fp0Var) {
        super(zzfo.zza);
    }
}
