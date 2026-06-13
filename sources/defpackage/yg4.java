package defpackage;

import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzfj;

/* JADX INFO: loaded from: classes2.dex */
public final class yg4 extends LruCache<String, zzc> {
    public final /* synthetic */ zzfj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg4(zzfj zzfjVar) {
        super(20);
        this.a = zzfjVar;
    }

    @Override // androidx.collection.LruCache
    public final /* bridge */ /* synthetic */ zzc create(String str) throws Throwable {
        String str2 = str;
        Preconditions.checkNotEmpty(str2);
        zzfj zzfjVar = this.a;
        zzfjVar.a();
        Preconditions.checkNotEmpty(str2);
        zzpl.zzc();
        if (!zzfjVar.a.zzf().zzs(null, zzdw.zzav) || !zzfjVar.zzl(str2)) {
            return null;
        }
        if (!zzfjVar.g.containsKey(str2) || zzfjVar.g.get(str2) == null) {
            zzfjVar.m(str2);
        } else {
            zzfjVar.n(str2, zzfjVar.g.get(str2));
        }
        return zzfjVar.i.snapshot().get(str2);
    }
}
