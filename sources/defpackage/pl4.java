package defpackage;

import com.google.android.gms.internal.measurement.zzib;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class pl4<T> implements Serializable, zzib {
    public final zzib<T> a;
    public volatile transient boolean b;
    public transient T c;

    public pl4(zzib<T> zzibVar) {
        zzibVar.getClass();
        this.a = zzibVar;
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

    @Override // com.google.android.gms.internal.measurement.zzib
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
