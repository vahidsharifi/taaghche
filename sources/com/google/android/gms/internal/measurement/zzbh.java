package com.google.android.gms.internal.measurement;

import defpackage.a84;
import defpackage.l2;
import defpackage.mr3;
import defpackage.x74;
import defpackage.xs4;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbh extends zzaw {
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    public zzbh() {
        this.a.add(zzbl.FOR_IN);
        this.a.add(zzbl.FOR_IN_CONST);
        this.a.add(zzbl.FOR_IN_LET);
        this.a.add(zzbl.FOR_LET);
        this.a.add(zzbl.FOR_OF);
        this.a.add(zzbl.FOR_OF_CONST);
        this.a.add(zzbl.FOR_OF_LET);
        this.a.add(zzbl.WHILE);
    }

    public static zzap b(a84 a84Var, Iterator<zzap> it, zzap zzapVar) {
        if (it != null) {
            while (it.hasNext()) {
                zzap zzapVarZzc = a84Var.a(it.next()).zzc((zzae) zzapVar);
                if (zzapVarZzc instanceof zzag) {
                    zzag zzagVar = (zzag) zzapVarZzc;
                    if ("break".equals(zzagVar.zzc())) {
                        return zzap.zzf;
                    }
                    if ("return".equals(zzagVar.zzc())) {
                        return zzagVar;
                    }
                }
            }
        }
        return zzap.zzf;
    }

    public static zzap c(a84 a84Var, zzap zzapVar, zzap zzapVar2) {
        return b(a84Var, zzapVar.zzl(), zzapVar2);
    }

    public static zzap d(a84 a84Var, zzap zzapVar, zzap zzapVar2) {
        if (zzapVar instanceof Iterable) {
            return b(a84Var, ((Iterable) zzapVar).iterator(), zzapVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String str, zzg zzgVar, List<zzap> list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = zzh.zze(str).ordinal();
        if (iOrdinal == 65) {
            zzap zzapVar = (zzap) l2.a(zzbl.WHILE, 4, list, 0);
            zzap zzapVar2 = list.get(1);
            zzap zzapVar3 = list.get(2);
            zzap zzapVarZzb = zzgVar.zzb(list.get(3));
            if (zzgVar.zzb(zzapVar3).zzg().booleanValue()) {
                zzap zzapVarZzc = zzgVar.zzc((zzae) zzapVarZzb);
                if (zzapVarZzc instanceof zzag) {
                    zzag zzagVar = (zzag) zzapVarZzc;
                    if ("break".equals(zzagVar.zzc())) {
                        return zzap.zzf;
                    }
                    if ("return".equals(zzagVar.zzc())) {
                        return zzagVar;
                    }
                }
            }
            while (zzgVar.zzb(zzapVar).zzg().booleanValue()) {
                zzap zzapVarZzc2 = zzgVar.zzc((zzae) zzapVarZzb);
                if (zzapVarZzc2 instanceof zzag) {
                    zzag zzagVar2 = (zzag) zzapVarZzc2;
                    if ("break".equals(zzagVar2.zzc())) {
                        return zzap.zzf;
                    }
                    if ("return".equals(zzagVar2.zzc())) {
                        return zzagVar2;
                    }
                }
                zzgVar.zzb(zzapVar2);
            }
            return zzap.zzf;
        }
        switch (iOrdinal) {
            case 26:
                if (!(l2.a(zzbl.FOR_IN, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                }
                String strZzi = list.get(0).zzi();
                return c(new mr3(zzgVar, strZzi), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            case 27:
                if (!(l2.a(zzbl.FOR_IN_CONST, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                }
                String strZzi2 = list.get(0).zzi();
                return c(new xs4(zzgVar, strZzi2), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            case 28:
                if (!(l2.a(zzbl.FOR_IN_LET, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                }
                String strZzi3 = list.get(0).zzi();
                return c(new x74(zzgVar, strZzi3), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            case 29:
                zzap zzapVarZzb2 = zzgVar.zzb((zzap) l2.a(zzbl.FOR_LET, 4, list, 0));
                if (!(zzapVarZzb2 instanceof zzae)) {
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                }
                zzae zzaeVar = (zzae) zzapVarZzb2;
                zzap zzapVar4 = list.get(1);
                zzap zzapVar5 = list.get(2);
                zzap zzapVarZzb3 = zzgVar.zzb(list.get(3));
                zzg zzgVarZza = zzgVar.zza();
                for (int i = 0; i < zzaeVar.zzc(); i++) {
                    String strZzi4 = zzaeVar.zze(i).zzi();
                    zzgVarZza.zzg(strZzi4, zzgVar.zzd(strZzi4));
                }
                while (zzgVar.zzb(zzapVar4).zzg().booleanValue()) {
                    zzap zzapVarZzc3 = zzgVar.zzc((zzae) zzapVarZzb3);
                    if (zzapVarZzc3 instanceof zzag) {
                        zzag zzagVar3 = (zzag) zzapVarZzc3;
                        if ("break".equals(zzagVar3.zzc())) {
                            return zzap.zzf;
                        }
                        if ("return".equals(zzagVar3.zzc())) {
                            return zzagVar3;
                        }
                    }
                    zzg zzgVarZza2 = zzgVar.zza();
                    for (int i2 = 0; i2 < zzaeVar.zzc(); i2++) {
                        String strZzi5 = zzaeVar.zze(i2).zzi();
                        zzgVarZza2.zzg(strZzi5, zzgVarZza.zzd(strZzi5));
                    }
                    zzgVarZza2.zzb(zzapVar5);
                    zzgVarZza = zzgVarZza2;
                }
                return zzap.zzf;
            case 30:
                if (!(l2.a(zzbl.FOR_OF, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                }
                String strZzi6 = list.get(0).zzi();
                return d(new mr3(zzgVar, strZzi6), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            case 31:
                if (!(l2.a(zzbl.FOR_OF_CONST, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                }
                String strZzi7 = list.get(0).zzi();
                return d(new xs4(zzgVar, strZzi7), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            case 32:
                if (!(l2.a(zzbl.FOR_OF_LET, 3, list, 0) instanceof zzat)) {
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                }
                String strZzi8 = list.get(0).zzi();
                return d(new x74(zzgVar, strZzi8), zzgVar.zzb(list.get(1)), zzgVar.zzb(list.get(2)));
            default:
                a(str);
                throw null;
        }
    }
}
