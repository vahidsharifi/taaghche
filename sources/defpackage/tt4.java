package defpackage;

import com.google.android.gms.internal.measurement.zzel;
import com.google.android.gms.internal.measurement.zzes;
import com.google.android.gms.internal.measurement.zzgh;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzkp;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class tt4 extends pt4 {
    public final zzes g;
    public final /* synthetic */ bu4 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt4(bu4 bu4Var, String str, int i, zzes zzesVar) {
        super(str, i);
        this.h = bu4Var;
        this.g = zzesVar;
    }

    @Override // defpackage.pt4
    public final int a() {
        return this.g.zza();
    }

    @Override // defpackage.pt4
    public final boolean b() {
        return false;
    }

    @Override // defpackage.pt4
    public final boolean c() {
        return true;
    }

    public final boolean i(Long l, Long l2, zzgh zzghVar, boolean z) {
        zzoe.zzc();
        boolean zZzs = this.h.a.zzf().zzs(this.a, zzdw.zzW);
        boolean zZzg = this.g.zzg();
        boolean zZzh = this.g.zzh();
        boolean zZzi = this.g.zzi();
        boolean z2 = zZzg || zZzh || zZzi;
        Boolean boolH = null;
        Boolean boolD = null;
        boolH = null;
        boolH = null;
        boolH = null;
        boolH = null;
        if (z && !z2) {
            this.h.a.zzay().zzj().zzc("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.zzj() ? Integer.valueOf(this.g.zza()) : null);
            return true;
        }
        zzel zzelVarZzb = this.g.zzb();
        boolean zZzg2 = zzelVarZzb.zzg();
        if (zzghVar.zzr()) {
            if (zzelVarZzb.zzi()) {
                boolH = pt4.h(pt4.f(zzghVar.zzb(), zzelVarZzb.zzc()), zZzg2);
            } else {
                this.h.a.zzay().zzk().zzb("No number filter for long property. property", this.h.a.zzj().i(zzghVar.zzf()));
            }
        } else if (zzghVar.zzq()) {
            if (zzelVarZzb.zzi()) {
                double dZza = zzghVar.zza();
                try {
                    boolD = pt4.d(new BigDecimal(dZza), zzelVarZzb.zzc(), Math.ulp(dZza));
                } catch (NumberFormatException unused) {
                }
                boolH = pt4.h(boolD, zZzg2);
            } else {
                this.h.a.zzay().zzk().zzb("No number filter for double property. property", this.h.a.zzj().i(zzghVar.zzf()));
            }
        } else if (!zzghVar.zzt()) {
            this.h.a.zzay().zzk().zzb("User property has no value, property", this.h.a.zzj().i(zzghVar.zzf()));
        } else if (zzelVarZzb.zzk()) {
            boolH = pt4.h(pt4.e(zzghVar.zzg(), zzelVarZzb.zzd(), this.h.a.zzay()), zZzg2);
        } else if (!zzelVarZzb.zzi()) {
            this.h.a.zzay().zzk().zzb("No string or number filter defined. property", this.h.a.zzj().i(zzghVar.zzf()));
        } else if (zzkp.E(zzghVar.zzg())) {
            boolH = pt4.h(pt4.g(zzghVar.zzg(), zzelVarZzb.zzc()), zZzg2);
        } else {
            this.h.a.zzay().zzk().zzc("Invalid user property value for Numeric number filter. property, value", this.h.a.zzj().i(zzghVar.zzf()), zzghVar.zzg());
        }
        this.h.a.zzay().zzj().zzb("Property filter result", boolH == null ? "null" : boolH);
        if (boolH == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zZzi && !boolH.booleanValue()) {
            return true;
        }
        if (!z || this.g.zzg()) {
            this.d = boolH;
        }
        if (boolH.booleanValue() && z2 && zzghVar.zzs()) {
            long jZzc = zzghVar.zzc();
            if (l != null) {
                jZzc = l.longValue();
            }
            if (zZzs && this.g.zzg() && !this.g.zzh() && l2 != null) {
                jZzc = l2.longValue();
            }
            if (this.g.zzh()) {
                this.f = Long.valueOf(jZzc);
            } else {
                this.e = Long.valueOf(jZzc);
            }
        }
        return true;
    }
}
