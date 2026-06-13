package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import defpackage.oe4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgc extends zzcg.zzd<zzgc, zza> {
    private static volatile zzdz<zzgc> zzbg;
    private static final zzgc zzsg;
    private byte zzsf = 2;

    public static final class zza extends zzcg.zzc<zzgc, zza> {
        public zza() {
            super(zzgc.zzsg);
        }
    }

    static {
        zzgc zzgcVar = new zzgc();
        zzsg = zzgcVar;
        zzcg.e(zzgc.class, zzgcVar);
    }

    public static zzgc zzer() {
        return zzsg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.google.android.gms.internal.clearcut.zzcg$zzb, com.google.android.gms.internal.clearcut.zzdz<com.google.android.gms.internal.clearcut.zzgc>] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    @Override // com.google.android.gms.internal.clearcut.zzcg
    public final Object c(int i, Object obj) {
        ?? r3;
        switch (j.a[i - 1]) {
            case 1:
                return new zzgc();
            case 2:
                return new zza();
            case 3:
                return new oe4(zzsg, "\u0003\u0000", null);
            case 4:
                return zzsg;
            case 5:
                zzdz<zzgc> zzdzVar = zzbg;
                Object obj2 = zzdzVar;
                if (zzdzVar == null) {
                    synchronized (zzgc.class) {
                        zzdz<zzgc> zzdzVar2 = zzbg;
                        r3 = zzdzVar2;
                        if (zzdzVar2 == null) {
                            ?? zzbVar = new zzcg.zzb(zzsg);
                            zzbg = zzbVar;
                            r3 = zzbVar;
                        }
                        break;
                    }
                    obj2 = r3;
                }
                return obj2;
            case 6:
                return Byte.valueOf(this.zzsf);
            case 7:
                this.zzsf = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
