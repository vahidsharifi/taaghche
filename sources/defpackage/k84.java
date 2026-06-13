package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzbn;
import com.google.android.gms.internal.clearcut.zzci;
import com.google.android.gms.internal.clearcut.zzdo;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class k84 implements nh4 {
    public final zzbn a;

    public k84(zzbn zzbnVar) {
        Charset charset = zzci.a;
        if (zzbnVar == null) {
            throw new NullPointerException("output");
        }
        this.a = zzbnVar;
        zzbnVar.a = this;
    }

    public final void a(int i, double d) {
        this.a.zza(i, d);
    }

    public final void b(int i, float f) {
        this.a.zza(i, f);
    }

    public final void c(int i, long j) {
        this.a.zza(i, j);
    }

    public final void d(int i, zzbb zzbbVar) {
        this.a.zza(i, zzbbVar);
    }

    public final void e(int i, Object obj) {
        if (obj instanceof zzbb) {
            this.a.zzb(i, (zzbb) obj);
        } else {
            this.a.zzb(i, (zzdo) obj);
        }
    }

    public final void f(int i, Object obj, te4 te4Var) {
        this.a.a(i, (zzdo) obj, te4Var);
    }

    public final void g(int i, long j) {
        this.a.zzb(i, j);
    }

    public final void h(int i, Object obj, te4 te4Var) {
        zzbn zzbnVar = this.a;
        zzbnVar.zzb(i, 3);
        te4Var.h((zzdo) obj, zzbnVar.a);
        zzbnVar.zzb(i, 4);
    }

    public final void i(int i, boolean z) {
        this.a.zzb(i, z);
    }

    public final void j(int i, int i2) {
        this.a.zzc(i, i2);
    }

    public final void k(int i, long j) {
        this.a.zzc(i, j);
    }

    public final void l(int i, int i2) {
        this.a.zzd(i, i2);
    }

    public final void m(int i, int i2) {
        this.a.zze(i, i2);
    }

    public final void n(int i, int i2) {
        this.a.zzf(i, i2);
    }

    public final void o(int i, long j) {
        this.a.zza(i, j);
    }

    public final void p(int i, long j) {
        this.a.zzc(i, j);
    }

    public final void q(int i, int i2) {
        this.a.zzf(i, i2);
    }

    public final void r(int i, int i2) {
        this.a.zzc(i, i2);
    }
}
