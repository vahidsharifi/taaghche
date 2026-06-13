package defpackage;

import com.google.android.gms.internal.places.zzce;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class aa4 implements u94 {
    @Override // defpackage.u94
    public final Object a(Object obj) {
        ((zzce) obj).zzab();
        return obj;
    }

    @Override // defpackage.u94
    public final boolean b(Object obj) {
        return !((zzce) obj).isMutable();
    }

    @Override // defpackage.u94
    public final Object d(Object obj, Object obj2) {
        zzce zzceVarZzce = (zzce) obj;
        zzce zzceVar = (zzce) obj2;
        if (!zzceVar.isEmpty()) {
            if (!zzceVarZzce.isMutable()) {
                zzceVarZzce = zzceVarZzce.zzce();
            }
            zzceVarZzce.zzb(zzceVar);
        }
        return zzceVarZzce;
    }

    @Override // defpackage.u94
    public final void e(Object obj) {
        zzce zzceVar = (zzce) obj;
        if (zzceVar.isEmpty()) {
            return;
        }
        Iterator it = zzceVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }

    @Override // defpackage.u94
    public final Map<?, ?> f(Object obj) {
        return (zzce) obj;
    }

    @Override // defpackage.u94
    public final Map<?, ?> g(Object obj) {
        return (zzce) obj;
    }

    @Override // defpackage.u94
    public final Object zzk() {
        return zzce.zzcd().zzce();
    }

    @Override // defpackage.u94
    public final y53 zzl() {
        throw new NoSuchMethodError();
    }
}
