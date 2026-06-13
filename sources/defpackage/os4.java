package defpackage;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzfj;
import com.google.android.gms.internal.measurement.zzfk;
import com.google.android.gms.internal.measurement.zzfl;
import com.google.android.gms.internal.measurement.zzfm;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzge;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzdv;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzkp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class os4 {
    public String a;
    public boolean b;
    public zzgd c;
    public BitSet d;
    public BitSet e;
    public Map<Integer, Long> f;
    public Map<Integer, List<Long>> g;
    public final /* synthetic */ bu4 h;

    public /* synthetic */ os4(bu4 bu4Var, String str) {
        this.h = bu4Var;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new ArrayMap();
        this.g = new ArrayMap();
    }

    @NonNull
    public final zzfk a(int i) {
        ArrayList arrayList;
        List listEmptyList;
        zzfj zzfjVarZzb = zzfk.zzb();
        zzfjVarZzb.zza(i);
        zzfjVarZzb.zzc(this.b);
        zzgd zzgdVar = this.c;
        if (zzgdVar != null) {
            zzfjVarZzb.zzd(zzgdVar);
        }
        zzgc zzgcVarZzf = zzgd.zzf();
        zzgcVarZzf.zzb(zzkp.y(this.d));
        zzgcVarZzf.zzd(zzkp.y(this.e));
        Map<Integer, Long> map = this.f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Integer> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                Long l = this.f.get(Integer.valueOf(iIntValue));
                if (l != null) {
                    zzfl zzflVarZzc = zzfm.zzc();
                    zzflVarZzc.zzb(iIntValue);
                    zzflVarZzc.zza(l.longValue());
                    arrayList2.add(zzflVarZzc.zzaA());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            zzgcVarZzf.zza(arrayList);
        }
        Map<Integer, List<Long>> map2 = this.g;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.g.keySet()) {
                zzge zzgeVarZzd = zzgf.zzd();
                zzgeVarZzd.zzb(num.intValue());
                List<Long> list = this.g.get(num);
                if (list != null) {
                    Collections.sort(list);
                    zzgeVarZzd.zza(list);
                }
                arrayList3.add((zzgf) zzgeVarZzd.zzaA());
            }
            listEmptyList = arrayList3;
        }
        zzgcVarZzf.zzc(listEmptyList);
        zzfjVarZzb.zzb(zzgcVarZzf);
        return (zzfk) zzfjVarZzb.zzaA();
    }

    public final void b(@NonNull pt4 pt4Var) {
        int iA = pt4Var.a();
        Boolean bool = pt4Var.c;
        if (bool != null) {
            this.e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = pt4Var.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (pt4Var.e != null) {
            Map<Integer, Long> map = this.f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l = map.get(numValueOf);
            long jLongValue = pt4Var.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (pt4Var.f != null) {
            Map<Integer, List<Long>> map2 = this.g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List<Long> arrayList = map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.g.put(numValueOf2, arrayList);
            }
            if (pt4Var.c()) {
                arrayList.clear();
            }
            zzoe.zzc();
            zzaf zzafVarZzf = this.h.a.zzf();
            String str = this.a;
            zzdv<Boolean> zzdvVar = zzdw.zzY;
            if (zzafVarZzf.zzs(str, zzdvVar) && pt4Var.b()) {
                arrayList.clear();
            }
            zzoe.zzc();
            if (!this.h.a.zzf().zzs(this.a, zzdvVar)) {
                arrayList.add(Long.valueOf(pt4Var.f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(pt4Var.f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    public /* synthetic */ os4(bu4 bu4Var, String str, zzgd zzgdVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2) {
        this.h = bu4Var;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new ArrayMap();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = zzgdVar;
    }
}
