package defpackage;

import com.google.android.gms.internal.places.zzaj;
import com.google.android.gms.internal.places.zzbd;
import com.google.android.gms.internal.places.zzck;
import com.google.android.gms.internal.places.zzw;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class w54 implements lf4 {
    public final zzaj a;

    public w54(zzaj zzajVar) {
        Charset charset = zzbd.a;
        if (zzajVar == null) {
            throw new NullPointerException("output");
        }
        this.a = zzajVar;
        zzajVar.a = this;
    }

    public final void a(int i, double d) {
        this.a.zzb(i, d);
    }

    public final void b(int i, float f) {
        this.a.zzb(i, f);
    }

    public final void c(int i, long j) {
        this.a.zzb(i, j);
    }

    public final void d(int i, zzw zzwVar) {
        this.a.zzb(i, zzwVar);
    }

    public final void e(int i, Object obj) {
        if (obj instanceof zzw) {
            this.a.zzc(i, (zzw) obj);
        } else {
            this.a.zzb(i, (zzck) obj);
        }
    }

    public final void f(int i, Object obj, sb4 sb4Var) {
        this.a.b(i, (zzck) obj, sb4Var);
    }

    public final void g(int i, long j) {
        this.a.zzc(i, j);
    }

    public final void h(int i, Object obj, sb4 sb4Var) {
        zzaj zzajVar = this.a;
        zzajVar.zzc(i, 3);
        sb4Var.i((zzck) obj, zzajVar.a);
        zzajVar.zzc(i, 4);
    }

    public final void i(int i, boolean z) {
        this.a.zzc(i, z);
    }

    public final void j(int i, int i2) {
        this.a.zzd(i, i2);
    }

    public final void k(int i, long j) {
        this.a.zzd(i, j);
    }

    public final void l(int i, int i2) {
        this.a.zze(i, i2);
    }

    public final void m(int i, int i2) {
        this.a.zzf(i, i2);
    }

    public final void n(int i, int i2) {
        this.a.zzg(i, i2);
    }

    public final void o(int i, long j) {
        this.a.zzb(i, j);
    }

    public final void p(int i, long j) {
        this.a.zzd(i, j);
    }

    public final void q(int i, int i2) {
        this.a.zzg(i, i2);
    }

    public final void r(int i, int i2) {
        this.a.zzd(i, i2);
    }
}
