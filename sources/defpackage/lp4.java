package defpackage;

import com.google.android.gms.internal.measurement.zzjz;
import com.google.android.gms.internal.measurement.zzlg;
import com.google.android.gms.internal.measurement.zzmj;

/* JADX INFO: loaded from: classes2.dex */
public final class lp4<T> implements sp4<T> {
    public final zzlg a;
    public final lq4<?, ?> b;
    public final boolean c;
    public final jn4<?> d;

    public lp4(lq4<?, ?> lq4Var, jn4<?> jn4Var, zzlg zzlgVar) {
        this.b = lq4Var;
        this.c = jn4Var.c(zzlgVar);
        this.d = jn4Var;
        this.a = zzlgVar;
    }

    @Override // defpackage.sp4
    public final boolean a(T t) {
        this.d.a(t);
        throw null;
    }

    @Override // defpackage.sp4
    public final void b(T t, gn4 gn4Var) {
        this.d.a(t);
        throw null;
    }

    @Override // defpackage.sp4
    public final boolean c(T t, T t2) {
        if (!this.b.c(t).equals(this.b.c(t2))) {
            return false;
        }
        if (!this.c) {
            return true;
        }
        this.d.a(t);
        this.d.a(t2);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sp4
    public final void d(T t, byte[] bArr, int i, int i2, am4 am4Var) {
        zzjz zzjzVar = (zzjz) t;
        if (zzjzVar.zzc == zzmj.zzc()) {
            zzjzVar.zzc = zzmj.a();
        }
        throw null;
    }

    @Override // defpackage.sp4
    public final int zza(T t) {
        lq4<?, ?> lq4Var = this.b;
        int iB = lq4Var.b(lq4Var.c(t));
        if (!this.c) {
            return iB;
        }
        this.d.a(t);
        throw null;
    }

    @Override // defpackage.sp4
    public final int zzb(T t) {
        int iHashCode = this.b.c(t).hashCode();
        if (!this.c) {
            return iHashCode;
        }
        this.d.a(t);
        throw null;
    }

    @Override // defpackage.sp4
    public final T zze() {
        return (T) this.a.zzbC().zzaC();
    }

    @Override // defpackage.sp4
    public final void zzf(T t) {
        this.b.g(t);
        this.d.b(t);
    }

    @Override // defpackage.sp4
    public final void zzg(T t, T t2) {
        lq4<?, ?> lq4Var = this.b;
        Class<?> cls = tp4.a;
        lq4Var.h(t, lq4Var.d(lq4Var.c(t), lq4Var.c(t2)));
        if (this.c) {
            this.d.a(t2);
            throw null;
        }
    }
}
