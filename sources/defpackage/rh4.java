package defpackage;

import com.google.android.gms.internal.auth.zzeo;
import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzfq;
import com.google.android.gms.internal.auth.zzgq;

/* JADX INFO: loaded from: classes2.dex */
public final class rh4<T> implements ni4<T> {
    public final zzfq a;
    public final ij4<?, ?> b;
    public final af4<?> c;

    public rh4(ij4<?, ?> ij4Var, af4<?> af4Var, zzfq zzfqVar) {
        this.b = ij4Var;
        af4Var.c();
        this.c = af4Var;
        this.a = zzfqVar;
    }

    @Override // defpackage.ni4
    public final void a(T t) {
        this.b.e(t);
        this.c.b(t);
    }

    @Override // defpackage.ni4
    public final boolean b(T t) {
        this.c.a(t);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ni4
    public final void c(T t, byte[] bArr, int i, int i2, hd4 hd4Var) {
        zzeq zzeqVar = (zzeq) t;
        if (zzeqVar.zzc == zzgq.zza()) {
            zzeqVar.zzc = zzgq.a();
        }
        throw null;
    }

    @Override // defpackage.ni4
    public final void d(T t, T t2) {
        ij4<?, ?> ij4Var = this.b;
        Class<?> cls = qi4.a;
        ij4Var.f(t, ij4Var.b(ij4Var.a(t), ij4Var.a(t2)));
    }

    @Override // defpackage.ni4
    public final boolean e(T t, T t2) {
        return this.b.a(t).equals(this.b.a(t2));
    }

    @Override // defpackage.ni4
    public final int zza(T t) {
        return this.b.a(t).hashCode();
    }

    @Override // defpackage.ni4
    public final T zzd() {
        return (T) ((zzeo) ((zzeq) this.a).d(5)).zzg();
    }
}
