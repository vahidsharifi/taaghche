package defpackage;

import com.google.android.gms.internal.measurement.zzla;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fp4 {
    public static final void a(Object obj, Object obj2) {
        zzla zzlaVar = (zzla) obj;
        if (zzlaVar.isEmpty()) {
            return;
        }
        Iterator it = zzlaVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static final Object b(Object obj, Object obj2) {
        zzla zzlaVarZzb = (zzla) obj;
        zzla zzlaVar = (zzla) obj2;
        if (!zzlaVar.isEmpty()) {
            if (!zzlaVarZzb.zze()) {
                zzlaVarZzb = zzlaVarZzb.zzb();
            }
            zzlaVarZzb.zzd(zzlaVar);
        }
        return zzlaVarZzb;
    }
}
