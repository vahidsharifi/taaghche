package defpackage;

import com.google.android.gms.internal.auth.zzdg;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class oc4<T> implements Serializable, zzdg {
    public final zzdg<T> a;
    public volatile transient boolean b;
    public transient T c;

    public oc4(zzdg<T> zzdgVar) {
        zzdgVar.getClass();
        this.a = zzdgVar;
    }

    public final String toString() {
        Object objG;
        if (this.b) {
            String strValueOf = String.valueOf(this.c);
            objG = th.g(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        } else {
            objG = this.a;
        }
        String strValueOf2 = String.valueOf(objG);
        return th.g(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
    }

    @Override // com.google.android.gms.internal.auth.zzdg
    public final T zza() {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    T tZza = this.a.zza();
                    this.c = tZza;
                    this.b = true;
                    return tZza;
                }
            }
        }
        return this.c;
    }
}
