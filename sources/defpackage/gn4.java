package defpackage;

import com.google.android.gms.internal.measurement.a;
import com.google.android.gms.internal.measurement.zzih;
import com.google.android.gms.internal.measurement.zziy;
import com.google.android.gms.internal.measurement.zzje;
import com.google.android.gms.internal.measurement.zzjg;
import com.google.android.gms.internal.measurement.zzkh;
import com.google.android.gms.internal.measurement.zzlg;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class gn4 {
    public final zzjg a;

    public gn4(zzjg zzjgVar) {
        Charset charset = zzkh.a;
        if (zzjgVar == null) {
            throw new NullPointerException("output");
        }
        this.a = zzjgVar;
        zzjgVar.a = this;
    }

    public final void a(int i, int i2) {
        this.a.zzp(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void b(int i, long j) {
        this.a.zzr(i, (j >> 63) ^ (j + j));
    }

    public final void c(int i, int i2) {
        this.a.zzp(i, i2);
    }

    public final void d(int i, long j) {
        this.a.zzr(i, j);
    }

    public final void e(int i, boolean z) {
        this.a.zzd(i, z);
    }

    public final void f(int i, zziy zziyVar) {
        this.a.zze(i, zziyVar);
    }

    public final void g(int i, double d) {
        this.a.zzh(i, Double.doubleToRawLongBits(d));
    }

    public final void h(int i, int i2) {
        this.a.zzj(i, i2);
    }

    public final void i(int i, int i2) {
        this.a.zzf(i, i2);
    }

    public final void j(int i, long j) {
        this.a.zzh(i, j);
    }

    public final void k(int i, float f) {
        this.a.zzf(i, Float.floatToRawIntBits(f));
    }

    public final void l(int i, Object obj, sp4 sp4Var) {
        zzjg zzjgVar = this.a;
        zzjgVar.zzo(i, 3);
        sp4Var.b((zzlg) obj, zzjgVar.a);
        zzjgVar.zzo(i, 4);
    }

    public final void m(int i, int i2) {
        this.a.zzj(i, i2);
    }

    public final void n(int i, long j) {
        this.a.zzr(i, j);
    }

    public final void o(int i, Object obj, sp4 sp4Var) throws zzje {
        zzlg zzlgVar = (zzlg) obj;
        a aVar = (a) this.a;
        aVar.zzq((i << 3) | 2);
        zzih zzihVar = (zzih) zzlgVar;
        int iA = zzihVar.a();
        if (iA == -1) {
            iA = sp4Var.zza(zzihVar);
            zzihVar.c(iA);
        }
        aVar.zzq(iA);
        sp4Var.b(zzlgVar, aVar.a);
    }

    public final void p(int i, int i2) {
        this.a.zzf(i, i2);
    }

    public final void q(int i, long j) {
        this.a.zzh(i, j);
    }
}
