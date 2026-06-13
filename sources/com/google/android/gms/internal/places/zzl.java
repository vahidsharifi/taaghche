package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import defpackage.cb4;
import defpackage.es4;
import defpackage.gb4;
import defpackage.xa4;
import defpackage.y74;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl extends zzbc<zzl, zzb> implements zzcm {
    private static final zzl zzdr;
    private static volatile zzct<zzl> zzds;
    private zzbh<String> zzdo;
    private zzbi zzdp;
    private zzbh<zzw> zzdq;

    public static final class zzb extends zzbc.zzb<zzl, zzb> implements zzcm {
        public zzb() {
            super(zzl.zzdr);
        }
    }

    static {
        zzl zzlVar = new zzl();
        zzdr = zzlVar;
        zzbc.e(zzlVar);
    }

    public zzl() {
        gb4<Object> gb4Var = gb4.c;
        this.zzdo = gb4Var;
        this.zzdp = y74.d;
        this.zzdq = gb4Var;
    }

    public static zzl zzb(byte[] bArr) throws zzbk {
        zzl zzlVar = zzdr;
        int length = bArr.length;
        zzap zzapVarZzao = zzap.zzao();
        zzbc zzbcVar = (zzbc) zzlVar.c(zzbc.zze.zzio);
        try {
            xa4 xa4Var = xa4.c;
            xa4Var.b(zzbcVar).g(zzbcVar, bArr, 0, length, new es4(zzapVarZzao));
            xa4Var.a(zzbcVar.getClass()).f(zzbcVar);
            if (zzbcVar.zzdt != 0) {
                throw new RuntimeException();
            }
            if (zzbcVar.isInitialized()) {
                return (zzl) zzbcVar;
            }
            throw new zzbk(new zzdp(zzbcVar).getMessage()).zzh(zzbcVar);
        } catch (IOException e) {
            if (e.getCause() instanceof zzbk) {
                throw ((zzbk) e.getCause());
            }
            throw new zzbk(e.getMessage()).zzh(zzbcVar);
        } catch (IndexOutOfBoundsException unused) {
            throw zzbk.a().zzh(zzbcVar);
        }
    }

    @Override // com.google.android.gms.internal.places.zzbc
    public final Object c(int i) {
        switch (h.a[i - 1]) {
            case 1:
                return new zzl();
            case 2:
                return new zzb();
            case 3:
                return new cb4(zzdr, new Object[]{"zzdo", "zzdp", "zzdq"});
            case 4:
                return zzdr;
            case 5:
                zzct<zzl> zzdVar = zzds;
                if (zzdVar == null) {
                    synchronized (zzl.class) {
                        zzdVar = zzds;
                        if (zzdVar == null) {
                            zzdVar = new zzbc.zzd<>(zzdr);
                            zzds = zzdVar;
                        }
                        break;
                    }
                }
                return zzdVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final List<String> zzo() {
        return this.zzdo;
    }

    public final int zzp() {
        return this.zzdo.size();
    }

    public final List<Integer> zzq() {
        return this.zzdp;
    }

    public final int zzr() {
        return this.zzdp.size();
    }

    public final List<zzw> zzs() {
        return this.zzdq;
    }

    public final int zzt() {
        return this.zzdq.size();
    }
}
