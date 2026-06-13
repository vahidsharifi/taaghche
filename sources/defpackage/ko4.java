package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzkn;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ko4 {
    public zzfy a;
    public List<Long> b;
    public List<zzfo> c;
    public long d;
    public final /* synthetic */ zzkn e;

    public /* synthetic */ ko4(zzkn zzknVar) {
        this.e = zzknVar;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzfo>] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzfo>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzfo>] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzfo>] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.ArrayList, java.util.List<java.lang.Long>] */
    public final boolean a(long j, zzfo zzfoVar) {
        Preconditions.checkNotNull(zzfoVar);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c.size() > 0 && ((((zzfo) this.c.get(0)).zzd() / 1000) / 60) / 60 != ((zzfoVar.zzd() / 1000) / 60) / 60) {
            return false;
        }
        long jZzbt = this.d + ((long) zzfoVar.zzbt());
        this.e.zzg();
        if (jZzbt >= Math.max(0, zzdw.zzh.zza(null).intValue())) {
            return false;
        }
        this.d = jZzbt;
        this.c.add(zzfoVar);
        this.b.add(Long.valueOf(j));
        int size = this.c.size();
        this.e.zzg();
        return size < Math.max(1, zzdw.zzi.zza(null).intValue());
    }
}
