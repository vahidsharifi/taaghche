package defpackage;

import com.google.android.gms.internal.clearcut.zzdi;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wc4 implements rc4 {
    @Override // defpackage.rc4
    public final Object a(Object obj) {
        ((zzdi) obj).zzv();
        return obj;
    }

    @Override // defpackage.rc4
    public final boolean b(Object obj) {
        return !((zzdi) obj).isMutable();
    }

    @Override // defpackage.rc4
    public final Object c(Object obj, Object obj2) {
        zzdi zzdiVarZzca = (zzdi) obj;
        zzdi zzdiVar = (zzdi) obj2;
        if (!zzdiVar.isEmpty()) {
            if (!zzdiVarZzca.isMutable()) {
                zzdiVarZzca = zzdiVarZzca.zzca();
            }
            zzdiVarZzca.zza(zzdiVar);
        }
        return zzdiVarZzca;
    }

    @Override // defpackage.rc4
    public final Map<?, ?> f(Object obj) {
        return (zzdi) obj;
    }

    @Override // defpackage.rc4
    public final Map<?, ?> g(Object obj) {
        return (zzdi) obj;
    }

    @Override // defpackage.rc4
    public final void zzb(Object obj) {
        zzdi zzdiVar = (zzdi) obj;
        if (zzdiVar.isEmpty()) {
            return;
        }
        Iterator it = zzdiVar.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw new NoSuchMethodError();
        }
    }

    @Override // defpackage.rc4
    public final Object zzk() {
        return zzdi.zzbz().zzca();
    }

    @Override // defpackage.rc4
    public final da zzl() {
        throw new NoSuchMethodError();
    }
}
